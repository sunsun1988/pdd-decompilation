package com.xunmeng.pinduoduo.popup.z.b;

import android.os.SystemClock;
import com.aimi.android.common.util.p;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.router.Router;
import java.util.HashMap;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends b {
    @Override // com.xunmeng.pinduoduo.popup.z.b.b
    public boolean a(PopupEntity popupEntity) {
        com.xunmeng.pinduoduo.popup.base.c b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        com.xunmeng.pinduoduo.popup.template.b.a aVar = (com.xunmeng.pinduoduo.popup.template.b.a) Router.build("POPUP_TEMPLATE_FACTORY").getGlobalService(com.xunmeng.pinduoduo.popup.template.b.a.class);
        if (this.b instanceof com.xunmeng.pinduoduo.popup.c.a) {
            b = aVar.a(this.b.getTemplateHost(), popupEntity);
        } else {
            b = aVar.b(this.b.getTemplateHost(), popupEntity);
        }
        if (b != null) {
            PLog.logI("UniPopup.TemplatePopupHandler", "will show " + b.getPopupEntity().getReadableKey(), "0");
            b.addTemplateListener(this.c);
            if (b.getPopupEntity().getOccasion() == 2 && popupEntity.getRepeatCount() != 0) {
                popupEntity.decreaseRepeatCount();
            }
            popupEntity.getPopupSession().c().a("TEMPLATE_LOAD");
            b.load();
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (popupEntity.getDisplayType() == 1 && p.f1125a) {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "cost_time", Long.valueOf(elapsedRealtime2 - elapsedRealtime));
                p.e("float_window", null, hashMap);
            }
            PLog.logI("UniPopup.TemplatePopupHandler", h.i(Locale.getDefault(), "frame  render=%d templateId=%s", Integer.valueOf(popupEntity.getRenderId()), popupEntity.getTemplateId()), "0");
            return true;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00074wa\u0005\u0007%s", "0", popupEntity);
        return false;
    }

    public c(com.xunmeng.pinduoduo.popup.s.a aVar, com.xunmeng.pinduoduo.popup.template.base.l lVar) {
        super(aVar, lVar);
    }
}
