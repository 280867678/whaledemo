package me.tvspark.data.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public class NowPlayListParcel implements Serializable {
    public List<EpisodeParcel> episodeListPlay = new ArrayList();
    public int snifferType;

    public void clear() {
        this.episodeListPlay.clear();
        this.snifferType = 2;
    }

    public List<EpisodeParcel> getEpisodeListPlay() {
        return this.episodeListPlay;
    }

    public int getSnifferType() {
        return this.snifferType;
    }

    public void setData(List<EpisodeParcel> list, int i) {
        this.episodeListPlay.clear();
        this.episodeListPlay.addAll(list);
        this.snifferType = i;
    }
}
