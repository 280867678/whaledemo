package me.tvspark.detector.base;

import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class WeakReferenceHelper<T> {
    private WeakReference<T> FN;

    public WeakReferenceHelper(T t) {
        this.FN = new WeakReference<>(t);
    }

    public final T getData() {
        if (this.FN == null) {
            return null;
        }
        return this.FN.get();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("WeakReferenceHelper{mData= ");
        sb.append(this.FN == null ? "NULL" : this.FN.get());
        sb.append('}');
        return sb.toString();
    }
}
