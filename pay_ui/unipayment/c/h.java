package com.xunmeng.pinduoduo.pay_ui.unipayment.c;

import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService;
import com.xunmeng.pinduoduo.pay_core.unipayment.item.InstallmentItemInfo;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h implements IPaymentService.IInstallmentViewManager {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18929a;
    private final RecyclerView e;
    private d f;
    private final int g;
    private final IPaymentService.InstallmentItemListener h;
    private View i;
    private final boolean j;
    private final boolean k;
    private int l;
    private int m;
    private int n;

    private static void o(View view, int i) {
        ViewGroup.LayoutParams layoutParams;
        if (!com.android.efix.d.c(new Object[]{view, new Integer(i)}, null, f18929a, true, 10370).f1422a && (layoutParams = view.getLayoutParams()) != null) {
            layoutParams.height = i;
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.IInstallmentViewManager
    public void hideInstallmentView() {
        if (com.android.efix.d.c(new Object[0], this, f18929a, false, 10369).f1422a) {
            return;
        }
        if (this.i == null) {
            this.i = this.e;
        }
        int height = this.i.getHeight();
        if (height == 0) {
            return;
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(200L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimator.setValues(PropertyValuesHolder.ofInt("height", height, 0));
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.c.j

            /* renamed from: a  reason: collision with root package name */
            private final h f18932a;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                this.f18932a.c(valueAnimator2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18932a = this;
            }
        });
        valueAnimator.start();
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.IInstallmentViewManager
    public void notifyAllItemChanged() {
        d dVar;
        if (!com.android.efix.d.c(new Object[0], this, f18929a, false, 10366).f1422a && (dVar = this.f) != null) {
            dVar.notifyItemRangeChanged(0, dVar.getItemCount(), 1);
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.IInstallmentViewManager
    public void notifyItemChanged(int i) {
        d dVar;
        if (!com.android.efix.d.c(new Object[]{new Integer(i)}, this, f18929a, false, 10367).f1422a && (dVar = this.f) != null) {
            dVar.notifyItemChanged(i, 1);
        }
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.IInstallmentViewManager
    public void setDataList(List<InstallmentItemInfo> list) {
        boolean z;
        int i;
        String str;
        if (com.android.efix.d.c(new Object[]{list}, this, f18929a, false, 10361).f1422a) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (true) {
            if (V.hasNext()) {
                if (!TextUtils.isEmpty(((InstallmentItemInfo) V.next()).promotionContent)) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
        int i2 = this.g;
        int i3 = ((u + i2) - 1) / i2;
        int a2 = l.a(this.k, this.j, z);
        this.m = a2;
        this.l = this.n + ScreenUtil.dip2px((a2 * i3) + ((i3 - 1) * 10) + 12);
        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V2.hasNext()) {
            InstallmentItemInfo installmentItemInfo = (InstallmentItemInfo) V2.next();
            installmentItemInfo.height = this.m;
            if (this.k) {
                i = 16;
            } else {
                i = 12;
            }
            installmentItemInfo.fontSize = i;
            if (this.j && !this.k) {
                str = installmentItemInfo.descriptionContentSmall;
            } else {
                str = installmentItemInfo.descriptionContentOrigin;
            }
            installmentItemInfo.descriptionContent = str;
        }
        d dVar = this.f;
        if (dVar == null) {
            d dVar2 = new d(list, this.h);
            this.f = dVar2;
            this.e.setAdapter(dVar2);
            RecyclerView recyclerView = this.e;
            recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), this.g));
            this.e.addItemDecoration(new a(this.g));
            return;
        }
        dVar.b(list, false);
    }

    @Override // com.xunmeng.pinduoduo.pay_core.interfaces.IPaymentService.IInstallmentViewManager
    public void showInstallmentView(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f18929a, false, 10368).f1422a) {
            return;
        }
        if (this.i == null) {
            this.i = this.e;
        }
        d dVar = this.f;
        if (dVar != null) {
            dVar.c();
        }
        int height = this.i.getHeight();
        int i = this.l;
        if (height == i) {
            return;
        }
        if (z) {
            ValueAnimator valueAnimator = new ValueAnimator();
            valueAnimator.setDuration(200L);
            valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimator.setValues(PropertyValuesHolder.ofInt("height", height, this.l));
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.pay_ui.unipayment.c.i

                /* renamed from: a  reason: collision with root package name */
                private final h f18931a;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    this.f18931a.d(valueAnimator2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18931a = this;
                }
            });
            valueAnimator.start();
            return;
        }
        o(this.i, i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class a extends RecyclerView.ItemDecoration {

        /* renamed from: a  reason: collision with root package name */
        private final int f18930a;

        public a(int i) {
            this.f18930a = i;
        }

        @Override // android.support.v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int dip2px;
            int dip2px2;
            if (recyclerView.getAdapter() == null) {
                return;
            }
            int viewLayoutPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition();
            float f = 5.0f;
            if (viewLayoutPosition % this.f18930a == 0) {
                dip2px = 0;
            } else {
                dip2px = ScreenUtil.dip2px(5.0f);
            }
            if ((viewLayoutPosition + 1) % this.f18930a == 0) {
                f = 12.0f;
            }
            int dip2px3 = ScreenUtil.dip2px(f);
            if (viewLayoutPosition / this.f18930a == 0) {
                dip2px2 = 0;
            } else {
                dip2px2 = ScreenUtil.dip2px(10.0f);
            }
            rect.set(dip2px, dip2px2, dip2px3, 0);
        }
    }

    public void b(View view, int i) {
        this.i = view;
        this.n = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(ValueAnimator valueAnimator) {
        o(this.i, p.b((Integer) valueAnimator.getAnimatedValue("height")));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(ValueAnimator valueAnimator) {
        o(this.i, p.b((Integer) valueAnimator.getAnimatedValue("height")));
        this.h.onShowAnimUpdate();
    }

    public h(RecyclerView recyclerView, boolean z, boolean z2, IPaymentService.InstallmentItemListener installmentItemListener) {
        int i;
        this.e = recyclerView;
        this.h = installmentItemListener;
        this.k = z2;
        this.j = z;
        if (z2) {
            i = 2;
        } else {
            i = 3;
        }
        this.g = i;
    }
}
