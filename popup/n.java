package com.xunmeng.pinduoduo.popup;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.entity.PopupInfoModel;
import com.xunmeng.pinduoduo.popup.interfaces.IPopupManager;
import com.xunmeng.pinduoduo.popup.interfaces.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class n implements com.xunmeng.pinduoduo.popup.interfaces.a {
    private final List<IPopupManager> p = Collections.synchronizedList(new ArrayList());
    private final List<a.InterfaceC0787a> q = Collections.synchronizedList(new ArrayList());
    private final List<Object> r = Collections.synchronizedList(new ArrayList());

    /* renamed from: a  reason: collision with root package name */
    public final List<com.xunmeng.pinduoduo.popup.template.base.g> f19454a = Collections.synchronizedList(new ArrayList());
    private Map<String, WeakReference<com.xunmeng.pinduoduo.popup.base.c>> s = Collections.synchronizedMap(new HashMap());
    public Map<Fragment, com.xunmeng.pinduoduo.popup.template.base.g> b = new WeakHashMap();
    public List<com.xunmeng.pinduoduo.popup.template.base.l> c = Collections.synchronizedList(new ArrayList());
    private com.xunmeng.pinduoduo.popup.template.base.l t = new com.xunmeng.pinduoduo.popup.highlayer.j() { // from class: com.xunmeng.pinduoduo.popup.n.1
        @Override // com.xunmeng.pinduoduo.popup.highlayer.j, com.xunmeng.pinduoduo.popup.template.base.l
        public void g(com.xunmeng.pinduoduo.popup.base.c cVar, PopupState popupState, PopupState popupState2) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(n.this.f19454a));
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.popup.template.base.g gVar = (com.xunmeng.pinduoduo.popup.template.base.g) V.next();
                if (gVar != null) {
                    gVar.a(cVar.getPopupEntity(), popupState, popupState2);
                }
            }
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(n.this.c));
            while (V2.hasNext()) {
                com.xunmeng.pinduoduo.popup.template.base.l lVar = (com.xunmeng.pinduoduo.popup.template.base.l) V2.next();
                if (lVar != null) {
                    lVar.g(cVar, popupState, popupState2);
                }
            }
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(cVar.getHostPageContext(), "page_id");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            HashMap hashMap = new HashMap(n.this.b);
            for (Fragment fragment : hashMap.keySet()) {
                if ((fragment instanceof com.aimi.android.common.interfaces.c) && TextUtils.equals((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(((com.aimi.android.common.interfaces.c) fragment).getPageContext(), "page_id"), str)) {
                    com.xunmeng.pinduoduo.popup.template.base.g gVar2 = (com.xunmeng.pinduoduo.popup.template.base.g) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, fragment);
                    if (gVar2 != null) {
                        gVar2.a(cVar.getPopupEntity(), popupState, popupState2);
                        return;
                    }
                    return;
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.popup.highlayer.j, com.xunmeng.pinduoduo.popup.template.base.l
        public void h(com.xunmeng.pinduoduo.popup.base.c cVar) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(n.this.c));
            while (V.hasNext()) {
                ((com.xunmeng.pinduoduo.popup.template.base.l) V.next()).h(cVar);
            }
        }

        @Override // com.xunmeng.pinduoduo.popup.highlayer.j
        public void j(com.xunmeng.pinduoduo.popup.base.c cVar, float f) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(n.this.c));
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.popup.template.base.l lVar = (com.xunmeng.pinduoduo.popup.template.base.l) V.next();
                if (lVar instanceof com.xunmeng.pinduoduo.popup.highlayer.j) {
                    ((com.xunmeng.pinduoduo.popup.highlayer.j) lVar).j(cVar, f);
                }
            }
        }
    };

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a
    public void d(IPopupManager iPopupManager) {
        Logger.logV(com.pushsdk.a.d, "\u0005\u00074q5\u0005\u0007%s", "0", iPopupManager);
        this.p.add(iPopupManager);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.q));
        while (V.hasNext()) {
            ((a.InterfaceC0787a) V.next()).c(iPopupManager);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a
    public void e(IPopupManager iPopupManager) {
        Logger.logV(com.pushsdk.a.d, "\u0005\u00074q6\u0005\u0007%s", "0", iPopupManager);
        this.p.remove(iPopupManager);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.q));
        while (V.hasNext()) {
            ((a.InterfaceC0787a) V.next()).d(iPopupManager);
        }
    }

    private List<com.xunmeng.pinduoduo.popup.base.c> u(Fragment fragment) {
        ArrayList arrayList = new ArrayList();
        if (!(fragment instanceof com.aimi.android.common.interfaces.c)) {
            return arrayList;
        }
        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(((com.aimi.android.common.interfaces.c) fragment).getPageContext(), "page_id");
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        for (WeakReference weakReference : new HashSet(this.s.values())) {
            com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) weakReference.get();
            if (cVar != null && TextUtils.equals((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.h(cVar.getHostPageContext(), "page_id"), str)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a
    public List<IPopupManager> f() {
        return new ArrayList(this.p);
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a
    public void g(com.xunmeng.pinduoduo.popup.template.base.l lVar) {
        this.c.add(lVar);
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a
    public void h(com.xunmeng.pinduoduo.popup.base.c cVar) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.s, cVar.getId(), new WeakReference(cVar));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.q));
        while (V.hasNext()) {
            ((a.InterfaceC0787a) V.next()).a(cVar);
        }
        cVar.addTemplateListener(this.t);
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a
    public boolean i(com.xunmeng.pinduoduo.popup.base.c cVar) {
        boolean z;
        if (this.s.remove(cVar.getId()) != null) {
            z = true;
        } else {
            z = false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(new ArrayList(this.q));
        while (V.hasNext()) {
            ((a.InterfaceC0787a) V.next()).b(cVar);
        }
        cVar.removeTemplateListener(this.t);
        return z;
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a
    public List<com.xunmeng.pinduoduo.popup.base.c> j() {
        HashSet<WeakReference> hashSet = new HashSet(this.s.values());
        ArrayList arrayList = new ArrayList();
        for (WeakReference weakReference : hashSet) {
            com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) weakReference.get();
            if (cVar != null) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a
    public com.xunmeng.pinduoduo.popup.base.c k(String str) {
        WeakReference weakReference = (WeakReference) com.xunmeng.pinduoduo.aop_defensor.l.h(this.s, str);
        if (weakReference != null && weakReference.get() != null) {
            return (com.xunmeng.pinduoduo.popup.base.c) weakReference.get();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a
    public void l(a.InterfaceC0787a interfaceC0787a) {
        this.q.add(interfaceC0787a);
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a
    public List<PopupInfoModel> m(Fragment fragment) {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(u(fragment));
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.popup.base.c cVar = (com.xunmeng.pinduoduo.popup.base.c) V.next();
            if (cVar.isDisplaying()) {
                arrayList.add(cVar.getPopupEntity());
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a
    public boolean n(final Fragment fragment, com.xunmeng.pinduoduo.popup.template.base.g gVar) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.h(this.b, fragment) != null) {
            return false;
        }
        fragment.getLifecycle().a(new android.arch.lifecycle.f() { // from class: com.xunmeng.pinduoduo.popup.PopupSupervisorImpl$1
            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public void onDestroy() {
                Logger.logD(com.pushsdk.a.d, "\u0005\u00074pz\u0005\u0007%s", "0", fragment);
                n.this.o(fragment);
            }
        });
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.b, fragment, gVar);
        return true;
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a
    public void o(Fragment fragment) {
        this.b.remove(fragment);
    }
}
