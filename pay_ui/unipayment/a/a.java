package com.xunmeng.pinduoduo.pay_ui.unipayment.a;

import com.xunmeng.pinduoduo.pay_core.entity.HuabeiInstallment;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.pay_core.unipayment.c;
import com.xunmeng.pinduoduo.pay_core.unipayment.c.a;
import com.xunmeng.pinduoduo.pay_ui.unipayment.dialog.e;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.xunmeng.pinduoduo.pay_core.unipayment.c.a {
    private List<PayChannel> b;
    private List<HuabeiInstallment> c;
    private c d;

    @Override // com.xunmeng.pinduoduo.pay_core.unipayment.c.a
    public void a(a.InterfaceC0770a interfaceC0770a) {
        interfaceC0770a.a(e.c(this.b, this.c, this.d));
    }

    public a(List<PayChannel> list, List<HuabeiInstallment> list2, c cVar) {
        this.b = list;
        this.c = list2;
        this.d = cVar;
    }
}
