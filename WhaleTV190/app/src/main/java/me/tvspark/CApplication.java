package me.tvspark;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
//import androidx.appcompat.app.AppCompatDelegate;
import androidx.appcompat.app.AppCompatDelegate;

import com.orhanobut.logger.AndroidLogAdapter;
import com.orhanobut.logger.Logger;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.tinker.entry.DefaultApplicationLike;
//import com.umeng.analytics.MobclickAgent;
//import com.umeng.commonsdk.UMConfigure;
import me.tvspark.data.bean.NowPlayListParcel;
import me.tvspark.data.bean.VersionParcel;
import me.tvspark.utils.AppUtils;
import me.tvspark.utils.BuglyUtil;
import me.tvspark.utils.SPUtils;
import org.litepal.LitePal;

/* loaded from: classes.dex */
public class CApplication extends Application {
    public static Context mContext;
    public static String CHECK_VERSION_URL = "https://codeberg.org/grayindus/WhaleTV/raw/branch/master/config.json";
    public static String URL_REC_APP = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/recApp.json";
    public static String URL_WEB_SOURCE_CATEGORY = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceCategory.json";
    public static String URL_WEB_SOURCE_DOWNLOAD = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceDownload.json";
    public static String URL_WEB_SOURCE_INDEX = "https://fastly.jsdelivr.net/gh/grayindus/whaletv/sourceIndex.json";
    public static String URL_WEB_SOURCE_LIVE = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceLive.json";
    public static String URL_WEB_SOURCE_SEASON = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceSeason.json";
    public static String VIP_PARSE_URL = "http://app.baiyug.cn:2019/vip/?url=";
    public static String WEB_SOURCE_URL = "https://m.kankanwu.com";
    public static boolean isGoWebPlay = false;
    public static NowPlayListParcel nowPlayListParcel = new NowPlayListParcel();
    public static String userAgent = "";
    public static VersionParcel versionParcel;

    static {
        if (Build.VERSION.SDK_INT < 21) {
            AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
        }
    }



    @Override // com.tencent.tinker.entry.DefaultApplicationLike, com.tencent.tinker.entry.ApplicationLike, com.tencent.tinker.entry.ApplicationLifeCycle
    public void onCreate() {
        super.onCreate();
        mContext = this;
        AppUtils.init(this);
        String O000 = AppUtils.O000(this);
        if (O000.equals("empty")) {
            System.exit(0);
        }
        BuglyUtil.Wwwwwwwwwwwwwww(this, O000);
//        UMConfigure.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, "5bf769abb465f5335e00004f", O000, "");
//        MobclickAgent.tooSimple();
        userAgent = AppUtils.O0(this);
        SPUtils.OO000000(this);
        LitePal.initialize(this);
        Logger.addLogAdapter(new AndroidLogAdapter());
        initConfUrl(false);
        WEB_SOURCE_URL = SPUtils.Illllllllllllllllllllllll(SPUtils.DataKey.JK);
        QbSdk.initX5Environment(this, new QbSdk.PreInitCallback() { // from class: me.tvspark.CApplication.1
            @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
            public void onCoreInitFinished() {
            }

            @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
            public void onViewInitFinished(boolean z) {
            }
        });
    }

    public static void initConfUrl(boolean z) {
        if (z) {
            if (SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JU) != 1) {
                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JU, 1);
            } else {
                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JU, 0);
            }
        }
        if (SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JU) != 1) {
            CHECK_VERSION_URL = "https://codeberg.org/grayindus/WhaleTV/raw/branch/master/config.json";
            URL_WEB_SOURCE_INDEX = "https://fastly.jsdelivr.net/gh/grayindus/whaletv/sourceIndex.json";
            URL_WEB_SOURCE_CATEGORY = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceCategory.json";
            URL_WEB_SOURCE_SEASON = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceSeason.json";
            URL_WEB_SOURCE_LIVE = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceLive.json";
            URL_WEB_SOURCE_DOWNLOAD = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceDownload.json";
            return;
        }
        CHECK_VERSION_URL = "https://gitee.com/grayindus/WhaleTV/raw/master/config.json";
        URL_WEB_SOURCE_INDEX = "https://gitee.com/grayindus/WhaleTV/raw/master/sourceIndex.json";
        URL_WEB_SOURCE_CATEGORY = "https://gitee.com/grayindus/WhaleTV/raw/master/sourceCategory.json";
        URL_WEB_SOURCE_SEASON = "https://gitee.com/grayindus/WhaleTV/raw/master/sourceSeason.json";
        URL_WEB_SOURCE_LIVE = "https://gitee.com/grayindus/WhaleTV/raw/master/sourceLive.json";
        URL_WEB_SOURCE_DOWNLOAD = "https://gitee.com/grayindus/WhaleTV/raw/master/sourceDownload.json";
    }

    public Context getContext() {
        return mContext;
    }
}
