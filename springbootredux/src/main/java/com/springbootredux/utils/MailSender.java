package com.springbootredux.utils;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.sendgrid.Content;
import com.sendgrid.Email;
import com.sendgrid.Mail;
import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;

@Component
public class MailSender {
	
	@Value("${sendgrid.api.key}")  // Reads API key from application.properties
    private String sendgridApi;
	
    public int sendRegistrationConfirmation(String toEmail) throws IOException {
        System.out.println("Inside mail sender");
        Email from = new Email("bhaskarn9911@gmail.com");
        String subject = "Registration Successful! Happy Shopping";
        Email to = new Email(toEmail);
        Content content = new Content("text/html", "<html><body><h1>Thanks for registering with us.</h1> <a href='https://www.flipkart.com'>Login</a></body></html>");
        Mail mail = new Mail(from, subject, to, content);
        
        SendGrid sg = new SendGrid(sendgridApi); // ✅ API key injected from properties
        System.out.println("api key:"+sendgridApi);
        Request request = new Request();
        try {
            request.setMethod(Method.POST);
            request.setEndpoint("mail/send");
            request.setBody(mail.build());
            Response response = sg.api(request);
            System.out.println("Response Status: " + response.getStatusCode());
            return response.getStatusCode();
        } catch (IOException ex) {
            throw ex;
        }
    }
}
