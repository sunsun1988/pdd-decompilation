package com.xunmeng.pinduoduo.pay_ui.unipayment.c;

import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.business_ui.components.cell.PddCellView;
import com.xunmeng.pinduoduo.pay_ui.unipayment.c.a;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k extends a<com.xunmeng.pinduoduo.pay_core.unipayment.item.d> {
    protected PddCellView e;

    public void d(com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar, a.C0772a c0772a) {
        if (dVar != null && this.e != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            b(dVar, this.e);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        Object[] objArr = new Object[2];
        objArr[0] = dVar;
        objArr[1] = Boolean.valueOf(this.e == null);
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074hV\u0005\u0007%s", "0", objArr);
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.c.a
    public void a(com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar) {
        boolean z;
        PddCellView pddCellView = this.e;
        if (pddCellView != null) {
            if (dVar != null && dVar.j) {
                z = true;
            } else {
                z = false;
            }
            c(pddCellView, z);
        }
    }

    public k(View view) {
        super(view);
        this.e = (PddCellView) view.findViewById(R.id.pdd_res_0x7f09040b);
    }
}
