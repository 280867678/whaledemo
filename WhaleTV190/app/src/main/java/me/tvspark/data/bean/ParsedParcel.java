package me.tvspark.data.bean;

import java.io.Serializable;

/* loaded from: classes.dex */
public class ParsedParcel<T> implements Serializable {
    private boolean isSuccess;
    private T obj;

    public boolean isSuccess() {
        return this.isSuccess;
    }

    public void setSuccess(boolean z) {
        this.isSuccess = z;
    }

    public T getObj() {
        return this.obj;
    }

    public void setObj(T t) {
        this.obj = t;
    }
}
