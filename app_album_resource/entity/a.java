package com.xunmeng.pinduoduo.app_album_resource.entity;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static a f6925a = new a();
    private Map<String, WeakReference<List<String>>> f = new HashMap();
    private Map<String, WeakReference<Map<String, BaseMedia>>> g = new HashMap();

    public void b(String str, List<String> list) {
        l.I(this.f, str, new WeakReference(list));
    }

    public void c(String str, Map<String, BaseMedia> map) {
        l.I(this.g, str, new WeakReference(map));
    }

    public Map<String, BaseMedia> d(String str) {
        WeakReference weakReference = (WeakReference) l.h(this.g, str);
        if (weakReference != null && weakReference.get() != null) {
            return (Map) weakReference.get();
        }
        return new HashMap();
    }

    public List<String> e(String str) {
        WeakReference weakReference = (WeakReference) l.h(this.f, str);
        if (weakReference != null && weakReference.get() != null) {
            return (List) weakReference.get();
        }
        return new ArrayList(0);
    }
}
