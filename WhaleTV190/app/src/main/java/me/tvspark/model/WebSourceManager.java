package me.tvspark.model;

import android.content.Context;
import android.content.DialogInterface;
import androidx.appcompat.app.AlertDialog;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import java.util.List;
import me.tvspark.CApplication;
import me.tvspark.common.mvp.BaseModelImpl;
import me.tvspark.data.event.ChangeBaseUrlEvent;
import me.tvspark.data.event.ReqWebSourceEvent;
import me.tvspark.data.sql.WebSourceCategoryData;
import me.tvspark.data.sql.WebSourceDownloadData;
import me.tvspark.data.sql.WebSourceIndexData;
import me.tvspark.data.sql.WebSourceLiveData;
import me.tvspark.data.sql.WebSourceSeasonData;
import me.tvspark.utils.LitePalUtils;
import me.tvspark.utils.SPUtils;
import okhttp3.ResponseBody;
import org.greenrobot.eventbus.EventBus;
import org.litepal.crud.callback.FindCallback;
import org.litepal.crud.callback.FindMultiCallback;
import org.litepal.crud.callback.SaveCallback;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* loaded from: classes.dex */
public class WebSourceManager extends BaseModelImpl {
    private static boolean GQ;
    private static boolean GR;
    private static boolean GS;
    private static boolean GU;
    private static boolean GV;
    private static boolean GW;
    private static boolean GX;
    private static boolean GY;
    private static boolean GZ;
    private static boolean Ha;
    private static WebSourceIndexData Hb;
    private static WebSourceSeasonData Hc;
    private static WebSourceCategoryData Hd;
    private static WebSourceDownloadData He;
    private static List<WebSourceLiveData> Hf;

    public static void df() {
        Hb = null;
        Hc = null;
        Hd = null;
        GQ = false;
        GR = false;
        GS = false;
        GU = false;
        GV = false;
    }

    public static WebSourceIndexData dg() {
        if (Hb == null || !Hb.getWebSourceBaseUrl().equals(CApplication.WEB_SOURCE_URL)) {
            Hb = LitePalUtils.Illlllllllllllllllllllllllll(CApplication.WEB_SOURCE_URL);
        }
        return Hb;
    }

