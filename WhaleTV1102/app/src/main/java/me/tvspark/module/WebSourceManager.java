package me.tvspark.module;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Proxy;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;

import androidx.appcompat.app.AlertDialog;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;

import org.greenrobot.eventbus.EventBus;
import org.litepal.LitePal;
import org.litepal.crud.callback.FindCallback;
import org.litepal.crud.callback.FindMultiCallback;
import org.litepal.crud.callback.SaveCallback;
import org.litepal.crud.callback.UpdateOrDeleteCallback;

import java.util.List;

import me.tvspark.CApplication;
//import me.tvspark.common.mvp.BaseModelImpl;
import me.tvspark.data.event.ChangeBaseUrlEvent;
import me.tvspark.data.event.ReqWebSourceEvent;
import me.tvspark.data.sql.WebSourceCategoryData;
import me.tvspark.data.sql.WebSourceDownloadData;
import me.tvspark.data.sql.WebSourceIndexData;
import me.tvspark.data.sql.WebSourceLiveData;
import me.tvspark.data.sql.WebSourceSeasonData;
//import me.tvspark.utils.LitePalUtils;
//import me.tvspark.utils.SPUtils;
//import me.tvspark.utils.encrypt.Jiemi;
import me.tvspark.encrypt.Jiemi;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WebSourceManager  {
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
    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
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
//            Hb = LitePalUtils.Illlllllllllllllllllllllllll(CApplication.WEB_SOURCE_URL);
            Hb = (WebSourceIndexData) LitePal.where("webSourceBaseUrl = ?", CApplication.WEB_SOURCE_URL).findFirst(WebSourceIndexData.class);

        }
        return Hb;
    }
    public static WebSourceIndexData Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww() {
        WebSourceIndexData webSourceIndexData = Hb;
        if (webSourceIndexData == null || !webSourceIndexData.getWebSourceBaseUrl().equals(CApplication.WEB_SOURCE_URL)) {
            Hb = Wwwwwwwwwwwwwwwwwwwwwwwww(CApplication.WEB_SOURCE_URL);
        }
        return Hb;
    }
    public static WebSourceIndexData Wwwwwwwwwwwwwwwwwwwwwwwww(String str) {
        return (WebSourceIndexData) LitePal.where("webSourceBaseUrl = ?", str).findFirst(WebSourceIndexData.class);
    }

    public static void IIlllllll(Context context) {
//        if (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192 && !SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JX, false)) {
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, false, true);
//        } else if (!GW && Hb != null && CApplication.versionParcel != null && CApplication.versionParcel.getRuleIndexVersion() > Hb.getVersion()) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, true, false);
//        }
    }

    public static WebSourceSeasonData getWebSourceSeasonData() {
        if (Hc == null || !Hc.getWebSourceBaseUrl().equals(CApplication.WEB_SOURCE_URL)) {
            Hc = LitePal.where("webSourceBaseUrl = ?", CApplication.WEB_SOURCE_URL).findFirst(WebSourceSeasonData.class);
        }
        return Hc;
    }

//    public static void IIllllll(Context context) {
//        if (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192 && !SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JZ, false)) {
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, false, true);
//        } else if (!GY && Hc != null && CApplication.versionParcel != null && CApplication.versionParcel.getRuleSeasonVersion() > Hc.getVersion()) {
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, true, false);
//        }
//    }

//    public static WebSourceCategoryData di() {
//        if (Hd == null || !Hd.getWebSourceBaseUrl().equals(CApplication.WEB_SOURCE_URL)) {
//            Hd = LitePalUtils.Illlllllllllllllllllllllll(CApplication.WEB_SOURCE_URL);
//        }
//        return Hd;
//    }
//
//    public static void IIlllll(Context context) {
//        if (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192 && !SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JY, false)) {
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, false, true);
//        } else if (!GX && Hd != null && CApplication.versionParcel != null && CApplication.versionParcel.getRuleCategoryVersion() > Hd.getVersion()) {
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, true, false);
//        }
//    }

