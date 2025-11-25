package me.tvspark.utils.sniffer;

import com.alibaba.fastjson.JSON;
import com.tencent.sonic.sdk.SonicSessionConnection;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.UUID;
import me.tvspark.utils.sniffer.HttpRequestUtil;
import me.tvspark.utils.wrapper.dialog.GoWebUrl;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes.dex */
public class VideoSniffer {
    private SortedMap<String, VideoInfo> KF;
    private int KG = 10;
    private List<Thread> KH = new ArrayList();
    public boolean Uuuu = false;

    public VideoSniffer(SortedMap<String, VideoInfo> sortedMap) {
        this.KF = sortedMap;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class WorkerThread extends Thread {
        private SortedMap<String, VideoInfo> KF;
        private int KI = 2;

        WorkerThread(SortedMap<String, VideoInfo> sortedMap) {
            this.KF = sortedMap;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            StringBuilder sb = new StringBuilder("thread (");
            sb.append(Thread.currentThread().getId());
            sb.append(") :start");
            while (VideoSniffer.this.Uuuu) {
                try {
                    DetectedVideoInfo take = GoWebUrl.NG.take();
                    int i = 0;
                    while (!Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(take, i) && (i = i + 1) < this.KI) {
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                    StringBuilder sb2 = new StringBuilder("thread (");
                    sb2.append(Thread.currentThread().getId());
                    sb2.append(") :Interrupted");
                    return;
                }
            }
            StringBuilder sb3 = new StringBuilder("thread (");
            sb3.append(Thread.currentThread().getId());
            sb3.append(") :exited");
        }

        private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DetectedVideoInfo detectedVideoInfo, int i) {
            String str;
            String str2 = detectedVideoInfo.url;
            String str3 = detectedVideoInfo.Kj;
            String str4 = detectedVideoInfo.Kl;
            VideoInfo videoInfo = new VideoInfo();
            videoInfo.url = str2;
            try {
                if (!str2.contains(".js") && !str2.contains(".css") && !str2.contains(".ico") && !str2.contains(".png") && !str2.contains(".jpg") && !str2.contains(".txt") && !str2.contains(".woff") && !str2.contains(".asp") && !str2.contains(".ttf") && !str2.contains(".xml") && !str2.contains(ShareConstants.PATCH_SUFFIX) && !str2.contains("changyan.sohu.com") && !str2.contains(".ts") && !str2.contains(".shtml") && !str2.contains(".html")) {
                    HttpRequestUtil.HeadRequestResponse Illllllllllllllllllll = HttpRequestUtil.Illllllllllllllllllll(str2);
                    str = Illllllllllllllllllll.Ko;
                    try {
                        videoInfo.Illllllllllllll(str);
                        detectedVideoInfo.url = str;
                        Map<String, List<String>> map = Illllllllllllllllllll.Kp;
                        if (map != null && map.containsKey(SonicSessionConnection.HTTP_HEAD_FIELD_CONTENT_TYPE)) {
                            StringBuilder sb = new StringBuilder("Content-Type:");
                            sb.append(map.get(SonicSessionConnection.HTTP_HEAD_FIELD_CONTENT_TYPE).toString());
                            sb.append(" taskUrl=");
                            sb.append(str);
                            VideoFormat Wwwwwwwwwwwwwwwwwwwww = VideoFormatUtil.Wwwwwwwwwwwwwwwwwwwww(str, map.get(SonicSessionConnection.HTTP_HEAD_FIELD_CONTENT_TYPE).toString());
                            if (Wwwwwwwwwwwwwwwwwwwww == null) {
                                EventBus.fg().Wwww(videoInfo);
                                return true;
                            }
                            if ("m3u8".equals(Wwwwwwwwwwwwwwwwwwwww.name)) {
                                double Illlllllllllllllllll = M3U8Util.Illlllllllllllllllll(str);
                                if (Illlllllllllllllllll <= 0.0d) {
                                    EventBus.fg().Wwww(videoInfo);
                                    return true;
                                }
                                videoInfo.KA = Illlllllllllllllllll;
                            } else {
                                long j = 0;
                                JSON.toJSONString(map);
                                if (map.containsKey(SonicSessionConnection.HTTP_HEAD_FIELD_CONTENT_LENGTH) && map.get(SonicSessionConnection.HTTP_HEAD_FIELD_CONTENT_LENGTH).size() > 0) {
                                    try {
                                        j = Long.parseLong(map.get(SonicSessionConnection.HTTP_HEAD_FIELD_CONTENT_LENGTH).get(0));
                                    } catch (NumberFormatException e) {
                                        e.printStackTrace();
                                    }
                                }
                                videoInfo.size = j;
                            }
                            videoInfo.url = str;
                            videoInfo.KB = true;
                            videoInfo.IV = UUID.randomUUID().toString().replaceAll("-", "");
                            videoInfo.Kz = Wwwwwwwwwwwwwwwwwwwww;
                            videoInfo.Kl = str4;
                            videoInfo.Kj = str3;
                            this.KF.put(str, videoInfo);
                            EventBus.fg().Wwww(videoInfo);
                            return true;
                        }
                        StringBuilder sb2 = new StringBuilder("fail 未找到Content-Type:");
                        sb2.append(JSON.toJSONString(map));
                        sb2.append(" taskUrl=");
                        sb2.append(str);
                        if (i >= this.KI - 1) {
                            EventBus.fg().Wwww(videoInfo);
                        }
                        return false;
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        videoInfo.Illllllllllllll(str);
                        if (i >= this.KI) {
                            EventBus.fg().Wwww(videoInfo);
                        }
                        return false;
                    }
                }
                videoInfo.Illlllllllllllll(str2);
                EventBus.fg().Wwww(videoInfo);
                return true;
            } catch (IOException e3) {
                e = e3;
                str = str2;
            }
        }
    }

    public final void ed() {
        this.Uuuu = false;
        this.Uuuu = true;
        this.KH = new ArrayList();
        for (int i = 0; i < this.KG; i++) {
            this.KH.add(new WorkerThread(this.KF));
        }
        for (Thread thread : this.KH) {
            try {
                thread.start();
            } catch (IllegalThreadStateException unused) {
            }
        }
    }
}
