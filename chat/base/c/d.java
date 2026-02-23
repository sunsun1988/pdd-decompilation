package com.xunmeng.pinduoduo.chat.base.c;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public static Map<String, String> a(String str, String str2) {
        try {
            final HashMap hashMap = new HashMap();
            m.a.a(str).g(e.f8977a).g(f.f8978a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(hashMap) { // from class: com.xunmeng.pinduoduo.chat.base.c.j

                /* renamed from: a  reason: collision with root package name */
                private final Map f8982a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    d.f(this.f8982a, (Set) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8982a = hashMap;
                }
            });
            return hashMap;
        } catch (Exception e) {
            PLog.e(str2, "getStringAsMap error: ", e);
            return null;
        }
    }

    public static Map<String, String> b(JsonObject jsonObject, String str) {
        try {
            final HashMap hashMap = new HashMap();
            m.a.a(jsonObject).g(k.f8983a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(hashMap) { // from class: com.xunmeng.pinduoduo.chat.base.c.l

                /* renamed from: a  reason: collision with root package name */
                private final Map f8984a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    d.c(this.f8984a, (Set) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8984a = hashMap;
                }
            });
            return hashMap;
        } catch (Exception e) {
            PLog.e(str, "getStringAsMap error: ", e);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject i(String str) {
        return (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, JsonObject.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(final Map map, Set set) {
        if (!b.b(set)) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                final Map.Entry entry = (Map.Entry) it.next();
                m.a.a(entry).g(m.f8985a).g(n.f8986a).g(o.f8987a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(map, entry) { // from class: com.xunmeng.pinduoduo.chat.base.c.p

                    /* renamed from: a  reason: collision with root package name */
                    private final Map f8988a;
                    private final Map.Entry b;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(this.f8988a, (String) this.b.getKey(), (String) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8988a = map;
                        this.b = entry;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonElement e(JsonElement jsonElement) {
        if (jsonElement.isJsonPrimitive()) {
            return jsonElement;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(final Map map, Set set) {
        if (!b.b(set)) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                final Map.Entry entry = (Map.Entry) it.next();
                m.a.a(entry).g(q.f8989a).g(g.f8979a).g(h.f8980a).f(new com.xunmeng.pinduoduo.chat.api.foundation.c(map, entry) { // from class: com.xunmeng.pinduoduo.chat.base.c.i

                    /* renamed from: a  reason: collision with root package name */
                    private final Map f8981a;
                    private final Map.Entry b;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(this.f8981a, (String) this.b.getKey(), (String) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8981a = map;
                        this.b = entry;
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonElement h(JsonElement jsonElement) {
        if (jsonElement.isJsonPrimitive()) {
            return jsonElement;
        }
        return null;
    }
}
