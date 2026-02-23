package com.xunmeng.pinduoduo.popup.ae;

import android.app.Activity;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.interfaces.p;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.base.c;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.i.e;
import com.xunmeng.pinduoduo.popup.interfaces.IPopupManager;
import com.xunmeng.pinduoduo.popup.interfaces.a;
import com.xunmeng.pinduoduo.popup.interfaces.b;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.template.base.l;
import com.xunmeng.pinduoduo.popup.template.base.m;
import com.xunmeng.pinduoduo.util.ac;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements a.InterfaceC0787a {
    private static volatile a h;
    private boolean i = false;
    private l j = new l() { // from class: com.xunmeng.pinduoduo.popup.ae.a.1
        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void g(c cVar, PopupState popupState, PopupState popupState2) {
            a.this.g(cVar);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void d(c cVar, boolean z, int i) {
            m.g(this, cVar, z, i);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void f(c cVar, int i, String str) {
            m.d(this, cVar, i, str);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void i(c cVar, String str, String str2) {
            m.h(this, cVar, str, str2);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void h(c cVar) {
            m.f(this, cVar);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void b(c cVar, ForwardModel forwardModel) {
            m.a(this, cVar, forwardModel);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void c(c cVar, int i) {
            m.b(this, cVar, i);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void e(c cVar, boolean z) {
            m.c(this, cVar, z);
        }
    };

    public synchronized void f() {
        if (this.i) {
            return;
        }
        this.i = true;
        j.c().l(this);
    }

    public static a e() {
        if (h == null) {
            synchronized (a.class) {
                if (h == null) {
                    h = new a();
                }
            }
        }
        return h;
    }

    private a() {
    }

    private List<c> k(Activity activity) {
        List<c> j = j.c().j();
        ArrayList arrayList = new ArrayList();
        if (ac.a(j)) {
            return arrayList;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(j);
        while (V.hasNext()) {
            c cVar = (c) V.next();
            if (cVar.getPopupTemplateHost().getActivity() == activity && (cVar.getPopupTemplateHost() instanceof e.a)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a.InterfaceC0787a
    public void a(c cVar) {
        if (!(cVar.getPopupTemplateHost() instanceof e.a)) {
            return;
        }
        cVar.addTemplateListener(this.j);
    }

    public void g(c cVar) {
        Activity activity = cVar.getPopupTemplateHost().getActivity();
        if (!(activity instanceof p)) {
            return;
        }
        p pVar = (p) activity;
        List<c> k = k(activity);
        if (ac.a(k)) {
            pVar.v(255);
            return;
        }
        pVar.v(255);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(k);
        while (V.hasNext()) {
            c cVar2 = (c) V.next();
            PopupEntity popupEntity = cVar2.getPopupEntity();
            PopupState popupState = cVar2.getPopupState();
            if (popupEntity.getDisplayType() != 1) {
                if (popupState == PopupState.LOADING && popupEntity.getBlockLoading() != 0) {
                    Logger.logV(com.pushsdk.a.d, "\u0005\u00074xU\u0005\u0007%s", "0", popupEntity.getReadableKey());
                    pVar.v(0);
                }
                if (popupState == PopupState.IMPRN) {
                    Logger.logV(com.pushsdk.a.d, "\u0005\u00074y3\u0005\u0007%s", "0", popupEntity.getReadableKey());
                    pVar.v(0);
                }
            }
        }
        Logger.logV(com.pushsdk.a.d, "\u0005\u00074yF\u0005\u0007%s", "0", Integer.valueOf(pVar.w()));
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a.InterfaceC0787a
    public void b(c cVar) {
        b.b(this, cVar);
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a.InterfaceC0787a
    public void c(IPopupManager iPopupManager) {
        b.c(this, iPopupManager);
    }

    @Override // com.xunmeng.pinduoduo.popup.interfaces.a.InterfaceC0787a
    public void d(IPopupManager iPopupManager) {
        b.d(this, iPopupManager);
    }
}
