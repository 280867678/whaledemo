package me.tvspark.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Environment;

public class SPUtils {

    public static SharedPreferences.Editor editor;
    public static SharedPreferences sp;

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context) {
        return Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("save_path_root", Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context));
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return context.getExternalFilesDir("").getPath() + "/";
        }
        return Environment.getExternalStorageDirectory().getPath() + "/鲸看看/";
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str) {
        return sp.getString(str, "");
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        return Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("conf_url_url", 1);
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str) {
        return sp.getInt(str, 0);
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, int i) {
        return sp.getInt(str, i);
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2) {
        return sp.getString(str, str2);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context) {
        context.deleteFile("home_index");
        context.deleteFile("newest_index");
        context.deleteFile("home_other_" + 1);
        context.deleteFile("home_other_" + 2);
        context.deleteFile("home_other_" + 3);
        context.deleteFile("home_other_" + 4);
        editor.remove("last_select_pos");
        editor.commit();
    }

    public static <T> void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, T t) {
        if (t instanceof String) {
            editor.putString(str, (String) t);
        } else if (t instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) t).booleanValue());
        } else if (t instanceof Integer) {
            editor.putInt(str, ((Integer) t).intValue());
        } else if (t instanceof Long) {
            editor.putLong(str, ((Long) t).longValue());
        } else if (t instanceof Float) {
            editor.putFloat(str, ((Float) t).floatValue());
        }
        editor.commit();
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, boolean z) {
        return sp.getBoolean(str, z);
    }


}
