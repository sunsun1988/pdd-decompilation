package com.xunmeng.pinduoduo.wallet.pay.internal.ui;

import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import com.xunmeng.pinduoduo.wallet.common.util.q;
import com.xunmeng.pinduoduo.wallet.common.widget.BankCardListLayoutManager;
import com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotionCard;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayTypeData;
import com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.b;
import com.xunmeng.pinduoduo.widget.pay.SafetyPayNumberView;
import java.io.Serializable;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PayMethodListDialogFragment extends BaseDialogFragment {
    private View A;
    private RecyclerView B;
    private TextView C;
    private a D;
    private boolean E;
    private TextView F;
    private SafetyPayNumberView G;
    private boolean H = true;
    private TextView w;
    private View x;
    private View y;
    private View z;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class UIParams implements Serializable {
        public String errorMsg;
        public boolean isOpenBalance;
        public String language;
        public List<PayTypeData> payTypeDataList;
        public List<PayPromotionCard> promotionCardList;
        public String promotionPrice;
        public String promotionTitle;
        public PayTypeData selectedPayType;
        public boolean showAddCard;
        public boolean showBack;
        public String title;
        public boolean useNewCombineVersion;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void b();

        void c();

        void d(PayTypeData payTypeData);

        void e();

        void f(PayTypeData payTypeData);

        void g(PayPromotionCard payPromotionCard);

        void h(PayPromotionCard payPromotionCard);

        void i(CardInfo cardInfo);
    }

    private void J(UIParams uIParams) {
        int i;
        if (uIParams != null) {
            boolean z = uIParams.showBack;
            this.E = z;
            View view = this.A;
            if (view != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
            }
            View view2 = this.z;
            if (view2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view2, this.E ? 8 : 0);
            }
            if (this.H) {
                TextView textView = this.F;
                if (textView != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, uIParams.promotionTitle);
                }
                SafetyPayNumberView safetyPayNumberView = this.G;
                if (safetyPayNumberView != null) {
                    safetyPayNumberView.setText(uIParams.promotionPrice);
                }
            } else if (!TextUtils.isEmpty(uIParams.title)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.w, uIParams.title);
            }
            K(uIParams.errorMsg);
            b.a aVar = new b.a() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.PayMethodListDialogFragment.1
                @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.b.a
                public void b(PayTypeData payTypeData) {
                    PayMethodListDialogFragment.this.dismissAllowingStateLoss();
                    if (PayMethodListDialogFragment.this.D != null) {
                        PayMethodListDialogFragment.this.D.d(payTypeData);
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.b.a
                public void c() {
                    if (PayMethodListDialogFragment.this.D != null) {
                        PayMethodListDialogFragment.this.D.e();
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.b.a
                public void d(PayTypeData payTypeData) {
                    if (PayMethodListDialogFragment.this.D != null) {
                        PayMethodListDialogFragment.this.D.f(payTypeData);
                    }
                    if (!TextUtils.isEmpty(payTypeData.displayMsgUrl) && !TextUtils.isEmpty(payTypeData.subTitle)) {
                        com.xunmeng.pinduoduo.wallet.pay.internal.c.e.a(PayMethodListDialogFragment.this.g, "6487510");
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.b.a
                public void e(PayPromotionCard payPromotionCard) {
                    if (PayMethodListDialogFragment.this.D != null) {
                        PayMethodListDialogFragment.this.D.g(payPromotionCard);
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.b.a
                public void f(PayPromotionCard payPromotionCard) {
                    if (PayMethodListDialogFragment.this.D != null) {
                        PayMethodListDialogFragment.this.D.h(payPromotionCard);
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.b.a
                public void g(CardInfo cardInfo) {
                    if (PayMethodListDialogFragment.this.D != null) {
                        if (cardInfo.displayMsgType == 1) {
                            PayMethodListDialogFragment.this.dismissAllowingStateLoss();
                        }
                        PayMethodListDialogFragment.this.D.i(cardInfo);
                    }
                }
            };
            com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.b bVar = new com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist.b(uIParams.payTypeDataList, uIParams.selectedPayType, uIParams.promotionCardList, uIParams.showAddCard, uIParams.isOpenBalance, uIParams.useNewCombineVersion, "支付选卡列表", uIParams.language);
            bVar.f25897a = aVar;
            this.B.setAdapter(bVar);
            this.B.addItemDecoration(new com.xunmeng.pinduoduo.wallet.common.paytypelist.a());
            this.B.setLayoutManager(new BankCardListLayoutManager(getContext()));
            this.B.setVisibility(0);
            new ImpressionTracker(new RecyclerViewTrackableManager(this.B, bVar, bVar)).startTracking(true);
            return;
        }
        this.B.setVisibility(8);
    }

    public static PayMethodListDialogFragment a(UIParams uIParams) {
        PayMethodListDialogFragment payMethodListDialogFragment = new PayMethodListDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("extra_ui_params", uIParams);
        payMethodListDialogFragment.setArguments(bundle);
        return payMethodListDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f() {
        if (this.y.getLayoutParams() != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.y.getLayoutParams();
            layoutParams.topToTop = 0;
            layoutParams.verticalBias = 0.0f;
            layoutParams.topMargin = ScreenUtil.getStatusBarHeight(getContext()) + ScreenUtil.dip2px(24.0f);
            this.y.setLayoutParams(layoutParams);
        }
    }

    private void I() {
        dismissAllowingStateLoss();
        a aVar = this.D;
        if (aVar != null) {
            if (this.E) {
                aVar.c();
            } else {
                aVar.b();
            }
        }
    }

    private void K(String str) {
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.C, str);
            this.C.setVisibility(0);
            View view = this.x;
            if (view != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            }
            com.xunmeng.pinduoduo.wallet.pay.internal.c.e.a(this.g, "4856328");
            return;
        }
        this.C.setVisibility(8);
        View view2 = this.x;
        if (view2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 0);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    public View b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c094a, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    public void d() {
        super.d();
        I();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        UIParams uIParams;
        int i;
        int i2;
        int i3;
        boolean z;
        this.y = view.findViewById(R.id.pdd_res_0x7f090cb2);
        super.onViewCreated(view, bundle);
        int i4 = 0;
        setCancelable(false);
        this.B = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091326);
        Bundle arguments = getArguments();
        if (arguments == null) {
            uIParams = null;
        } else {
            uIParams = (UIParams) arguments.getSerializable("extra_ui_params");
        }
        if (uIParams != null) {
            if (!TextUtils.isEmpty(uIParams.promotionPrice) && !TextUtils.isEmpty(uIParams.promotionTitle)) {
                z = true;
            } else {
                z = false;
            }
            this.H = z;
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0903f5);
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f0903f6);
        if (this.H) {
            this.F = (TextView) view.findViewById(R.id.pdd_res_0x7f0903f0);
            this.G = (SafetyPayNumberView) view.findViewById(R.id.pdd_res_0x7f09178b);
        } else {
            this.w = (TextView) view.findViewById(R.id.pdd_res_0x7f0903f3);
            this.x = view.findViewById(R.id.pdd_res_0x7f0903ec);
        }
        if (this.H) {
            i = R.id.pdd_res_0x7f0903ef;
        } else {
            i = R.id.pdd_res_0x7f0903eb;
        }
        this.z = view.findViewById(i);
        if (this.H) {
            i2 = R.id.pdd_res_0x7f0903ee;
        } else {
            i2 = R.id.pdd_res_0x7f0903ea;
        }
        this.A = view.findViewById(i2);
        if (findViewById2 != null) {
            if (this.H) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, i3);
        }
        if (findViewById != null) {
            if (!this.H) {
                i4 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, i4);
        }
        this.C = (TextView) view.findViewById(R.id.pdd_res_0x7f0903ed);
        J(uIParams);
        View view2 = this.z;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.g

                /* renamed from: a  reason: collision with root package name */
                private final PayMethodListDialogFragment f25888a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view3) {
                    this.f25888a.t(view3);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25888a = this;
                }
            });
        }
        View view3 = this.A;
        if (view3 != null) {
            view3.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.h

                /* renamed from: a  reason: collision with root package name */
                private final PayMethodListDialogFragment f25889a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view4) {
                    this.f25889a.s(view4);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25889a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    public void p() {
        super.p();
        View view = this.y;
        if (view != null && view.getY() < ScreenUtil.dip2px(24.0f)) {
            q.a("DDPay.PayMethodListDialogFragment#onDialogShow", new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.i

                /* renamed from: a  reason: collision with root package name */
                private final PayMethodListDialogFragment f25890a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25890a.f();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25890a = this;
                }
            });
        }
    }

    public void e(a aVar) {
        this.D = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(View view) {
        I();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(View view) {
        I();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    protected View c() {
        return this.y;
    }
}
