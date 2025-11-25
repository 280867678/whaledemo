package me.tvspark.utils;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.io.FileInputStream;
import java.io.FileOutputStream;

/* loaded from: classes.dex */
public class CacheTask extends AsyncTask<Void, Void, String> {
    public static String IR = "newest_index";
    public static String IS = "home_index";
    public static String IT = "cache_resource";
    public static String IU = "home_other_";
    private String IV;
    private OnPostExecuteCallBack IW;
    private boolean IX;
    private String TAG = "CacheTask";
    private Context context;
    private String html;

    /* loaded from: classes.dex */
    public interface OnPostExecuteCallBack {
        void Kkkkkkkkk(String str);
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ String doInBackground(Void[] voidArr) {
        return dU();
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onPostExecute(String str) {
        String str2 = str;
        super.onPostExecute(str2);
        if (this.IW != null) {
            this.IW.Kkkkkkkkk(str2);
        }
    }

    public CacheTask(Context context) {
        this.context = context;
    }

    public final CacheTask Wwwwwwwwwwwwwwwwwwwwwwww(String str, String str2) {
        this.IV = str;
        this.html = str2;
        this.IX = true;
        return this;
    }

    public final CacheTask Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, OnPostExecuteCallBack onPostExecuteCallBack) {
        this.IV = str;
        this.IW = onPostExecuteCallBack;
        return this;
    }

    private String dU() {
        String str = "";
        if (this.IX) {
            if (TextUtils.isEmpty(this.html)) {
                return "";
            }
            try {
                FileOutputStream openFileOutput = this.context.openFileOutput(this.IV, 0);
                openFileOutput.write(this.html.getBytes());
                openFileOutput.close();
                return "";
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
        try {
            FileInputStream openFileInput = this.context.openFileInput(this.IV);
            byte[] bArr = new byte[openFileInput.available()];
            openFileInput.read(bArr);
            String str2 = new String(bArr, "UTF-8");
            try {
                openFileInput.close();
                return str2;
            } catch (Exception e2) {
                e = e2;
                str = str2;
                e.printStackTrace();
                return str;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
