package com.example.whale.manager;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.example.whale.APP;
import com.example.whale.data.event.ChangeBaseUrlEvent;
import com.example.whale.data.sql.WebSourceCategoryData;
import com.example.whale.data.sql.WebSourceDownloadData;
import com.example.whale.data.sql.WebSourceIndexData;
import com.example.whale.data.sql.WebSourceLiveData;
import com.example.whale.data.sql.WebSourceSeasonData;
import com.example.whale.util.SPUtils;

import org.greenrobot.eventbus.EventBus;
import org.litepal.LitePal;
import org.litepal.crud.callback.FindCallback;
import org.litepal.crud.callback.SaveCallback;
import org.litepal.crud.callback.UpdateOrDeleteCallback;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.List;

public class WebSourceManager {

    private static WebSourceIndexData webSourceIndexData;
    private static WebSourceSeasonData webSourceSeasonData;
    private static WebSourceCategoryData webSourceCategoryData;
    private static WebSourceDownloadData webSourceDownloadData;
    private static List<WebSourceLiveData> listWebSourceLiveData;

    public static WebSourceIndexData getWebSourceIndexData() {
        if (webSourceIndexData == null || !webSourceIndexData.getWebSourceBaseUrl().equals(APP.WEB_SOURCE_URL)) {
//            Hb = LitePalUtils.Illlllllllllllllllllllllllll(CApplication.WEB_SOURCE_URL);
            webSourceIndexData = (WebSourceIndexData) LitePal.where("webSourceBaseUrl = ?", APP.WEB_SOURCE_URL).findFirst(WebSourceIndexData.class);

        }
        return webSourceIndexData;
    }

    public static void getHTTPWebSourceIndexData(Context context) {
        String data = readStringFromAssets(context, "sourceIndex.json");
//        Log.e("Data:::",data);
        List<WebSourceIndexData> list = (List) JSON.parseObject(data, new TypeReference<List<WebSourceIndexData>>() {
        });
        Log.e("size:", String.valueOf(list.size()));
        Log.e("APP.WEB_SOURCE_URL:", APP.WEB_SOURCE_URL);
        LitePal.deleteAllAsync(WebSourceIndexData.class, new String[0]).listen(new UpdateOrDeleteCallback() {
            @Override
            public void onFinish(int rowsAffected) {


                LitePal.saveAllAsync(list).listen(new SaveCallback() {
                    @Override
                    public void onFinish(boolean success) {
                        if (webSourceIndexData == null) {
                            LitePal.where("webSourceBaseUrl = ?", APP.WEB_SOURCE_URL).findFirstAsync(WebSourceIndexData.class).listen(new FindCallback<WebSourceIndexData>() {
                                @Override
                                public void onFinish(WebSourceIndexData webSourceIndexDatas) {
                                    webSourceIndexData = webSourceIndexDatas;
                                    if (webSourceIndexDatas != null) {
                                        Log.e("AAAAA:", String.valueOf(webSourceIndexDatas.getWebSourceBaseUrl()));
                                    } else {
                                        Log.e("VVVVVVVVV:", "NNNNUUUULLL");
                                    }
                                    SPUtils.editor.putString("cur_url_index", webSourceIndexDatas.getWebSourceBaseUrl());
                                    APP.WEB_SOURCE_URL = SPUtils.sp.getString("cur_url_index", "");
                                    EventBus.getDefault().post(new ChangeBaseUrlEvent(WebSourceManager.webSourceIndexData.getWebSourceBaseUrl(), WebSourceManager.webSourceIndexData.getWebSourceSiteName()));
//                    EventBus.getDefault().post(new ReqWebSourceEvent(APP.URL_WEB_SOURCE_INDEX, WebSourceManager.webSourceIndexData.getWebSourceSiteName(), true));

                                }
                            });
                        } else {
                            EventBus.getDefault().post(new ChangeBaseUrlEvent(WebSourceManager.webSourceIndexData.getWebSourceBaseUrl(), WebSourceManager.webSourceIndexData.getWebSourceSiteName()));
                        }
                    }
                });
            }
        });

    }
    public static WebSourceSeasonData getWebSourceSeasonData() {
        if (webSourceSeasonData == null || !webSourceSeasonData.getWebSourceBaseUrl().equals(APP.WEB_SOURCE_URL)) {
//            Hb = LitePalUtils.Illlllllllllllllllllllllllll(CApplication.WEB_SOURCE_URL);
            webSourceSeasonData = (WebSourceSeasonData) LitePal.where("webSourceBaseUrl = ?", APP.WEB_SOURCE_URL).findFirst(WebSourceSeasonData.class);

        }
        return webSourceSeasonData;
    }

