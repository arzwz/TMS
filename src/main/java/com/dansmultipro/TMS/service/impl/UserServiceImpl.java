package com.dansmultipro.TMS.service.impl;


import com.dansmultipro.TMS.constant.Message;
import com.dansmultipro.TMS.dto.CreateResponseDto;
import com.dansmultipro.TMS.dto.DeleteResponseDto;
import com.dansmultipro.TMS.dto.UpdateResponseDto;
import com.dansmultipro.TMS.dto.auth.UpdatePasswordRequestDto;
import com.dansmultipro.TMS.dto.user.CreateUserRequestDto;
import com.dansmultipro.TMS.dto.user.UpdateUserRequestDto;
import com.dansmultipro.TMS.dto.user.UserResponseDto;
import com.dansmultipro.TMS.exception.DataIntegrityException;
import com.dansmultipro.TMS.exception.DataMismatchException;
import com.dansmultipro.TMS.exception.NotFoundException;
import com.dansmultipro.TMS.model.Company;
import com.dansmultipro.TMS.model.Role;
import com.dansmultipro.TMS.model.User;
import com.dansmultipro.TMS.repository.CompanyRepository;
import com.dansmultipro.TMS.repository.RoleRepository;
import com.dansmultipro.TMS.repository.UserRepository;
import com.dansmultipro.TMS.service.PrincipalService;
import com.dansmultipro.TMS.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class UserServiceImpl extends BaseEntityService implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final CompanyRepository companyRepository;
    private final PasswordEncoder passwordEncoder;
    private final PrincipalService principalService;

    @Autowired
    public UserServiceImpl(UserRepository userRepository,
                           RoleRepository roleRepository,
                           CompanyRepository companyRepository,
                           PasswordEncoder passwordEncoder,
                           PrincipalService principalService) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.companyRepository = companyRepository;
        this.passwordEncoder = passwordEncoder;
        this.principalService = principalService;
    }

    @Override
    @Cacheable(value = "t_companies", key = "'all'")
    public List<UserResponseDto> getAll() {
        List<User> users = userRepository.findAll();
        List<UserResponseDto> responses = new ArrayList<>();

        for (User user : users) {
            responses.add(this.toResponse(user));
        }

        return responses;
    }

    @Override
    public UserResponseDto getById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));
        return toResponse(user);
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    @CacheEvict(value = "t_companies", allEntries = true)
    public CreateResponseDto create(CreateUserRequestDto request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DataIntegrityException("Email already registered");
        }
        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new NotFoundException("Role not found"));

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() -> new NotFoundException("Company not found"));

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(role);
        user.setCompany(company);

        create(user);
        userRepository.save(user);

        return new CreateResponseDto(user.getId(), Message.CREATED.getMsg());
    }

    @Override
    @Transactional(rollbackOn = Exception.class)
    public UpdateResponseDto update(UUID id, UpdateUserRequestDto request) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));

        if (!user.getEmail().equals(request.getEmail())
                && userRepository.existsByEmail(request.getEmail())) {
            throw new DataIntegrityException("Email already registered");
        }

        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new NotFoundException("Role not found"));

        Company company = companyRepository.findById(request.getCompanyId())
                .orElseThrow(() -> new NotFoundException("Company not found"));

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setRole(role);
        user.setCompany(company);

        update(user);
        userRepository.save(user);

        return new UpdateResponseDto(user.getId(), user.getVersion());
    }

    @Override
    public DeleteResponseDto delete(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));
        userRepository.delete(user);
        return new DeleteResponseDto(Message.DELETED.getMsg());
    }

    @Override
    @jakarta.transaction.Transactional(rollbackOn = Exception.class)
    public UpdateResponseDto changePassword(UpdatePasswordRequestDto request) {

        UUID principalId = UUID.fromString(principalService.getPrincipal().getId());

        User user = userRepository.findById(principalId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new DataMismatchException("Old password is incorrect");
        }

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        super.update(user);
        userRepository.save(user);
        return new UpdateResponseDto(user.getId(), user.getVersion());
    }


    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    private UserResponseDto toResponse(User user) {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setFullName(user.getFullName());
        dto.setEmail(user.getEmail());
        dto.setRoleName(user.getRole().getName());
        dto.setCompanyName(user.getCompany().getName());
        return dto;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        var user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException(email));
        return new org.springframework.security.core.userdetails.User(
                email, user.getPassword(), new ArrayList<>()
        );
    }
}

