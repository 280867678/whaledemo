package me.tvspark.common.mvp;

import androidx.annotation.NonNull;
import android.text.TextUtils;
//import com.tencent.sonic.sdk.SonicConstants;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import org.jsoup.Jsoup;
import org.jsoup.helper.Validate;
import org.jsoup.internal.Normalizer;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Collector;
import org.jsoup.select.Evaluator;
import org.mozilla.universalchardet.UniversalDetector;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* loaded from: classes.dex */
public class EncodeConverter extends Converter.Factory {
    private String EY;

    private EncodeConverter() {
    }

    public static EncodeConverter cL() {
        return new EncodeConverter();
    }

    @Override // retrofit2.Converter.Factory
    public Converter<ResponseBody, String> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new Converter<ResponseBody, String>() { // from class: me.tvspark.common.mvp.EncodeConverter.1
            /* JADX INFO: Access modifiers changed from: private */
            @Override // retrofit2.Converter
            public String convert(@NonNull ResponseBody responseBody) throws IOException {
                String substring;
                Charset charset;
                if (!TextUtils.isEmpty(EncodeConverter.this.EY)) {
                    return new String(responseBody.bytes(), EncodeConverter.this.EY);
                }
                MediaType contentType = responseBody.contentType();
                byte[] bytes = responseBody.bytes();
                if (contentType != null && (charset = contentType.charset()) != null) {
                    String displayName = charset.displayName();
                    if (!TextUtils.isEmpty(displayName)) {
                        return new String(bytes, Charset.forName(displayName));
                    }
                }
                Document IIlllllllll = Jsoup.IIlllllllll(new String(Arrays.copyOfRange(bytes, 0, 1024), "utf-8"));
                Validate.IIlllll("meta");
                Iterator<Element> it = Collector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Evaluator.Tag(Normalizer.IIlll("meta")), IIlllllllll).iterator();
                while (it.hasNext()) {
                    Element next = it.next();
                    String attr = next.attr("content");
                    String attr2 = next.attr("http-equiv");
                    String attr3 = next.attr("charset");
                    if (!attr3.isEmpty() && !TextUtils.isEmpty(attr3)) {
                        return new String(bytes, Charset.forName(attr3));
                    }
                    if (attr2.toLowerCase().equals("content-type")) {
                        if (attr.toLowerCase().contains("charset")) {
                            substring = attr.substring(attr.toLowerCase().indexOf("charset") + 8);
                        } else {
                            substring = attr.substring(attr.toLowerCase().indexOf(SonicConstants.SONIC_REMAIN_PARAMETER_SPLIT_CHAR) + 1);
                        }
                        if (TextUtils.isEmpty(substring)) {
                            continue;
                        } else {
                            try {
                                return new String(bytes, Charset.forName(substring));
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
                UniversalDetector universalDetector = new UniversalDetector();
                universalDetector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bytes, bytes.length - 1);
                universalDetector.hz();
                return new String(bytes, Charset.forName(universalDetector.Ys));
            }
        };
    }
}
