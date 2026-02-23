package com.xunmeng.pinduoduo.arch.foundation.internal.a;

import android.os.Build;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.m;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.Environment;
import com.xunmeng.pinduoduo.arch.foundation.e;
import com.xunmeng.pinduoduo.arch.foundation.internal.a.a;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import okhttp3.aa;
import okhttp3.ag;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a extends ag {
    private static final aa i = aa.b("application/json;charset=utf-8");
    private final com.xunmeng.pinduoduo.arch.foundation.a.e<byte[]> p;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.foundation.internal.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0461a implements e.a {
        private final com.xunmeng.pinduoduo.arch.foundation.a.e<Gson> d;
        private Map<String, Object> e = new HashMap(32);

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.arch.foundation.internal.a.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0462a {
            private final com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.arch.foundation.b> c;
            private final com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.arch.foundation.a> d;
            private final Environment e;
            private final com.xunmeng.pinduoduo.arch.foundation.a.e<Gson> f;

            public e.a a() {
                com.xunmeng.pinduoduo.arch.foundation.a aVar = this.d.get();
                com.xunmeng.pinduoduo.arch.foundation.b bVar = this.c.get();
                final String k = aVar.k();
                e.a a2 = new C0461a(this.f).a("brand", bVar.d()).a("model", bVar.c()).a("platform", bVar.a()).a("os_version", bVar.b()).a("os_version_code", String.valueOf(Build.VERSION.SDK_INT)).a("device_id", aVar.a()).a("appid", aVar.b()).a("build_no", String.valueOf(aVar.f())).a("version", aVar.e()).a("sub_type", aVar.c()).a("internal_no", Long.valueOf(aVar.d()));
                bVar.getClass();
                e.a b = a2.b("operator", e.a(bVar));
                bVar.getClass();
                e.a b2 = b.b("screen", f.a(bVar));
                bVar.getClass();
                e.a b3 = b2.b("network", g.a(bVar));
                Environment environment = this.e;
                environment.getClass();
                return b3.b("env", h.a(environment)).b("channel", com.xunmeng.pinduoduo.arch.foundation.b.a.b(new com.xunmeng.pinduoduo.arch.foundation.a.e(k) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.a.i

                    /* renamed from: a  reason: collision with root package name */
                    private final String f8293a;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
                    public Object get() {
                        String g;
                        g = a.C0461a.C0462a.g(this.f8293a);
                        return g;
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f8293a = k;
                    }
                }));
            }

            public C0462a(com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.arch.foundation.b> eVar, com.xunmeng.pinduoduo.arch.foundation.a.e<com.xunmeng.pinduoduo.arch.foundation.a> eVar2, Environment environment, com.xunmeng.pinduoduo.arch.foundation.a.e<Gson> eVar3) {
                this.c = eVar;
                this.d = eVar2;
                this.e = environment;
                this.f = eVar3;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ String g(String str) {
                return str;
            }
        }

        @Override // com.xunmeng.pinduoduo.arch.foundation.e.a
        public e.a a(String str, Object obj) {
            l.I(this.e, (String) com.xunmeng.pinduoduo.arch.foundation.b.e.a(str), obj);
            return this;
        }

        @Override // com.xunmeng.pinduoduo.arch.foundation.e.a
        public e.a b(String str, com.xunmeng.pinduoduo.arch.foundation.a.e<?> eVar) {
            l.I(this.e, (String) com.xunmeng.pinduoduo.arch.foundation.b.e.a(str), com.xunmeng.pinduoduo.arch.foundation.b.e.a(eVar));
            return this;
        }

        @Override // com.xunmeng.pinduoduo.arch.foundation.e.a
        public ag c() {
            Map<String, Object> map = this.e;
            this.e = Collections.unmodifiableMap(map);
            return new a(a.e(map, this.d));
        }

        C0461a(com.xunmeng.pinduoduo.arch.foundation.a.e<Gson> eVar) {
            this.d = eVar;
        }
    }

    static com.xunmeng.pinduoduo.arch.foundation.a.e<byte[]> e(final Map<String, Object> map, final com.xunmeng.pinduoduo.arch.foundation.a.e<Gson> eVar) {
        return com.xunmeng.pinduoduo.arch.foundation.b.a.b(new com.xunmeng.pinduoduo.arch.foundation.a.e(eVar, map) { // from class: com.xunmeng.pinduoduo.arch.foundation.internal.a.c

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.arch.foundation.a.e f8291a;
            private final Map b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
            public Object get() {
                byte[] q;
                q = a.q(this.f8291a, this.b);
                return q;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f8291a = eVar;
                this.b = map;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Gson r(Gson gson) {
        return new com.google.gson.e().h(com.xunmeng.pinduoduo.arch.foundation.a.e.class, d.f8292a).i();
    }

    @Override // okhttp3.ag
    public long b() {
        return this.p.get().length;
    }

    @Override // okhttp3.ag
    public void c(okio.d dVar) throws IOException {
        dVar.aB(this.p.get());
    }

    a(com.xunmeng.pinduoduo.arch.foundation.a.e<byte[]> eVar) {
        this.p = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] q(com.xunmeng.pinduoduo.arch.foundation.a.e eVar, Map map) {
        try {
            return ((Gson) eVar.get()).toJson(map).getBytes();
        } catch (RuntimeException e) {
            ThrowableExtension.printStackTrace(e);
            return new byte[0];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ JsonElement s(com.xunmeng.pinduoduo.arch.foundation.a.e eVar, Type type, m mVar) {
        return mVar.b(eVar.get());
    }

    public static com.xunmeng.pinduoduo.arch.foundation.a.c<Gson, Gson> d() {
        return b.f8290a;
    }

    @Override // okhttp3.ag
    public aa a() {
        return i;
    }
}
