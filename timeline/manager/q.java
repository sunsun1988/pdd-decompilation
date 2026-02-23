package com.xunmeng.pinduoduo.timeline.manager;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.b.bl;
import com.xunmeng.pinduoduo.timeline.manager.q;
import com.xunmeng.pinduoduo.timeline.service.di;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class q {
    public String b;
    public boolean c;
    public int d;
    public String e;
    public String f;
    public LinkedHashSet<String> h;
    public boolean i;
    public int j;

    /* renamed from: a  reason: collision with root package name */
    public long f23494a = -2;
    public boolean g = true;
    private List<String> E = new ArrayList();
    public int k = di.ar();
    public long l = di.at();
    public long m = di.av();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.manager.q$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements com.xunmeng.pinduoduo.amui.cache.l<String> {
        AnonymousClass1() {
        }

        @Override // com.xunmeng.pinduoduo.amui.cache.l
        public void b() {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075fF", "0");
            q.this.h = new LinkedHashSet<>();
        }

        @Override // com.xunmeng.pinduoduo.amui.cache.l
        /* renamed from: d */
        public void a(final String str) {
            PLog.logI("MomentsTrendsCacheManager", "initCancelledLikeMomentsCache: " + str, "0");
            ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "MomentsTrendsCacheManager#initCancelledLikeMomentsCache", new Runnable(this, str) { // from class: com.xunmeng.pinduoduo.timeline.manager.u

                /* renamed from: a  reason: collision with root package name */
                private final q.AnonymousClass1 f23497a;
                private final String b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f23497a.e(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23497a = this;
                    this.b = str;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(final String str) {
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, str) { // from class: com.xunmeng.pinduoduo.timeline.manager.v
                private final q.AnonymousClass1 b;
                private final String c;

                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    this.b.f(this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = str;
                }
            }).c("MomentsTrendsCacheManager");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(String str) {
            List fromJson2List = JSONFormatUtils.fromJson2List(str, String.class);
            q.this.h = new LinkedHashSet<>();
            q.this.h.addAll(fromJson2List);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final q f23495a = new q();
    }

    public void A(long j) {
        long j2 = this.m;
        if (j > j2 && !DateUtil.isSameDay(j2, j)) {
            this.m = j;
            di.au(j);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B() {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.manager.t
            private final q b;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.C();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).c("MomentsTrendsCacheManager");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C() {
        String linkedHashSet = this.h.toString();
        PLog.logI("MomentsTrendsCacheManager", "saveCancelledLikeMomentsCache: " + linkedHashSet, "0");
        com.xunmeng.pinduoduo.amui.cache.a d = com.xunmeng.pinduoduo.amui.cache.a.a(NewBaseApplication.getContext()).d(2);
        if (d != null) {
            d.e(bl.b(), linkedHashSet);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(String str) {
        if (this.h != null && !TextUtils.isEmpty(str)) {
            this.h.remove(str);
            this.h.add(str);
            if (this.h.size() > 100) {
                Iterator<String> it = this.h.iterator();
                if (!it.hasNext()) {
                    return;
                }
                PLog.logI("MomentsTrendsCacheManager", "remove head: first = " + it.next(), "0");
                it.remove();
            }
        }
    }

    public List<String> o() {
        if (this.E == null) {
            this.E = new ArrayList(0);
        }
        return this.E;
    }

    public void p(List<String> list) {
        if (this.E == null) {
            this.E = new ArrayList(0);
        }
        this.E.addAll(list);
    }

    public void q(final String str) {
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, str) { // from class: com.xunmeng.pinduoduo.timeline.manager.r
            private final q b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.D(this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
            }
        }).c("MomentsTrendsCacheManager");
    }

    public boolean r(String str) {
        if (this.h != null && !TextUtils.isEmpty(str) && this.h.contains(str)) {
            return true;
        }
        return false;
    }

    public void s() {
        if (this.h != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075fG", "0");
            return;
        }
        com.xunmeng.pinduoduo.amui.cache.a d = com.xunmeng.pinduoduo.amui.cache.a.a(NewBaseApplication.getContext()).d(2);
        if (d != null) {
            d.h(bl.b(), new AnonymousClass1());
        }
    }

    public void t() {
        if (this.h == null) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.PXQ, "MomentsTrendsCacheManager#saveCancelledLikeMomentsCache", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.manager.s

            /* renamed from: a  reason: collision with root package name */
            private final q f23496a;

            @Override // java.lang.Runnable
            public void run() {
                this.f23496a.B();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23496a = this;
            }
        });
    }

    public void u() {
        if (this.f23494a == -2) {
            this.i = di.D();
            this.j = di.E();
            this.f23494a = di.G();
        }
    }

    public void v(boolean z) {
        this.i = z;
        di.C(z);
    }

    public void w(int i) {
        this.j = i;
        di.F(i);
    }

    public void x(long j) {
        this.f23494a = j;
        di.H(j);
    }

    public void y(int i) {
        this.k = i;
        di.aq(i);
    }

    public void z(long j) {
        long j2 = this.l;
        if (j > j2 && !DateUtil.isSameDay(j2, j)) {
            this.l = j;
            di.as(j);
            y(this.k + 1);
        }
    }

    public static final q n() {
        return a.f23495a;
    }
}
