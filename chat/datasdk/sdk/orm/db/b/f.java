package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.b;

import android.app.PddActivityThread;
import android.content.Context;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    private static volatile Map<String, f> f = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public d f10844a;
    private String i;
    private List<Class> g = new ArrayList();
    private Context j = PddActivityThread.getApplication();
    private Map<Object, Long> h = Collections.synchronizedMap(new WeakHashMap());

    public static synchronized f b(String str) {
        synchronized (f.class) {
            if (f.containsKey(str)) {
                return (f) l.h(f, str);
            }
            f fVar = new f(str);
            l.I(f, str, fVar);
            return fVar;
        }
    }

    public void c(List<Class> list) {
        if (list != null) {
            this.g.clear();
            this.g.addAll(list);
        }
    }

    private f(String str) {
        this.f10844a = null;
        this.i = str;
        Context context = this.j;
        this.f10844a = new d(context, "MsgDB_" + com.xunmeng.pinduoduo.chat.api.utils.b.b(str), str);
    }

    public List<Class> d() {
        return this.g;
    }

    public Map<Object, Long> e() {
        return this.h;
    }
}
