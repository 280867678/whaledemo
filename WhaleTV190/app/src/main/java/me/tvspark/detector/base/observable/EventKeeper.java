package me.tvspark.detector.base.observable;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import me.tvspark.detector.base.utils.Utils;

/* loaded from: classes.dex */
public class EventKeeper<T> {
    HashMap<String, ArrayList<Method>> FO = new HashMap<>();
    List<Method> FP = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Method Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List<Method> list, String str, Object[] objArr) {
        if (Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(list) || Utils.isEmpty(str)) {
            return null;
        }
        for (Method method : list) {
            if (str.equals(method.getName())) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(parameterTypes)) {
                    if (Utils.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(objArr)) {
                        return method;
                    }
                } else if (parameterTypes.length == objArr.length) {
                    boolean z = false;
                    int i = 0;
                    while (true) {
                        if (i >= parameterTypes.length) {
                            z = true;
                            break;
                        }
                        Class<?> cls = parameterTypes[i];
                        if (objArr[i] == null) {
                            break;
                        }
                        Class<?> cls2 = objArr[i].getClass();
                        if (!cls.isAssignableFrom(cls2) && !Wwwwwwwwwwwwwwwwwwwwwwwwwwww(cls, cls2)) {
                            break;
                        }
                        i++;
                    }
                    if (z) {
                        return method;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    private static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Class<?> cls, Class<?> cls2) {
        if (cls.isPrimitive()) {
            try {
                return cls == ((Class) cls2.getField("TYPE").get(null));
            } catch (Exception unused) {
                return false;
            }
        }
        return false;
    }
}
