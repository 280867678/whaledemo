package me.tvspark.utils.email;

import javax.mail.Authenticator;
import javax.mail.PasswordAuthentication;

/* loaded from: classes.dex */
public class MailAuthenticator extends Authenticator {
    String password;
    String userName;

    public MailAuthenticator() {
        this.userName = null;
        this.password = null;
    }

    public MailAuthenticator(String str, String str2) {
        this.userName = null;
        this.password = null;
        this.userName = str;
        this.password = str2;
    }

    @Override // javax.mail.Authenticator
    public PasswordAuthentication getPasswordAuthentication() {
        return new PasswordAuthentication(this.userName, this.password);
    }
}
