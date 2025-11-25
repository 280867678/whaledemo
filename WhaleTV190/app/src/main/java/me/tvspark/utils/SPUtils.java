package me.tvspark.utils;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
public class SPUtils {
    private static SharedPreferences JF;
    private static SharedPreferences.Editor JG;

    /* loaded from: classes.dex */
    public static class DataKey {
        public static String JH = "is_fullscreen_x5_false";
        public static String JI = "notice_x5_failure";
        public static String JJ = "last_select_pos";
        public static String JK = "cur_url_index";
        public static String JL = "go_player_type";
        public static String JM = "go_live_type";
        public static String JN = "ad_type";
        public static String JO = "data_type";
        public static String JP = "data_pic";
        public static String JQ = "data_url";
        public static String JR = "default_index_url";
        public static String JS = "n_flag";
        public static String JT = "req_count";
        public static String JU = "conf_url_type";
        public static String JV = "is_first_click_episode";
        public static String JW = "is_first_get_web_source";
        public static String JX = "update_apk_geted_newest_index";
        public static String JY = "update_apk_geted_newest_category";
        public static String JZ = "update_apk_geted_newest_season";
        public static String Ka = "update_apk_geted_newest_live";
        public static String Kb = "update_apk_geted_newest_down";
    }

    public static void OO000000(Context context) {
        if (JF == null) {
            JF = context.getSharedPreferences("whaletv", 0);
        }
        if (JG == null) {
            JG = JF.edit();
        }
    }

    public static <T> void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, T t) {
        if (t instanceof String) {
            JG.putString(str, (String) t);
        } else if (t instanceof Boolean) {
            JG.putBoolean(str, ((Boolean) t).booleanValue());
        } else if (t instanceof Integer) {
            JG.putInt(str, ((Integer) t).intValue());
        }
        JG.commit();
    }

    public static String Illllllllllllllllllllllll(String str) {
        return JF.getString(str, "");
    }

    public static int Illlllllllllllllllllllll(String str) {
        return JF.getInt(str, 0);
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, int i) {
        return JF.getInt(str, i);
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, boolean z) {
        return JF.getBoolean(str, z);
    }

    public static void OO00000(Context context) {
        FileUtil.Wwwwwwwwwwwwww(context, CacheTask.IS);
        FileUtil.Wwwwwwwwwwwwww(context, CacheTask.IR);
        FileUtil.Wwwwwwwwwwwwww(context, CacheTask.IU + 1);
        FileUtil.Wwwwwwwwwwwwww(context, CacheTask.IU + 2);
        FileUtil.Wwwwwwwwwwwwww(context, CacheTask.IU + 3);
        FileUtil.Wwwwwwwwwwwwww(context, CacheTask.IU + 4);
        JG.remove(DataKey.JJ);
        JG.commit();
    }
}