//    public static WebSourceDownloadData dj() {
//        if (He == null) {
//            He = LitePalUtils.dZ();
//        }
//        return He;
//    }
//
//    public static void IIllll(Context context) {
//        if (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192 && !SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.Kb, false)) {
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, false, true);
//        } else if (!GZ && He != null && CApplication.versionParcel != null && CApplication.versionParcel.getRuleDownloadVersion() > He.getVersion()) {
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, true, false);
//        }
//    }
//
//    public static List<WebSourceLiveData> dk() {
//        if (Hf == null) {
//            Hf = LitePalUtils.ea();
//        }
//        return Hf;
//    }
//
//    public static void IIlll(Context context) {
//        if (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192 && !SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.Ka, false)) {
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, false, true);
//        } else if (!Ha && Hf != null && !Hf.isEmpty() && CApplication.versionParcel != null && CApplication.versionParcel.getRuleLiveVersion() > Hf.get(0).getVersion()) {
//            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(context, true, false);
//        }
//    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final Context context, final boolean z, final boolean z2) {
        Log.e("List<WebSourceIndexData> list ", String.valueOf(!IIllllllll(context) && !GQ));
        if (!IIllllllll(context) && !GQ) {
            GQ = true;

            OkGo.<String>get(CApplication.URL_WEB_SOURCE_INDEX).execute(new StringCallback() {
                @Override
                public void onSuccess(com.lzy.okgo.model.Response<String> response) {
                    final String str = response.body();
                        String data = Jiemi.str2Decrypt(str);
                    List<WebSourceIndexData> list = (List) JSON.parseObject(data, new TypeReference<List<WebSourceIndexData>>() {});
                    Log.e("List<WebSourceIndexData> list ", String.valueOf(list.size()));
                    if (list != null && !list.isEmpty()) {
                        LitePal.deleteAllAsync(WebSourceIndexData.class, new String[0]).listen(new UpdateOrDeleteCallback() {
                            @Override
                            public void onFinish(int rowsAffected) {

                                LitePal.saveAllAsync(list).listen(new SaveCallback() {
                                    @Override
                                    public void onFinish(boolean success) {
                                        Log.e("saveAllAsync:::",String.valueOf(success));
                                        LitePal.where("webSourceBaseUrl = ?", CApplication.WEB_SOURCE_URL).findFirstAsync(WebSourceIndexData.class).listen(new FindCallback<WebSourceIndexData>() {
                                            @Override
                                            public void onFinish(WebSourceIndexData webSourceIndexData) {
                                                if (WebSourceManager.Hb == null){
                                                    LitePal.where("webSourceBaseUrl = ?", CApplication.WEB_SOURCE_URL).findFirstAsync(WebSourceIndexData.class).listen(new FindCallback<WebSourceIndexData>() {
                                                        @Override
                                                        public void onFinish(WebSourceIndexData webSourceIndexData) {
                                                            EventBus.getDefault().post(new ChangeBaseUrlEvent(WebSourceManager.Hb.getWebSourceBaseUrl(), WebSourceManager.Hb.getWebSourceSiteName()));
                                                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_INDEX, WebSourceManager.Hb.getWebSourceSiteName(), true));
                                                        }
                                                    });
                                                }else{
                                                    EventBus.getDefault().post(new ChangeBaseUrlEvent(WebSourceManager.Hb.getWebSourceBaseUrl(), WebSourceManager.Hb.getWebSourceSiteName()));
                                                    EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_INDEX, WebSourceManager.Hb.getWebSourceSiteName(), true));

                                                }
                                            }
                                        });



                                    }
                                });
                            }
                        });
                    }


                }
            });

