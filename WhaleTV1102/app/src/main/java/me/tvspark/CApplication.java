package me.tvspark;

import android.app.Application;
import android.os.Build;

import androidx.appcompat.app.AppCompatDelegate;

import com.meituan.android.walle.WalleChannelReader;
import com.orhanobut.logger.AndroidLogAdapter;
import com.orhanobut.logger.Logger;
import com.tencent.smtt.sdk.QbSdk;

import org.litepal.LitePal;

import java.util.regex.Pattern;

import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;

import me.tvspark.data.bean.NowPlayListParcel;
import me.tvspark.data.bean.VersionParcel;
import me.tvspark.utils.SPUtils;
//import me.tvspark.utils.AppUtils;
//import me.tvspark.utils.SPUtils;

public class CApplication extends Application {
    public static final ScriptEngine RRR2 = new ScriptEngineManager().getEngineByName("rhino");
    public static final Pattern RRR1 = Pattern.compile("\\{\\{([\\w\\W]*?)\\}\\}");
    public static final Pattern RRR = Pattern.compile("(<js>[\\w\\W]*?</js>|@js:[\\w\\W]*$)", 2);
//    public static VersionParcel ccc = null;
    public static String CHECK_VERSION_URL = "https://codeberg.org/grayindus/WhaleTV/raw/branch/master/config.json";
    public static String URL_REC_APP = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/recApp.json";
    public static String URL_WEB_SOURCE_CATEGORY = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceCategory.json";
    public static String URL_WEB_SOURCE_DOWNLOAD = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceDownload.json";
    public static String URL_WEB_SOURCE_INDEX = "https://codeberg.org/grayindus/WhaleTV/raw/branch/master/sourceIndex.json";
    public static String URL_WEB_SOURCE_LIVE = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceLive.json";
    public static String URL_WEB_SOURCE_SEASON = "https://codeberg.org/grayindus/WhaleTV/raw/branch/master/sourceSeason.json";
    public static String VIP_PARSE_URL = "http://app.baiyug.cn:2019/vip/?url=";
    public static String WEB_SOURCE_URL = "https://www.pianmas.com";
    public static boolean isGoWebPlay = false;
    public static NowPlayListParcel nowPlayListParcel = new NowPlayListParcel();
    public static String userAgent = "";
    public static VersionParcel versionParcel;

    static {
        if (Build.VERSION.SDK_INT < 21) {
            AppCompatDelegate.setCompatVectorFromResourcesEnabled(true);
        }
    }

//    public CApplication(Application application, int i, boolean z, long j, long j2, Intent intent) {
//        super(application, i, z, j, j2, intent);
//    }

    @Override // com.tencent.tinker.entry.ApplicationLike, com.tencent.tinker.entry.ApplicationLifeCycle, com.tencent.tinker.entry.DefaultApplicationLike
    public void onCreate() {
        super.onCreate();
        Logger.addLogAdapter(new AndroidLogAdapter());



            String Wwwwwwwwwwwwwwwwww = WalleChannelReader.getChannel(this);
//            Log.e("AppUtilsAppUtilsAppUtilsAppUtilsAppUtils:",Wwwwwwwwwwwwwwwwww);



//        AppUtils.init(this);
//        String O000 = AppUtils.O000(this);
//        if (O000.equals("empty")) {
////            System.exit(0);
//            Toast.makeText(this, "O000.equals(\"empty\")", Toast.LENGTH_SHORT).show();
//        }
//        BuglyUtil.Wwwwwwwwwwwwwww(getApplication(), O000);
//        UMConfigure.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(getApplication(), "5bf769abb465f5335e00004f", O000, "");
//        MobclickAgent.tooSimple();
//        GDTAdSdk.init(this,"1110532557");
//        userAgent = AppUtils.O0(this);
//        SPUtils.OO000000(this);
        LitePal.initialize(this);
        Logger.addLogAdapter(new AndroidLogAdapter());
//        initConfUrl(false);
//        WEB_SOURCE_URL = SPUtils.Illllllllllllllllllllllll(SPUtils.DataKey.JK);
        QbSdk.initX5Environment(this, new QbSdk.PreInitCallback() {
            /* class me.tvspark.CApplication.AnonymousClass1 */

            @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
            public void onCoreInitFinished() {
            }

            @Override // com.tencent.smtt.sdk.QbSdk.PreInitCallback
            public void onViewInitFinished(boolean z) {
            }
        });

        if (SPUtils.sp == null) {
            SPUtils.sp = this.getSharedPreferences("whaletv", 0);
        }
        if (SPUtils.editor == null) {
            SPUtils.editor = SPUtils.sp.edit();
        }
        WEB_SOURCE_URL = SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("cur_url_index");


    }

//    public static void initConfUrl(boolean z) {
//        if (z) {
//            if (SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JU) != 1) {
//                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JU, 1);
//            } else {
//                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JU, 0);
//            }
//        }
//        if (SPUtils.Illlllllllllllllllllllll(SPUtils.DataKey.JU) != 1) {
//            CHECK_VERSION_URL = "https://codeberg.org/grayindus/WhaleTV/raw/branch/master/config.json";
//            URL_WEB_SOURCE_INDEX = "https://codeberg.org/grayindus/WhaleTV/raw/branch/master/sourceIndex.json";
//            URL_WEB_SOURCE_CATEGORY = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceCategory.json";
//            URL_WEB_SOURCE_SEASON = "https://codeberg.org/grayindus/WhaleTV/raw/branch/master/sourceSeason.json";
//            URL_WEB_SOURCE_LIVE = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceLive.json";
//            URL_WEB_SOURCE_DOWNLOAD = "https://coding.net/u/grayindus/p/WhaleTV/git/raw/master/sourceDownload.json";
//            return;
//        }
//        CHECK_VERSION_URL = "https://codeberg.org/grayindus/WhaleTV/raw/branch/master/config.json";
//        URL_WEB_SOURCE_INDEX = "https://codeberg.org/grayindus/WhaleTV/raw/branch/master/sourceIndex.json";
//        URL_WEB_SOURCE_CATEGORY = "https://gitee.com/grayindus/WhaleTV/raw/master/sourceCategory.json";
//        URL_WEB_SOURCE_SEASON = "https://codeberg.org/grayindus/WhaleTV/raw/branch/master/sourceSeason.json";
//        URL_WEB_SOURCE_LIVE = "https://gitee.com/grayindus/WhaleTV/raw/master/sourceLive.json";
//        URL_WEB_SOURCE_DOWNLOAD = "https://gitee.com/grayindus/WhaleTV/raw/master/sourceDownload.json";
//    }
}
