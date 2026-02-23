package com.xunmeng.pinduoduo.pay_ui.unipayment.item.behavior;

import android.support.v4.app.Fragment;
import com.xunmeng.pinduoduo.pay_ui.unipayment.item.e;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements com.xunmeng.pinduoduo.pay_core.unipayment.item.b {
    protected e i;

    @Override // com.xunmeng.pinduoduo.pay_core.unipayment.item.b
    public void c(com.xunmeng.pinduoduo.pay_core.unipayment.b.c cVar) {
        this.i.H();
        cVar.a(this.i);
    }

    public c(e eVar) {
        this.i = eVar;
    }

    @Override // com.xunmeng.pinduoduo.pay_core.unipayment.item.b
    public boolean b(com.xunmeng.pinduoduo.pay_core.unipayment.b.c cVar) {
        return com.xunmeng.pinduoduo.pay_core.unipayment.item.c.b(this, cVar);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.unipayment.item.b
    public void a(Fragment fragment) {
        com.xunmeng.pinduoduo.pay_core.unipayment.item.c.a(this, fragment);
    }
}
