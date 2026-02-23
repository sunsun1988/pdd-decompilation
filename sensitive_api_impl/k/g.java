package com.xunmeng.pinduoduo.sensitive_api_impl.k;

import android.os.Parcelable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g implements f {
    protected final Map<String, Object> e = new ConcurrentHashMap();

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public String b(String str, String str2) {
        Object obj = this.e.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return str2;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public void c() {
        this.e.clear();
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public <T extends Parcelable> List<T> d(String str, a<List<T>> aVar) {
        Object obj = this.e.get(str);
        if (obj == null) {
            obj = aVar.e();
            if (obj == null) {
                return null;
            }
            this.e.put(str, obj);
        }
        try {
            return (List) obj;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public <T> T f(String str, a<T> aVar, T t) {
        T t2 = (T) this.e.get(str);
        if (t2 == null) {
            T e = aVar.e();
            if (e != null) {
                t = e;
            }
            this.e.put(str, t);
            return t;
        }
        return t2;
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api_impl.k.f
    public String a(String str, a<String> aVar, String str2) {
        return (String) f(str, aVar, str2);
    }
}
