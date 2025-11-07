package com.book_network.email;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.context.Context;
import org.thymeleaf.spring6.SpringTemplateEngine;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailService {
    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;


    @Async
    public void sendEmail(
        String to,
        String userName,
        EmailTemplateName emailTemplate,
        String confirmationUrl,
        Object newToken,
        String subject
    ) throws MessagingException{
        String templatName;
        if(emailTemplate == null){
            templatName = "confirma-email";
        }else{
            templatName = emailTemplate.name();
        }

        MimeMessage mimeMessage = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, MimeMessageHelper.MULTIPART_MODE_MIXED, StandardCharsets.UTF_8.name());

        Map<String, Object> properties = new HashMap<>();
        properties.put("username",  userName);
        properties.put("confirmationUrl", confirmationUrl);
        properties.put("activationCode", newToken);
         System.out.println(newToken + ":::::::::::::::::::::::::::::::::::TOKENNNNNNNNN");

        Context context = new Context();
        context.setVariables(properties);

        helper.setFrom("kingstech@gmail.com");
        helper.setTo(to);
        helper.setSubject(subject);

        String template = templateEngine.process(templatName, context);
        helper.setText(template, true);
        mailSender.send(mimeMessage);

       


    }
}
