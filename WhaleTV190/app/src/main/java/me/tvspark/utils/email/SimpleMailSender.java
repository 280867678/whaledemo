package me.tvspark.utils.email;

import com.tencent.sonic.sdk.SonicSession;
import java.util.Date;
import java.util.Properties;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

/* loaded from: classes.dex */
public class SimpleMailSender {
    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MailSenderInfo mailSenderInfo) {
        Properties properties = new Properties();
        properties.put("mail.smtp.host", mailSenderInfo.Ke);
        properties.put("mail.smtp.port", mailSenderInfo.Kf);
        properties.put("mail.smtp.auth", mailSenderInfo.Ki ? SonicSession.OFFLINE_MODE_TRUE : SonicSession.OFFLINE_MODE_FALSE);
        try {
            MimeMessage mimeMessage = new MimeMessage(Session.getDefaultInstance(properties, mailSenderInfo.Ki ? new MailAuthenticator(mailSenderInfo.userName, mailSenderInfo.password) : null));
            mimeMessage.setFrom(new InternetAddress(mailSenderInfo.Kg));
            mimeMessage.setRecipient(Message.RecipientType.TO, new InternetAddress(mailSenderInfo.Kh));
            mimeMessage.setSubject(mailSenderInfo.subject);
            mimeMessage.setSentDate(new Date());
            MimeMultipart mimeMultipart = new MimeMultipart();
            MimeBodyPart mimeBodyPart = new MimeBodyPart();
            mimeBodyPart.setContent(mailSenderInfo.content, "text/html; charset=utf-8");
            mimeMultipart.addBodyPart(mimeBodyPart);
            mimeMessage.setContent(mimeMultipart);
            Transport.send(mimeMessage);
            return true;
        } catch (MessagingException e) {
            e.printStackTrace();
            return false;
        }
    }
}
