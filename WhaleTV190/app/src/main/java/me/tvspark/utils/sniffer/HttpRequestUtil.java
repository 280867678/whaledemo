package me.tvspark.utils.sniffer;

import com.just.agentweb.AgentWebPermissions;
import com.tencent.smtt.sdk.TbsReaderView;
import com.tencent.sonic.sdk.SonicSessionConnection;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import me.tvspark.CApplication;

/* loaded from: classes.dex */
public class HttpRequestUtil {
    public static Map<String, String> Km;
    public static final HostnameVerifier Kn = new HostnameVerifier() { // from class: me.tvspark.utils.sniffer.HttpRequestUtil.1
        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    };

    static {
        HashMap hashMap = new HashMap();
        Km = hashMap;
        hashMap.put(SonicSessionConnection.HTTP_HEAD_FILED_USER_AGENT, CApplication.userAgent);
    }

    private static void ec() {
        TrustManager[] trustManagerArr = {new X509TrustManager() { // from class: me.tvspark.utils.sniffer.HttpRequestUtil.2
            @Override // javax.net.ssl.X509TrustManager
            public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            }

            @Override // javax.net.ssl.X509TrustManager
            public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
            }

            @Override // javax.net.ssl.X509TrustManager
            public final X509Certificate[] getAcceptedIssuers() {
                return new X509Certificate[0];
            }
        }};
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, trustManagerArr, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static URLConnection Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, Map<String, String> map) throws IOException {
        HttpsURLConnection httpsURLConnection;
        StringBuilder sb = new StringBuilder("");
        URL url = new URL(str);
        sb.append(url.getProtocol());
        sb.append("://");
        sb.append(url.getHost());
        sb.append((url.getPort() == -1 || url.getPort() != url.getDefaultPort()) ? "" : ":" + url.getPort());
        sb.append(url.getPath());
        String query = url.getQuery();
        HashMap hashMap = new HashMap();
        boolean z = false;
        if ((query != null && query.length() != 0) || hashMap.size() > 0) {
            sb.append("?");
            z = true;
        }
        if (query != null && query.length() != 0) {
            sb.append(query);
            sb.append("&");
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            sb.append((String) entry.getKey());
            sb.append("=");
            sb.append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
            sb.append("&");
        }
        if (z) {
            sb.deleteCharAt(sb.length() - 1);
        }
        System.out.println("before:".concat(String.valueOf(str)));
        System.out.println("after:" + sb.toString());
        URL url2 = new URL(sb.toString());
        HttpURLConnection httpURLConnection = null;
        try {
            if (url2.getProtocol().toUpperCase().equals("HTTPS")) {
                ec();
                HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url2.openConnection();
                httpsURLConnection2.setHostnameVerifier(Kn);
                httpsURLConnection = httpsURLConnection2;
            } else {
                httpsURLConnection = (HttpURLConnection) url2.openConnection();
            }
            httpURLConnection = httpsURLConnection;
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(TbsReaderView.ReaderCallback.GET_BAR_ANIMATING);
            httpURLConnection.setReadTimeout(10000);
            if (map != null) {
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    httpURLConnection.setRequestProperty(entry2.getKey(), entry2.getValue());
                }
            }
            httpURLConnection.getResponseCode();
            return httpURLConnection;
        } catch (IOException e) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw e;
        }
    }

    public static URLConnection Illlllllllllllllllllll(String str) throws IOException {
        return Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str, Km);
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(URLConnection uRLConnection) throws IOException {
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        StringBuffer stringBuffer = new StringBuffer();
        BufferedReader bufferedReader = null;
        try {
            if (((HttpURLConnection) uRLConnection).getResponseCode() >= 300) {
                throw new IOException("HTTP Request is not success, Response code is " + ((HttpURLConnection) uRLConnection).getResponseCode());
            }
            inputStream = uRLConnection.getInputStream();
            try {
                inputStreamReader = new InputStreamReader(inputStream, "UTF-8");
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader);
                    while (true) {
                        try {
                            String readLine = bufferedReader2.readLine();
                            if (readLine == null) {
                                break;
                            }
                            stringBuffer.append(readLine + "\n");
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            ((HttpURLConnection) uRLConnection).disconnect();
                            throw th;
                        }
                    }
                    String stringBuffer2 = stringBuffer.toString();
                    bufferedReader2.close();
                    inputStreamReader.close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    ((HttpURLConnection) uRLConnection).disconnect();
                    return stringBuffer2;
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                inputStreamReader = null;
            }
        } catch (Throwable th4) {
            th = th4;
            inputStream = null;
            inputStreamReader = null;
        }
    }

    public static HeadRequestResponse Illllllllllllllllllll(String str) throws IOException {
        return Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(str, Km, 0);
    }

    private static HeadRequestResponse Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, Map<String, String> map, int i) throws IOException {
        HttpsURLConnection httpsURLConnection;
        URL url = new URL(str);
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                if (url.getProtocol().toUpperCase().equals("HTTPS")) {
                    ec();
                    HttpsURLConnection httpsURLConnection2 = (HttpsURLConnection) url.openConnection();
                    httpsURLConnection2.setHostnameVerifier(Kn);
                    httpsURLConnection = httpsURLConnection2;
                } else {
                    httpsURLConnection = (HttpURLConnection) url.openConnection();
                }
                HttpURLConnection httpURLConnection2 = httpsURLConnection;
                httpURLConnection2.setInstanceFollowRedirects(false);
                httpURLConnection2.setRequestMethod("GET");
                httpURLConnection2.setConnectTimeout(TbsReaderView.ReaderCallback.GET_BAR_ANIMATING);
                httpURLConnection2.setReadTimeout(10000);
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        httpURLConnection2.setRequestProperty(entry.getKey(), entry.getValue());
                    }
                }
                Map<String, List<String>> headerFields = httpURLConnection2.getHeaderFields();
                int responseCode = httpURLConnection2.getResponseCode();
                httpURLConnection2.disconnect();
                if (responseCode != 302) {
                    HeadRequestResponse headRequestResponse = new HeadRequestResponse(str, headerFields);
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    return headRequestResponse;
                } else if (i >= 4) {
                    HeadRequestResponse headRequestResponse2 = new HeadRequestResponse(str, new HashMap());
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    return headRequestResponse2;
                } else {
                    List<String> list = headerFields.get(AgentWebPermissions.ACTION_LOCATION);
                    if (list == null || list.isEmpty()) {
                        HeadRequestResponse headRequestResponse3 = new HeadRequestResponse(str, headerFields);
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        return headRequestResponse3;
                    }
                    HeadRequestResponse Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list.get(0), map, i + 1);
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    return Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
                }
            } catch (IndexOutOfBoundsException unused) {
                HeadRequestResponse headRequestResponse4 = new HeadRequestResponse(str, new HashMap());
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                return headRequestResponse4;
            } catch (Exception unused2) {
                HeadRequestResponse headRequestResponse5 = new HeadRequestResponse(str, new HashMap());
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                return headRequestResponse5;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            throw th;
        }
    }

    /* loaded from: classes.dex */
    public static class HeadRequestResponse {
        String Ko;
        Map<String, List<String>> Kp;

        public HeadRequestResponse() {
        }

        public HeadRequestResponse(String str, Map<String, List<String>> map) {
            this.Ko = str;
            this.Kp = map;
        }
    }
}
