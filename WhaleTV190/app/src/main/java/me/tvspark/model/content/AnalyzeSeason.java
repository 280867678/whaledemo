package me.tvspark.model.content;

import android.os.AsyncTask;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import me.tvspark.data.bean.ChanelParcel;
import me.tvspark.data.bean.EpisodeParcel;
import me.tvspark.data.bean.GenreParcel;
import me.tvspark.data.bean.ParsedParcel;
import me.tvspark.data.bean.VideoDetailParcel;
import me.tvspark.data.sql.WebSourceSeasonData;
import me.tvspark.model.analyzeRule.AnalyzeElement;
import me.tvspark.utils.FormatWebText;
import me.tvspark.utils.HtmlSnifferUtils;
import me.tvspark.R;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

/* loaded from: classes.dex */
public class AnalyzeSeason extends AsyncTask<Void, Void, ParsedParcel> {
    private WebSourceSeasonData HV;
    private OnPostExecuteCallBack HW;
    private String html;

    /* loaded from: classes.dex */
    public interface OnPostExecuteCallBack {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, VideoDetailParcel videoDetailParcel);
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ ParsedParcel doInBackground(Void[] voidArr) {
        return dA();
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onPostExecute(ParsedParcel parsedParcel) {
        ParsedParcel parsedParcel2 = parsedParcel;
        super.onPostExecute(parsedParcel2);
        if (this.HW != null) {
            this.HW.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parsedParcel2.isSuccess(), (VideoDetailParcel) parsedParcel2.getObj());
        }
    }

    public AnalyzeSeason(String str, WebSourceSeasonData webSourceSeasonData, OnPostExecuteCallBack onPostExecuteCallBack) {
        this.html = str;
        this.HW = onPostExecuteCallBack;
        this.HV = webSourceSeasonData;
    }

    private ParsedParcel dA() {
        VideoDetailParcel videoDetailParcel = new VideoDetailParcel();
        ParsedParcel parsedParcel = new ParsedParcel();
        try {
        } catch (Exception e) {
            e.printStackTrace();
            parsedParcel.setSuccess(false);
            parsedParcel.setObj(videoDetailParcel);
        }
        if (!TextUtils.isEmpty(this.html) && this.HV != null) {
            Document IIlllllllll = Jsoup.IIlllllllll(this.html);
            AnalyzeElement analyzeElement = new AnalyzeElement(IIlllllllll);
            videoDetailParcel.setCoverUrl(HtmlSnifferUtils.Kkkkk(this.HV.getRuleSeasonCoverPrefix() + analyzeElement.Kkkkkkkkkkkkkk(this.HV.getRuleSeasonCover())));
            videoDetailParcel.setTitle(analyzeElement.Kkkkkkkkkkkkkk(this.HV.getRuleSeasonTitle()));
            Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = AnalyzeElement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IIlllllllll, this.HV.getRuleSeasonInfoList());
            ArrayList arrayList = new ArrayList();
            Iterator<Element> it = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().text().trim());
            }
            videoDetailParcel.setTvsList(arrayList);
            videoDetailParcel.setDesc(analyzeElement.Kkkkkkkkkkkkkk(this.HV.getRuleSeasonDesc()));
            Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = AnalyzeElement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IIlllllllll, this.HV.getRuleChannelList());
            ArrayList arrayList2 = new ArrayList();
            if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.size() > 0) {
                for (int i = 0; i < Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.size(); i++) {
                    ChanelParcel chanelParcel = new ChanelParcel();
                    if (i == 0) {
                        chanelParcel.setChanel("在线");
                    } else {
                        chanelParcel.setChanel("备用".concat(String.valueOf(i)));
                    }
                    Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww3 = AnalyzeElement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.get(i), this.HV.getRuleEpisodeList());
                    ArrayList arrayList3 = new ArrayList();
                    if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww3.size() > 0) {
                        Iterator<Element> it2 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww3.iterator();
                        while (it2.hasNext()) {
                            AnalyzeElement analyzeElement2 = new AnalyzeElement(it2.next());
                            EpisodeParcel episodeParcel = new EpisodeParcel();
                            episodeParcel.setLink(this.HV.getRuleEpisodeLinkPrefix() + analyzeElement2.Kkkkkkkkkkkkkk(this.HV.getRuleEpisodeLink()));
                            episodeParcel.setCount(FormatWebText.Wwwwwwwwwwwwwwwwwwwwwww(videoDetailParcel.getTitle(), analyzeElement2.Kkkkkkkkkkkkkk(this.HV.getRuleEpisodeName())));
                            arrayList3.add(episodeParcel);
                        }
                    }
                    if (this.HV.isEpisoeListReverse()) {
                        Collections.reverse(arrayList3);
                    }
                    chanelParcel.setEpisodeList(arrayList3);
                    chanelParcel.setIcon(R.mipmap.ic_baiduyun);
                    arrayList2.add(chanelParcel);
                }
            }
            videoDetailParcel.setChanelList(arrayList2);
            Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww4 = AnalyzeElement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IIlllllllll, this.HV.getRuleDownloadList());
            ArrayList arrayList4 = new ArrayList();
            if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww4.size() > 0) {
                Iterator<Element> it3 = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww4.iterator();
                while (it3.hasNext()) {
                    AnalyzeElement analyzeElement3 = new AnalyzeElement(it3.next());
                    GenreParcel genreParcel = new GenreParcel();
                    genreParcel.setName(analyzeElement3.Kkkkkkkkkkkkkk(this.HV.getRuleDownloadName()));
                    genreParcel.setLink(this.HV.getRuleDownloadLinkPrefix() + analyzeElement3.Kkkkkkkkkkkkkk(this.HV.getRuleDownloadLink()));
                    arrayList4.add(genreParcel);
                }
            }
            videoDetailParcel.setDownloadList(arrayList4);
            parsedParcel.setSuccess(true);
            parsedParcel.setObj(videoDetailParcel);
            return parsedParcel;
        }
        parsedParcel.setSuccess(false);
        parsedParcel.setObj(videoDetailParcel);
        return parsedParcel;
    }
}