//            Wwwwwww(CApplication.URL_WEB_SOURCE_INDEX).get(CApplication.URL_WEB_SOURCE_INDEX).enqueue(new Callback<ResponseBody>() {
//                /* class me.tvspark.model.WebSourceManager.AnonymousClass1 */
//
//                @Override // retrofit2.Callback
//                public final void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
//                    try {
//                        final String str = response.body().string();
//                        String data = Jiemi.str2Decrypt(str);
//                        Log.e("WebSourceManager_config.json:",str);
//                        Log.e("WebSourceManager_config.json1:",data );
//                        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((List) JSON.parseObject(data, new TypeReference<List<WebSourceIndexData>>() {
//                            /* class me.tvspark.model.WebSourceManager.AnonymousClass1.AnonymousClass2 */
//                        }, new Feature[0]), new SaveCallback() {
//                            /* class me.tvspark.model.WebSourceManager.AnonymousClass1.AnonymousClass1 */
//
//                            @Override // org.litepal.crud.callback.SaveCallback
//                            public void onFinish(boolean z) {
//                                boolean unused = WebSourceManager.GW = true;
//                                if (z2 || (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192)) {
//                                    SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JX, Boolean.TRUE);
//                                }
//                                if (z2) {
//                                    WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwww(context, "首页");
//                                } else if (z) {
//                                    WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwww(context, "首页");
//                                } else {
//                                    LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CApplication.WEB_SOURCE_URL, new FindCallback<WebSourceIndexData>() {
//                                        /* class me.tvspark.model.WebSourceManager.AnonymousClass1.AnonymousClass1.AnonymousClass1 */
//
//                                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
//                                        @Override // org.litepal.crud.callback.FindCallback
//                                        public /* synthetic */ void onFinish(WebSourceIndexData webSourceIndexData) {
//                                            WebSourceIndexData unused = WebSourceManager.Hb = webSourceIndexData;
//                                            if (WebSourceManager.Hb == null) {
//                                                CApplication.WEB_SOURCE_URL = SPUtils.Illllllllllllllllllllllll(SPUtils.DataKey.JR);
//                                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JK, CApplication.WEB_SOURCE_URL);
//                                                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CApplication.WEB_SOURCE_URL, new FindCallback<WebSourceIndexData>() {
//                                                    /* class me.tvspark.model.WebSourceManager.AnonymousClass1.AnonymousClass1.AnonymousClass1.AnonymousClass1 */
//
//                                                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
//                                                    @Override // org.litepal.crud.callback.FindCallback
//                                                    public /* synthetic */ void onFinish(WebSourceIndexData webSourceIndexData) {
//                                                        WebSourceIndexData webSourceIndexData2 = webSourceIndexData;
//                                                        if (webSourceIndexData2 != null) {
//                                                            WebSourceIndexData unused = WebSourceManager.Hb = webSourceIndexData2;
//                                                            EventBus.getDefault().post(new ChangeBaseUrlEvent(WebSourceManager.Hb.getWebSourceBaseUrl(), WebSourceManager.Hb.getWebSourceSiteName()));
//                                                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_INDEX, WebSourceManager.Hb.getWebSourceSiteName(), true));
//                                                            return;
//                                                        }
//                                                        EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_INDEX, "", false));
//                                                    }
//                                                });
//                                                return;
//                                            }
//                                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_INDEX, WebSourceManager.Hb.getWebSourceSiteName(), true));
//                                        }
//                                    });
//                                }
//                            }
//                        });
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                        if (!z) {
//                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_INDEX, "", false));
//                        }
//                    }
//                    boolean unused = WebSourceManager.GQ = false;
//                }
//
//                @Override // retrofit2.Callback
//                public final void onFailure(Call<ResponseBody> call, Throwable th) {
//                    boolean unused = WebSourceManager.GQ = false;
//                    EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_INDEX, "", false));
//                }
//            });
        }
    }

