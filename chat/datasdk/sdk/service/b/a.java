package com.xunmeng.pinduoduo.chat.datasdk.sdk.service.b;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static volatile String f10858a;
    private static volatile Map<String, a> d = new ConcurrentHashMap();
    private b e;

    public static synchronized a b(String str) {
        synchronized (a.class) {
            f10858a = str;
            if (d.containsKey(str)) {
                return (a) l.h(d, str);
            }
            a aVar = new a(str);
            l.I(d, str, aVar);
            return aVar;
        }
    }

    public void c(Message message) {
        this.e.a();
        this.e.b(message);
    }

    private a(String str) {
        this.e = new b(str);
    }
}
