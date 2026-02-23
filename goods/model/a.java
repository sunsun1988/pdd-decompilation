package com.xunmeng.pinduoduo.goods.model;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pinduoduo.goods.o.b<Boolean> {
    private boolean c;

    public boolean a() {
        return !this.c;
    }

    @Override // com.xunmeng.pinduoduo.goods.o.b
    /* renamed from: b */
    public void update(Boolean bool) {
        if (bool == null) {
            return;
        }
        if (this.c && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            com.xunmeng.pinduoduo.goods.m.a.c.a(com.xunmeng.pinduoduo.goods.m.a.a.c, com.xunmeng.pinduoduo.goods.m.a.a.d, Arrays.toString(Thread.currentThread().getStackTrace()));
        }
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g(bool);
        this.c = g;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Dh\u0005\u0007%b", "0", Boolean.valueOf(g));
    }

    public a(Context context) {
        GoodsViewModel fromContext = GoodsViewModel.fromContext(context);
        if (fromContext != null) {
            fromContext.getDialogControl().a(this);
        }
    }
}