//    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final Context context, final boolean z, final boolean z2) {
//        if (!IIllllllll(context) && !GR) {
//            GR = true;
//            Wwwwwww(CApplication.URL_WEB_SOURCE_CATEGORY).get(CApplication.URL_WEB_SOURCE_CATEGORY).enqueue(new Callback<ResponseBody>() {
//                /* class me.tvspark.model.WebSourceManager.AnonymousClass2 */
//
//                @Override // retrofit2.Callback
//                public final void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
//                    try {
//                        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((List) JSON.parseObject(response.body().string(), new TypeReference<List<WebSourceCategoryData>>() {
//                            /* class me.tvspark.model.WebSourceManager.AnonymousClass2.AnonymousClass2 */
//                        }, new Feature[0]), new SaveCallback() {
//                            /* class me.tvspark.model.WebSourceManager.AnonymousClass2.AnonymousClass1 */
//
//                            @Override // org.litepal.crud.callback.SaveCallback
//                            public void onFinish(boolean z) {
//                                boolean unused = WebSourceManager.GX = true;
//                                if (z2 || (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192)) {
//                                    SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JY, Boolean.TRUE);
//                                }
//                                if (z2) {
//                                    WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwww(context, "分类");
//                                } else if (z) {
//                                    WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwww(context, "分类");
//                                } else {
//                                    LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CApplication.WEB_SOURCE_URL, new FindCallback<WebSourceCategoryData>() {
//                                        /* class me.tvspark.model.WebSourceManager.AnonymousClass2.AnonymousClass1.AnonymousClass1 */
//
//                                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
//                                        @Override // org.litepal.crud.callback.FindCallback
//                                        public /* synthetic */ void onFinish(WebSourceCategoryData webSourceCategoryData) {
//                                            WebSourceCategoryData unused = WebSourceManager.Hd = webSourceCategoryData;
//                                            if (WebSourceManager.Hd == null) {
//                                                CApplication.WEB_SOURCE_URL = SPUtils.Illllllllllllllllllllllll(SPUtils.DataKey.JR);
//                                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JK, CApplication.WEB_SOURCE_URL);
//                                                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(CApplication.WEB_SOURCE_URL, new FindCallback<WebSourceCategoryData>() {
//                                                    /* class me.tvspark.model.WebSourceManager.AnonymousClass2.AnonymousClass1.AnonymousClass1.AnonymousClass1 */
//
//                                                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
//                                                    @Override // org.litepal.crud.callback.FindCallback
//                                                    public /* synthetic */ void onFinish(WebSourceCategoryData webSourceCategoryData) {
//                                                        WebSourceCategoryData webSourceCategoryData2 = webSourceCategoryData;
//                                                        if (webSourceCategoryData2 != null) {
//                                                            WebSourceCategoryData unused = WebSourceManager.Hd = webSourceCategoryData2;
//                                                            EventBus.getDefault().post(new ChangeBaseUrlEvent(WebSourceManager.Hd.getWebSourceBaseUrl(), WebSourceManager.Hd.getWebSourceSiteName()));
//                                                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_CATEGORY, WebSourceManager.Hd.getWebSourceSiteName(), true));
//                                                            return;
//                                                        }
//                                                        EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_CATEGORY, "", false));
//                                                    }
//                                                });
//                                                return;
//                                            }
//                                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_CATEGORY, WebSourceManager.Hd.getWebSourceSiteName(), true));
//                                        }
//                                    });
//                                }
//                            }
//                        });
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                        if (!z) {
//                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_CATEGORY, "", false));
//                        }
//                    }
//                    boolean unused = WebSourceManager.GR = false;
//                }
//
//                @Override // retrofit2.Callback
//                public final void onFailure(Call<ResponseBody> call, Throwable th) {
//                    boolean unused = WebSourceManager.GR = false;
//                    EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_CATEGORY, "", false));
//                }
//            });
//        }
//    }
//
    public static void setWebSourceSeasonData(final Context context) {
        OkGo.<String>get(CApplication.URL_WEB_SOURCE_SEASON).execute(new StringCallback() {
            @Override
            public void onSuccess(com.lzy.okgo.model.Response<String> response) {
                final String str = response.body();
                String data = Jiemi.str2Decrypt(str);
                List<WebSourceSeasonData> list = (List) JSON.parseObject(data, new TypeReference<List<WebSourceSeasonData>>() {});
                if (list != null && !list.isEmpty()) {
                    LitePal.deleteAllAsync(WebSourceSeasonData.class, new String[0]).listen(new UpdateOrDeleteCallback() {
                        @Override
                        public final void onFinish(int i) {
                            LitePal.saveAllAsync(list).listen(new SaveCallback() {
                                @Override
                                public void onFinish(boolean success) {
                                    LitePal.where("webSourceBaseUrl = ?", str).findFirstAsync(WebSourceSeasonData.class).listen(new FindCallback<WebSourceSeasonData>() {
                                        @Override
                                        public void onFinish(WebSourceSeasonData webSourceSeasonData) {
                                            WebSourceManager.Hc = webSourceSeasonData;
                                            if (WebSourceManager.Hc == null) {
                                                LitePal.where("webSourceBaseUrl = ?", str).findFirstAsync(WebSourceSeasonData.class).listen(new FindCallback<WebSourceSeasonData>() {
                                                    @Override
                                                    public void onFinish(WebSourceSeasonData webSourceSeasonData) {
                                                        if (webSourceSeasonData != null) {
                                                             WebSourceManager.Hc = webSourceSeasonData;
                                                            EventBus.getDefault().post(new ChangeBaseUrlEvent(WebSourceManager.Hc.getWebSourceBaseUrl(), WebSourceManager.Hc.getWebSourceSiteName()));
                                                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_SEASON, WebSourceManager.Hc.getWebSourceSiteName(), true));
                                                            return;
                                                        }
                                                    }
                                                });
                                            }
                                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_SEASON, Hc.getWebSourceSiteName(), true));
                                        }
                                    });
                                }
                            });
                        }
                    });
                }

            }
        });
