package com.xunmeng.pinduoduo.app_home.a;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.home.base.entity.HomeTopTab;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {
    public static void a(List<HomeTopTab> list) {
        if (list != null && l.u(list) > 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                HomeTopTab homeTopTab = (HomeTopTab) V.next();
                if (homeTopTab == null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000725M", "0");
                    V.remove();
                } else if (!TextUtils.isEmpty(homeTopTab.getImage()) && !TextUtils.isEmpty(homeTopTab.getSelectedImage()) && !homeTopTab.hasTabDrawable()) {
                    PLog.logI("Pdd.HomeFragment", "removeInvalidIconTopTab, tab_id = " + homeTopTab.getTabId(), "0");
                    V.remove();
                }
            }
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u000725m", "0");
    }
}
