package com.xunmeng.pinduoduo.event.c;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.event.entity.Event;
import com.xunmeng.pinduoduo.event.receiver.EventTransferReceiver;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private Map<String, com.xunmeng.pinduoduo.event.domain.a> m;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.event.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0622a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f14628a = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void h(String str, Event event) {
        String str2;
        if (event != null && event.a() != null && !event.a().isEmpty()) {
            if (TextUtils.isEmpty(str)) {
                str2 = com.xunmeng.pinduoduo.event.delegate.a.c(event);
            } else {
                str2 = str;
            }
            if (TextUtils.isEmpty(str2)) {
                com.xunmeng.pinduoduo.event.h.a.d("Event.EventCenter", "no matching url for event %s", event);
                com.xunmeng.pinduoduo.event.error.a.a(101, event.a());
                return;
            }
            String d = com.xunmeng.pinduoduo.event.delegate.a.d(com.xunmeng.pinduoduo.event.k.c.a(str2), event);
            int b = com.xunmeng.pinduoduo.event.delegate.a.b(d, event);
            Map<String, String> a2 = com.xunmeng.pinduoduo.event.delegate.a.a(d, event);
            if (a2 != null && !a2.isEmpty()) {
                event.a().putAll(a2);
            } else {
                com.xunmeng.pinduoduo.event.h.a.c("Event.EventCenter", "commonParams is empty");
            }
            Map<String, String> a3 = event.a();
            com.xunmeng.pinduoduo.event.h.a.b("Event.EventCenter", "dispatch logId=%s op=%s subOp=%s pageSn=%s pageELSN=%s referPageSN=%s appVersion=%s time=%s url=%s priority=%d ckSeq=%s ckSequ=%s", (String) l.h(a3, "log_id"), (String) l.h(a3, "op"), (String) l.h(a3, "sub_op"), (String) l.h(a3, "page_sn"), (String) l.h(a3, "page_el_sn"), (String) l.h(a3, "refer_page_sn"), (String) l.h(a3, "app_version"), (String) l.h(a3, "time"), d, Integer.valueOf(b), (String) l.h(a3, "_ck_seq"), (String) l.h(a3, "_ck_sequ"));
            com.xunmeng.pinduoduo.event.delegate.a.i(d, b, event);
            if (!event.c()) {
                com.xunmeng.pinduoduo.event.g.b.a().c(event);
            }
            f(d, b, event);
            return;
        }
        com.xunmeng.pinduoduo.event.h.a.c("Event.EventCenter", "eventData is empty");
        com.xunmeng.pinduoduo.event.error.a.a(102, null);
    }

    private com.xunmeng.pinduoduo.event.domain.a p(String str, int i) {
        String str2 = str + ":" + i;
        com.xunmeng.pinduoduo.event.domain.a aVar = (com.xunmeng.pinduoduo.event.domain.a) l.h(this.m, str2);
        if (aVar != null) {
            return aVar;
        }
        com.xunmeng.pinduoduo.event.h.a.b("Event.EventCenter", "create domain for %s:%d", str, Integer.valueOf(i));
        com.xunmeng.pinduoduo.event.domain.a aVar2 = new com.xunmeng.pinduoduo.event.domain.a(str, i);
        l.I(this.m, str2, aVar2);
        return aVar2;
    }

    public void b() {
        com.xunmeng.pinduoduo.event.e.a.f14645a.post("Event.notify", new Runnable(this) { // from class: com.xunmeng.pinduoduo.event.c.d

            /* renamed from: a  reason: collision with root package name */
            private final a f14631a;

            @Override // java.lang.Runnable
            public void run() {
                this.f14631a.i();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14631a = this;
            }
        });
    }

    public void c(final String str, final Event event) {
        com.xunmeng.pinduoduo.event.e.a.f14645a.post("Event.send", new Runnable(this, str, event) { // from class: com.xunmeng.pinduoduo.event.c.e

            /* renamed from: a  reason: collision with root package name */
            private final a f14632a;
            private final String b;
            private final Event c;

            @Override // java.lang.Runnable
            public void run() {
                this.f14632a.h(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14632a = this;
                this.b = str;
                this.c = event;
            }
        });
    }

    public void d(final String str, final int i, final Event event) {
        com.xunmeng.pinduoduo.event.e.a.f14645a.post("Event.send", new Runnable(this, str, event, i) { // from class: com.xunmeng.pinduoduo.event.c.f

            /* renamed from: a  reason: collision with root package name */
            private final a f14633a;
            private final String b;
            private final Event c;
            private final int d;

            @Override // java.lang.Runnable
            public void run() {
                this.f14633a.g(this.b, this.c, this.d);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14633a = this;
                this.b = str;
                this.c = event;
                this.d = i;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        for (com.xunmeng.pinduoduo.event.domain.a aVar : this.m.values()) {
            aVar.c();
        }
    }

    private a() {
        this.m = new HashMap();
        com.xunmeng.pinduoduo.event.j.b.a(com.xunmeng.pinduoduo.event.e.a.b, true);
        com.xunmeng.pinduoduo.event.e.a.b.post("Event.load", new Runnable(this) { // from class: com.xunmeng.pinduoduo.event.c.b

            /* renamed from: a  reason: collision with root package name */
            private final a f14629a;

            @Override // java.lang.Runnable
            public void run() {
                this.f14629a.k();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14629a = this;
            }
        });
        com.xunmeng.pinduoduo.event.e.a.f14645a.post("Event.prepare", c.f14630a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: o */
    public void f(String str, int i, Event event) {
        Map<String, String> e;
        Map<String, String> a2 = event.a();
        String a3 = com.xunmeng.pinduoduo.event.k.a.a(a2);
        if (com.xunmeng.pinduoduo.event.config.a.a().c().isSignatureEnabled() && (e = com.xunmeng.pinduoduo.event.delegate.a.e((String) l.h(a2, "app_version"), (String) l.h(a2, "time"), a3)) != null && !e.isEmpty()) {
            a3 = a3 + "&" + com.xunmeng.pinduoduo.event.k.a.b(e);
        }
        com.xunmeng.pinduoduo.event.entity.a aVar = new com.xunmeng.pinduoduo.event.entity.a((String) l.h(a2, "log_id"), str, i, a3, com.xunmeng.pinduoduo.event.k.b.a((String) l.h(a2, "time"), 0L), com.xunmeng.pinduoduo.event.delegate.a.j(event));
        if (!com.xunmeng.pinduoduo.event.a.a.b() && com.xunmeng.pinduoduo.event.a.a.a(str)) {
            Context c = com.xunmeng.pinduoduo.event.b.a().c();
            if (com.xunmeng.pinduoduo.event.a.a.c(l.F(c))) {
                EventTransferReceiver.a(c, str, i, event);
                return;
            }
        }
        if (str != null) {
            p(str, i).b(aVar);
        }
    }

    public void e(final String str, final int i, final Event event) {
        if (Looper.myLooper() == com.xunmeng.pinduoduo.event.e.a.f14645a.getLooper()) {
            f(str, i, event);
        } else {
            com.xunmeng.pinduoduo.event.e.a.f14645a.post("Event.send", new Runnable(this, str, i, event) { // from class: com.xunmeng.pinduoduo.event.c.g

                /* renamed from: a  reason: collision with root package name */
                private final a f14634a;
                private final String b;
                private final int c;
                private final Event d;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14634a.f(this.b, this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14634a = this;
                    this.b = str;
                    this.c = i;
                    this.d = event;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(String str, Event event, int i) {
        com.xunmeng.pinduoduo.event.delegate.a.d(str, event);
        f(str, i, event);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k() {
        final Set<Pair<String, Integer>> e = com.xunmeng.pinduoduo.event.j.a.e();
        if (e == null) {
            return;
        }
        com.xunmeng.pinduoduo.event.h.a.a("Event.EventCenter", "dispatchLocalData " + e);
        com.xunmeng.pinduoduo.event.e.a.f14645a.post("Event.create", new Runnable(this, e) { // from class: com.xunmeng.pinduoduo.event.c.h

            /* renamed from: a  reason: collision with root package name */
            private final a f14635a;
            private final Set b;

            @Override // java.lang.Runnable
            public void run() {
                this.f14635a.l(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14635a = this;
                this.b = e;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            p((String) pair.first, p.b((Integer) pair.second));
        }
    }

    public static a a() {
        return C0622a.f14628a;
    }
}
