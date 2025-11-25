package me.tvspark.common.mvp;

import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* loaded from: classes.dex */
public class RetryInterceptor implements Interceptor {
    private int Fb = 0;
    public int Fa = 1;

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Response proceed = chain.proceed(request);
        while (!proceed.isSuccessful() && this.Fb < this.Fa) {
            this.Fb++;
            proceed = chain.proceed(request);
        }
        return proceed;
    }
}
