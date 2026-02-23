package com.xunmeng.pinduoduo.popup.w;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.template.base.l;
import com.xunmeng.pinduoduo.popup.template.base.m;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    private boolean c = false;
    private l d = new l() { // from class: com.xunmeng.pinduoduo.popup.w.d.1
        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void h(com.xunmeng.pinduoduo.popup.base.c cVar) {
            d.this.b(cVar);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void d(com.xunmeng.pinduoduo.popup.base.c cVar, boolean z, int i) {
            m.g(this, cVar, z, i);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void f(com.xunmeng.pinduoduo.popup.base.c cVar, int i, String str) {
            m.d(this, cVar, i, str);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void g(com.xunmeng.pinduoduo.popup.base.c cVar, PopupState popupState, PopupState popupState2) {
            m.e(this, cVar, popupState, popupState2);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void i(com.xunmeng.pinduoduo.popup.base.c cVar, String str, String str2) {
            m.h(this, cVar, str, str2);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void b(com.xunmeng.pinduoduo.popup.base.c cVar, ForwardModel forwardModel) {
            m.a(this, cVar, forwardModel);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void c(com.xunmeng.pinduoduo.popup.base.c cVar, int i) {
            m.b(this, cVar, i);
        }

        @Override // com.xunmeng.pinduoduo.popup.template.base.l
        public void e(com.xunmeng.pinduoduo.popup.base.c cVar, boolean z) {
            m.c(this, cVar, z);
        }
    };

    public void a() {
        if (this.c) {
            return;
        }
        j.c().g(this.d);
        this.c = true;
    }

    public void b(com.xunmeng.pinduoduo.popup.base.c cVar) {
        int backPressConsumedTimes = cVar.getBackPressConsumedTimes();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074w9\u0005\u0007%s\u0005\u0007%s", "0", cVar.getPopupEntity().getPopupName(), Integer.valueOf(backPressConsumedTimes));
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", "1");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "identity", cVar.getPopupEntity().getPopupName());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "popup_name", cVar.getPopupEntity().getPopupNameForPMM());
        String valueOf = String.valueOf(backPressConsumedTimes);
        if (backPressConsumedTimes >= 5) {
            valueOf = ">=5";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "consume_times", valueOf);
        HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "real_consume_times", Float.valueOf(backPressConsumedTimes));
        com.aimi.android.common.cmt.a.a().A(10693L, hashMap, null, hashMap2);
    }
}
