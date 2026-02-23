package com.xunmeng.pinduoduo.app_address_lego.a;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_address_lego.g;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static void a(String str) {
        if (g.a()) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "errorInfo", str);
            ITracker.error().e(30025).d(80200).f("超出预期的空实体").c(NewBaseApplication.getContext()).b(true).g(hashMap).l();
        }
    }

    public static void b(String str) {
        if (g.a()) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "errorInfo", str);
            ITracker.error().e(30025).d(80201).f("jsonObject异常").c(NewBaseApplication.getContext()).b(true).g(hashMap).l();
        }
    }
}
