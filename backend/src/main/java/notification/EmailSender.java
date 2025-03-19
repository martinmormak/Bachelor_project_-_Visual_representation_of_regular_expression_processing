package notification;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class EmailSender {
    public static void sendEmail(String functionName, String javaClass, String errorMessage) {
        sendEmail(null,functionName,javaClass,errorMessage);
    }
    public static void sendEmail(String input, String functionName, String javaClass, String errorMessage) {
        String to = "martinmormak.testing@gmail.com";
        String from = "martinmormak.testing@gmail.com";
        String subject = "Visual representation of regular expressions processing - ERROR";
        String text;
        if(input == null || input.isEmpty()) {
            text = "Error function: " + functionName + "\nError java class: " + javaClass + "\nError message: " + errorMessage;
        }else {
            text = "User input: " + input + "\nError function: " + functionName + "\nError java class: " + javaClass + "\nError message: " + errorMessage;
        }

        // SMTP properties
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        // Correct email and App Password
        final String username = "martinmormak.testing";  // Full email address
        final String password = "whdq njmm tvdt faki";  // Use the generated App Password

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setRecipient(Message.RecipientType.TO, new InternetAddress(to));
            message.setFrom(new InternetAddress(from));
            message.setSubject(subject);
            message.setText(text);
            Transport.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
