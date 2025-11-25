package me.tvspark.model.content;

import android.os.AsyncTask;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.data.bean.ParsedParcel;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.data.sql.WebSourceCategoryData;
import me.tvspark.model.WebSourceManager;
import me.tvspark.model.analyzeRule.AnalyzeElement;
import me.tvspark.utils.HtmlSnifferUtils;
import org.jsoup.Jsoup;
import org.jsoup.select.Elements;
import org.litepal.crud.callback.FindCallback;

/* loaded from: classes.dex */
public class AnalyzeCategory extends AsyncTask<Void, Void, ParsedParcel> {
    private OnPostExecuteCallBack Hu;
    private WebSourceCategoryData Hv = WebSourceManager.di();
    private int Hw;
    private String html;

    /* loaded from: classes.dex */
    public interface OnPostExecuteCallBack {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<VideoParcel> list, String str);
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ ParsedParcel doInBackground(Void[] voidArr) {
        return dA();
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onPostExecute(ParsedParcel parsedParcel) {
        ParsedParcel parsedParcel2 = parsedParcel;
        super.onPostExecute(parsedParcel2);
        if (this.Hu != null) {
            OnPostExecuteCallBack onPostExecuteCallBack = this.Hu;
            parsedParcel2.isSuccess();
            onPostExecuteCallBack.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((List) parsedParcel2.getObj(), this.html);
        }
    }

    public AnalyzeCategory(String str, int i, OnPostExecuteCallBack onPostExecuteCallBack) {
        this.html = str;
        this.Hu = onPostExecuteCallBack;
        this.Hw = i;
    }

    private ParsedParcel dA() {
        final ArrayList arrayList = new ArrayList();
        ParsedParcel parsedParcel = new ParsedParcel();
        if (TextUtils.isEmpty(this.html) || this.Hv == null) {
            parsedParcel.setSuccess(false);
            parsedParcel.setObj(arrayList);
        } else {
            try {
                Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = AnalyzeElement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Jsoup.IIlllllllll(this.html), this.Hv.getRuleVideoList());
                if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size() > 0) {
                    for (int i = 0; i < Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size(); i++) {
                        final VideoParcel videoParcel = new VideoParcel();
                        final AnalyzeElement analyzeElement = new AnalyzeElement(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i));
                        videoParcel.setTitle(analyzeElement.Kkkkkkkkkkkkkk(this.Hv.getRuleVideoTitle()));
                        HtmlSnifferUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoParcel.getTitle(), new FindCallback<Boolean>() { // from class: me.tvspark.model.content.AnalyzeCategory.1
                            @Override // org.litepal.crud.callback.FindCallback
                            public /* synthetic */ void onFinish(Boolean bool) {
                                if (bool.booleanValue()) {
                                    return;
                                }
                                VideoParcel videoParcel2 = videoParcel;
                                videoParcel2.setLink(AnalyzeCategory.this.Hv.getVideoLinkPrefix() + analyzeElement.Kkkkkkkkkkkkkk(AnalyzeCategory.this.Hv.getRuleVideoLink()));
                                VideoParcel videoParcel3 = videoParcel;
                                videoParcel3.setCoverUrl(HtmlSnifferUtils.Kkkkk(AnalyzeCategory.this.Hv.getVideoCoverPrefix() + analyzeElement.Kkkkkkkkkkkkkk(AnalyzeCategory.this.Hv.getRuleVideoCover())));
                                videoParcel.setNumber(analyzeElement.Kkkkkkkkkkkkkk(AnalyzeCategory.this.Hv.getRuleVideoNumber()));
                                videoParcel.setActor(analyzeElement.Kkkkkkkkkkkkkk(AnalyzeCategory.this.Hv.getRuleVideoActor()));
                                videoParcel.setVideoType(AnalyzeCategory.this.Hw);
                                if (TextUtils.isEmpty(videoParcel.getActor()) && videoParcel.getNumber() != null) {
                                    videoParcel.setActor(videoParcel.getNumber());
                                }
                                switch (AnalyzeCategory.this.Hw) {
                                    case 1:
                                        videoParcel.setType("电影");
                                        break;
                                    case 2:
                                        videoParcel.setType("电视剧");
                                        break;
                                    case 3:
                                        videoParcel.setType("综艺");
                                        break;
                                    case 4:
                                        videoParcel.setType("动漫");
                                        break;
                                    default:
                                        videoParcel.setType("电视剧");
                                        break;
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
