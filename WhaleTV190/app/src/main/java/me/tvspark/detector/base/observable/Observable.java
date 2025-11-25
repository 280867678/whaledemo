package me.tvspark.detector.base.observable;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import me.tvspark.detector.base.utils.Utils;

/* loaded from: classes.dex */
public class Observable<T> {
    private EventKeeper<T> FQ;
    public ArrayList<T> mObservers = new ArrayList<>();

    public final synchronized void Wwwwwwww(T t) {
        if (this.mObservers.contains(t)) {
            this.mObservers.remove(t);
        }
    }

    public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String str, Object... objArr) {
        if (Utils.isEmpty(str)) {
            return;
        }
        if (this.FQ == null) {
            this.FQ = new EventKeeper<>();
        }
        if (this.mObservers.size() <= 0) {
            return;
        }
        T t = this.mObservers.get(0);
        EventKeeper<T> eventKeeper = this.FQ;
        Method method = null;
        if (t != null && !Utils.isEmpty(str)) {
            Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = EventKeeper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eventKeeper.FO.get(str), str, objArr);
            if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww == null) {
                if (eventKeeper.FP == null) {
                    eventKeeper.FP = Arrays.asList(t.getClass().getDeclaredMethods());
                }
                Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 = EventKeeper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(eventKeeper.FP, str, objArr);
                if (Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2 != null) {
                    ArrayList<Method> arrayList = eventKeeper.FO.get(str);
                    if (arrayList == null) {
                        ArrayList<Method> arrayList2 = new ArrayList<>(1);
                        arrayList2.add(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2);
                        eventKeeper.FO.put(str, arrayList2);
                    } else {
                        arrayList.add(Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2);
                    }
                    method = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww2;
                }
            } else {
                method = Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww;
            }
        }
        if (method == null) {
            return;
        }
        Iterator it = ((ArrayList) this.mObservers.clone()).iterator();
        while (it.hasNext()) {
            try {
                Object invoke = method.invoke(it.next(), objArr);
                if ((invoke instanceof Boolean) && ((Boolean) invoke).booleanValue()) {
                    return;
                }
            } catch (Exception unused) {
            }
        }
    }
}
