package com.dansmultipro.TMS.service;

import java.util.List;

public interface EmailService {
    void send(List<String> to, String subject, String content);
}

