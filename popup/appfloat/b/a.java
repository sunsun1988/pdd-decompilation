package com.xunmeng.pinduoduo.popup.appfloat.b;

import android.app.Activity;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.a.a;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.interfaces.n;
import com.xunmeng.pinduoduo.popup.appfloat.a.e;
import com.xunmeng.pinduoduo.popup.appfloat.b.a;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.highlayer.a.b;
import com.xunmeng.pinduoduo.popup.highlayer.g;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ShowModel;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.template.base.k;
import com.xunmeng.pinduoduo.popup.template.base.l;
import com.xunmeng.pinduoduo.popup.template.base.m;
import com.xunmeng.pinduoduo.popup.u.f;
import com.xunmeng.pinduoduo.util.ac;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends k implements g {
    private boolean A;
    private boolean B;
    private e C;
    private Map<Activity, Boolean> D;
    private final Map<String, Object> E;
    private b.a F;
    private final com.xunmeng.pinduoduo.aa.b G;
    private l H;
    private a.InterfaceC0354a I;
    private boolean z;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.popup.appfloat.b.a$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 implements a.InterfaceC0354a {
        AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: g */
        public void f(PageStack pageStack) {
            Activity c = com.xunmeng.pinduoduo.aa.a.a().c();
            if ((c instanceof BaseActivity) && ((BaseActivity) c).getPageStack() != pageStack) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074qM", "0");
                return;
            }
            com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) com.xunmeng.pinduoduo.aop_defensor.l.h(a.this.v, c);
            if (cVar == null) {
                a.this.f(c);
            } else if (a.this.g(c)) {
                a.this.l(cVar, c, pageStack.getPageSn());
            }
        }

        @Override // com.xunmeng.pinduoduo.api_router.a.a.InterfaceC0354a
        public void b(final PageStack pageStack) {
            com.xunmeng.pinduoduo.operation.a.b.a().post("AppHighLayerTemplate#onEnter", new Runnable(this, pageStack) { // from class: com.xunmeng.pinduoduo.popup.appfloat.b.b

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass3 f19376a;
                private final PageStack b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19376a.f(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19376a = this;
                    this.b = pageStack;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.api_router.a.a.InterfaceC0354a
        public void d(final PageStack pageStack) {
            com.xunmeng.pinduoduo.operation.a.b.a().post("AppHighLayerTemplate#onUpdate", new Runnable(this, pageStack) { // from class: com.xunmeng.pinduoduo.popup.appfloat.b.c

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass3 f19377a;
                private final PageStack b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19377a.e(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19377a = this;
                    this.b = pageStack;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.api_router.a.a.InterfaceC0354a
        public void c(PageStack pageStack) {
        }
    }

    private boolean J(Activity activity) {
        if (activity != null && !activity.isFinishing()) {
            return true;
        }
        return false;
    }

    public void a(String str) {
        for (Activity activity : this.v.keySet()) {
            if (activity != null && TextUtils.equals(str, String.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(activity)))) {
                if (!g(activity)) {
                    b(false, activity);
                    return;
                }
                return;
            }
        }
    }

    public void b(boolean z, Activity activity) {
        com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) com.xunmeng.pinduoduo.aop_defensor.l.h(this.v, activity);
        if (cVar != null) {
            cVar.setCoordinatorVisibility(z);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public void build(com.xunmeng.pinduoduo.popup.i.e eVar, PopupEntity popupEntity, n nVar) {
        this.popupTemplateHost = eVar;
        this.dataEntity = nVar;
        this.statJson = new JSONObject();
        if (!TextUtils.isEmpty(popupEntity.getStatData())) {
            try {
                this.statJson = com.xunmeng.pinduoduo.aop_defensor.k.a(popupEntity.getStatData());
            } catch (JSONException unused) {
            }
        }
        j.c().h(this);
    }

    public void c(Activity activity, boolean z) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.D, activity, Boolean.valueOf(z));
    }

    public void d(Activity activity) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.D, activity, true);
    }

    public void e(Activity activity) {
        this.D.remove(activity);
    }

    public boolean g(Activity activity) {
        e eVar = this.C;
        if (eVar == null) {
            return false;
        }
        return eVar.d(activity, this.D);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public CompleteModel getCompleteModel() {
        for (com.xunmeng.pinduoduo.popup.template.base.a aVar : new HashSet(this.v.values())) {
            CompleteModel completeModel = aVar.getCompleteModel();
            if (completeModel != null) {
                return completeModel;
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public ShowModel getShowModel() {
        for (com.xunmeng.pinduoduo.popup.template.base.a aVar : new HashSet(this.v.values())) {
            ShowModel showModel = aVar.getShowModel();
            if (showModel != null) {
                return showModel;
            }
        }
        return null;
    }

    public void i(boolean z) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.v.values()));
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) V.next();
            if (cVar instanceof com.xunmeng.pinduoduo.popup.template.highlayer.a) {
                ((com.xunmeng.pinduoduo.popup.template.highlayer.a) cVar).setUserVisibleHint(z);
            }
        }
    }

    public boolean j() {
        if (ac.c(this.v)) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.v.values()));
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) V.next();
            if (cVar instanceof com.xunmeng.pinduoduo.popup.template.highlayer.a) {
                return ((com.xunmeng.pinduoduo.popup.template.highlayer.a) cVar).getUserVisibleHint();
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public void load() {
        if (this.z) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074qf", "0");
            return;
        }
        this.z = true;
        lambda$moveToState$2$AbstractPopupTemplate(PopupState.LOADING);
        f(com.xunmeng.pinduoduo.aa.a.a().c());
        com.xunmeng.pinduoduo.aa.a.a().f(this.G);
        com.xunmeng.pinduoduo.api_router.a.a.a().s(this.I);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public void onPopupEntityUpdate(PopupEntity popupEntity) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.v.values()));
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.popup.base.c) V.next()).onPopupEntityUpdate(popupEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void realDismiss(int i) {
        if (this.A) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074qx", "0");
            return;
        }
        this.A = true;
        lambda$moveToState$2$AbstractPopupTemplate(PopupState.DISMISSED);
        for (com.xunmeng.pinduoduo.popup.template.base.a aVar : this.v.values()) {
            aVar.dismiss(-11);
        }
        com.xunmeng.pinduoduo.aa.a.a().g(this.G);
        com.xunmeng.pinduoduo.api_router.a.a.a().t(this.I);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a, com.xunmeng.pinduoduo.popup.base.c
    public void setCoordinatorVisibility(boolean z) {
        this.B = z;
        b(z, com.xunmeng.pinduoduo.aa.a.a().c());
    }

    public a(PopupEntity popupEntity) {
        super(popupEntity);
        this.z = false;
        this.A = false;
        this.B = true;
        this.D = new WeakHashMap();
        this.E = new HashMap();
        this.G = new com.xunmeng.pinduoduo.aa.b() { // from class: com.xunmeng.pinduoduo.popup.appfloat.b.a.1
            private void d(Activity activity) {
                com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) com.xunmeng.pinduoduo.aop_defensor.l.h(a.this.v, activity);
                if (cVar != null) {
                    cVar.dismiss(-4);
                }
                a.this.v.remove(activity);
            }

            @Override // com.xunmeng.pinduoduo.aa.b, com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityStarted(Activity activity) {
                a.this.f(activity);
            }

            @Override // com.xunmeng.pinduoduo.aa.b, com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPaused(Activity activity) {
                super.onActivityPaused(activity);
                if (activity.isFinishing()) {
                    d(activity);
                }
            }

            @Override // com.xunmeng.pinduoduo.aa.b, com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityResumed(Activity activity) {
                if (com.xunmeng.pinduoduo.popup.g.b.h()) {
                    a.this.f(activity);
                }
            }

            @Override // com.xunmeng.pinduoduo.aa.b, com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(Activity activity) {
                d(activity);
            }
        };
        this.H = new l() { // from class: com.xunmeng.pinduoduo.popup.appfloat.b.a.2
            @Override // com.xunmeng.pinduoduo.popup.template.base.l
            public void d(com.xunmeng.pinduoduo.popup.base.c cVar, boolean z, int i) {
                if (i == -5 || i == -4) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074q8\u0005\u0007%s", "0", Integer.valueOf(i));
                    if (!z || com.xunmeng.pinduoduo.popup.u.k.b(cVar) || !a.this.y(cVar)) {
                        return;
                    }
                }
                if (a.this.completeResult == null && cVar.getCompleteResult() != null) {
                    a.this.completeResult = cVar.getCompleteResult();
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074qL\u0005\u0007%s", "0", Integer.valueOf(i));
                a.this.dismiss(i);
            }

            @Override // com.xunmeng.pinduoduo.popup.template.base.l
            public void f(com.xunmeng.pinduoduo.popup.base.c cVar, int i, String str) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074rr\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", cVar.getPopupEntity().getPopupName(), Integer.valueOf(i), str);
                if (a.this.isLoading()) {
                    a.this.onLoadError(i, str);
                }
            }

            @Override // com.xunmeng.pinduoduo.popup.template.base.l
            public void g(com.xunmeng.pinduoduo.popup.base.c cVar, PopupState popupState, PopupState popupState2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074qP\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", cVar.getPopupEntity().getPopupName(), popupState, popupState2);
                if (popupState2 == PopupState.IMPRN && a.this.isLoading()) {
                    a.this.show();
                }
            }

            @Override // com.xunmeng.pinduoduo.popup.template.base.l
            public void b(com.xunmeng.pinduoduo.popup.base.c cVar, ForwardModel forwardModel) {
                a.this.onClickConfirm(forwardModel);
            }

            @Override // com.xunmeng.pinduoduo.popup.template.base.l
            public void c(com.xunmeng.pinduoduo.popup.base.c cVar, int i) {
                a.this.onClickDismiss(i);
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
        this.I = new AnonymousClass3();
    }

    public void f(Activity activity) {
        if (isDismissed()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074qy", "0");
        } else if (!J(activity)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074qz", "0");
        } else if (!(activity instanceof BaseActivity)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074qA\u0005\u0007%s", "0", activity.getClass().getName());
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.h(this.v, activity) != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074qB", "0");
        } else if (!com.xunmeng.pinduoduo.popup.u.k.b(this) && isImpring()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074qC", "0");
        } else if (!g(activity)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074qD", "0");
        } else {
            com.xunmeng.pinduoduo.popup.template.highlayer.a aVar = null;
            com.xunmeng.pinduoduo.popup.base.c b = ((com.xunmeng.pinduoduo.popup.template.b.a) Router.build("POPUP_TEMPLATE_FACTORY").getGlobalService(com.xunmeng.pinduoduo.popup.template.b.a.class)).b(new com.xunmeng.pinduoduo.popup.i.b(activity, f.a(activity)), this.popupEntity);
            if (b instanceof com.xunmeng.pinduoduo.popup.template.highlayer.a) {
                for (Map.Entry<String, Object> entry : this.E.entrySet()) {
                    ((com.xunmeng.pinduoduo.popup.template.highlayer.a) b).k(entry.getKey(), entry.getValue());
                }
                aVar = (com.xunmeng.pinduoduo.popup.template.highlayer.a) b;
                aVar.m(this.F);
                b.addTemplateListener(this.H);
                b.setParentTemplate(this);
                b.setCoordinatorVisibility(this.B);
                if (this.completeCallback != null) {
                    b.setCompleteCallback(this.completeCallback);
                }
                b.load();
            }
            if (aVar != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.v, activity, aVar);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.g
    public void k(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.E, str, obj);
        }
    }

    public void l(com.xunmeng.pinduoduo.popup.base.c cVar, Activity activity, String str) {
        if (isDismissed()) {
            return;
        }
        cVar.updateTemplateHost(new com.xunmeng.pinduoduo.popup.i.b(activity, str));
    }

    public void h(e eVar) {
        this.C = eVar;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.g
    public void m(b.a aVar) {
        this.F = aVar;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void complete(int i, Object obj) {
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public Class<? extends n> getSupportDataEntityClazz() {
        return null;
    }
}
