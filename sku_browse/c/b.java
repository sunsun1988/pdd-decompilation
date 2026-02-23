package com.xunmeng.pinduoduo.sku_browse.c;

import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    public static void a(String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "sku_id", str);
        ITracker.error().e(30025).d(80101).c(NewBaseApplication.getContext()).f("browse_fragment_on_create").g(hashMap).b(true).l();
    }
}
