package com.xunmeng.pinduoduo.net_adapter.hera.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.security.cert.Certificate;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import okhttp3.HttpUrl;
import okhttp3.h;
import okhttp3.internal.g.c;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends h {

    /* renamed from: a  reason: collision with root package name */
    public static b f18247a = new b() { // from class: com.xunmeng.pinduoduo.net_adapter.hera.a.a.1
        @Override // com.xunmeng.pinduoduo.net_adapter.hera.a.a.b
        public void g(Map<String, String> map) {
        }

        @Override // com.xunmeng.pinduoduo.net_adapter.hera.a.a.b
        public boolean d() {
            return false;
        }

        @Override // com.xunmeng.pinduoduo.net_adapter.hera.a.a.b
        public boolean f() {
            return false;
        }
    };
    private b j;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.net_adapter.hera.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0744a extends h.a {
        private b f = a.f18247a;

        public C0744a b(Map<String, List<String>> map) {
            List list;
            if (map != null && l.M(map) > 0) {
                for (String str : map.keySet()) {
                    if (!TextUtils.isEmpty(str) && (list = (List) l.h(map, str)) != null && l.u(list) > 0) {
                        Iterator V = l.V(list);
                        while (V.hasNext()) {
                            String str2 = (String) V.next();
                            if (!TextUtils.isEmpty(str2)) {
                                e(str, str2);
                                Logger.logV(com.pushsdk.a.d, "\u0005\u00074a9\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
                            }
                        }
                    }
                }
                return this;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u000749M", "0");
            return this;
        }

        @Override // okhttp3.h.a
        public h c() {
            return new a(new LinkedHashSet(this.d), null, this.f);
        }

        public C0744a a(b bVar) {
            this.f = bVar;
            return this;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface b {
        boolean d();

        boolean f();

        void g(Map<String, String> map);
    }

    @Override // okhttp3.h
    public void b(HttpUrl httpUrl, List<Certificate> list) throws SSLPeerUnverifiedException {
        if (httpUrl == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u000749P", "0");
        } else if (!this.j.d()) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u000749Q", "0");
        } else {
            try {
                super.b(httpUrl, list);
                Logger.logV(com.pushsdk.a.d, "\u0005\u00074a5\u0005\u0007%s", "0", httpUrl.j());
            } catch (SSLPeerUnverifiedException e) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074a6\u0005\u0007%s\u0005\u0007%s", "0", e.getMessage(), httpUrl.j());
                HashMap hashMap = new HashMap();
                l.I(hashMap, "host", httpUrl.j());
                l.I(hashMap, "exceptionMsg", e.getMessage());
                this.j.g(hashMap);
                if (this.j.f()) {
                    return;
                }
                throw e;
            }
        }
    }

    public a(Set<h.b> set, c cVar, b bVar) {
        super(set, cVar);
        this.j = f18247a;
        this.j = bVar;
    }
}
