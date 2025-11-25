package me.tvspark.utils.sniffer;

import android.text.TextUtils;
import com.stub.stub01.adl.DownloadManager;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import me.tvspark.utils.FileUtil;

/* loaded from: classes.dex */
public class VideoFormatUtil {
    private static final List<String> Kx = Arrays.asList("m3u8", "m3u", "mp4", "flv", "mpeg");
    private static final List<VideoFormat> Ky = Arrays.asList(new VideoFormat("m3u8", Arrays.asList(DownloadManager.STREAM_MIMETYPE, "application/vnd.apple.mpegurl", "application/mpegurl", "application/x-mpegurl", "audio/mpegurl", "audio/x-mpegurl")), new VideoFormat("m3u", Arrays.asList(DownloadManager.STREAM_MIMETYPE, "application/vnd.apple.mpegurl", "application/mpegurl", "application/x-mpegurl", "audio/mpegurl", "audio/x-mpegurl")), new VideoFormat("mp4", Arrays.asList("video/mp4", "application/mp4", "video/h264")), new VideoFormat("flv", Arrays.asList("video/x-flv")), new VideoFormat("f4v", Arrays.asList("video/x-f4v")), new VideoFormat("mpeg", Arrays.asList("video/vnd.mpegurl")));

    public static boolean Illlllllllllllllll(String str) {
        for (String str2 : Kx) {
            if (!TextUtils.isEmpty(str) && str.contains(str2)) {
                return true;
            }
        }
        return false;
    }

    public static String Illllllllllllllll(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Matcher matcher = Pattern.compile("https?://.*=(https?://.*)").matcher(str);
        if (matcher.find()) {
            new StringBuilder("--vipParseVideoReal -- ").append(matcher.group(1));
            return matcher.group(1);
        }
        return "";
    }

    public static VideoFormat Wwwwwwwwwwwwwwwwwwwww(String str, String str2) {
        try {
            if ("mp4".equals(FileUtil.Kkkkkkkk(new URL(str).getPath()))) {
                str2 = "video/mp4";
            }
            String lowerCase = str2.toLowerCase();
            for (VideoFormat videoFormat : Ky) {
                if (!TextUtils.isEmpty(lowerCase)) {
                    for (String str3 : videoFormat.Kw) {
                        if (lowerCase.contains(str3)) {
                            return videoFormat;
                        }
                    }
                    continue;
                }
            }
            return null;
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
