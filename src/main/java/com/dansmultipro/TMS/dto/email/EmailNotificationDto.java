package com.dansmultipro.TMS.dto.email;

import java.io.Serializable;
import java.util.List;

public class EmailNotificationDto implements Serializable {

    private String subject;
    private String content;
    private List<String> recipients;

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public List<String> getRecipients() {
        return recipients;
    }

    public void setRecipients(List<String> recipients) {
        this.recipients = recipients;
    }
}