    public static void getHTTPWebSourceSeasonData(Context context) {
        String data = readStringFromAssets(context, "sourceSeason.json");
//        Log.e("Data:::",data);
        List<WebSourceSeasonData> list = (List) JSON.parseObject(data, new TypeReference<List<WebSourceSeasonData>>() {
        });
        Log.e("size:", String.valueOf(list.size()));
        Log.e("APP.WEB_SOURCE_URL:", APP.WEB_SOURCE_URL);
        LitePal.deleteAllAsync(WebSourceSeasonData.class, new String[0]).listen(new UpdateOrDeleteCallback() {
            @Override
            public void onFinish(int rowsAffected) {


                LitePal.saveAllAsync(list).listen(new SaveCallback() {
                    @Override
                    public void onFinish(boolean success) {
                        if (webSourceSeasonData == null) {
                            LitePal.where("webSourceBaseUrl = ?", APP.WEB_SOURCE_URL).findFirstAsync(WebSourceSeasonData.class).listen(new FindCallback<WebSourceSeasonData>() {
                                @Override
                                public void onFinish(WebSourceSeasonData webSourceSeasonData) {
                                    webSourceSeasonData = webSourceSeasonData;
                                    if (webSourceSeasonData != null) {
                                        Log.e("AAAAA:", String.valueOf(webSourceSeasonData.getWebSourceBaseUrl()));
                                    } else {
                                        Log.e("VVVVVVVVV:", "NNNNUUUULLL");
                                    }
                                    SPUtils.editor.putString("cur_url_index", webSourceSeasonData.getWebSourceBaseUrl());
                                    APP.WEB_SOURCE_URL = SPUtils.sp.getString("cur_url_index", "");
                                    EventBus.getDefault().post(new ChangeBaseUrlEvent(WebSourceManager.webSourceSeasonData.getWebSourceBaseUrl(), WebSourceManager.webSourceSeasonData.getWebSourceSiteName()));
//                    EventBus.getDefault().post(new ReqWebSourceEvent(APP.URL_WEB_SOURCE_INDEX, WebSourceManager.webSourceIndexData.getWebSourceSiteName(), true));

                                }
                            });
                        } else {
                            EventBus.getDefault().post(new ChangeBaseUrlEvent(WebSourceManager.webSourceSeasonData.getWebSourceBaseUrl(), WebSourceManager.webSourceSeasonData.getWebSourceSiteName()));
                        }
                    }
                });
            }
        });

    }
    public static String readStringFromAssets(Context context, String name) {
        //通过设备管理对象 获取Asset的资源路径
        AssetManager assetManager = context.getApplicationContext().getAssets();

        InputStream inputStream = null;
        InputStreamReader isr = null;
        BufferedReader br = null;

        StringBuffer sb = new StringBuffer();
        try {
            inputStream = assetManager.open(name);
            isr = new InputStreamReader(inputStream);
            br = new BufferedReader(isr);

            sb.append(br.readLine());
            String line = null;
            while ((line = br.readLine()) != null) {
                sb.append("\n" + line);
            }

            br.close();
            isr.close();
            inputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (br != null) {
                    br.close();
                }
                if (isr != null) {
                    isr.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return sb.toString();
    }


}
