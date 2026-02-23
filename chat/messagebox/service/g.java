package com.xunmeng.pinduoduo.chat.messagebox.service;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    private static volatile Map<String, g> d = new ConcurrentHashMap();
    private String e;
    private volatile com.xunmeng.pinduoduo.chat.messagebox.service.a.b f = null;
    private volatile com.xunmeng.pinduoduo.chat.messagebox.service.a.a g = null;

    public synchronized com.xunmeng.pinduoduo.chat.messagebox.service.a.b b() {
        if (this.f == null) {
            this.f = new f(this.e);
        }
        return this.f;
    }

    public synchronized com.xunmeng.pinduoduo.chat.messagebox.service.a.a c() {
        if (this.g == null) {
            this.g = new MsgBoxConversationServiceImpl(this.e);
        }
        return this.g;
    }

    public static synchronized g a(String str) {
        synchronized (g.class) {
            if (d.containsKey(str)) {
                return (g) l.h(d, str);
            }
            g gVar = new g(str);
            l.I(d, str, gVar);
            return gVar;
        }
    }

    private g(String str) {
        this.e = str;
    }
}
