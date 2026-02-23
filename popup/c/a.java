package com.xunmeng.pinduoduo.popup.c;

import android.app.Activity;
import android.os.SystemClock;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.popup.base.PopupIdentity;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.e.a;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.h.f;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.i.e;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.network.WhereCondition;
import com.xunmeng.pinduoduo.popup.r.g;
import com.xunmeng.pinduoduo.popup.s.d;
import com.xunmeng.pinduoduo.popup.template.base.l;
import com.xunmeng.pinduoduo.popup.template.base.m;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ac;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements d {
    private static volatile a u;
    private static volatile boolean v;

    /* renamed from: a  reason: collision with root package name */
    public final List<com.xunmeng.pinduoduo.popup.base.c> f19383a = Collections.synchronizedList(new ArrayList());
    public final com.xunmeng.pinduoduo.popup.entity.b b = new com.xunmeng.pinduoduo.popup.entity.b("-10001");
    private final List<PopupEntity> w = new ArrayList();
    public com.xunmeng.pinduoduo.popup.c.c.a c = null;
    public int d = 0;
    private final e x = new com.xunmeng.pinduoduo.popup.i.a();
    public final List<com.xunmeng.pinduoduo.popup.c.a.a> e = new ArrayList();
    public final List<l> f = Collections.synchronizedList(new ArrayList());
    public final Map<PopupEntity, Long> g = new HashMap();
    private final com.xunmeng.pinduoduo.aa.b y = new com.xunmeng.pinduoduo.aa.b() { // from class: com.xunmeng.pinduoduo.popup.c.a.1
        @Override // com.xunmeng.pinduoduo.aa.b
        public void h() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074qZ", "0");
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(a.this.f19383a));
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) V.next();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074rj\u0005\u0007%s", "0", cVar.getPopupEntity().getPopupName());
                cVar.dismiss(-4);
            }
            a.this.b.d();
            a.this.d = 0;
        }

        @Override // com.xunmeng.pinduoduo.aa.b
        public void m_() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074qX", "0");
            a.t(a.this);
            if (a.this.c != null) {
                a.this.c.b();
                a.this.c = null;
            }
            a aVar = a.this;
            aVar.c = new com.xunmeng.pinduoduo.popup.c.c.d(aVar);
            a.this.c.a();
        }

        @Override // com.xunmeng.pinduoduo.aa.b
        public void n_() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074qY", "0");
            if (a.this.c != null) {
                a.this.c.b();
                a.this.c = null;
            }
        }
    };
    private final l z = new l() { // from class: com.xunmeng.pinduoduo.popup.c.a.2
        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void b(com.xunmeng.pinduoduo.popup.base.c cVar, ForwardModel forwardModel) {
            cVar.getPopupEntity().markConfirm();
            j.i().e(cVar, forwardModel);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(a.this.f));
            while (V.hasNext()) {
                ((l) V.next()).b(cVar, forwardModel);
            }
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void c(com.xunmeng.pinduoduo.popup.base.c cVar, int i) {
            cVar.getPopupEntity().markClose();
            j.i().f(cVar, i);
            ArrayList arrayList = new ArrayList(a.this.f);
            if (i == 5) {
                j.n().d(cVar.getPopupEntity());
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V.hasNext()) {
                ((l) V.next()).c(cVar, i);
            }
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void d(com.xunmeng.pinduoduo.popup.base.c cVar, boolean z, int i) {
            j.t().a(cVar.getPopupEntity(), z, i);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(a.this.f));
            while (V.hasNext()) {
                ((l) V.next()).d(cVar, z, i);
            }
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void f(com.xunmeng.pinduoduo.popup.base.c cVar, int i, String str) {
            j.i().h(cVar.getPopupEntity(), str);
            PopupEntity popupEntity = cVar.getPopupEntity();
            if (com.xunmeng.pinduoduo.popup.base.b.a(i) && j.o().c(popupEntity)) {
                ActivityToastUtil.showActivityToast(com.xunmeng.pinduoduo.aa.a.a().c(), ImString.get(R.string.app_popup_network_timeout));
            }
            g.b(com.xunmeng.pinduoduo.aa.a.a().c(), i, str, cVar.getPopupEntity());
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(a.this.f));
            while (V.hasNext()) {
                ((l) V.next()).f(cVar, i, str);
            }
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void g(com.xunmeng.pinduoduo.popup.base.c cVar, PopupState popupState, PopupState popupState2) {
            PopupEntity popupEntity = cVar.getPopupEntity();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074qW\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPopupName(), popupState, popupState2);
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass3.f19385a, popupState2.ordinal());
            if (b != 1) {
                if (b != 2) {
                    if (b == 3) {
                        a.this.f19383a.remove(cVar);
                        a.this.o();
                    }
                } else {
                    popupEntity.markImpr();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(a.this.g, popupEntity, TimeStamp.getRealLocalTime());
                    j.i().d(cVar, 0);
                    j.n().b(popupEntity.getId());
                    a.this.b.b(popupEntity.getId());
                    com.xunmeng.pinduoduo.popup.c.a.e eVar = new com.xunmeng.pinduoduo.popup.c.a.e();
                    eVar.a(popupEntity.getPopupRequest().y());
                    eVar.c(popupEntity.getPopupRequest().z());
                    Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(a.this.e);
                    while (V.hasNext()) {
                        ((com.xunmeng.pinduoduo.popup.c.a.a) V.next()).f(eVar, popupEntity);
                    }
                }
            } else {
                a.this.f19383a.add(cVar);
                a.this.o();
                popupEntity.markLoad();
                j.i().c(cVar, 0);
            }
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(a.this.f);
            while (V2.hasNext()) {
                ((l) V2.next()).g(cVar, popupState, popupState2);
            }
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void i(com.xunmeng.pinduoduo.popup.base.c cVar, String str, String str2) {
            m.h(this, cVar, str, str2);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void h(com.xunmeng.pinduoduo.popup.base.c cVar) {
            m.f(this, cVar);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void e(com.xunmeng.pinduoduo.popup.base.c cVar, boolean z) {
            m.c(this, cVar, z);
        }
    };

    public boolean n() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074rD\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(this.w)));
        if (ac.a(this.w)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074rT", "0");
            return false;
        }
        com.xunmeng.pinduoduo.popup.h.a.a aVar = new com.xunmeng.pinduoduo.popup.h.a.a(this);
        com.xunmeng.pinduoduo.popup.z.a.a aVar2 = new com.xunmeng.pinduoduo.popup.z.a.a(this, this.z);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.w);
        boolean z = false;
        while (V.hasNext()) {
            PopupEntity popupEntity = (PopupEntity) V.next();
            f b = aVar.b(popupEntity);
            if (b.w()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074sg\u0005\u0007%s", "0", b.t());
                V.remove();
                j.i().g(popupEntity, b.t());
                com.xunmeng.pinduoduo.popup.l.a q = j.q();
                q.b("过滤", popupEntity, "弹窗[" + popupEntity.getPopupName() + "], 被过滤，无法展示，原因是：" + b.t());
            } else if (!b.x()) {
                V.remove();
                if (!aVar2.a(popupEntity)) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074sw\u0005\u0007%s", "0", popupEntity.getPopupName());
                } else {
                    z = true;
                }
            }
        }
        return z;
    }

    @Override // com.xunmeng.pinduoduo.popup.s.a
    public void refreshWaitingPool(List<PopupEntity> list) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074rh\u0005\u0007%s", "0", this.w);
        this.w.clear();
        this.w.addAll(list);
        Collections.sort(this.w);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ri\u0005\u0007%s", "0", this.w);
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.popup.c.a$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19385a;

        static {
            int[] iArr = new int[PopupState.values().length];
            f19385a = iArr;
            try {
                iArr[PopupState.LOADING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19385a[PopupState.IMPRN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19385a[PopupState.DISMISSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static a h() {
        if (u == null) {
            synchronized (a.class) {
                if (u == null) {
                    u = new a();
                }
            }
        }
        return u;
    }

    static /* synthetic */ int t(a aVar) {
        int i = aVar.d;
        aVar.d = i + 1;
        return i;
    }

    @Override // com.xunmeng.pinduoduo.popup.s.a
    public List<com.xunmeng.pinduoduo.popup.base.c> getShowingFloatTemplates() {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.f19383a));
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) V.next();
            if (cVar.getPopupEntity().getDisplayType() == 1) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.popup.s.a
    public com.xunmeng.pinduoduo.popup.base.c getShowingFullscreenTemplate() {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.f19383a));
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) V.next();
            if (cVar.getPopupEntity().getDisplayType() == 0) {
                return cVar;
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.popup.s.a
    public List<String> getShowingList() {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f19383a);
        while (V.hasNext()) {
            arrayList.add(((com.xunmeng.pinduoduo.popup.base.c) V.next()).getPopupEntity().getId());
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.popup.s.a
    public List<com.xunmeng.pinduoduo.popup.base.c> getShowingTemplates() {
        return new ArrayList(this.f19383a);
    }

    public void i() {
        Logger.logI("UniPopup.GlobalPopupManager", "init", "0");
        if (!v) {
            com.xunmeng.pinduoduo.aa.a.a().f(this.y);
            this.e.add(new com.xunmeng.pinduoduo.popup.c.a.b());
            v = true;
        }
    }

    public com.xunmeng.pinduoduo.popup.c.a.a j(String str) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.e);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.popup.c.a.a aVar = (com.xunmeng.pinduoduo.popup.c.a.a) V.next();
            if (TextUtils.equals(aVar.e(), str)) {
                return aVar;
            }
        }
        return null;
    }

    public com.xunmeng.pinduoduo.popup.c.a.e k() {
        com.xunmeng.pinduoduo.popup.c.a.e eVar = new com.xunmeng.pinduoduo.popup.c.a.e();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.e);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.popup.c.a.a aVar = (com.xunmeng.pinduoduo.popup.c.a.a) V.next();
            if (aVar.d() == 1) {
                eVar.f(aVar.a());
            }
        }
        return eVar;
    }

    public com.xunmeng.pinduoduo.popup.network.b m(Map<String, String> map, int i, WhereCondition whereCondition, a.AbstractC0786a abstractC0786a) {
        HashMap hashMap = new HashMap(1);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "request_display_type", Integer.valueOf(i));
        return j.m().a(this, hashMap, null, map, whereCondition, abstractC0786a, new com.xunmeng.pinduoduo.popup.p.a());
    }

    public void o() {
        if (ac.a(this.f19383a)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074t1", "0");
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f19383a);
        while (V.hasNext()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074t2\u0005\u0007%s", "0", ((com.xunmeng.pinduoduo.popup.base.c) V.next()).getPopupEntity().getPopupName());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(final ICommonCallBack iCommonCallBack) {
        int i;
        CountDownLatch countDownLatch;
        Map<String, String> map;
        final com.xunmeng.pinduoduo.popup.c.a.e eVar = new com.xunmeng.pinduoduo.popup.c.a.e();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.e);
        char c = 0;
        int i2 = 0;
        while (true) {
            i = 1;
            if (!V.hasNext()) {
                break;
            }
            com.xunmeng.pinduoduo.popup.c.a.a aVar = (com.xunmeng.pinduoduo.popup.c.a.a) V.next();
            if (aVar.d() == 0) {
                if (aVar.c()) {
                    com.xunmeng.pinduoduo.popup.c.a.e a2 = aVar.a();
                    Object[] objArr = new Object[2];
                    objArr[0] = aVar.e();
                    if (a2 != null) {
                        map = a2.d();
                    } else {
                        map = com.pushsdk.a.d;
                    }
                    objArr[1] = map;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074tl\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                    eVar.f(a2);
                } else {
                    i2++;
                }
            }
        }
        if (i2 == 0) {
            iCommonCallBack.invoke(0, eVar);
            return;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        CountDownLatch countDownLatch2 = new CountDownLatch(i2);
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.e);
        while (V2.hasNext()) {
            final com.xunmeng.pinduoduo.popup.c.a.a aVar2 = (com.xunmeng.pinduoduo.popup.c.a.a) V2.next();
            if (!aVar2.c() && aVar2.d() == 0) {
                final long uptimeMillis = SystemClock.uptimeMillis();
                Object[] objArr2 = new Object[i];
                objArr2[c] = aVar2.e();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074tK\u0005\u0007%s", "0", objArr2);
                final CountDownLatch countDownLatch3 = countDownLatch2;
                countDownLatch = countDownLatch2;
                aVar2.b(new ICommonCallBack(uptimeMillis, aVar2, eVar, countDownLatch3, atomicBoolean, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.popup.c.c

                    /* renamed from: a  reason: collision with root package name */
                    private final long f19392a;
                    private final com.xunmeng.pinduoduo.popup.c.a.a b;
                    private final com.xunmeng.pinduoduo.popup.c.a.e c;
                    private final CountDownLatch d;
                    private final AtomicBoolean e;
                    private final ICommonCallBack f;

                    @Override // com.aimi.android.common.callback.ICommonCallBack
                    public void invoke(int i3, Object obj) {
                        a.s(this.f19392a, this.b, this.c, this.d, this.e, this.f, i3, (com.xunmeng.pinduoduo.popup.c.a.e) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f19392a = uptimeMillis;
                        this.b = aVar2;
                        this.c = eVar;
                        this.d = countDownLatch3;
                        this.e = atomicBoolean;
                        this.f = iCommonCallBack;
                    }
                });
            } else {
                countDownLatch = countDownLatch2;
            }
            countDownLatch2 = countDownLatch;
            c = 0;
            i = 1;
        }
        try {
            if (!countDownLatch2.await(com.xunmeng.pinduoduo.popup.d.a.b.a().d(), TimeUnit.MILLISECONDS)) {
                atomicBoolean.set(true);
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074tZ", "0");
            }
        } catch (InterruptedException e) {
            ThrowableExtension.printStackTrace(e);
        }
        com.xunmeng.pinduoduo.popup.c.a.e eVar2 = new com.xunmeng.pinduoduo.popup.c.a.e();
        eVar2.f(eVar);
        eVar.d().clear();
        eVar.e().clear();
        iCommonCallBack.invoke(0, eVar2);
    }

    private a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void s(long j, com.xunmeng.pinduoduo.popup.c.a.a aVar, com.xunmeng.pinduoduo.popup.c.a.e eVar, CountDownLatch countDownLatch, AtomicBoolean atomicBoolean, ICommonCallBack iCommonCallBack, int i, com.xunmeng.pinduoduo.popup.c.a.e eVar2) {
        Map<String, String> map;
        long uptimeMillis = SystemClock.uptimeMillis() - j;
        Object[] objArr = new Object[3];
        objArr[0] = aVar.e();
        objArr[1] = Long.valueOf(uptimeMillis);
        if (eVar2 != null) {
            map = eVar2.d();
        } else {
            map = com.pushsdk.a.d;
        }
        objArr[2] = map;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074ul\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        eVar.f(eVar2);
        countDownLatch.countDown();
        if (countDownLatch.getCount() == 0 && atomicBoolean.get()) {
            iCommonCallBack.invoke(0, eVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.s.a
    public com.xunmeng.pinduoduo.popup.page.c getPopupPage() {
        return com.xunmeng.pinduoduo.popup.s.b.b(this);
    }

    public void l(final ICommonCallBack<com.xunmeng.pinduoduo.popup.c.a.e> iCommonCallBack) {
        ThreadPool.getInstance().computeTask(ThreadBiz.Popup, "GlobalPopupManager#prepareFullscreenBizParams", new Runnable(this, iCommonCallBack) { // from class: com.xunmeng.pinduoduo.popup.c.b

            /* renamed from: a  reason: collision with root package name */
            private final a f19389a;
            private final ICommonCallBack b;

            @Override // java.lang.Runnable
            public void run() {
                this.f19389a.r(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19389a = this;
                this.b = iCommonCallBack;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.popup.s.d
    public List<PopupInfoModel> p(Activity activity, List<PopupIdentity> list) {
        List<com.xunmeng.pinduoduo.popup.base.c> showingFloatTemplates = getShowingFloatTemplates();
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(showingFloatTemplates);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) V.next();
            if (cVar instanceof com.xunmeng.pinduoduo.popup.appfloat.b.a) {
                PopupEntity popupEntity = cVar.getPopupEntity();
                if (list.contains(popupEntity)) {
                    com.xunmeng.pinduoduo.popup.appfloat.b.a aVar = (com.xunmeng.pinduoduo.popup.appfloat.b.a) cVar;
                    aVar.c(activity, true);
                    aVar.f(activity);
                    arrayList.add(popupEntity);
                }
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.popup.s.d
    public List<PopupInfoModel> q(Activity activity, List<PopupIdentity> list) {
        List<com.xunmeng.pinduoduo.popup.base.c> showingFloatTemplates = getShowingFloatTemplates();
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(showingFloatTemplates);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) V.next();
            if (cVar instanceof com.xunmeng.pinduoduo.popup.appfloat.b.a) {
                PopupEntity popupEntity = cVar.getPopupEntity();
                if (list.contains(popupEntity)) {
                    ((com.xunmeng.pinduoduo.popup.appfloat.b.a) cVar).c(activity, false);
                    arrayList.add(popupEntity);
                }
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.popup.s.a
    public com.xunmeng.pinduoduo.popup.entity.b getDisplayTips() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.popup.s.a
    public int getExposureCount() {
        return this.d;
    }

    @Override // com.xunmeng.pinduoduo.popup.s.a
    public String getPageSn() {
        return "-10001";
    }

    @Override // com.xunmeng.pinduoduo.popup.s.a
    public Map<PopupEntity, Long> getShownPopups() {
        return this.g;
    }

    @Override // com.xunmeng.pinduoduo.popup.s.a
    public e getTemplateHost() {
        return this.x;
    }

    @Override // com.xunmeng.pinduoduo.popup.s.a
    public List<PopupEntity> getWaitingPool() {
        return this.w;
    }
}
