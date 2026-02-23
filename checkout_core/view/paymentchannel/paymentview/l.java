package com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.business_ui.components.cell.PddCellView;
import com.xunmeng.pinduoduo.pay_core.common.PayMethod;
import com.xunmeng.pinduoduo.pay_core.entity.HuabeiInstallment;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Collections;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l extends n {

    /* renamed from: a  reason: collision with root package name */
    public final int f13239a;
    public final int b;
    public final int c;
    public int d;
    private PddCellView o;
    private RecyclerView p;
    private a q;
    private View r;
    private int s;
    private List<HuabeiInstallment> t;
    private HuabeiInstallment u;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a extends RecyclerView.Adapter {

        /* renamed from: a  reason: collision with root package name */
        public List<HuabeiInstallment> f13244a;
        public HuabeiInstallment c;
        public b e;
        public int b = 0;
        private boolean j = false;
        public int d = -1;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.l$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0572a extends RecyclerView.ViewHolder {

            /* renamed from: a  reason: collision with root package name */
            TextView f13245a;
            TextView b;

            public C0572a(View view) {
                super(view);
                if (view.getLayoutParams() != null) {
                    if (l.this.L) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = ScreenUtil.dip2px(58.0f);
                            view.setLayoutParams(layoutParams);
                        }
                    } else if (l.this.K) {
                        view.getLayoutParams().height = ScreenUtil.dip2px(56.0f);
                    } else {
                        view.getLayoutParams().height = ScreenUtil.dip2px(40.0f);
                    }
                }
                this.f13245a = (TextView) view.findViewById(R.id.pdd_res_0x7f09181c);
                this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f0917f4);
                if (l.this.L) {
                    this.f13245a.setTextSize(1, 16.0f);
                    this.b.setTextSize(1, 16.0f);
                    ViewGroup.LayoutParams layoutParams2 = this.b.getLayoutParams();
                    if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                        ((LinearLayout.LayoutParams) layoutParams2).topMargin = ScreenUtil.dip2px(3.0f);
                        this.b.setLayoutParams(layoutParams2);
                    }
                }
            }

            public void d(HuabeiInstallment huabeiInstallment, final int i, boolean z) {
                final boolean z2;
                boolean z3;
                boolean z4;
                int i2;
                int i3;
                if (a.this.c != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = a.this;
                if (!z2 ? aVar.b == i : aVar.d == i) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                View view = this.itemView;
                if (z && z3) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                view.setSelected(z4);
                if (l.this.K) {
                    TextView textView = this.f13245a;
                    Context context = l.this.n().getContext();
                    if (huabeiInstallment.rate > 0) {
                        i3 = R.string.app_checkout_core_small_huabei_installment_des_with_rate;
                    } else {
                        i3 = R.string.app_checkout_core_small_huabei_installment_des;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.getStringForAop(context, i3), Integer.valueOf(huabeiInstallment.term)));
                } else {
                    TextView textView2 = this.f13245a;
                    Context context2 = l.this.n().getContext();
                    if (huabeiInstallment.rate > 0) {
                        i2 = R.string.app_checkout_core_huabei_installment_des_with_rate;
                    } else {
                        i2 = R.string.app_checkout_core_huabei_installment_des;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.getStringForAop(context2, i2), Integer.valueOf(huabeiInstallment.term)));
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.getStringForAop(l.this.n().getContext(), R.string.app_checkout_core_huabei_installment_cost), SourceReFormat.regularFormatPrice(huabeiInstallment.cost)));
                if (z && z3) {
                    this.f13245a.setTextColor(l.this.n().getContext().getResources().getColor(R.color.pdd_res_0x7f0600cb));
                    this.b.setTextColor(l.this.n().getContext().getResources().getColor(R.color.pdd_res_0x7f0600cb));
                } else if (z2) {
                    if (z3) {
                        this.f13245a.setTextColor(l.this.n().getContext().getResources().getColor(R.color.pdd_res_0x7f0600ce));
                        this.b.setTextColor(l.this.n().getContext().getResources().getColor(R.color.pdd_res_0x7f0600ce));
                    } else {
                        this.f13245a.setTextColor(l.this.n().getContext().getResources().getColor(R.color.pdd_res_0x7f0600cf));
                        this.b.setTextColor(l.this.n().getContext().getResources().getColor(R.color.pdd_res_0x7f0600cf));
                    }
                } else {
                    this.f13245a.setTextColor(l.this.n().getContext().getResources().getColor(R.color.pdd_res_0x7f0600ce));
                    this.b.setTextColor(l.this.n().getContext().getResources().getColor(R.color.pdd_res_0x7f0600ce));
                }
                this.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.l.a.a.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (!l.this.m() && !l.this.l()) {
                            if (z2 && i != a.this.d) {
                                com.xunmeng.pinduoduo.checkout_core.a.c.a(l.this.k().getPageActivity(), ImString.getStringForAop(l.this.E.getContext(), R.string.app_checkout_core_pay_term_is_locked));
                                if (a.this.e != null) {
                                    a.this.e.b(a.this.d);
                                    return;
                                }
                                return;
                            }
                            a.this.b = i;
                            a.this.notifyDataSetChanged();
                            if (a.this.e != null) {
                                a.this.e.b(i);
                                return;
                            }
                            return;
                        }
                        com.xunmeng.pinduoduo.checkout_core.a.e.a("pay_chyannel_huabei_installment");
                    }
                });
            }
        }

        public a(List<HuabeiInstallment> list, HuabeiInstallment huabeiInstallment) {
            this.f13244a = list;
            h(huabeiInstallment);
        }

        private int k(HuabeiInstallment huabeiInstallment) {
            List<HuabeiInstallment> list;
            if (huabeiInstallment != null && (list = this.f13244a) != null && !list.isEmpty()) {
                for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.f13244a); i++) {
                    if (huabeiInstallment.equals(com.xunmeng.pinduoduo.aop_defensor.l.y(this.f13244a, i)) || huabeiInstallment.term == ((HuabeiInstallment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f13244a, i)).term) {
                        return i;
                    }
                }
                return -1;
            }
            return -1;
        }

        public void g(HuabeiInstallment huabeiInstallment) {
            int i;
            List<HuabeiInstallment> list;
            this.c = huabeiInstallment;
            int k = k(huabeiInstallment);
            if (k < 0) {
                k = -1;
            }
            this.d = k;
            if (k != this.b && com.xunmeng.pinduoduo.checkout_core.a.b.m() && (i = this.d) != -1 && (list = this.f13244a) != null && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                l.this.z.putExtra("installment", com.xunmeng.pinduoduo.aop_defensor.l.y(this.f13244a, this.d));
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<HuabeiInstallment> list = this.f13244a;
            if (list != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            }
            return 0;
        }

        public void i(boolean z) {
            if (this.j != z) {
                this.j = z;
                notifyDataSetChanged();
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            if (viewHolder instanceof C0572a) {
                ((C0572a) viewHolder).d((HuabeiInstallment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f13244a, i), i, this.j);
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            List<HuabeiInstallment> list = this.f13244a;
            if (list != null && !list.isEmpty()) {
                return new C0572a(l.this.x.n().inflate(R.layout.pdd_res_0x7f0c016b, (ViewGroup) l.this.x.m(), false));
            }
            return com.xunmeng.pinduoduo.checkout_core.view.a.a.a();
        }

        public void h(HuabeiInstallment huabeiInstallment) {
            int k = k(huabeiInstallment);
            if (k < 0) {
                k = 0;
            }
            this.b = k;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void b(int i);
    }

    private void U(boolean z) {
        int height;
        int i;
        a aVar = this.q;
        if (aVar == null || aVar.getItemCount() == 0 || this.B || (height = this.r.getHeight()) == (i = this.s)) {
            return;
        }
        if (z) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setDuration(200L);
            valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimator.setValues(PropertyValuesHolder.ofInt("height", height, this.s));
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.l.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    l.this.f(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator2.getAnimatedValue("height")));
                }
            });
            valueAnimator.start();
            return;
        }
        f(i);
    }

    private void V() {
        int height = this.r.getHeight();
        if (height == 0) {
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(200L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.setValues(PropertyValuesHolder.ofInt("height", height, 0));
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.l.4
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                l.this.f(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) valueAnimator2.getAnimatedValue("height")));
            }
        });
        valueAnimator.start();
    }

    private void W(boolean z) {
        this.x.j = z;
    }

    private boolean X() {
        return this.x.j;
    }

    private boolean v() {
        return this.y.l;
    }

    private void w() {
        int i;
        this.r = this.E.findViewById(R.id.pdd_res_0x7f090cb9);
        this.p = (RecyclerView) this.E.findViewById(R.id.pdd_res_0x7f09132d);
        PddCellView pddCellView = (PddCellView) this.E.findViewById(R.id.pdd_res_0x7f09040b);
        this.o = pddCellView;
        pddCellView.setClickable(false);
        a aVar = new a(this.t, this.u);
        this.q = aVar;
        this.p.setAdapter(aVar);
        this.p.setLayoutManager(new GridLayoutManager(this.x.c.getContext(), this.d));
        this.p.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.l.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int i2;
                int i3;
                int i4;
                if (recyclerView.getAdapter() == null) {
                    return;
                }
                int viewLayoutPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition();
                if (viewLayoutPosition % l.this.d == 0) {
                    i2 = 0;
                } else {
                    i2 = l.this.c;
                }
                int i5 = viewLayoutPosition + 1;
                if (i5 % l.this.d == 0) {
                    i3 = l.this.f13239a;
                } else {
                    i3 = l.this.c;
                }
                if (i5 > l.this.d) {
                    i4 = l.this.b;
                } else {
                    i4 = 0;
                }
                rect.set(i2, i4, i3, 0);
            }
        });
        this.q.e = new b() { // from class: com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.l.2
            @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.l.b
            public void b(int i2) {
                l.this.g(i2);
                l.this.x.A(l.this.y);
            }
        };
        g(this.q.b);
        int itemCount = this.q.getItemCount();
        int i2 = this.d;
        int i3 = ((itemCount + i2) - 1) / i2;
        if (this.L) {
            this.s = ScreenUtil.dip2px((i3 * 68) + 2);
            return;
        }
        if (this.K) {
            i = 66;
        } else {
            i = 50;
        }
        this.s = ScreenUtil.dip2px((i * i3) + 2);
    }

    public void e(PayMethod payMethod, HuabeiInstallment huabeiInstallment) {
        this.u = (HuabeiInstallment) payMethod.getExtra("installment");
        List<HuabeiInstallment> list = (List) payMethod.getExtra("pay_method_huabei_installment");
        this.t = list;
        if (list != null && !list.isEmpty()) {
            this.t.removeAll(Collections.singletonList(null));
        }
        this.q.f13244a = this.t;
        this.q.h(this.u);
        this.q.g(huabeiInstallment);
        this.q.notifyDataSetChanged();
    }

    public void f(int i) {
        ViewGroup.LayoutParams layoutParams = this.r.getLayoutParams();
        layoutParams.height = i;
        this.r.setLayoutParams(layoutParams);
    }

    public void g(int i) {
        List<HuabeiInstallment> list = this.t;
        if (list != null && i >= 0 && i <= com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1) {
            this.u = (HuabeiInstallment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.t, i);
            this.z.putExtra("installment", this.u);
        }
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.n
    protected View i() {
        return this.x.n().inflate(R.layout.pdd_res_0x7f0c016e, (ViewGroup) this.x.m(), false);
    }

    public com.xunmeng.pinduoduo.checkout_core.view.b.a k() {
        return this.x.b;
    }

    public boolean l() {
        return this.x.isPaying();
    }

    public boolean m() {
        return this.x.isLoading();
    }

    public View n() {
        return this.x.c;
    }

    public l(com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.b bVar, com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.a aVar, boolean z) {
        super(bVar, aVar, z);
        com.xunmeng.pinduoduo.checkout_core.data.b.a aVar2;
        List<com.xunmeng.pinduoduo.checkout_core.data.b.b> c;
        HuabeiInstallment huabeiInstallment;
        this.d = 3;
        this.s = 0;
        if (this.L) {
            this.d = 2;
        }
        this.f13239a = ScreenUtil.dip2px(12.0f);
        this.b = ScreenUtil.dip2px(10.0f);
        this.c = ScreenUtil.dip2px(5.0f);
        if (bVar.b == null) {
            return;
        }
        PayMethod payMethod = bVar.b;
        this.t = (List) payMethod.getExtra("pay_method_huabei_installment");
        HuabeiInstallment huabeiInstallment2 = (HuabeiInstallment) payMethod.getExtra("installment");
        this.u = huabeiInstallment2;
        if (huabeiInstallment2 == null && (aVar2 = bVar.q) != null && (c = aVar2.c()) != null) {
            int i = 0;
            while (true) {
                if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(c)) {
                    break;
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.y(c, i) != null && ((com.xunmeng.pinduoduo.checkout_core.data.b.b) com.xunmeng.pinduoduo.aop_defensor.l.y(c, i)).e) {
                    List<HuabeiInstallment> list = this.t;
                    if (list != null && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list) && (huabeiInstallment = (HuabeiInstallment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.t, i)) != null && huabeiInstallment.term == ((com.xunmeng.pinduoduo.checkout_core.data.b.b) com.xunmeng.pinduoduo.aop_defensor.l.y(c, i)).f13176a) {
                        this.u = huabeiInstallment;
                    }
                } else {
                    i++;
                }
            }
        }
        List<HuabeiInstallment> list2 = this.t;
        if (list2 != null && !list2.isEmpty()) {
            this.t.removeAll(Collections.singletonList(null));
            w();
        } else {
            this.B = true;
        }
        if (this.B) {
            h();
        }
        if (v()) {
            U(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.n
    protected void h() {
        super.h();
        View view = this.r;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }

    @Override // com.xunmeng.pinduoduo.checkout_core.view.paymentchannel.paymentview.n
    public void j(boolean z) {
        super.j(z);
        if (v()) {
            U(false);
        } else if (z) {
            if (X()) {
                W(false);
                U(false);
            } else {
                U(true);
            }
        } else {
            V();
        }
        a aVar = this.q;
        if (aVar != null) {
            aVar.i(z);
        }
    }
}
