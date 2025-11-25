package me.tvspark.utils;

import android.content.ContentValues;
import java.util.List;
import me.tvspark.data.sql.SPData;
import me.tvspark.data.sql.VideoCollectData;
import me.tvspark.data.sql.VideoHistoryData;
import me.tvspark.data.sql.VideoPlayPosData;
import me.tvspark.data.sql.WebSourceCategoryData;
import me.tvspark.data.sql.WebSourceDownloadData;
import me.tvspark.data.sql.WebSourceIndexData;
import me.tvspark.data.sql.WebSourceLiveData;
import me.tvspark.data.sql.WebSourceSeasonData;
import org.litepal.LitePal;
import org.litepal.crud.callback.CountCallback;
import org.litepal.crud.callback.FindCallback;
import org.litepal.crud.callback.FindMultiCallback;
import org.litepal.crud.callback.SaveCallback;
import org.litepal.crud.callback.UpdateOrDeleteCallback;

/* loaded from: classes.dex */
public class LitePalUtils {
    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FindCallback<SPData> findCallback) {
        LitePal.findFirstAsync(SPData.class).listen(findCallback);
    }

    public static void Kkkk(final String str) {
        LitePal.countAsync(SPData.class).listen(new CountCallback() { // from class: me.tvspark.utils.LitePalUtils.1
            @Override // org.litepal.crud.callback.CountCallback
            public final void onFinish(int i) {
                if (i != 0) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("blockWordJson", str);
                    LitePal.updateAllAsync(SPData.class, contentValues, new String[0]).listen(null);
                    return;
                }
                SPData sPData = new SPData();
                sPData.setBlockWordJson(str);
                sPData.saveAsync().listen(null);
            }
        });
    }

    public static void Kkk(final String str) {
        LitePal.countAsync(SPData.class).listen(new CountCallback() { // from class: me.tvspark.utils.LitePalUtils.2
            @Override // org.litepal.crud.callback.CountCallback
            public final void onFinish(int i) {
                if (i != 0) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("searchHistory", str);
                    LitePal.updateAllAsync(SPData.class, contentValues, new String[0]).listen(null);
                    return;
                }
                SPData sPData = new SPData();
                sPData.setSearchHistory(str);
                sPData.saveAsync().listen(null);
            }
        });
    }

    public static void dX() {
        LitePal.deleteAllAsync(VideoCollectData.class, new String[0]).listen(null);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, CountCallback countCallback) {
        LitePal.where("url = ?", str).countAsync(VideoCollectData.class).listen(countCallback);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FindMultiCallback<VideoCollectData> findMultiCallback) {
        LitePal.order("timestamp desc").findAsync(VideoCollectData.class).listen(findMultiCallback);
    }

    public static void Kk(String str) {
        LitePal.deleteAllAsync(VideoCollectData.class, "url = ?", str).listen(null);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, CountCallback countCallback) {
        LitePal.where("detailUrl = ?", str).countAsync(VideoHistoryData.class).listen(countCallback);
    }

    public static void Illllllllllllllllllllllllllll(String str) {
        LitePal.deleteAllAsync(VideoHistoryData.class, "detailUrl = ?", str).listen(null);
    }

    public static void dY() {
        LitePal.deleteAllAsync(VideoHistoryData.class, new String[0]).listen(null);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, FindCallback<VideoHistoryData> findCallback) {
        LitePal.where("detailUrl = ?", str).findFirstAsync(VideoHistoryData.class).listen(findCallback);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, String str3, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("lastEpisode", str2);
        contentValues.put("timestamp", Long.valueOf(j));
        contentValues.put("episodeUrl", str3);
        LitePal.updateAllAsync(VideoHistoryData.class, contentValues, "detailUrl = ?", str).listen(null);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FindMultiCallback<VideoHistoryData> findMultiCallback) {
        LitePal.order("timestamp desc").findAsync(VideoHistoryData.class).listen(findMultiCallback);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, CountCallback countCallback) {
        LitePal.where("episodeUrl = ?", str).countAsync(VideoPlayPosData.class).listen(countCallback);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, FindCallback<VideoPlayPosData> findCallback) {
        LitePal.where("episodeUrl = ?", str).findFirstAsync(VideoPlayPosData.class).listen(findCallback);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, String str2, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("quitTime", Long.valueOf(j));
        contentValues.put("videoSrc", str2);
        LitePal.updateAllAsync(VideoPlayPosData.class, contentValues, "episodeUrl = ?", str).listen(null);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FindMultiCallback<WebSourceIndexData> findMultiCallback) {
        LitePal.order("serialNumber asc").findAsync(WebSourceIndexData.class).listen(findMultiCallback);
    }

    public static WebSourceIndexData Illlllllllllllllllllllllllll(String str) {
        return (WebSourceIndexData) LitePal.where("webSourceBaseUrl = ?", str).findFirst(WebSourceIndexData.class);
    }

    public static WebSourceSeasonData Illllllllllllllllllllllllll(String str) {
        return (WebSourceSeasonData) LitePal.where("webSourceBaseUrl = ?", str).findFirst(WebSourceSeasonData.class);
    }

    public static WebSourceCategoryData Illlllllllllllllllllllllll(String str) {
        return (WebSourceCategoryData) LitePal.where("webSourceBaseUrl = ?", str).findFirst(WebSourceCategoryData.class);
    }

    public static WebSourceDownloadData dZ() {
        return (WebSourceDownloadData) LitePal.findFirst(WebSourceDownloadData.class);
    }

    public static List<WebSourceLiveData> ea() {
        return LitePal.findAll(WebSourceLiveData.class, new long[0]);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, FindCallback<WebSourceIndexData> findCallback) {
        LitePal.where("webSourceBaseUrl = ?", str).findFirstAsync(WebSourceIndexData.class).listen(findCallback);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, FindCallback<WebSourceSeasonData> findCallback) {
        LitePal.where("webSourceBaseUrl = ?", str).findFirstAsync(WebSourceSeasonData.class).listen(findCallback);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, FindCallback<WebSourceCategoryData> findCallback) {
        LitePal.where("webSourceBaseUrl = ?", str).findFirstAsync(WebSourceCategoryData.class).listen(findCallback);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FindMultiCallback<WebSourceLiveData> findMultiCallback) {
        LitePal.findAllAsync(WebSourceLiveData.class, new long[0]).listen(findMultiCallback);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final List<WebSourceIndexData> list, final SaveCallback saveCallback) {
        if (list == null || list.isEmpty()) {
            return;
        }
        LitePal.deleteAllAsync(WebSourceIndexData.class, new String[0]).listen(new UpdateOrDeleteCallback() { // from class: me.tvspark.utils.LitePalUtils.3
            @Override // org.litepal.crud.callback.UpdateOrDeleteCallback
            public final void onFinish(int i) {
                LitePal.saveAllAsync(list).listen(saveCallback);
            }
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceIndexData webSourceIndexData, SaveCallback saveCallback) {
        if (webSourceIndexData == null) {
            return;
        }
        webSourceIndexData.saveOrUpdateAsync("webSourceBaseUrl = ?", webSourceIndexData.getWebSourceBaseUrl()).listen(saveCallback);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final List<WebSourceCategoryData> list, final SaveCallback saveCallback) {
        if (list == null || list.isEmpty()) {
            return;
        }
        LitePal.deleteAllAsync(WebSourceCategoryData.class, new String[0]).listen(new UpdateOrDeleteCallback() { // from class: me.tvspark.utils.LitePalUtils.4
            @Override // org.litepal.crud.callback.UpdateOrDeleteCallback
            public final void onFinish(int i) {
                LitePal.saveAllAsync(list).listen(saveCallback);
            }
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceCategoryData webSourceCategoryData, SaveCallback saveCallback) {
        if (webSourceCategoryData == null) {
            return;
        }
        webSourceCategoryData.saveOrUpdateAsync("webSourceBaseUrl = ?", webSourceCategoryData.getWebSourceBaseUrl()).listen(saveCallback);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final List<WebSourceSeasonData> list, final SaveCallback saveCallback) {
        if (list == null || list.isEmpty()) {
            return;
        }
        LitePal.deleteAllAsync(WebSourceSeasonData.class, new String[0]).listen(new UpdateOrDeleteCallback() { // from class: me.tvspark.utils.LitePalUtils.5
            @Override // org.litepal.crud.callback.UpdateOrDeleteCallback
            public final void onFinish(int i) {
                LitePal.saveAllAsync(list).listen(saveCallback);
            }
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceSeasonData webSourceSeasonData, SaveCallback saveCallback) {
        if (webSourceSeasonData == null) {
            return;
        }
        webSourceSeasonData.saveOrUpdateAsync("webSourceBaseUrl = ?", webSourceSeasonData.getWebSourceBaseUrl()).listen(saveCallback);
    }

    public static WebSourceDownloadData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final WebSourceDownloadData webSourceDownloadData) {
        LitePal.deleteAllAsync(WebSourceDownloadData.class, new String[0]).listen(new UpdateOrDeleteCallback() { // from class: me.tvspark.utils.LitePalUtils.6
            @Override // org.litepal.crud.callback.UpdateOrDeleteCallback
            public final void onFinish(int i) {
                WebSourceDownloadData.this.saveAsync().listen(null);
            }
        });
        return webSourceDownloadData;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final WebSourceDownloadData webSourceDownloadData, final SaveCallback saveCallback) {
        if (webSourceDownloadData == null) {
            return;
        }
        LitePal.deleteAllAsync(WebSourceDownloadData.class, new String[0]).listen(new UpdateOrDeleteCallback() { // from class: me.tvspark.utils.LitePalUtils.7
            @Override // org.litepal.crud.callback.UpdateOrDeleteCallback
            public final void onFinish(int i) {
                WebSourceDownloadData.this.saveAsync().listen(saveCallback);
            }
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final List<WebSourceLiveData> list, final SaveCallback saveCallback) {
        if (list == null || list.isEmpty()) {
            return;
        }
        LitePal.deleteAllAsync(WebSourceLiveData.class, new String[0]).listen(new UpdateOrDeleteCallback() { // from class: me.tvspark.utils.LitePalUtils.8
            @Override // org.litepal.crud.callback.UpdateOrDeleteCallback
            public final void onFinish(int i) {
                LitePal.saveAllAsync(list).listen(saveCallback);
            }
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WebSourceLiveData webSourceLiveData, SaveCallback saveCallback) {
        if (webSourceLiveData == null) {
            return;
        }
        webSourceLiveData.saveOrUpdateAsync("webSourceBaseUrl = ?", webSourceLiveData.getWebSourceBaseUrl()).listen(saveCallback);
    }

    public static void eb() {
        LitePal.deleteAll(WebSourceIndexData.class, new String[0]);
        LitePal.deleteAll(WebSourceCategoryData.class, new String[0]);
        LitePal.deleteAll(WebSourceSeasonData.class, new String[0]);
        LitePal.deleteAll(WebSourceDownloadData.class, new String[0]);
        LitePal.deleteAll(WebSourceLiveData.class, new String[0]);
    }
}
