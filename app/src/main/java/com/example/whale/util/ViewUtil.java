package com.example.whale.util;

import android.content.res.Resources;

public  class ViewUtil {
    public static int dpToPx(int i) {
        return (int) (((float) i) * Resources.getSystem().getDisplayMetrics().density);
    }

    public static int Kkkkkkkkkkkk(int i) {
        return (int) (((float) i) / Resources.getSystem().getDisplayMetrics().density);
    }


    public static int a(int dp) {
        return (int) (dp * Resources.getSystem().getDisplayMetrics().density);
    }


}
