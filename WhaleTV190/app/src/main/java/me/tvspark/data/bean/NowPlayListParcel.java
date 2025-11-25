package me.tvspark.data.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class NowPlayListParcel implements Serializable {
    private int snifferType;
    private List<EpisodeParcel> episodeListPlay = new ArrayList();
    private int videoTypeInt = 3;

    public void setData(List<EpisodeParcel> list, int i, int i2) {
        this.episodeListPlay.clear();
        this.episodeListPlay.addAll(list);
        this.videoTypeInt = i;
        this.snifferType = i2;
    }

    public void clear() {
        this.episodeListPlay.clear();
        this.snifferType = 2;
        this.videoTypeInt = 3;
    }

    public List<EpisodeParcel> getEpisodeListPlay() {
        return this.episodeListPlay;
    }

    public int getVideoTypeInt() {
        return this.videoTypeInt;
    }

    public int getSnifferType() {
        return this.snifferType;
    }
}