//        if (!IIllllllll(context) && !GS) {
//            GS = true;
//            Wwwwwww(CApplication.URL_WEB_SOURCE_SEASON).get(CApplication.URL_WEB_SOURCE_SEASON).enqueue(new Callback<ResponseBody>() {
//                /* class me.tvspark.model.WebSourceManager.AnonymousClass3 */
//
//                @Override // retrofit2.Callback
//                public final void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
//                    try {
//                        final String str = response.body().string();
//                        String data = Jiemi.str2Decrypt(str);
//                        Log.e("WenSourceManager:",str);
//                        Log.e("WenSourceManager:",data);
//                        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((List) JSON.parseObject(data, new TypeReference<List<WebSourceSeasonData>>() {
//                            /* class me.tvspark.model.WebSourceManager.AnonymousClass3.AnonymousClass2 */
//                        }, new Feature[0]), new SaveCallback() {
//                            /* class me.tvspark.model.WebSourceManager.AnonymousClass3.AnonymousClass1 */
//
//                            @Override // org.litepal.crud.callback.SaveCallback
//                            public void onFinish(boolean z) {
//                                boolean unused = WebSourceManager.GY = true;
//                                if (z2 || (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192)) {
//                                    SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JZ, Boolean.TRUE);
//                                }
//                                if (z2) {
//                                    WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwww(context, "影视详情");
//                                } else if (z) {
//                                    WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwww(context, "影视详情");
//                                } else {
//                                    LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CApplication.WEB_SOURCE_URL, new FindCallback<WebSourceSeasonData>() {
//                                        /* class me.tvspark.model.WebSourceManager.AnonymousClass3.AnonymousClass1.AnonymousClass1 */
//
//                                        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
//                                        @Override // org.litepal.crud.callback.FindCallback
//                                        public /* synthetic */ void onFinish(WebSourceSeasonData webSourceSeasonData) {
//                                            WebSourceSeasonData unused = WebSourceManager.Hc = webSourceSeasonData;
//                                            if (WebSourceManager.Hc == null) {
//                                                CApplication.WEB_SOURCE_URL = SPUtils.Illllllllllllllllllllllll(SPUtils.DataKey.JR);
//                                                SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.JK, CApplication.WEB_SOURCE_URL);
//                                                LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CApplication.WEB_SOURCE_URL, new FindCallback<WebSourceSeasonData>() {
//                                                    /* class me.tvspark.model.WebSourceManager.AnonymousClass3.AnonymousClass1.AnonymousClass1.AnonymousClass1 */
//
//                                                    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
//                                                    @Override // org.litepal.crud.callback.FindCallback
//                                                    public /* synthetic */ void onFinish(WebSourceSeasonData webSourceSeasonData) {
//                                                        WebSourceSeasonData webSourceSeasonData2 = webSourceSeasonData;
//                                                        if (webSourceSeasonData2 != null) {
//                                                            WebSourceSeasonData unused = WebSourceManager.Hc = webSourceSeasonData2;
//                                                            EventBus.getDefault().post(new ChangeBaseUrlEvent(WebSourceManager.Hc.getWebSourceBaseUrl(), WebSourceManager.Hc.getWebSourceSiteName()));
//                                                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_SEASON, WebSourceManager.Hc.getWebSourceSiteName(), true));
//                                                            return;
//                                                        }
//                                                        EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_SEASON, "", false));
//                                                    }
//                                                });
//                                                return;
//                                            }
//                                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_SEASON, WebSourceManager.Hc.getWebSourceSiteName(), true));
//                                        }
//                                    });
//                                }
//                            }
//                        });
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                        if (!z) {
//                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_SEASON, "", false));
//                        }
//                    }
//                    boolean unused = WebSourceManager.GS = false;
//                }
//
//                @Override // retrofit2.Callback
//                public final void onFailure(Call<ResponseBody> call, Throwable th) {
//                    boolean unused = WebSourceManager.GS = false;
//                    EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_SEASON, "", false));
//                }
//            });
//        }
    }
