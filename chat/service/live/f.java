package com.xunmeng.pinduoduo.chat.service.live;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.api.foundation.t;
import com.xunmeng.pinduoduo.chat.foundation.utils.z;
import com.xunmeng.pinduoduo.chat.service.live.MallLiveInfo;
import com.xunmeng.pinduoduo.chat.service.live.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends com.xunmeng.pinduoduo.chat.api.foundation.a {
    private CopyOnWriteArraySet<String> B;
    private Map<String, Boolean> C;
    private MallLiveTagConfig D;
    private Map<String, CopyOnWriteArrayList<WeakReference<Object>>> E = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public Map<String, MallLiveInfo> f12851a;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.service.live.f$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.chat.api.foundation.g<List<MallLiveInfo>> {
        final /* synthetic */ boolean c;
        final /* synthetic */ AtomicInteger d;
        final /* synthetic */ List e;
        final /* synthetic */ int f;
        final /* synthetic */ a g;

        AnonymousClass1(boolean z, AtomicInteger atomicInteger, List list, int i, a aVar) {
            this.c = z;
            this.d = atomicInteger;
            this.e = list;
            this.f = i;
            this.g = aVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void k(MallLiveInfo mallLiveInfo) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(f.this.f12851a, mallLiveInfo.getMallId(), mallLiveInfo);
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        /* renamed from: i */
        public void a(List<MallLiveInfo> list) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            int i = 0;
            while (V.hasNext()) {
                MallLiveInfo mallLiveInfo = (MallLiveInfo) V.next();
                if (mallLiveInfo != null) {
                    if (mallLiveInfo.isInLive()) {
                        i++;
                        f.this.f(mallLiveInfo.getMallId());
                    } else {
                        f.this.g(mallLiveInfo.getMallId());
                    }
                }
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000732x\u0005\u0007%d", "0", Integer.valueOf(i));
            if (i > 0) {
                if (this.c) {
                    t.a(90465, 48, i);
                } else {
                    t.a(90465, 42, i);
                }
            }
            if (z.m()) {
                m.b.i(list).m(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.service.live.q

                    /* renamed from: a  reason: collision with root package name */
                    private final f.AnonymousClass1 f12861a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        this.f12861a.k((MallLiveInfo) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12861a = this;
                    }
                });
            }
            this.d.getAndIncrement();
            if (list != null) {
                this.e.addAll(list);
            }
            if (this.d.get() >= this.f) {
                a aVar = this.g;
                final List list2 = this.e;
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(aVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(list2) { // from class: com.xunmeng.pinduoduo.chat.service.live.r

                    /* renamed from: a  reason: collision with root package name */
                    private final List f12862a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((f.a) obj).a(this.f12862a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f12862a = list2;
                    }
                });
            }
        }

        @Override // com.xunmeng.pinduoduo.chat.api.foundation.g
        public void b(String str, Object obj) {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(List<MallLiveInfo> list);
    }

    public void e(List<String> list, a aVar) {
        F(list, true, aVar);
    }

    private void F(List<String> list, boolean z, a aVar) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                int min = Math.min(i + 50, com.xunmeng.pinduoduo.aop_defensor.l.u(list));
                arrayList.add(list.subList(i, min));
                i = min;
            }
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList);
            PLog.logI(com.pushsdk.a.d, "\u0005\u000732y\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list)), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList)));
            AtomicInteger atomicInteger = new AtomicInteger();
            ArrayList arrayList2 = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.chat.service.live.a.a((List) V.next(), z, new AnonymousClass1(z, atomicInteger, arrayList2, u, aVar));
            }
            return;
        }
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(aVar, l.f12856a);
    }

    public static f b() {
        return (f) com.xunmeng.pinduoduo.chat.api.foundation.o.a(f.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void z(final List list, AtomicInteger atomicInteger, a aVar, List list2) {
        if (list2 != null) {
            list.addAll(list2);
        }
        atomicInteger.getAndIncrement();
        if (atomicInteger.get() >= 2) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(aVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(list) { // from class: com.xunmeng.pinduoduo.chat.service.live.i

                /* renamed from: a  reason: collision with root package name */
                private final List f12853a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((f.a) obj).a(this.f12853a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12853a = list;
                }
            });
        }
    }

    public void c(List<String> list, List<String> list2, final a aVar) {
        final AtomicInteger atomicInteger = new AtomicInteger();
        final ArrayList arrayList = new ArrayList();
        a aVar2 = new a(arrayList, atomicInteger, aVar) { // from class: com.xunmeng.pinduoduo.chat.service.live.g
            private final List b;
            private final AtomicInteger c;
            private final f.a d;

            @Override // com.xunmeng.pinduoduo.chat.service.live.f.a
            public void a(List list3) {
                f.z(this.b, this.c, this.d, list3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = arrayList;
                this.c = atomicInteger;
                this.d = aVar;
            }
        };
        d(list, aVar2);
        e(list2, aVar2);
    }

    public void d(List<String> list, a aVar) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            final com.xunmeng.pinduoduo.arch.foundation.a.c cVar = j.f12854a;
            F(m.b.i(list).o(new com.xunmeng.pinduoduo.arch.foundation.a.d(cVar) { // from class: com.xunmeng.pinduoduo.chat.service.live.k

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.arch.foundation.a.c f12855a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return f.w(this.f12855a, (String) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f12855a = cVar;
                }
            }).k(), false, aVar);
            return;
        }
        com.xunmeng.pinduoduo.chat.api.foundation.m.a(aVar, h.f12852a);
    }

    public List<MallLogoInfo> i(String str) {
        return (List) m.b.a((MallLiveInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(this.f12851a, str)).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.chat.service.live.m

            /* renamed from: a  reason: collision with root package name */
            private final f f12857a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return this.f12857a.t((MallLiveInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12857a = this;
            }
        }).b();
    }

    public MallLiveInfo.MallConvBizInfo j(final String str) {
        return (MallLiveInfo.MallConvBizInfo) m.b.a(this.f12851a).g(new com.xunmeng.pinduoduo.arch.foundation.a.c(str) { // from class: com.xunmeng.pinduoduo.chat.service.live.n

            /* renamed from: a  reason: collision with root package name */
            private final String f12858a;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return f.s(this.f12858a, (Map) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f12858a = str;
            }
        }).g(o.f12859a).b();
    }

    public boolean k(String str) {
        if (this.C.containsKey(str)) {
            return com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.aop_defensor.l.h(this.C, str));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void l() {
        this.B = new CopyOnWriteArraySet<>();
        this.C = new ConcurrentHashMap();
        this.f12851a = new ConcurrentHashMap();
    }

    public MallLiveTagConfig r() {
        if (this.D == null) {
            this.D = (MallLiveTagConfig) com.xunmeng.pinduoduo.chat.api.foundation.f.a(com.xunmeng.pinduoduo.apollo.a.l().y("chat.mall_live_tag_config", "{\"live_tag_url\":\"https://t16img.yangkeduo.com/mms_static/2019-12-04/ea0eaa26-203d-487b-9d7e-9c920c0b8d51.gif\",\"tag_width\":58}"), MallLiveTagConfig.class);
        }
        return this.D;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ List t(MallLiveInfo mallLiveInfo) {
        if (mallLiveInfo != null) {
            List<MallLogoInfo> mallLogoInfoList = mallLiveInfo.getMallLogoInfoList();
            if (!h(mallLiveInfo.getMallId())) {
                return m.b.i(mallLogoInfoList).o(p.f12860a).k();
            }
            return mallLogoInfoList;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ MallLiveInfo s(String str, Map map) {
        return (MallLiveInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean u(MallLogoInfo mallLogoInfo) {
        if (mallLogoInfo.getType() != 3) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean w(com.xunmeng.pinduoduo.arch.foundation.a.c cVar, String str) {
        if (com.xunmeng.pinduoduo.aop_defensor.p.c((Long) cVar.apply(str)) > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Long x(String str) {
        try {
            return Long.valueOf(Long.parseLong(str));
        } catch (Exception unused) {
            return 0L;
        }
    }

    public void f(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.B.add(str);
        }
    }

    public void g(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.B.remove(str);
        }
    }

    public boolean h(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.B.contains(str);
        }
        return false;
    }

    public void q(String str, boolean z) {
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.C, str, Boolean.valueOf(z));
        }
    }
}
