package me.tvspark.model.content;

import android.os.AsyncTask;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import me.tvspark.data.bean.IndexParcel;
import me.tvspark.data.bean.ParsedParcel;
import me.tvspark.data.bean.VideoParcel;
import me.tvspark.data.sql.WebSourceIndexData;
import me.tvspark.model.WebSourceManager;
import me.tvspark.model.analyzeRule.AnalyzeElement;
import me.tvspark.utils.HtmlSnifferUtils;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.litepal.crud.callback.FindCallback;

/* loaded from: classes.dex */
public class AnalyzeIndex extends AsyncTask<Void, Void, ParsedParcel> {
    private OnPostExecuteCallBack HJ;
    private WebSourceIndexData HK = WebSourceManager.dg();
    private String html;

    /* loaded from: classes.dex */
    public interface OnPostExecuteCallBack {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, List<IndexParcel> list, String str);
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ ParsedParcel doInBackground(Void[] voidArr) {
        return dA();
    }

    @Override // android.os.AsyncTask
    protected /* synthetic */ void onPostExecute(ParsedParcel parsedParcel) {
        ParsedParcel parsedParcel2 = parsedParcel;
        super.onPostExecute(parsedParcel2);
        if (this.HJ != null) {
            this.HJ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parsedParcel2.isSuccess(), (List) parsedParcel2.getObj(), this.html);
        }
    }

    public AnalyzeIndex(String str, OnPostExecuteCallBack onPostExecuteCallBack) {
        this.html = str;
        this.HJ = onPostExecuteCallBack;
    }

    private ParsedParcel dA() {
        int i;
        int[] iArr;
        ArrayList arrayList = new ArrayList();
        ParsedParcel parsedParcel = new ParsedParcel();
        if (TextUtils.isEmpty(this.html) || this.HK == null) {
            parsedParcel.setSuccess(false);
            parsedParcel.setObj(arrayList);
        } else {
            try {
                Document IIlllllllll = Jsoup.IIlllllllll(this.html);
                Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = AnalyzeElement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IIlllllllll, this.HK.getRuleIndexBannerList());
                final ArrayList arrayList2 = new ArrayList();
                IndexParcel indexParcel = new IndexParcel();
                if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size() > 0) {
                    for (int i2 = 0; i2 < Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.size(); i2++) {
                        final VideoParcel videoParcel = new VideoParcel();
                        final AnalyzeElement analyzeElement = new AnalyzeElement(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.get(i2));
                        videoParcel.setTitle(analyzeElement.Kkkkkkkkkkkkkk(this.HK.getRuleIndexBannerTitle()));
                        HtmlSnifferUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoParcel.getTitle(), new FindCallback<Boolean>() { // from class: me.tvspark.model.content.AnalyzeIndex.1
                            @Override // org.litepal.crud.callback.FindCallback
                            public /* synthetic */ void onFinish(Boolean bool) {
                                if (bool.booleanValue()) {
                                    return;
                                }
                                VideoParcel videoParcel2 = videoParcel;
                                videoParcel2.setLink(AnalyzeIndex.this.HK.getIndexBannerLinkPrefix() + analyzeElement.Kkkkkkkkkkkkkk(AnalyzeIndex.this.HK.getRuleIndexBannerLink()));
                                videoParcel.setVideoType(AnalyzeIndex.this.HK.getIndexBannerVideoTypeId());
                                VideoParcel videoParcel3 = videoParcel;
                                videoParcel3.setCoverUrl(HtmlSnifferUtils.Kkkkk(AnalyzeIndex.this.HK.getIndexBannerCoverPrefix() + analyzeElement.Kkkkkkkkkkkkkk(AnalyzeIndex.this.HK.getRuleIndexBannerCover())));
                                if (TextUtils.isEmpty(videoParcel.getCoverUrl())) {
                                    return;
                                }
                                arrayList2.add(videoParcel);
                            }
                        });
                    }
                }
                indexParcel.setType(-1);
                indexParcel.setVideoList(arrayList2);
                arrayList.add(indexParcel);
                String[] strArr = {this.HK.getRuleIndex1List(), this.HK.getRuleIndex2List(), this.HK.getRuleIndex3List(), this.HK.getRuleIndex4List()};
                int[] iArr2 = {this.HK.getIndex1VideoTypeId(), this.HK.getIndex2VideoTypeId(), this.HK.getIndex3VideoTypeId(), this.HK.getIndex4VideoTypeId()};
                final int i3 = 0;
                for (int i4 = 4; i3 < i4; i4 = 4) {
                    if (!TextUtils.isEmpty(strArr[i3])) {
                        Elements Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = AnalyzeElement.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IIlllllllll, strArr[i3]);
                        if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.size() > 0) {
                            ArrayList arrayList3 = new ArrayList();
                            IndexParcel indexParcel2 = new IndexParcel();
                            int i5 = 0;
                            while (i5 < Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.size()) {
                                final VideoParcel videoParcel2 = new VideoParcel();
                                final AnalyzeElement analyzeElement2 = new AnalyzeElement(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2.get(i5));
                                videoParcel2.setTitle(analyzeElement2.Kkkkkkkkkkkkkk(this.HK.getRuleIndexOtherTitle()));
                                final ArrayList arrayList4 = arrayList3;
                                Elements elements = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2;
                                final int[] iArr3 = iArr2;
                                HtmlSnifferUtils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(videoParcel2.getTitle(), new FindCallback<Boolean>() { // from class: me.tvspark.model.content.AnalyzeIndex.2
                                    @Override // org.litepal.crud.callback.FindCallback
                                    public /* synthetic */ void onFinish(Boolean bool) {
                                        if (bool.booleanValue()) {
                                            return;
                                        }
                                        VideoParcel videoParcel3 = videoParcel2;
                                        videoParcel3.setLink(AnalyzeIndex.this.HK.getIndexOtherLinkPrefix() + analyzeElement2.Kkkkkkkkkkkkkk(AnalyzeIndex.this.HK.getRuleIndexOtherLink()));
                                        videoParcel2.setVideoType(iArr3[i3]);
                                        VideoParcel videoParcel4 = videoParcel2;
                                        videoParcel4.setCoverUrl(HtmlSnifferUtils.Kkkkk(AnalyzeIndex.this.HK.getIndexOtherCoverPrefix() + analyzeElement2.Kkkkkkkkkkkkkk(AnalyzeIndex.this.HK.getRuleIndexOtherCover())));
                                        videoParcel2.setNumber(analyzeElement2.Kkkkkkkkkkkkkk(AnalyzeIndex.this.HK.getRuleIndexOtherNumber()));
                                        videoParcel2.setType(analyzeElement2.Kkkkkkkkkkkkkk(AnalyzeIndex.this.HK.getRuleIndexOtherType()));
                                        videoParcel2.setActor(analyzeElement2.Kkkkkkkkkkkkkk(AnalyzeIndex.this.HK.getRuleIndexOtherActor()));
                                        if (TextUtils.isEmpty(videoParcel2.getActor()) && videoParcel2.getNumber() != null) {
                                            videoParcel2.setActor(videoParcel2.getNumber());
                                        }
                                        arrayList4.add(videoParcel2);
                                    }
                                });
                                i5++;
                                Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = elements;
                                indexParcel2 = indexParcel2;
                                i3 = i3;
                                arrayList3 = arrayList4;
                                iArr2 = iArr2;
                            }
                            IndexParcel indexParcel3 = indexParcel2;
                            ArrayList arrayList5 = arrayList3;
                            i = i3;
                            iArr = iArr2;
                            switch (iArr[i]) {
                                case 1:
                                    indexParcel3.setColumnTitle("电影热映");
                                    indexParcel3.setMoreIcon(IndexParcel.TYPE_ARRAY_ICON[1]);
                                    indexParcel3.setMoreTitle(IndexParcel.TYPE_ARRAY_MORE[1]);
                                    break;
                                case 2:
                                    indexParcel3.setColumnTitle("热播剧集");
                                    indexParcel3.setMoreIcon(IndexParcel.TYPE_ARRAY_ICON[0]);
                                    indexParcel3.setMoreTitle(IndexParcel.TYPE_ARRAY_MORE[0]);
                                    break;
                                case 3:
                                    indexParcel3.setColumnTitle("精彩综艺");
                                    indexParcel3.setMoreIcon(IndexParcel.TYPE_ARRAY_ICON[2]);
                                    indexParcel3.setMoreTitle(IndexParcel.TYPE_ARRAY_MORE[2]);
                                    break;
                                case 4:
                                    indexParcel3.setColumnTitle("人气动漫");
                                    indexParcel3.setMoreIcon(IndexParcel.TYPE_ARRAY_ICON[3]);
                                    indexParcel3.setMoreTitle(IndexParcel.TYPE_ARRAY_MORE[3]);
                            }
                            indexParcel3.setType(iArr[i]);
                            indexParcel3.setVideoList(arrayList5);
                            arrayList.add(indexParcel3);
                            i3 = i + 1;
                            iArr2 = iArr;
                        }
                    }
                    i = i3;
                    iArr = iArr2;
                    i3 = i + 1;
                    iArr2 = iArr;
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