//
//    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final Context context, final boolean z, final boolean z2) {
//        if (!IIllllllll(context) && !GU) {
//            GU = true;
//            Wwwwwww(CApplication.URL_WEB_SOURCE_DOWNLOAD).get(CApplication.URL_WEB_SOURCE_DOWNLOAD).enqueue(new Callback<ResponseBody>() {
//                /* class me.tvspark.model.WebSourceManager.AnonymousClass4 */
//
//                @Override // retrofit2.Callback
//                public final void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
//                    try {
//                        WebSourceDownloadData unused = WebSourceManager.He = LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((WebSourceDownloadData) JSON.parseObject(response.body().string(), WebSourceDownloadData.class));
//                        boolean unused2 = WebSourceManager.GZ = true;
//                        if (z2 || (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192)) {
//                            SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.Kb, Boolean.TRUE);
//                        }
//                        if (z2) {
//                            WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwww(context, "资源");
//                        } else if (z) {
//                            WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwww(context, "资源");
//                        } else {
//                            if (WebSourceManager.He == null) {
//                                EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_DOWNLOAD, "", false));
//                            } else {
//                                EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_DOWNLOAD, WebSourceManager.He.getWebSourceSiteName(), true));
//                            }
//                            boolean unused3 = WebSourceManager.GU = false;
//                        }
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                        if (!z) {
//                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_DOWNLOAD, "", false));
//                        }
//                    }
//                }
//
//                @Override // retrofit2.Callback
//                public final void onFailure(Call<ResponseBody> call, Throwable th) {
//                    boolean unused = WebSourceManager.GU = false;
//                    EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_DOWNLOAD, "", false));
//                }
//            });
//        }
//    }

//    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final Context context, final boolean z, final boolean z2) {
//        if (!IIllllllll(context) && !GV) {
//            GV = true;
//            Wwwwwww(CApplication.URL_WEB_SOURCE_LIVE).get(CApplication.URL_WEB_SOURCE_LIVE).enqueue(new Callback<ResponseBody>() {
//                /* class me.tvspark.model.WebSourceManager.AnonymousClass5 */
//
//                @Override // retrofit2.Callback
//                public final void onResponse(Call<ResponseBody> call, Response<ResponseBody> response) {
//                    try {
//                        LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((List) JSON.parseObject(response.body().string(), new TypeReference<List<WebSourceLiveData>>() {
//                            /* class me.tvspark.model.WebSourceManager.AnonymousClass5.AnonymousClass2 */
//                        }, new Feature[0]), new SaveCallback() {
//                            /* class me.tvspark.model.WebSourceManager.AnonymousClass5.AnonymousClass1 */
//
//                            @Override // org.litepal.crud.callback.SaveCallback
//                            public void onFinish(boolean z) {
//                                boolean unused = WebSourceManager.Ha = true;
//                                if (z2 || (CApplication.versionParcel != null && CApplication.versionParcel.getNeedUpdateWebsourceApkVersion() == 192)) {
//                                    SPUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SPUtils.DataKey.Ka, Boolean.TRUE);
//                                }
//                                if (z2) {
//                                    WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwwww(context, "直播");
//                                } else if (z) {
//                                    WebSourceManager.Wwwwwwwwwwwwwwwwwwwwwwww(context, "直播");
//                                } else {
//                                    LitePalUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FindMultiCallback<WebSourceLiveData>() {
//                                        /* class me.tvspark.model.WebSourceManager.AnonymousClass5.AnonymousClass1.AnonymousClass1 */
//
//                                        @Override // org.litepal.crud.callback.FindMultiCallback
//                                        public void onFinish(List<WebSourceLiveData> list) {
//                                            List unused = WebSourceManager.Hf = list;
//                                            if (WebSourceManager.Hf == null) {
//                                                EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_LIVE, "", false));
//                                            } else {
//                                                EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_LIVE, "", true));
//                                            }
//                                        }
//                                    });
//                                }
//                            }
//                        });
//                    } catch (Exception e) {
//                        e.printStackTrace();
//                        if (!z) {
//                            EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_LIVE, "", false));
//                        }
//                    }
//                    boolean unused = WebSourceManager.GV = false;
//                }
//
//                @Override // retrofit2.Callback
//                public final void onFailure(Call<ResponseBody> call, Throwable th) {
//                    boolean unused = WebSourceManager.GV = false;
//                    EventBus.getDefault().post(new ReqWebSourceEvent(CApplication.URL_WEB_SOURCE_LIVE, "", false));
//                }
//            });
//        }
//    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str) {
        AlertDialog.Builder title = new AlertDialog.Builder(context).setTitle("配置");
        title.setMessage("新升级APP后【" + str + "】已完成配置，请继续点击其他模块页面，一并更新配置，重启APP后生效").setPositiveButton("OK", (DialogInterface.OnClickListener) null).create().show();
    }

    static /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwww(Context context, String str) {
        AlertDialog.Builder title = new AlertDialog.Builder(context).setTitle("更新");
        title.setMessage("【" + str + "】配置已下载并更新完成，重启APP后新" + str + "生效").setPositiveButton("OK", (DialogInterface.OnClickListener) null).create().show();
    }



    public static boolean IIllllllll(Context context) {
        String str;
        int i;
        if (Build.VERSION.SDK_INT >= 14) {
            str = System.getProperty("http.proxyHost");
            String property = System.getProperty("http.proxyPort");
            if (property == null) {
                property = "-1";
            }
            i = Integer.parseInt(property);
        } else {
            String host = Proxy.getHost(context);
            i = Proxy.getPort(context);
            str = host;
        }
        return !TextUtils.isEmpty(str) && i != -1;
    }
}