    public static void IIlllllll(Context context) {
        if (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192 && !SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JX, false)) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, false, true);
        } else if (GW || Hb == null || CApplication.versionParcel == null || CApplication.versionParcel.getRuleIndexVersion() <= Hb.getVersion()) {
        } else {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, true, false);
        }
    }

    public static WebSourceSeasonData dh() {
        if (Hc == null || !Hc.getWebSourceBaseUrl().equals(CApplication.WEB_SOURCE_URL)) {
            Hc = LitePalUtils.Illllllllllllllllllllllllll(CApplication.WEB_SOURCE_URL);
        }
        return Hc;
    }

    public static void IIllllll(Context context) {
        if (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192 && !SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JZ, false)) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, false, true);
        } else if (GY || Hc == null || CApplication.versionParcel == null || CApplication.versionParcel.getRuleSeasonVersion() <= Hc.getVersion()) {
        } else {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, true, false);
        }
    }

    public static WebSourceCategoryData di() {
        if (Hd == null || !Hd.getWebSourceBaseUrl().equals(CApplication.WEB_SOURCE_URL)) {
            Hd = LitePalUtils.Illlllllllllllllllllllllll(CApplication.WEB_SOURCE_URL);
        }
        return Hd;
    }

    public static void IIlllll(Context context) {
        if (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192 && !SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JY, false)) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, false, true);
        } else if (GX || Hd == null || CApplication.versionParcel == null || CApplication.versionParcel.getRuleCategoryVersion() <= Hd.getVersion()) {
        } else {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, true, false);
        }
    }

    public static WebSourceDownloadData dj() {
        if (He == null) {
            He = LitePalUtils.dZ();
        }
        return He;
    }

    public static void IIllll(Context context) {
        if (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192 && !SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.Kb, false)) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, false, true);
        } else if (GZ || He == null || CApplication.versionParcel == null || CApplication.versionParcel.getRuleDownloadVersion() <= He.getVersion()) {
        } else {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, true, false);
        }
    }

    public static List<WebSourceLiveData> dk() {
        if (Hf == null) {
            Hf = LitePalUtils.ea();
        }
        return Hf;
    }

    public static void IIlll(Context context) {
        if (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192 && !SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.Ka, false)) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, false, true);
        } else if (Ha || Hf == null || Hf.isEmpty() || CApplication.versionParcel == null || CApplication.versionParcel.getRuleLiveVersion() <= Hf.get(0).getVersion()) {
        } else {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, true, false);
        }
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final Context context, final boolean z, final boolean z2) {
        if (IIllllllll(context) || GQ) {
            return;
        }
        GQ = true;
        Wwwwwww(CApplication.URL_WEB_SOURCE_INDEX).get(CApplication.URL_WEB_SOURCE_INDEX).enqueue(new Callback<ResponseBody>() { // from class: me.tvspark.model.WebSourceManager.1
            @Override // retrofit2.Callback
            public final void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((List) JSON.parseObject(response.body().string(), new TypeReference<List<WebSourceIndexData>>() { // from class: me.tvspark.model.WebSourceManager.1.2
                    }, new Feature[0]), new SaveCallback() { // from class: me.tvspark.model.WebSourceManager.1.1
                        @Override // org.litepal.crud.callback.SaveCallback
                        public void onFinish(boolean z3) {
                            boolean unused = WebSourceManager.GW = true;
                            if (z2 || (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192)) {
                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JX, Boolean.TRUE);
                            }
                            if (z2) {
                                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwww(context, "首页");
                            } else if (z) {
                                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwww(context, "首页");
                            } else {
                                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CApplication.WEB_SOURCE_URL, new FindCallback<WebSourceIndexData>() { // from class: me.tvspark.model.WebSourceManager.1.1.1
                                    @Override // org.litepal.crud.callback.FindCallback
                                    public /* synthetic */ void onFinish(WebSourceIndexData webSourceIndexData) {
                                        WebSourceIndexData unused2 = WebSourceManager.Hb = webSourceIndexData;
                                        if (WebSourceManager.Hb != null) {
                                            EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_INDEX, WebSourceManager.Hb.getWebSourceSiteName(), true));
                                            return;
                                        }
                                        CApplication.WEB_SOURCE_URL = SPUtils.Illllllllllllllllllllllll(SPUtils.DataKey.JR);
                                        SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JK, CApplication.WEB_SOURCE_URL);
                                        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CApplication.WEB_SOURCE_URL, new FindCallback<WebSourceIndexData>() { // from class: me.tvspark.model.WebSourceManager.1.1.1.1
                                            @Override // org.litepal.crud.callback.FindCallback
                                            public /* synthetic */ void onFinish(WebSourceIndexData webSourceIndexData2) {
                                                WebSourceIndexData webSourceIndexData3 = webSourceIndexData2;
                                                if (webSourceIndexData3 != null) {
                                                    WebSourceIndexData unused3 = WebSourceManager.Hb = webSourceIndexData3;
                                                    EventBus.fg().Wwww(new ChangeBaseUrlEvent(WebSourceManager.Hb.getWebSourceBaseUrl(), WebSourceManager.Hb.getWebSourceSiteName()));
                                                    EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_INDEX, WebSourceManager.Hb.getWebSourceSiteName(), true));
                                                    return;
                                                }
                                                EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_INDEX, "", false));
                                            }
                                        });
                                    }
                                });
                            }
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    if (!z) {
                        EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_INDEX, "", false));
                    }
                }
                boolean unused = WebSourceManager.GQ = false;
            }

            @Override // retrofit2.Callback
            public final void onFailure(Call<ResponseBody> call, Throwable th) {
                boolean unused = WebSourceManager.GQ = false;
                EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_INDEX, "", false));
            }
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final Context context, final boolean z, final boolean z2) {
        if (IIllllllll(context) || GR) {
            return;
        }
        GR = true;
        Wwwwwww(CApplication.URL_WEB_SOURCE_CATEGORY).get(CApplication.URL_WEB_SOURCE_CATEGORY).enqueue(new Callback<ResponseBody>() { // from class: me.tvspark.model.WebSourceManager.2
            @Override // retrofit2.Callback
            public final void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((List) JSON.parseObject(response.body().string(), new TypeReference<List<WebSourceCategoryData>>() { // from class: me.tvspark.model.WebSourceManager.2.2
                    }, new Feature[0]), new SaveCallback() { // from class: me.tvspark.model.WebSourceManager.2.1
                        @Override // org.litepal.crud.callback.SaveCallback
                        public void onFinish(boolean z3) {
                            boolean unused = WebSourceManager.GX = true;
                            if (z2 || (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192)) {
                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JY, Boolean.TRUE);
                            }
                            if (z2) {
                                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwww(context, "分类");
                            } else if (z) {
                                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwww(context, "分类");
                            } else {
                                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CApplication.WEB_SOURCE_URL, new FindCallback<WebSourceCategoryData>() { // from class: me.tvspark.model.WebSourceManager.2.1.1
                                    @Override // org.litepal.crud.callback.FindCallback
                                    public /* synthetic */ void onFinish(WebSourceCategoryData webSourceCategoryData) {
                                        WebSourceCategoryData unused2 = WebSourceManager.Hd = webSourceCategoryData;
                                        if (WebSourceManager.Hd != null) {
                                            EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_CATEGORY, WebSourceManager.Hd.getWebSourceSiteName(), true));
                                            return;
                                        }
                                        CApplication.WEB_SOURCE_URL = SPUtils.Illllllllllllllllllllllll(SPUtils.DataKey.JR);
                                        SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JK, CApplication.WEB_SOURCE_URL);
                                        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CApplication.WEB_SOURCE_URL, new FindCallback<WebSourceCategoryData>() { // from class: me.tvspark.model.WebSourceManager.2.1.1.1
                                            @Override // org.litepal.crud.callback.FindCallback
                                            public /* synthetic */ void onFinish(WebSourceCategoryData webSourceCategoryData2) {
                                                WebSourceCategoryData webSourceCategoryData3 = webSourceCategoryData2;
                                                if (webSourceCategoryData3 != null) {
                                                    WebSourceCategoryData unused3 = WebSourceManager.Hd = webSourceCategoryData3;
                                                    EventBus.fg().Wwww(new ChangeBaseUrlEvent(WebSourceManager.Hd.getWebSourceBaseUrl(), WebSourceManager.Hd.getWebSourceSiteName()));
                                                    EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_CATEGORY, WebSourceManager.Hd.getWebSourceSiteName(), true));
                                                    return;
                                                }
                                                EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_CATEGORY, "", false));
                                            }
                                        });
                                    }
                                });
                            }
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    if (!z) {
                        EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_CATEGORY, "", false));
                    }
                }
                boolean unused = WebSourceManager.GR = false;
            }

            @Override // retrofit2.Callback
            public final void onFailure(Call<ResponseBody> call, Throwable th) {
                boolean unused = WebSourceManager.GR = false;
                EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_CATEGORY, "", false));
            }
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final Context context, final boolean z, final boolean z2) {
        if (IIllllllll(context) || GS) {
            return;
        }
        GS = true;
        Wwwwwww(CApplication.URL_WEB_SOURCE_SEASON).get(CApplication.URL_WEB_SOURCE_SEASON).enqueue(new Callback<ResponseBody>() { // from class: me.tvspark.model.WebSourceManager.3
            @Override // retrofit2.Callback
            public final void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((List) JSON.parseObject(response.body().string(), new TypeReference<List<WebSourceSeasonData>>() { // from class: me.tvspark.model.WebSourceManager.3.2
                    }, new Feature[0]), new SaveCallback() { // from class: me.tvspark.model.WebSourceManager.3.1
                        @Override // org.litepal.crud.callback.SaveCallback
                        public void onFinish(boolean z3) {
                            boolean unused = WebSourceManager.GY = true;
                            if (z2 || (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192)) {
                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JZ, Boolean.TRUE);
                            }
                            if (z2) {
                                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwww(context, "影视详情");
                            } else if (z) {
                                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwww(context, "影视详情");
                            } else {
                                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CApplication.WEB_SOURCE_URL, new FindCallback<WebSourceSeasonData>() { // from class: me.tvspark.model.WebSourceManager.3.1.1
                                    @Override // org.litepal.crud.callback.FindCallback
                                    public /* synthetic */ void onFinish(WebSourceSeasonData webSourceSeasonData) {
                                        WebSourceSeasonData unused2 = WebSourceManager.Hc = webSourceSeasonData;
                                        if (WebSourceManager.Hc != null) {
                                            EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_SEASON, WebSourceManager.Hc.getWebSourceSiteName(), true));
                                            return;
                                        }
                                        CApplication.WEB_SOURCE_URL = SPUtils.Illllllllllllllllllllllll(SPUtils.DataKey.JR);
                                        SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JK, CApplication.WEB_SOURCE_URL);
                                        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CApplication.WEB_SOURCE_URL, new FindCallback<WebSourceSeasonData>() { // from class: me.tvspark.model.WebSourceManager.3.1.1.1
                                            @Override // org.litepal.crud.callback.FindCallback
                                            public /* synthetic */ void onFinish(WebSourceSeasonData webSourceSeasonData2) {
                                                WebSourceSeasonData webSourceSeasonData3 = webSourceSeasonData2;
                                                if (webSourceSeasonData3 != null) {
                                                    WebSourceSeasonData unused3 = WebSourceManager.Hc = webSourceSeasonData3;
                                                    EventBus.fg().Wwww(new ChangeBaseUrlEvent(WebSourceManager.Hc.getWebSourceBaseUrl(), WebSourceManager.Hc.getWebSourceSiteName()));
                                                    EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_SEASON, WebSourceManager.Hc.getWebSourceSiteName(), true));
                                                    return;
                                                }
                                                EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_SEASON, "", false));
                                            }
                                        });
                                    }
                                });
                            }
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    if (!z) {
                        EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_SEASON, "", false));
                    }
                }
                boolean unused = WebSourceManager.GS = false;
            }

            @Override // retrofit2.Callback
            public final void onFailure(Call<ResponseBody> call, Throwable th) {
                boolean unused = WebSourceManager.GS = false;
                EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_SEASON, "", false));
            }
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final Context context, final boolean z, final boolean z2) {
        if (IIllllllll(context) || GU) {
            return;
        }
        GU = true;
        Wwwwwww(CApplication.URL_WEB_SOURCE_DOWNLOAD).get(CApplication.URL_WEB_SOURCE_DOWNLOAD).enqueue(new Callback<ResponseBody>() { // from class: me.tvspark.model.WebSourceManager.4
            @Override // retrofit2.Callback
            public final void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    WebSourceDownloadData unused = WebSourceManager.He = LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((WebSourceDownloadData) JSON.parseObject(response.body().string(), WebSourceDownloadData.class));
                    boolean unused2 = WebSourceManager.GZ = true;
                    if (z2 || (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192)) {
                        SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.Kb, Boolean.TRUE);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (!z) {
                        EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_DOWNLOAD, "", false));
                    }
                }
                if (z2) {
                    WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwww(context, "资源");
                } else if (!z) {
                    if (WebSourceManager.He != null) {
                        EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_DOWNLOAD, WebSourceManager.He.getWebSourceSiteName(), true));
                    } else {
                        EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_DOWNLOAD, "", false));
                    }
                    boolean unused3 = WebSourceManager.GU = false;
                } else {
                    WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwww(context, "资源");
                }
            }

            @Override // retrofit2.Callback
            public final void onFailure(Call<ResponseBody> call, Throwable th) {
                boolean unused = WebSourceManager.GU = false;
                EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_DOWNLOAD, "", false));
            }
        });
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final Context context, final boolean z, final boolean z2) {
        if (IIllllllll(context) || GV) {
            return;
        }
        GV = true;
        Wwwwwww(CApplication.URL_WEB_SOURCE_LIVE).get(CApplication.URL_WEB_SOURCE_LIVE).enqueue(new Callback<ResponseBody>() { // from class: me.tvspark.model.WebSourceManager.5
            @Override // retrofit2.Callback
            public final void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
                try {
                    LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((List) JSON.parseObject(response.body().string(), new TypeReference<List<WebSourceLiveData>>() { // from class: me.tvspark.model.WebSourceManager.5.2
                    }, new Feature[0]), new SaveCallback() { // from class: me.tvspark.model.WebSourceManager.5.1
                        @Override // org.litepal.crud.callback.SaveCallback
                        public void onFinish(boolean z3) {
                            boolean unused = WebSourceManager.Ha = true;
                            if (z2 || (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192)) {
                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.Ka, Boolean.TRUE);
                            }
                            if (z2) {
                                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwww(context, "直播");
                            } else if (z) {
                                WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwww(context, "直播");
                            } else {
                                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FindMultiCallback<WebSourceLiveData>() { // from class: me.tvspark.model.WebSourceManager.5.1.1
                                    @Override // org.litepal.crud.callback.FindMultiCallback
                                    public void onFinish(List<WebSourceLiveData> list) {
                                        List unused2 = WebSourceManager.Hf = list;
                                        if (WebSourceManager.Hf == null) {
                                            EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_LIVE, "", false));
                                        } else {
                                            EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_LIVE, "", true));
                                        }
                                    }
                                });
                            }
                        }
                    });
                } catch (Exception e) {
                    e.printStackTrace();
                    if (!z) {
                        EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_LIVE, "", false));
                    }
                }
                boolean unused = WebSourceManager.GV = false;
            }

            @Override // retrofit2.Callback
            public final void onFailure(Call<ResponseBody> call, Throwable th) {
                boolean unused = WebSourceManager.GV = false;
                EventBus.fg().Wwww(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_LIVE, "", false));
            }
        });
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str) {
        AlertDialog.Builder title = new AlertDialog.Builder(context).setTitle("配置");
        title.setMessage("新升级APP后【" + str + "】已完成配置，请继续点击其他模块页面，一并更新配置，重启APP后生效").setPositiveButton("OK", (DialogInterface.OnClickListener) null).create().show();
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwww(Context context, String str) {
        AlertDialog.Builder title = new AlertDialog.Builder(context).setTitle("更新");
        title.setMessage("【" + str + "】配置已下载并更新完成，重启APP后新" + str + "生效").setPositiveButton("OK", (DialogInterface.OnClickListener) null).create().show();
    }
}
