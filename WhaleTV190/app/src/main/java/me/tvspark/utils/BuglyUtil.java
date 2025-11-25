package me.tvspark.utils;

import android.content.Context;
import com.tencent.bugly.Bugly;
import com.tencent.bugly.beta.Beta;
import me.tvspark.view.activity.HomeActivity;
import me.tvspark.R;

/* loaded from: classes.dex */
public class BuglyUtil {
    public static void Wwwwwwwwwwwwwww(Context context, String str) {
        Beta.autoCheckUpgrade = false;
        Beta.canShowUpgradeActs.add(HomeActivity.class);
        Beta.largeIconId = R.mipmap.ic_launcher;
        Beta.smallIconId = R.mipmap.ic_launcher;
        Bugly.setAppChannel(context, str);
        Bugly.init(context, "6fb79e51b6", false);
    }

    public static void dT() {
        Beta.checkUpgrade(false, false);
    }
}
