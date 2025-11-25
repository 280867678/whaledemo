package me.tvspark.model.content;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.data.bean.LiveParcel;
import me.tvspark.data.bean.ParsedParcel;
import me.tvspark.data.sql.WebSourceLiveData;
import me.tvspark.model.analyzeRule.AnalyzeElement;
import okhttp3.ResponseBody;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import retrofit2.Response;

/* loaded from: classes.dex */
public class AnalyzeLive extends AsyncTask<Void, Void, ParsedParcel> {
    private OnPostExecuteCallBack HQ;
    private String HR;
    private WebSourceLiveData HS;
    private Context context;
    private Response<ResponseBody> response;

    /* loaded from: classes.dex */
    public interface OnPostExecuteCallBack {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, List<LiveParcel> list, String str);
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ ParsedParcel doInBackground(Void[] voidArr) {
        return dA();
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onPostExecute(ParsedParcel parsedParcel) {
        ParsedParcel parsedParcel2 = parsedParcel;
        super.onPostExecute(parsedParcel2);
        if (this.HQ != null) {
            this.HQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parsedParcel2.isSuccess(), (List) parsedParcel2.getObj(), this.HR);
        }
    }

    public AnalyzeLive(Context context, WebSourceLiveData webSourceLiveData, String str, Response<ResponseBody> response, OnPostExecuteCallBack onPostExecuteCallBack) {
        this.response = response;
        this.HS = webSourceLiveData;
        this.context = context;
        this.HQ = onPostExecuteCallBack;
        this.HR = str;
    }

    private ParsedParcel dA() {
        String string = "";
        ArrayList arrayList = new ArrayList();
        ParsedParcel parsedParcel = new ParsedParcel();
        try {
            if (!TextUtils.isEmpty(this.HS.getChartsetName())) {
                string = new String(this.response.body().bytes(), this.HS.getChartsetName());
            } else {
                string = this.response.body().string();
            }
        } catch (Exception e) {
            e.printStackTrace();
            parsedParcel.setSuccess(false);
            parsedParcel.setObj(arrayList);
        }
        if (!TextUtils.isEmpty(string) && this.HS != null) {
            Document IIlllllllll = Jsoup.parse(string);
            if (this.HS.isAllGeted()) {
                Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = AnalyzeElement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IIlllllllll, this.HS.getRuleChannelList());
                if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size() > 0) {
                    for (int i = 0; i < Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size(); i++) {
                        AnalyzeElement analyzeElement = new AnalyzeElement(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i));
                        Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = AnalyzeElement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i), this.HS.getRuleChildList());
                        if (!Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.isEmpty()) {
                            ArrayList arrayList2 = new ArrayList();
                            for (int i2 = 0; i2 < Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.size(); i2++) {
                                AnalyzeElement analyzeElement2 = new AnalyzeElement(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.get(i2));
                                LiveParcel liveParcel = new LiveParcel();
                                liveParcel.setChanelName(analyzeElement2.Kkkkkkkkkkkkkk(this.HS.getRuleChildName()));
                                liveParcel.setChanelUrl(this.HS.getChannelUrlPrefix() + analyzeElement2.Kkkkkkkkkkkkkk(this.HS.getRuleChildUrl()));
                                if (liveParcel.getChanelUrl().contains(".html")) {
                                    arrayList2.add(liveParcel);
                                }
                            }
                            if (!arrayList2.isEmpty()) {
                                LiveParcel liveParcel2 = new LiveParcel();
                                if (TextUtils.isEmpty(this.HS.getRuleChannelName())) {
                                    liveParcel2.setChanelName("线路" + (i + 1));
                                } else {
                                    liveParcel2.setChanelName(analyzeElement.Kkkkkkkkkkkkkk(this.HS.getRuleChannelName()));
                                }
                                liveParcel2.setChanelUrl(analyzeElement.Kkkkkkkkkkkkkk(this.HS.getRuleChannelUrl()));
                                liveParcel2.setEpisodeList(arrayList2);
                                arrayList.add(liveParcel2);
                            }
                        }
                    }
                }
            } else {
                Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww3 = AnalyzeElement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IIlllllllll, this.HS.getRuleChannelList());
                if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww3.size() > 0) {
                    for (int i3 = 0; i3 < Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww3.size(); i3++) {
                        LiveParcel liveParcel3 = new LiveParcel();
                        AnalyzeElement analyzeElement3 = new AnalyzeElement(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww3.get(i3));
                        liveParcel3.setChanelUrl(this.HS.getChannelUrlPrefix() + analyzeElement3.Kkkkkkkkkkkkkk(this.HS.getRuleChannelUrl()));
                        if (TextUtils.isEmpty(this.HS.getRuleChannelName())) {
                            liveParcel3.setChanelName("线路" + (i3 + 1));
                        } else {
                            liveParcel3.setChanelName(analyzeElement3.Kkkkkkkkkkkkkk(this.HS.getRuleChannelName()).replace("IPTV", ""));
                        }
                        arrayList.add(liveParcel3);
                    }
                }
            }
            parsedParcel.setSuccess(true);
            parsedParcel.setObj(arrayList);
            return parsedParcel;
        }
        parsedParcel.setSuccess(false);
        parsedParcel.setObj(arrayList);
        return parsedParcel;
    }
}
