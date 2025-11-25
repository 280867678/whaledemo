package me.tvspark.model.content;

import android.os.AsyncTask;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.data.bean.ParsedParcel;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.data.sql.WebSourceIndexData;
import me.tvspark.model.analyzeRule.AnalyzeElement;
import me.tvspark.utils.HtmlSnifferUtils;
import me.tvspark.utils.LitePalUtils;
import org.jsoup.Jsoup;
import org.jsoup.select.Elements;
import org.litepal.crud.callback.FindCallback;

/* loaded from: classes.dex */
public class AnalyzeSearch extends AsyncTask<Void, Void, ParsedParcel> {
    private WebSourceIndexData HK;
    private OnPostExecuteCallBack HT;
    private String baseUrl;
    private String html;

    /* loaded from: classes.dex */
    public interface OnPostExecuteCallBack {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list);
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ ParsedParcel doInBackground(Void[] voidArr) {
        return dA();
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onPostExecute(ParsedParcel parsedParcel) {
        ParsedParcel parsedParcel2 = parsedParcel;
        super.onPostExecute(parsedParcel2);
        if (this.HT != null) {
            OnPostExecuteCallBack onPostExecuteCallBack = this.HT;
            parsedParcel2.isSuccess();
            onPostExecuteCallBack.Wwwwwwwwwwwwwwwwwwwwwwwwwww((List) parsedParcel2.getObj());
        }
    }

    public AnalyzeSearch(String str, String str2, OnPostExecuteCallBack onPostExecuteCallBack) {
        this.html = str2;
        this.baseUrl = str;
        this.HT = onPostExecuteCallBack;
    }

    private ParsedParcel dA() {
        final ArrayList arrayList = new ArrayList();
        ParsedParcel parsedParcel = new ParsedParcel();
        this.HK = LitePalUtils.Illlllllllllllllllllllllllll(this.baseUrl);
        if (TextUtils.isEmpty(this.html) || this.HK == null) {
            parsedParcel.setSuccess(false);
            parsedParcel.setObj(arrayList);
        } else {
            try {
                Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = AnalyzeElement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Jsoup.IIlllllllll(this.html), this.HK.getRuleSearchList());
                if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size() > 0) {
                    for (int i = 0; i < Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size(); i++) {
                        final VideoParcel videoParcel = new VideoParcel();
                        final AnalyzeElement analyzeElement = new AnalyzeElement(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i));
                        videoParcel.setTitle(analyzeElement.Kkkkkkkkkkkkkk(this.HK.getRuleSearchTitle()));
                        HtmlSnifferUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoParcel.getTitle(), new FindCallback<Boolean>() { // from class: me.tvspark.model.content.AnalyzeSearch.1
                            @Override // org.litepal.crud.callback.FindCallback
                            public /* synthetic */ void onFinish(Boolean bool) {
                                if (bool.booleanValue()) {
                                    return;
                                }
                                VideoParcel videoParcel2 = videoParcel;
                                videoParcel2.setLink(AnalyzeSearch.this.HK.getSearchLinkPrefix() + analyzeElement.Kkkkkkkkkkkkkk(AnalyzeSearch.this.HK.getRuleSearchLink()));
                                VideoParcel videoParcel3 = videoParcel;
                                videoParcel3.setCoverUrl(HtmlSnifferUtils.Kkkkk(AnalyzeSearch.this.HK.getSearchCoverPrefix() + analyzeElement.Kkkkkkkkkkkkkk(AnalyzeSearch.this.HK.getRuleSearchCover())));
                                videoParcel.setNumber(analyzeElement.Kkkkkkkkkkkkkk(AnalyzeSearch.this.HK.getRuleSearchNumber()));
                                videoParcel.setActor(analyzeElement.Kkkkkkkkkkkkkk(AnalyzeSearch.this.HK.getRuleSearchActor()));
                                videoParcel.setVideoType(2);
                                videoParcel.setType("");
                                if (TextUtils.isEmpty(videoParcel.getActor()) && videoParcel.getNumber() != null) {
                                    videoParcel.setActor(videoParcel.getNumber());
                                }
                                arrayList.add(videoParcel);
                            }
                        });
                    }
                }
                parsedParcel.setSuccess(true);
                parsedParcel.setObj(arrayList);
            } catch (Exception e) {
                e.printStackTrace();
                parsedParcel.setSuccess(false);
                parsedParcel.setObj(arrayList);
            }
        }
        return parsedParcel;
    }
}
