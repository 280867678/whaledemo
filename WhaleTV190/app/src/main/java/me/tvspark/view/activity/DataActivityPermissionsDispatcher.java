package me.tvspark.view.activity;

import android.content.DialogInterface;
import android.support.v4.app.ActivityCompat;
import androidx.appcompat.app.AlertDialog;
import permissions.dispatcher.PermissionUtils;

/* loaded from: classes.dex */
final class DataActivityPermissionsDispatcher {
    private static final String[] OJ = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_PHONE_STATE"};

    private DataActivityPermissionsDispatcher() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataActivity dataActivity) {
        if (PermissionUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataActivity, OJ)) {
            dataActivity.eG();
        } else {
            ActivityCompat.requestPermissions(dataActivity, OJ, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final DataActivity dataActivity, int i, int[] iArr) {
        if (i != 0) {
            return;
        }
        if (PermissionUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(iArr)) {
            dataActivity.eG();
        } else {
            new AlertDialog.Builder(dataActivity).setPositiveButton("授权", new DialogInterface.OnClickListener() { // from class: me.tvspark.view.activity.DataActivity.4
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    DataActivityPermissionsDispatcher.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataActivity);
                }
            }).setNegativeButton("拒绝", new DialogInterface.OnClickListener() { // from class: me.tvspark.view.activity.DataActivity.3
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i2) {
                    System.exit(0);
                }
            }).setCancelable(false).setTitle("授权").setMessage("需要相应权限，APP才能继续运行.").show();
        }
    }
}
