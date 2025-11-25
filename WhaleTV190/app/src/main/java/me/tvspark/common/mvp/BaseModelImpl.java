package me.tvspark.common.mvp;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
//import com.tencent.sonic.sdk.SonicSessionConnection;
import java.io.IOException;
import java.net.URL;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import me.tvspark.CApplication;
import me.tvspark.model.impl.IHttpGetApi;
import me.tvspark.model.impl.IHttpPostApi;
import me.tvspark.utils.AppUtils;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Response;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;

/* loaded from: classes.dex */
public class BaseModelImpl {
    private static OkHttpClient.Builder EU;
    private static OkHttpClient.Builder EV;

    public static boolean IIllllllll(Context context) {
        boolean IIllllllll = AppUtils.IIllllllll(context);
        if (IIllllllll) {
            Toast.makeText(context, "请关闭网络代理后重试", Toast.LENGTH_LONG).show();
        }
        return IIllllllll;
    }

    public static IHttpPostApi Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, final String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "http://www.baidu.com";
        }
        Retrofit.Builder addCallAdapterFactory = new Retrofit.Builder().baseUrl(str).addConverterFactory(EncodeConverter.cL()).addCallAdapterFactory(RxJava2CallAdapterFactory.create());
        if (EV == null) {
            EV = new OkHttpClient.Builder().connectTimeout(15L, TimeUnit.SECONDS).writeTimeout(15L, TimeUnit.SECONDS).readTimeout(15L, TimeUnit.SECONDS).retryOnConnectionFailure(true).sslSocketFactory(SSLSocketClient.getSSLSocketFactory(), SSLSocketClient.cN()).hostnameVerifier(SSLSocketClient.getHostnameVerifier()).protocols(Collections.singletonList(Protocol.HTTP_1_1)).addInterceptor(new Interceptor() { // from class: me.tvspark.common.mvp.BaseModelImpl.1
                @Override // okhttp3.Interceptor
                public final Response intercept(Interceptor.Chain chain) throws IOException {
                    return chain.proceed(chain.request().newBuilder().addHeader("Keep-Alive", "300").addHeader("Content-Type", "application/x-www-form-urlencoded").addHeader("Connection", "Keep-Alive").addHeader("Cache-Control", "no-cache").addHeader("User-Agent", TextUtils.isEmpty(str2) ? CApplication.userAgent : str2).build());
                }
            }).addInterceptor(new RetryInterceptor());
        }
        return (IHttpPostApi) addCallAdapterFactory.client(EV.build()).build().create(IHttpPostApi.class);
    }

    public static IHttpGetApi Wwwwwww(String str) {
        String str2;
        try {
            URL url = new URL(str);
            str2 = String.format("%s://%s", url.getProtocol(), url.getHost());
        } catch (Exception e) {
            e.printStackTrace();
            str2 = "";
        }
        return Wwwwwwwwwwwwwwwwwwwwwwwwwwww(str2, "");
    }

    public static IHttpGetApi Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "http://www.baidu.com";
        }
        return (IHttpGetApi) new Retrofit.Builder().baseUrl(str).addConverterFactory(EncodeConverter.cL()).addCallAdapterFactory(RxJava2CallAdapterFactory.create()).client(Wwwwww(str2).build()).build().create(IHttpGetApi.class);
    }

    private static OkHttpClient.Builder Wwwwww(String str) {
        if (EU == null) {
            EU = new OkHttpClient.Builder().connectTimeout(15L, TimeUnit.SECONDS).writeTimeout(15L, TimeUnit.SECONDS).readTimeout(15L, TimeUnit.SECONDS).retryOnConnectionFailure(true).sslSocketFactory(SSLSocketClient.getSSLSocketFactory(), SSLSocketClient.cN()).hostnameVerifier(SSLSocketClient.getHostnameVerifier()).protocols(Collections.singletonList(Protocol.HTTP_1_1)).addInterceptor(Wwwww(str)).addInterceptor(new RetryInterceptor());
        }
        return EU;
    }

    private static Interceptor Wwwww(final String str) {
        return new Interceptor() { // from class: me.tvspark.common.mvp.BaseModelImpl.2
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) throws IOException {
                return chain.proceed(chain.request().newBuilder().addHeader("Keep-Alive", "300").addHeader("Connection", "Keep-Alive").addHeader("Cache-Control", "no-cache").addHeader("User-Agent", TextUtils.isEmpty(str) ? CApplication.userAgent : str).build());
            }
        };
    }
}
