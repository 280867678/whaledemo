package me.tvspark.utils.wifitransfer;

import me.tvspark.utils.FileUtil;
import me.tvspark.utils.wifitransfer.NanoHTTPD;

/* loaded from: classes.dex */
public class SimpleFileServer extends NanoHTTPD {
    private static SimpleFileServer Le;
    String Lg;
    String Lh;
    String title;

    public static SimpleFileServer ej() {
        if (Le == null) {
            Le = new SimpleFileServer(Defaults.getPort());
        }
        return Le;
    }

    private SimpleFileServer(int i) {
        super(i);
    }

    @Override // me.tvspark.utils.wifitransfer.NanoHTTPD
    public final NanoHTTPD.Response ee() {
        String str;
        if (this.Lh.toLowerCase().contains("m3u8") || this.Lh.toLowerCase().contains("m3u")) {
            str = new String(FileUtil.Kkkkkkk("pc_online.html"));
            if (!this.Lh.startsWith(this.Lg)) {
                this.Lh = this.Lg + this.Lh;
            }
        } else {
            str = new String(FileUtil.Kkkkkkk("video_play.html"));
        }
        return new NanoHTTPD.Response(NanoHTTPD.Response.Status.OK, "text/html", str.replace("#title#", this.title).replace("#url#", this.Lh));
    }
}
