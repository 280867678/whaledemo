package me.tvspark.model.content;

import android.os.AsyncTask;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.data.bean.ParsedParcel;
import me.tvspark.data.bean.ResourceParcel;
import me.tvspark.data.sql.WebSourceDownloadData;
import me.tvspark.model.WebSourceManager;
import me.tvspark.model.analyzeRule.AnalyzeElement;
import me.tvspark.utils.HtmlSnifferUtils;
import okhttp3.ResponseBody;
import org.jsoup.Jsoup;
import org.jsoup.select.Elements;
import org.litepal.crud.callback.FindCallback;

/* loaded from: classes.dex */
public class AnalyzeDownload extends AsyncTask<Void, Void, ParsedParcel> {
    private ResponseBody HB;
    private OnPostExecuteCallBack HC;
    private WebSourceDownloadData HD;
    private int HE;
    private boolean HF;
    private String html;

    /* loaded from: classes.dex */
    public interface OnPostExecuteCallBack {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<ResourceParcel> list, String str);
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ ParsedParcel doInBackground(Void[] voidArr) {
        return dA();
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onPostExecute(ParsedParcel parsedParcel) {
        ParsedParcel parsedParcel2 = parsedParcel;
        super.onPostExecute(parsedParcel2);
        if (this.HC != null) {
            OnPostExecuteCallBack onPostExecuteCallBack = this.HC;
            parsedParcel2.isSuccess();
            onPostExecuteCallBack.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((List) parsedParcel2.getObj(), this.html);
        }
    }

    public AnalyzeDownload(ResponseBody responseBody, int i, boolean z, OnPostExecuteCallBack onPostExecuteCallBack) {
        this.HB = null;
        this.html = "";
        this.HB = responseBody;
        this.HC = onPostExecuteCallBack;
        this.HD = WebSourceManager.dj();
        this.HE = i;
        this.HF = z;
    }

    public AnalyzeDownload(String str, OnPostExecuteCallBack onPostExecuteCallBack) {
        this.HB = null;
        this.html = "";
        this.html = str;
        this.HC = onPostExecuteCallBack;
        this.HD = WebSourceManager.dj();
        this.HE = 0;
        this.HF = false;
    }

    private ParsedParcel dA() {
        final ArrayList arrayList = new ArrayList();
        ParsedParcel parsedParcel = new ParsedParcel();
        if ((TextUtils.isEmpty(this.html) && this.HB == null) || this.HD == null) {
            parsedParcel.setSuccess(false);
            parsedParcel.setObj(arrayList);
        } else {
            try {
                if (this.HB != null) {
                    if (this.HD.getCharset().toLowerCase().equals("gb2312")) {
                        this.html = new String(this.HB.bytes(), "gb2312");
                    } else {
                        this.html = this.HB.string();
                    }
                }
                Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = AnalyzeElement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Jsoup.IIlllllllll(this.html), this.HD.getRuleList());
                if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size() > 0) {
                    for (int i = 0; i < Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size(); i++) {
                        if (this.HE == 0) {
                            if (this.HF) {
                                if (i < this.HD.getSkipCountSearch()) {
                                }
                            } else if (i < this.HD.getSkipCountIndex()) {
                            }
                        }
                        final ResourceParcel resourceParcel = new ResourceParcel();
                        final AnalyzeElement analyzeElement = new AnalyzeElement(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i));
                        resourceParcel.setTitle(analyzeElement.Kkkkkkkkkkkkkk(this.HD.getRuleTitle()));
                        HtmlSnifferUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resourceParcel.getTitle(), new FindCallback<Boolean>() { // from class: me.tvspark.model.content.AnalyzeDownload.1
                            @Override // org.litepal.crud.callback.FindCallback
                            public /* synthetic */ void onFinish(Boolean bool) {
                                if (bool.booleanValue()) {
                                    return;
                                }
                                resourceParcel.setScore(analyzeElement.Kkkkkkkkkkkkkk(AnalyzeDownload.this.HD.getRuleScore()));
                                ResourceParcel resourceParcel2 = resourceParcel;
                                resourceParcel2.setLink(AnalyzeDownload.this.HD.getIndexLinkPrefix() + analyzeElement.Kkkkkkkkkkkkkk(AnalyzeDownload.this.HD.getRuleLink()));
                                ResourceParcel resourceParcel3 = resourceParcel;
                                resourceParcel3.setCoverUrl(HtmlSnifferUtils.Kkkkk(AnalyzeDownload.this.HD.getIndexCoverPrefix() + analyzeElement.Kkkkkkkkkkkkkk(AnalyzeDownload.this.HD.getRuleCover())));
                                resourceParcel.setTag(analyzeElement.Kkkkkkkkkkkkkk(AnalyzeDownload.this.HD.getRuleTag()));
                                resourceParcel.setDesc(analyzeElement.Kkkkkkkkkkkkkk(AnalyzeDownload.this.HD.getRuleDesc()).replace(resourceParcel.getTag(), ""));
                                arrayList.add(resourceParcel);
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
