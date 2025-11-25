package me.tvspark.data.event;

public class NotifyBlockEvent extends BaseEvent {
    public String blockName = "";

    public NotifyBlockEvent(String str) {
        this.blockName = str;
    }

    public String getBlockName() {
        return this.blockName;
    }

    public void setBlockName(String str) {
        this.blockName = str;
    }
}
