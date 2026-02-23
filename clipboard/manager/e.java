package com.xunmeng.pinduoduo.clipboard.manager;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e implements l {
    protected com.xunmeng.pinduoduo.clipboard.a q;
    protected com.xunmeng.pinduoduo.clipboard.d.b v;
    protected List<i> r = new CopyOnWriteArrayList();
    protected Map<i, com.xunmeng.pinduoduo.clipboard.d> s = new ConcurrentHashMap();
    protected List<ClipboardManager.OnPrimaryClipChangedListener> t = new CopyOnWriteArrayList();
    public boolean u = false;

    /* renamed from: a  reason: collision with root package name */
    private com.aimi.android.common.g.a f13346a = new com.aimi.android.common.g.a() { // from class: com.xunmeng.pinduoduo.clipboard.manager.e.1
        @Override // com.aimi.android.common.g.a
        public void onAppFront() {
            if (e.this.u) {
                e.this.u = false;
                Logger.logI(com.pushsdk.a.d, "\u0005\u000735w", "0");
                e.this.w.onPrimaryClipChanged();
            }
        }

        @Override // com.aimi.android.common.g.a
        public void onAppBackground() {
            com.aimi.android.common.g.b.b(this);
        }

        @Override // com.aimi.android.common.g.a
        public void onAppExit() {
            com.aimi.android.common.g.b.c(this);
        }

        @Override // com.aimi.android.common.g.a
        public void onAppStart() {
            com.aimi.android.common.g.b.a(this);
        }
    };
    public ClipboardManager.OnPrimaryClipChangedListener w = new ClipboardManager.OnPrimaryClipChangedListener(this) { // from class: com.xunmeng.pinduoduo.clipboard.manager.f

        /* renamed from: a  reason: collision with root package name */
        private final e f13350a;

        @Override // android.content.ClipboardManager.OnPrimaryClipChangedListener
        public void onPrimaryClipChanged() {
            this.f13350a.H();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f13350a = this;
        }
    };
    private CharSequence b = null;

    private com.xunmeng.pinduoduo.clipboard.a c() {
        if (this.v.a()) {
            return E(this.v.b());
        }
        return new com.xunmeng.pinduoduo.clipboard.a();
    }

    public com.xunmeng.pinduoduo.clipboard.a A(com.xunmeng.pinduoduo.clipboard.a aVar, com.xunmeng.pinduoduo.clipboard.d dVar) {
        if (aVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(com.xunmeng.pinduoduo.clipboard.manager.a.b.d);
        if (dVar.f13338a != null && !dVar.f13338a.isEmpty()) {
            com.xunmeng.pinduoduo.aop_defensor.l.C(arrayList, 0, new com.xunmeng.pinduoduo.clipboard.manager.a.e(dVar.f13338a));
        }
        arrayList.add(new com.xunmeng.pinduoduo.clipboard.manager.a.d(dVar));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
        while (V.hasNext()) {
            aVar = ((com.xunmeng.pinduoduo.clipboard.manager.a.a) V.next()).c(aVar);
        }
        return aVar;
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public void B(i iVar, com.xunmeng.pinduoduo.clipboard.d dVar) {
        if (iVar != null && !this.r.contains(iVar)) {
            this.r.add(iVar);
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.s, iVar, dVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public void C(i iVar) {
        if (iVar != null) {
            this.r.remove(iVar);
            this.s.remove(iVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public void D(ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener) {
        if (onPrimaryClipChangedListener != null && !this.t.contains(onPrimaryClipChangedListener)) {
            this.t.add(onPrimaryClipChangedListener);
        }
    }

    protected com.xunmeng.pinduoduo.clipboard.a E(ClipData clipData) {
        long j;
        if (clipData != null && clipData.getItemCount() != 0) {
            long c = p.c(TimeStamp.getRealLocalTime());
            ClipDescription description = clipData.getDescription();
            String str = com.pushsdk.a.d;
            if (description != null && !TextUtils.isEmpty(description.getLabel())) {
                str = description.getLabel().toString();
            }
            String str2 = str;
            if (description != null && Build.VERSION.SDK_INT >= 26) {
                j = description.getTimestamp();
            } else {
                j = 0;
            }
            long j2 = j;
            if (clipData.getItemCount() > 0) {
                Uri uri = clipData.getItemAt(0).getUri();
                String b = m.b("mmkv_clip_over_text_uri");
                String b2 = m.b("mmkv_clip_under_uri_text");
                if (!TextUtils.isEmpty(b) && r.a(b).equals(uri)) {
                    return new com.xunmeng.pinduoduo.clipboard.a(str2, b2, j2, c, false);
                }
                m.c("mmkv_clip_over_text_uri");
                m.c("mmkv_clip_under_uri_text");
            }
            for (int i = 0; i < clipData.getItemCount(); i++) {
                CharSequence text = clipData.getItemAt(i).getText();
                if (!TextUtils.isEmpty(text)) {
                    return new com.xunmeng.pinduoduo.clipboard.a(str2, text.toString(), j2, c, false);
                }
            }
            return new com.xunmeng.pinduoduo.clipboard.a(str2, com.pushsdk.a.d, j2, c, false);
        }
        return new com.xunmeng.pinduoduo.clipboard.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.xunmeng.pinduoduo.clipboard.a F(ClipData clipData) {
        long j;
        if (clipData != null && clipData.getItemCount() != 0) {
            long c = p.c(TimeStamp.getRealLocalTime());
            ClipDescription description = clipData.getDescription();
            String str = com.pushsdk.a.d;
            if (description != null && !TextUtils.isEmpty(description.getLabel())) {
                str = description.getLabel().toString();
            }
            String str2 = str;
            if (description != null && Build.VERSION.SDK_INT >= 26) {
                j = description.getTimestamp();
            } else {
                j = 0;
            }
            long j2 = j;
            for (int i = 0; i < clipData.getItemCount(); i++) {
                CharSequence text = clipData.getItemAt(i).getText();
                if (!TextUtils.isEmpty(text)) {
                    return new com.xunmeng.pinduoduo.clipboard.a(str2, text.toString(), j2, c, false);
                }
            }
            return new com.xunmeng.pinduoduo.clipboard.a(str2, com.pushsdk.a.d, j2, c, false);
        }
        return new com.xunmeng.pinduoduo.clipboard.a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000735x", "0");
        this.v.c(this.w);
    }

    public void h(com.xunmeng.pinduoduo.clipboard.b bVar, final d dVar) {
        if (dVar == null) {
            return;
        }
        final com.xunmeng.pinduoduo.clipboard.a a2 = g(bVar).a();
        ThreadPool.getInstance().computeTask(ThreadBiz.SA, "DefaultPddCM#readCM", new Runnable(dVar, a2) { // from class: com.xunmeng.pinduoduo.clipboard.manager.g

            /* renamed from: a  reason: collision with root package name */
            private final d f13351a;
            private final com.xunmeng.pinduoduo.clipboard.a b;

            @Override // java.lang.Runnable
            public void run() {
                this.f13351a.c(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13351a = dVar;
                this.b = a2;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public void i() {
        this.v.d();
        if (m()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000736L", "0");
            l(new com.xunmeng.pinduoduo.clipboard.a());
            return;
        }
        x();
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public boolean j(String str) {
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        return k(ClipData.newPlainText(PayChannel.IconContentVO.TYPE_TEXT, str));
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public boolean k(ClipData clipData) {
        boolean e = this.v.e(clipData);
        if (m()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u0007370", "0");
            l(F(clipData));
            return e;
        }
        x();
        return e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void l(final com.xunmeng.pinduoduo.clipboard.a aVar) {
        if (aVar != null) {
            if (!aVar.g(this.q)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u000735K", "0");
                Logger.logI("Pdd.DefaultPddCM", "cm data save timestamp: " + aVar.k(), "0");
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.r);
                while (V.hasNext()) {
                    final i iVar = (i) V.next();
                    ThreadPool.getInstance().computeTask(ThreadBiz.SA, "DefaultPddCM#handleNewCMData", new Runnable() { // from class: com.xunmeng.pinduoduo.clipboard.manager.e.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.xunmeng.pinduoduo.clipboard.d dVar = (com.xunmeng.pinduoduo.clipboard.d) com.xunmeng.pinduoduo.aop_defensor.l.h(e.this.s, iVar);
                            if (!(dVar instanceof com.xunmeng.pinduoduo.clipboard.c.e)) {
                                com.xunmeng.pinduoduo.clipboard.a e = com.xunmeng.pinduoduo.clipboard.a.e(aVar);
                                if (dVar == null) {
                                    dVar = new com.xunmeng.pinduoduo.clipboard.d();
                                }
                                iVar.b(e.this.A(e, dVar));
                                return;
                            }
                            iVar.b(aVar);
                        }
                    });
                }
            }
            this.q = aVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public com.xunmeng.pinduoduo.clipboard.a x() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000735y", "0");
        com.xunmeng.pinduoduo.clipboard.a c = c();
        l(c);
        return c;
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public void z(com.xunmeng.pinduoduo.clipboard.b bVar, final d dVar, final com.xunmeng.pinduoduo.clipboard.d dVar2) {
        h(bVar, new d() { // from class: com.xunmeng.pinduoduo.clipboard.manager.e.3
            @Override // com.xunmeng.pinduoduo.clipboard.manager.d
            public void c(com.xunmeng.pinduoduo.clipboard.a aVar) {
                if (aVar != null) {
                    aVar = com.xunmeng.pinduoduo.clipboard.a.e(aVar);
                }
                dVar.c(e.this.A(aVar, dVar2));
            }
        });
    }

    public e(com.xunmeng.pinduoduo.clipboard.d.b bVar) {
        this.v = bVar;
        f();
        com.aimi.android.common.g.c.h(this.f13346a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H() {
        if (m()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000738A", "0");
        } else if (com.aimi.android.common.g.c.f().g()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000738B", "0");
            this.u = true;
        } else {
            com.xunmeng.pinduoduo.clipboard.a x = x();
            Logger.logI("Pdd.DefaultPddCM", "onPrimaryCMChanged: " + x, "0");
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.t);
            while (V.hasNext()) {
                ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener = (ClipboardManager.OnPrimaryClipChangedListener) V.next();
                ThreadPool threadPool = ThreadPool.getInstance();
                ThreadBiz threadBiz = ThreadBiz.SA;
                onPrimaryClipChangedListener.getClass();
                threadPool.computeTask(threadBiz, "cm_dispatch_changed_raw", h.a(onPrimaryClipChangedListener));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0065  */
    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.xunmeng.pinduoduo.clipboard.c g(com.xunmeng.pinduoduo.clipboard.b r13) {
        /*
            r12 = this;
            boolean r0 = r12.m()
            r1 = 0
            java.lang.String r2 = "0"
            java.lang.String r3 = ""
            r4 = 0
            if (r0 == 0) goto L17
            java.lang.String r13 = "\u0005\u0007368"
            com.xunmeng.core.log.Logger.logI(r3, r13, r2)
            com.xunmeng.pinduoduo.clipboard.c r13 = new com.xunmeng.pinduoduo.clipboard.c
            r13.<init>(r1, r4)
            return r13
        L17:
            com.xunmeng.pinduoduo.clipboard.a r0 = r12.q
            r5 = 1
            if (r0 != 0) goto L27
            java.lang.String r0 = "\u0005\u000736o"
            com.xunmeng.core.log.Logger.logI(r3, r0, r2)
            com.xunmeng.pinduoduo.clipboard.a r0 = r12.x()
        L25:
            r5 = 0
            goto L5d
        L27:
            java.lang.Long r0 = com.xunmeng.pinduoduo.basekit.util.TimeStamp.getRealLocalTime()
            long r6 = com.xunmeng.pinduoduo.aop_defensor.p.c(r0)
            com.xunmeng.pinduoduo.clipboard.a r0 = r12.q
            long r8 = r0.l()
            long r6 = r6 - r8
            long r8 = r13.c()
            r10 = 0
            int r0 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r0 < 0) goto L46
            int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r0 <= 0) goto L46
            r0 = 1
            goto L47
        L46:
            r0 = 0
        L47:
            boolean r6 = r13.b()
            if (r6 == 0) goto L53
            if (r0 == 0) goto L50
            goto L53
        L50:
            com.xunmeng.pinduoduo.clipboard.a r0 = r12.q
            goto L5d
        L53:
            java.lang.String r0 = "\u0005\u000736p"
            com.xunmeng.core.log.Logger.logI(r3, r0, r2)
            com.xunmeng.pinduoduo.clipboard.a r0 = r12.x()
            goto L25
        L5d:
            if (r0 != 0) goto L65
            com.xunmeng.pinduoduo.clipboard.c r13 = new com.xunmeng.pinduoduo.clipboard.c
            r13.<init>(r1, r4)
            return r13
        L65:
            boolean r13 = r13.a()
            if (r13 != 0) goto L7b
            boolean r13 = r0.m()
            if (r13 == 0) goto L7b
            com.xunmeng.pinduoduo.clipboard.c r13 = new com.xunmeng.pinduoduo.clipboard.c
            com.xunmeng.pinduoduo.clipboard.a r0 = com.xunmeng.pinduoduo.clipboard.a.f(r0)
            r13.<init>(r0, r5)
            return r13
        L7b:
            com.xunmeng.pinduoduo.clipboard.c r13 = new com.xunmeng.pinduoduo.clipboard.c
            com.xunmeng.pinduoduo.clipboard.a r0 = com.xunmeng.pinduoduo.clipboard.a.e(r0)
            r13.<init>(r0, r5)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.clipboard.manager.e.g(com.xunmeng.pinduoduo.clipboard.b):com.xunmeng.pinduoduo.clipboard.c");
    }

    @Override // com.xunmeng.pinduoduo.clipboard.manager.l
    public com.xunmeng.pinduoduo.clipboard.c y(com.xunmeng.pinduoduo.clipboard.b bVar, com.xunmeng.pinduoduo.clipboard.d dVar) {
        com.xunmeng.pinduoduo.clipboard.c g = g(bVar);
        com.xunmeng.pinduoduo.clipboard.a a2 = g.a();
        if (a2 != null) {
            a2 = com.xunmeng.pinduoduo.clipboard.a.e(a2);
        }
        return new com.xunmeng.pinduoduo.clipboard.c(A(a2, dVar), g.b());
    }

    protected boolean m() {
        return false;
    }
}
