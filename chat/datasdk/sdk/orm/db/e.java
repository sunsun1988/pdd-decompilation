package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db;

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
public class e {
    private static volatile Map<String, e> f = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public c f10845a;
    private String i;
    private List<Class> g = new ArrayList();
    private Context j = PddActivityThread.getApplication();
    private Map<Object, Long> h = Collections.synchronizedMap(new WeakHashMap());

    public static synchronized e b(String str) {
        synchronized (e.class) {
            if (f.containsKey(str)) {
                return (e) l.h(f, str);
            }
            e eVar = new e(str);
            l.I(f, str, eVar);
            return eVar;
        }
    }

    public void c(List<Class> list) {
        if (list != null) {
            this.g.clear();
            this.g.addAll(list);
        }
    }

    private e(String str) {
        this.f10845a = null;
        this.i = str;
        Context context = this.j;
        this.f10845a = new c(context, "MsgDB_" + com.xunmeng.pinduoduo.chat.api.utils.b.b(str), str);
    }

    public List<Class> d() {
        return this.g;
    }

    public Map<Object, Long> e() {
        return this.h;
    }
}
