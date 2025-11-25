package me.tvspark.utils.email;

import android.app.Activity;
import android.text.TextUtils;
import me.tvspark.utils.AppUtils;
import me.tvspark.R;

/* loaded from: classes.dex */
public class EmailUtil {
    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity, String str, String str2, String str3, boolean z) {
        MailSenderInfo mailSenderInfo = new MailSenderInfo();
        mailSenderInfo.Ke = "smtp.yeah.net";
        mailSenderInfo.Kf = "25";
        mailSenderInfo.Ki = true;
        mailSenderInfo.userName = "whalebot";
        mailSenderInfo.password = "whalebot123";
        mailSenderInfo.Kg = "whalebot@yeah.net";
        mailSenderInfo.Kh = activity.getResources().getString(R.string.email);
        mailSenderInfo.subject = str;
        StringBuilder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = AppUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activity, z);
        Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.append(str2);
        if (!TextUtils.isEmpty(str3)) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.append("<br/>");
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.append("联系：");
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.append(str3);
        }
        mailSenderInfo.content = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.toString();
        return SimpleMailSender.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mailSenderInfo);
    }
}
