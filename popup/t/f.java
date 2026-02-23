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
public class f implements d {
    @Override // com.xunmeng.pinduoduo.popup.t.d
    public void a(PopupEntity popupEntity, String str) {
        PageStack pageStack;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074vE\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getReadableKey(), str);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap, "identity", popupEntity.getReadableKey());
        l.I(hashMap, "popup_name", popupEntity.getPopupNameForPMM());
        l.I(hashMap, "filter_msg", str);
        Activity b = com.xunmeng.pinduoduo.aa.a.a().b();
        if ((b instanceof BaseActivity) && (pageStack = ((BaseActivity) b).getPageStack()) != null && !ac.d(pageStack.page_url)) {
            l.I(hashMap, "top_page_url", com.xunmeng.pinduoduo.net_base.hera.a.f.a(pageStack.page_url));
        }
        com.xunmeng.pinduoduo.popup.p.a.b d = popupEntity.getPopupSession().b().d("PAGE_VISIBLE");
        if (d != null) {
            l.I(hashMap2, "page_visible_time", Float.valueOf((float) (System.currentTimeMillis() - d.a())));
        }
        com.aimi.android.common.cmt.a.a().A(10961L, hashMap, null, hashMap2);
    }
}
