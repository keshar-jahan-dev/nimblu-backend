
package com.nimblu.auth.service.impl;

import org.springframework.stereotype.Service;

import com.nimblu.auth.service.ResendEmailService;
import com.resend.Resend;
import com.resend.core.exception.ResendException;
import com.resend.services.emails.model.CreateEmailOptions;

@Service
public class ResendEmailServiceImpl implements ResendEmailService {

    private final Resend resend;

    public ResendEmailServiceImpl(Resend resend) {
        this.resend = resend;
    }

    @Override
    public void sendPasswordResetEmail(
            String recipientEmail,
            String resetLink) {

        String html = """
                <!DOCTYPE html>
                <html lang="en">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport"
                          content="width=device-width, initial-scale=1.0">
                    <title>Reset Your Password - Nimblu</title>
                </head>

                <body style="
                    margin: 0;
                    padding: 0;
                    background-color: #f4f6fa;
                    font-family: Arial, Helvetica, sans-serif;
                    color: #263247;
                ">

                <div style="
                    display: none;
                    max-height: 0;
                    overflow: hidden;
                    opacity: 0;
                ">
                    Reset your Nimblu account password securely.
                </div>

                <table role="presentation"
                       width="100%"
                       cellspacing="0"
                       cellpadding="0"
                       border="0"
                       style="background-color: #f4f6fa; padding: 35px 12px;">

                    <tr>
                        <td align="center">

                            <table role="presentation"
                                   width="100%"
                                   cellspacing="0"
                                   cellpadding="0"
                                   border="0"
                                   style="
                                       max-width: 560px;
                                       background-color: #ffffff;
                                       border-radius: 12px;
                                       overflow: hidden;
                                   ">

                                <!-- Brand Header -->
                                <tr>
                                    <td align="center"
                                        style="
                                            padding: 30px 25px;
                                            background-color: #172554;
                                        ">

                                        <div style="
                                            font-size: 30px;
                                            font-weight: bold;
                                            letter-spacing: 1px;
                                            color: #ffffff;
                                        ">
                                            NIMBLU
                                        </div>

                                        <div style="
                                            margin-top: 7px;
                                            font-size: 12px;
                                            color: #cbd5e1;
                                            letter-spacing: 1.5px;
                                        ">
                                            LEARN • GROW • EXPLORE
                                        </div>

                                    </td>
                                </tr>

                                <!-- Main Content -->
                                <tr>
                                    <td style="padding: 38px 32px 25px;">

                                        <h1 style="
                                            margin: 0 0 18px;
                                            font-size: 25px;
                                            line-height: 1.4;
                                            color: #172554;
                                        ">
                                            Reset your password
                                        </h1>

                                        <p style="
                                            margin: 0 0 16px;
                                            font-size: 15px;
                                            line-height: 1.8;
                                            color: #475569;
                                        ">
                                            Hello,
                                        </p>

                                        <p style="
                                            margin: 0 0 24px;
                                            font-size: 15px;
                                            line-height: 1.8;
                                            color: #475569;
                                        ">
                                            We received a request to reset the
                                            password associated with your
                                            Nimblu account.
                                        </p>

                                        <p style="
                                            margin: 0 0 28px;
                                            font-size: 15px;
                                            line-height: 1.8;
                                            color: #475569;
                                        ">
                                            Click the button below to securely
                                            create a new password.
                                        </p>

                                        <!-- CTA Button -->
                                        <table role="presentation"
                                               cellspacing="0"
                                               cellpadding="0"
                                               border="0"
                                               align="center"
                                               style="margin: 0 auto 28px;">

                                            <tr>
                                                <td align="center"
                                                    bgcolor="#2563eb"
                                                    style="border-radius: 7px;">

                                                    <a href="{{RESET_LINK}}"
                                                       target="_blank"
                                                       style="
                                                           display: inline-block;
                                                           padding: 15px 32px;
                                                           font-size: 15px;
                                                           font-weight: bold;
                                                           color: #ffffff;
                                                           text-decoration: none;
                                                           border-radius: 7px;
                                                       ">
                                                        Reset Password
                                                    </a>

                                                </td>
                                            </tr>
                                        </table>

                                        <!-- Expiry Notice -->
                                        <table role="presentation"
                                               width="100%"
                                               cellspacing="0"
                                               cellpadding="0"
                                               border="0"
                                               style="
                                                   background-color: #eff6ff;
                                                   border-left: 4px solid #2563eb;
                                                   border-radius: 5px;
                                               ">
                                            <tr>
                                                <td style="padding: 15px 17px;">

                                                    <p style="
                                                        margin: 0;
                                                        font-size: 13px;
                                                        line-height: 1.7;
                                                        color: #1e40af;
                                                    ">
                                                        <strong>Security notice:</strong>
                                                        This password reset link
                                                        expires in 15 minutes and
                                                        can only be used once.
                                                    </p>

                                                </td>
                                            </tr>
                                        </table>

                                        <!-- Fallback Link -->
                                        <p style="
                                            margin: 27px 0 8px;
                                            font-size: 13px;
                                            line-height: 1.7;
                                            color: #64748b;
                                        ">
                                            If the button does not work, copy
                                            and paste this link into your browser:
                                        </p>

                                        <p style="
                                            margin: 0;
                                            font-size: 12px;
                                            line-height: 1.7;
                                            word-break: break-all;
                                        ">
                                            <a href="{{RESET_LINK}}"
                                               style="color: #2563eb;">
                                                {{RESET_LINK}}
                                            </a>
                                        </p>

                                        <p style="
                                            margin: 27px 0 0;
                                            font-size: 13px;
                                            line-height: 1.8;
                                            color: #64748b;
                                        ">
                                            If you did not request a password
                                            reset, you can safely ignore this
                                            email. Your password will remain
                                            unchanged.
                                        </p>

                                        <p style="
                                            margin: 25px 0 0;
                                            font-size: 14px;
                                            line-height: 1.7;
                                            color: #475569;
                                        ">
                                            Regards,<br>
                                            <strong style="color: #172554;">
                                                Nimblu Team
                                            </strong>
                                        </p>

                                    </td>
                                </tr>

                                <!-- Footer -->
                                <tr>
                                    <td align="center"
                                        style="
                                            padding: 22px 25px;
                                            background-color: #f8fafc;
                                            border-top: 1px solid #e2e8f0;
                                        ">

                                        <p style="
                                            margin: 0 0 8px;
                                            font-size: 12px;
                                            color: #64748b;
                                        ">
                                            This is an automated security email.
                                            Please do not reply.
                                        </p>

                                        <p style="
                                            margin: 0;
                                            font-size: 11px;
                                            color: #94a3b8;
                                        ">
                                            © 2026 Nimblu. All rights reserved.
                                        </p>

                                    </td>
                                </tr>

                            </table>

                        </td>
                    </tr>
                </table>

                </body>
                </html>
                """;

        html = html.replace("{{RESET_LINK}}", resetLink);

        CreateEmailOptions email = CreateEmailOptions.builder()
                .from("Nimblu <onboarding@resend.dev>")
                .to(recipientEmail)
                .subject("Reset your Nimblu password")
                .html(html)
                .build();

        try {
            resend.emails().send(email);

        } catch (ResendException e) {
            throw new IllegalStateException(
                    "Unable to send password reset email", e);
        }
    }
}
