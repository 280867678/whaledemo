package me.tvspark.utils.sniffer;

/* loaded from: classes.dex */
public class VideoInfo {
    String IV;
    double KA;
    public boolean KB = false;
    private boolean KC = false;
    public String KD = "";
    public String KE = "";
    String Kj;
    String Kl;
    VideoFormat Kz;
    long size;
    public String url;

    public final void Illlllllllllllll(String str) {
        String lowerCase = str.toLowerCase();
        if ((lowerCase.contains("m3u8") || lowerCase.contains("m3u") || lowerCase.contains("mp4")) && !lowerCase.endsWith(".js")) {
            this.KD = str;
        }
    }

    public final void Illllllllllllll(String str) {
        Illlllllllllllll(str);
        this.KE = str;
    }
}
