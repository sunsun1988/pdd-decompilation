package com.xunmeng.pinduoduo.pay_ui.unipayment.c;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.business_ui.components.cell.PddCellView;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.pay_core.unipayment.item.InstallmentItemInfo;
import com.xunmeng.pinduoduo.pay_ui.unipayment.c.a;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends com.xunmeng.pinduoduo.pay_ui.unipayment.c.a<com.xunmeng.pinduoduo.pay_ui.unipayment.item.e> implements IPaymentService.InstallmentItemListener {
    protected final boolean g;
    protected final boolean h;
    protected com.xunmeng.pinduoduo.pay_ui.unipayment.item.e i;
    public a j;
    private final PddCellView n;
    private final View o;
    private final RecyclerView p;
    private h q;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(boolean z);

        void b();
    }

    @Override // com.xunmeng.pinduoduo.pay_ui.unipayment.c.a
    public void a(com.xunmeng.pinduoduo.pay_core.unipayment.item.d dVar) {
        boolean z;
        boolean z2;
        if (dVar != null && dVar.j) {
            z = true;
        } else {
            z = false;
        }
        if ((dVar instanceof com.xunmeng.pinduoduo.pay_ui.unipayment.item.e) && ((com.xunmeng.pinduoduo.pay_ui.unipayment.item.e) dVar).O) {
            z2 = true;
        } else {
            z2 = false;
        }
        PddCellView pddCellView = this.n;
        if (pddCellView != null) {
            c(pddCellView, z);
        }
        h hVar = this.q;
        if (hVar != null) {
            if (z2) {
                hVar.showInstallmentView(false);
            } else if (z) {
                hVar.showInstallmentView(true);
            } else {
                hVar.hideInstallmentView();
            }
        }
    }

    private void r(List<InstallmentItemInfo> list) {
        h hVar = this.q;
        if (hVar != null) {
            View view = this.o;
            if (view != null) {
                hVar.b(view, f());
            }
            this.q.setDataList(list);
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.InstallmentItemListener
    public boolean hideSelected() {
        com.xunmeng.pinduoduo.pay_ui.unipayment.item.e eVar = this.i;
        if (eVar != null && !eVar.j) {
            return true;
        }
        return false;
    }

    public void k(com.xunmeng.pinduoduo.pay_ui.unipayment.item.e eVar, a.C0772a c0772a) {
        List<InstallmentItemInfo> list;
        this.i = eVar;
        if (eVar != null) {
            list = eVar.L;
        } else {
            list = null;
        }
        CollectionUtils.removeNull(list);
        if (eVar != null && list != null && !list.isEmpty()) {
            PddCellView pddCellView = this.n;
            if (pddCellView != null) {
                b(eVar, pddCellView);
            }
            d(eVar, c0772a);
            r(list);
            if (this.o != null && this.q != null) {
                if (!eVar.h) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00074hW", "0");
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.o, 8);
                    return;
                }
                boolean z = false;
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.o, 0);
                if (!eVar.O && !eVar.j) {
                    this.q.hideInstallmentView();
                    return;
                } else {
                    this.q.showInstallmentView((!eVar.O || c0772a.f18925a == 0) ? true : true);
                    return;
                }
            }
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
    }

    public void l() {
        h hVar = this.q;
        if (hVar != null) {
            hVar.notifyAllItemChanged();
        }
    }

    protected void m(int i, boolean z) {
        com.xunmeng.pinduoduo.pay_ui.unipayment.item.e eVar = this.i;
        if (eVar != null && this.q != null) {
            int i2 = eVar.N;
            if (!z && i != i2) {
                this.i.T(i);
            }
            a aVar = this.j;
            if (aVar != null) {
                aVar.a(z);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.InstallmentItemListener
    public void onShowAnimUpdate() {
        a aVar = this.j;
        if (aVar != null) {
            aVar.b();
        }
    }

    public g(View view) {
        super(view);
        boolean z;
        if (com.xunmeng.pinduoduo.app_pay.a.t() && ScreenUtil.getDisplayWidth(view.getContext()) <= ScreenUtil.dip2px(320.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        boolean A = com.xunmeng.pinduoduo.app_pay.a.A();
        this.h = A;
        this.n = (PddCellView) view.findViewById(R.id.pdd_res_0x7f09040b);
        this.o = view.findViewById(R.id.pdd_res_0x7f090cb9);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09132d);
        this.p = recyclerView;
        if (recyclerView != null) {
            this.q = new h(recyclerView, z, A, this);
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.InstallmentItemListener
    public boolean onItemClick() {
        return e();
    }

    protected void d(com.xunmeng.pinduoduo.pay_ui.unipayment.item.e eVar, a.C0772a c0772a) {
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.InstallmentItemListener
    public void onInstallmentSelected(int i, boolean z) {
        m(i, z);
    }

    protected boolean e() {
        return false;
    }

    protected int f() {
        return 0;
    }
}
