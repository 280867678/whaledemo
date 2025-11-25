package me.tvspark.utils;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import java.util.List;
import java.util.regex.Pattern;
import me.tvspark.data.sql.SPData;
import org.litepal.crud.callback.FindCallback;

/* loaded from: classes.dex */
public class HtmlSnifferUtils {
    public static String Jp;
    private static Pattern Jq;
    public static String Jr;
    private static Pattern Js;
    private static List<String> Jt;
    public static String Je = "(https|http):\\/\\/(([0-9]{1,3}\\.){3}[0-9]{1,3}|([^\\./\\?]+\\.)+[^\\./\\?]+)(:[0-9]{1,4})?/([0-9a-zA-Z_!~*'().;:@&=+$,%#-]+/){0,20}[^\\\\/:*?\"<>|,]+";
    private static String Jd = "\\?((\\w+=[\\w!~*'().;:@+$,%#-&=]*))(&(\\w+=[\\w!~*'().;:@+$,%#-&=]*))*";
    public static String Jf = Je + "\\.(mkv|torrent|flv|avi|rmvb|rm|asf|divx|mpg|mpeg|mpe|wmv|mp4|mkv|vob|3gp)(" + Jd + ")?";
    public static String Jg = "magnet\\:\\?xt\\=urn\\:btih\\:(([a-fA-F0-9]){40}|[a-zA-Z0-9]{32})(&\\w+=[^&\"\\s]+)*&?";
    private static Pattern Jh = Pattern.compile("(" + Jg + ")|(" + Jf + ")");
    private static Pattern Ji = Pattern.compile("http-equiv=\"refresh\"[^\"/>]*content=\"[^\"/>]*(url|URL)='?([^\"']*)'?");
    private static final Pattern Jj = Pattern.compile("((http://)|(https://))?((\\d+\\.){3}(\\d+))");
    private static final Pattern Jk = Pattern.compile("(\\w*\\.?){1}\\.(com\\.cn|net\\.cn|gov\\.cn|org\\.nz|org\\.cn|com|net|org|gov|cc|biz|info|cn|co|me)");
    private static final Pattern Jl = Pattern.compile("(\\w*\\.?){2}\\.(com\\.cn|net\\.cn|gov\\.cn|org\\.nz|org\\.cn|com|net|org|gov|cc|biz|info|cn|co|me)");
    private static final Pattern Jm = Pattern.compile("(\\w*\\.?){3}\\.(com\\.cn|net\\.cn|gov\\.cn|org\\.nz|org\\.cn|com|net|org|gov|cc|biz|info|cn|co|me)");
    private static final Pattern Jn = Pattern.compile("\\.(\\w+)$");
    private static Pattern Jo = Pattern.compile(Jg);
    private static byte[] Ju = {63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 63, 63, 63, 63, 63, 63, 63, 10, 11, 12, 13, 14, 15, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 10, 11, 12, 13, 14, 15, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63, 63};

    static {
        String str = Je + "\\.torrent(" + Jd + ")?";
        Jp = str;
        Jq = Pattern.compile(str);
        String str2 = Je + "\\.(mkv|flv|avi|rmvb|rm|asf|divx|mpg|mpeg|mpe|wmv|mp4|mkv|vob|3gp)(" + Jd + ")?";
        Jr = str2;
        Js = Pattern.compile(str2);
    }

    public static String Kkkkk(String str) {
        return !TextUtils.isEmpty(str) ? str.startsWith("//") ? "http:".concat(String.valueOf(str)) : str : "";
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final String str, final FindCallback<Boolean> findCallback) {
        if (AppUtils.dS()) {
            findCallback.onFinish(Boolean.FALSE);
        } else if (Jt == null) {
            LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FindCallback<SPData>() { // from class: me.tvspark.utils.HtmlSnifferUtils.1
                @Override // org.litepal.crud.callback.FindCallback
                public final /* synthetic */ void onFinish(SPData sPData) {
                    SPData sPData2 = sPData;
                    if (sPData2 != null && !TextUtils.isEmpty(sPData2.getBlockWordJson())) {
                        List unused = HtmlSnifferUtils.Jt = (List) JSON.parseObject(sPData2.getBlockWordJson(), new TypeReference<List<String>>() { // from class: me.tvspark.utils.HtmlSnifferUtils.1.1
                        }, new Feature[0]);
                    }
                    if (HtmlSnifferUtils.Jt != null) {
                        for (String str2 : HtmlSnifferUtils.Jt) {
                            if (str.contains(str2)) {
                                findCallback.onFinish(Boolean.TRUE);
                                return;
                            }
                        }
                    }
                    findCallback.onFinish(Boolean.FALSE);
                }
            });
        } else {
            for (String str2 : Jt) {
                if (str.contains(str2)) {
                    findCallback.onFinish(Boolean.TRUE);
                    return;
                }
            }
            findCallback.onFinish(Boolean.FALSE);
        }
    }
}
