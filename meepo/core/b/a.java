package com.xunmeng.pinduoduo.meepo.core.b;

import android.app.Activity;
import android.content.Context;
import android.support.v4.app.Fragment;
import com.xunmeng.pinduoduo.meepo.core.base.Page;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static void a(com.aimi.android.hybrid.b.a aVar, Page page) {
        c cVar = new c(page);
        aVar.p().b(com.xunmeng.pinduoduo.hybrid.b.a.class, cVar);
        aVar.p().b(Context.class, page.m());
        aVar.p().b(Activity.class, page.n());
        aVar.p().b(Fragment.class, page.l());
        aVar.p().b(Page.class, page);
        aVar.i().c(new b(aVar.i().b(), page));
        aVar.o(new com.xunmeng.pinduoduo.hybrid.a.a(cVar));
    }
}
