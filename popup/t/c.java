package com.xunmeng.pinduoduo.popup.t;

import android.app.Activity;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.util.ac;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c implements a {
    @Override // com.xunmeng.pinduoduo.popup.t.a
    public void a(PopupEntity popupEntity, boolean z, int i) {
        float f;
        float f2;
        long currentTimeMillis;
        long a2;
        PageStack pageStack;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074vf\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getReadableKey(), Boolean.valueOf(z), Integer.valueOf(i));
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap, "identity", popupEntity.getReadableKey());
        l.I(hashMap, "popup_name", popupEntity.getPopupNameForPMM());
        l.I(hashMap, "dismiss_type", String.valueOf(i));
        l.I(hashMap, "has_impr", String.valueOf(z));
        Activity c = com.xunmeng.pinduoduo.aa.a.a().c();
        if ((c instanceof BaseActivity) && (pageStack = ((BaseActivity) c).getPageStack()) != null && !ac.d(pageStack.page_url)) {
            l.I(hashMap, "top_page_url", com.xunmeng.pinduoduo.net_base.hera.a.f.a(pageStack.page_url));
        }
        com.xunmeng.pinduoduo.popup.p.a.b d = popupEntity.getPopupSession().b().d("PAGE_VISIBLE");
        float f3 = -1.0f;
        if (d != null) {
            f = (float) (System.currentTimeMillis() - d.a());
        } else {
            f = -1.0f;
        }
        l.I(hashMap2, "last_page_visible_time", Float.valueOf(f));
        com.xunmeng.pinduoduo.popup.p.a.b c2 = popupEntity.getPopupSession().c().c("TEMPLATE_LOAD");
        com.xunmeng.pinduoduo.popup.p.a.b c3 = popupEntity.getPopupSession().c().c("TEMPLATE_IMPR");
        if (c2 != null) {
            if (c3 != null) {
                currentTimeMillis = c3.a();
                a2 = c2.a();
            } else {
                currentTimeMillis = System.currentTimeMillis();
                a2 = c2.a();
            }
            f2 = (float) (currentTimeMillis - a2);
        } else {
            f2 = -1.0f;
        }
        l.I(hashMap2, "load_cost_time", Float.valueOf(f2));
        if (c3 != null) {
            f3 = (float) (System.currentTimeMillis() - c3.a());
        }
        l.I(hashMap2, "impr_resident_time", Float.valueOf(f3));
        Logger.logV(com.pushsdk.a.d, "\u0005\u00074vn\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2);
        com.aimi.android.common.cmt.a.a().A(10963L, hashMap, null, hashMap2);
    }
}
