package com.xunmeng.pinduoduo.wallet.pay.internal.ui.a;

import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.wallet.common.widget.DigitScrollTextView;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotion;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h extends a<PayPromotion> {
    public boolean d;
    private View i;
    private View j;
    private View k;
    private final String l;
    private final String m;
    private DigitScrollTextView n;
    private final int o;
    private final boolean p;
    private final boolean q;

    public void f(PayPromotion payPromotion) {
        long j = 0;
        if (payPromotion != null) {
            String str = payPromotion.channelRealAmount;
            if (this.p) {
                if (this.q && payPromotion.isFirstIn) {
                    if (!TextUtils.isEmpty(payPromotion.channelTotalAmount)) {
                        this.n.setText(payPromotion.channelTotalAmount);
                    } else if (!this.d && !TextUtils.isEmpty(payPromotion.lastAmount)) {
                        this.n.setText(payPromotion.lastAmount);
                    }
                    j = 500;
                } else if (payPromotion.isSelectCard && !TextUtils.isEmpty(payPromotion.lastAmount)) {
                    this.n.setText(payPromotion.lastAmount);
                }
            }
            if (!TextUtils.isEmpty(str)) {
                this.n.a(str, j);
                return;
            } else {
                this.n.a(this.l, j);
                return;
            }
        }
        this.n.a(this.l, 0L);
    }

    public void g(boolean z, boolean z2) {
        float f;
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.n.getLayoutParams();
        float f2 = 26.0f;
        if (!z && !z2) {
            f = 26.0f;
        } else {
            f = 5.0f;
        }
        layoutParams.goneTopMargin = ScreenUtil.dip2px(f);
        this.n.setLayoutParams(layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.j.getLayoutParams();
        if (!z && !z2) {
            f2 = 47.0f;
        }
        layoutParams2.topMargin = ScreenUtil.dip2px(f2);
        this.j.setLayoutParams(layoutParams2);
    }

    public void h(boolean z, boolean z2) {
        float f;
        int dip2px;
        float f2;
        int dip2px2;
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.k.getLayoutParams();
        if (z) {
            f = 52.0f;
        } else {
            f = 30.0f;
        }
        layoutParams.height = ScreenUtil.dip2px(f);
        this.k.setLayoutParams(layoutParams);
        View view = this.i;
        if (z) {
            dip2px = 0;
        } else {
            dip2px = ScreenUtil.dip2px(10.0f);
        }
        if (z) {
            dip2px2 = 0;
        } else {
            if (z2) {
                f2 = 2.0f;
            } else {
                f2 = 11.0f;
            }
            dip2px2 = ScreenUtil.dip2px(f2);
        }
        view.setPadding(0, dip2px, 0, dip2px2);
    }

    public h(Fragment fragment, String str, String str2) {
        super(fragment);
        boolean z;
        int a2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(com.xunmeng.pinduoduo.apollo.a.l().I().e("pinduoduo_android.wallet_ab_price_anim_entry_5520", "1"));
        this.o = a2;
        if (a2 != 0) {
            z = true;
        } else {
            z = false;
        }
        this.p = z;
        this.q = a2 == 1;
        this.l = str;
        this.m = str2;
    }

    public void e(View view) {
        int i;
        this.i = view.findViewById(R.id.pdd_res_0x7f090cca);
        this.j = view.findViewById(R.id.pdd_res_0x7f091d42);
        if (this.d) {
            i = R.id.pdd_res_0x7f090ccd;
        } else {
            i = R.id.pdd_res_0x7f090ccc;
        }
        this.k = view.findViewById(i);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091c0e);
        this.n = (DigitScrollTextView) view.findViewById(R.id.pdd_res_0x7f091a73);
        if (textView != null) {
            if (TextUtils.isEmpty(this.m)) {
                textView.setVisibility(8);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, this.m);
            textView.setVisibility(0);
        }
    }
}
