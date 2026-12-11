
package com.nimblu.auth.service;

public interface ResendEmailService {

    void sendPasswordResetEmail(
            String recipientEmail,
            String resetLink);
}
