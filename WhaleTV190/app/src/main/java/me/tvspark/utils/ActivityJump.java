package me.tvspark.utils;

import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.tencent.smtt.sdk.TbsConfig;
import me.tvspark.view.activity.AboutActivity;
import me.tvspark.view.activity.AppRecListActivity;
import me.tvspark.view.activity.CollectActivity;
import me.tvspark.view.activity.DataActivity;
import me.tvspark.view.activity.DetailActivity;
import me.tvspark.view.activity.ESActivity;
import me.tvspark.view.activity.FeedBackActivity;
import me.tvspark.view.activity.HistoryActivity;
import me.tvspark.view.activity.HomeActivity;
import me.tvspark.view.activity.KSYPlayerActivity;
import me.tvspark.view.activity.PlayerFullActivity;
import me.tvspark.view.activity.ReDetailActivity;
import me.tvspark.view.activity.SearchActivity;
import me.tvspark.view.activity.WebviewActivity;
import me.tvspark.view.activity.WebviewX5Activity;
import me.tvspark.view.activity.X5PlayerActivity;
import me.tvspark.R;

/* loaded from: classes.dex */
public class ActivityJump {
    private ActivityJump() {
        throw new UnsupportedOperationException("cannot be instantiated");
    }

    public static void IIll(Context context) {
        context.startActivity(new Intent(context, DataActivity.class));
    }

    public static void IIl(Context context) {
        context.startActivity(new Intent(context, HomeActivity.class));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str, String str2, String str3, String str4, int i) {
        Intent intent = new Intent(context, DetailActivity.class);
        intent.putExtra("key_string", str2);
        intent.putExtra("key_integer", i);
        intent.putExtra("key_string_one", str3);
        intent.putExtra("key_string_two", str4);
        intent.putExtra("key_string_4", str);
        context.startActivity(intent);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(context, ReDetailActivity.class);
        intent.putExtra("key_string", str);
        intent.putExtra("key_string_one", str2);
        intent.putExtra("key_string_two", str3);
        context.startActivity(intent);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str, String str2, String str3) {
        Intent intent = new Intent(context, PlayerFullActivity.class);
        intent.putExtra("key_string", str);
        intent.putExtra("key_string_one", str2);
        intent.putExtra("key_string_two", str3);
        context.startActivity(intent);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2) {
        Intent intent = new Intent(context, X5PlayerActivity.class);
        intent.putExtra("key_string", str);
        intent.putExtra("key_string_one", str2);
        intent.putExtra("key_string_two", str3);
        intent.putExtra("key_string_three", str4);
        intent.putExtra("key_string_4", str5);
        intent.putExtra("key_string_5", str6);
        intent.putExtra("key_boolean", z);
        intent.putExtra("key_boolean_one", z2);
        context.startActivity(intent);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str, String str2, String str3, String str4, String str5, String str6, boolean z, boolean z2) {
        Intent intent = new Intent(context, KSYPlayerActivity.class);
        intent.putExtra("key_string", str);
        intent.putExtra("key_string_one", str4);
        intent.putExtra("key_string_two", str5);
        intent.putExtra("key_string_three", str2);
        intent.putExtra("key_string_4", str3);
        intent.putExtra("key_string_5", str6);
        intent.putExtra("key_boolean", z);
        intent.putExtra("key_boolean_one", z2);
        context.startActivity(intent);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str, boolean z, boolean z2) {
        Intent intent = new Intent(context, SearchActivity.class);
        intent.putExtra("key_string", str);
        intent.putExtra("key_boolean", z);
        intent.putExtra("key_boolean_one", z2);
        context.startActivity(intent);
    }

    public static void O0000000000(Context context) {
        context.startActivity(new Intent(context, ESActivity.class));
    }

    public static void O000000000(Context context) {
        context.startActivity(new Intent(context, CollectActivity.class));
    }

    public static void O00000000(Context context) {
        context.startActivity(new Intent(context, HistoryActivity.class));
    }

    public static void O0000000(Context context) {
        context.startActivity(new Intent(context, AppRecListActivity.class));
    }

    public static void O000000(Context context) {
        context.startActivity(new Intent(context, FeedBackActivity.class));
    }

    public static void O00000(Context context) {
        context.startActivity(new Intent(context, AboutActivity.class));
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwww(Context context, String str) {
        Intent intent = new Intent(context, WebviewX5Activity.class);
        intent.putExtra("key_string", str);
        intent.putExtra("key_boolean", true);
        context.startActivity(intent);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str, boolean z) {
        Intent intent = new Intent(context, WebviewActivity.class);
        intent.putExtra("key_string", str);
        intent.putExtra("key_boolean", z);
        context.startActivity(intent);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwww(Context context, String str) {
        Intent intent = new Intent(context, WebviewActivity.class);
        intent.putExtra("key_string", "https://m.douban.com/search/?query=" + str + "&type=movie");
        intent.putExtra("key_boolean", true);
        context.startActivity(intent);
    }

    public static void O0000(Context context) {
        Intent intent = new Intent(context, DataActivity.class);
        intent.setFlags(268468224);
        context.startActivity(intent);
    }

    public static void Wwwwwwwwwwwwwwwwwwwww(Context context, String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", str);
        intent.setType("text/plain");
        context.startActivity(Intent.createChooser(intent, "分享 " + context.getString(R.string.app_name) + " APP"));
    }

    public static void Wwwwwwwwwwwwwwwwwwww(Context context, String str) {
        try {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(context, "错误异常", 0).show();
        }
    }

    public static void Wwwwwwwwwwwwwwwwwww(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(Uri.parse(str), "video/*");
            context.startActivity(intent);
        } catch (Exception e) {
            e.printStackTrace();
            ((ClipboardManager) context.getSystemService("clipboard")).setText(str);
            Toast.makeText(context, "调用第三方播放器失败，播放链接已复制到剪切板", 0).show();
        }
    }

    public static void Wwwwwwwwwwwwwwwwww(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (AppUtils.Wwwwwwwwwwwwwwww(context, TbsConfig.APP_QB)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(Uri.parse(str), "video/*");
                intent.setClassName(TbsConfig.APP_QB, "com.tencent.mtt.browser.video.H5VideoThrdcallActivity");
                context.startActivity(intent);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(context, "调用失败", 0).show();
                return;
            }
        }
        Toast.makeText(context, (int) R.string.qq_uninstall, 1).show();
    }

    public static void Wwwwwwwwwwwwwwwww(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (AppUtils.Wwwwwwwwwwwwwwww(context, "com.UCMobile")) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setDataAndType(Uri.parse(str), "video/*");
                intent.setClassName("com.UCMobile", "com.UCMobile.video");
                context.startActivity(intent);
                return;
            } catch (Exception e) {
                e.printStackTrace();
                Toast.makeText(context, "调用失败", 0).show();
                return;
            }
        }
        Toast.makeText(context, (int) R.string.uc_uninstall, 1).show();
    }
}
