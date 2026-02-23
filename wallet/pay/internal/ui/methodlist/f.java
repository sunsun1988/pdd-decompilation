package com.xunmeng.pinduoduo.wallet.pay.internal.ui.methodlist;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import com.xunmeng.pinduoduo.wallet.common.paytypelist.b;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotion;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotionCard;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotionInfo;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayPromotionMap;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.PayTypeData;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f extends com.xunmeng.pinduoduo.wallet.common.paytypelist.b {
    private final View r;
    private final TextView s;
    private final TextView t;
    private final String u;

    public void q(CardInfo cardInfo, b.C0940b c0940b, b.a aVar) {
        boolean z;
        float f;
        c0940b.f25633a = false;
        c0940b.b = true;
        super.k(cardInfo, c0940b, aVar);
        if (cardInfo instanceof PayPromotionCard) {
            PayPromotionCard payPromotionCard = (PayPromotionCard) cardInfo;
            z = payPromotionCard.supportQuickBind;
            z(payPromotionCard);
        } else {
            z = false;
        }
        if (this.e != null) {
            l.T(this.e, 8);
        }
        View view = this.r;
        if (view != null) {
            l.T(view, 0);
        }
        if (this.g != null) {
            View view2 = this.g;
            int paddingLeft = this.g.getPaddingLeft();
            if (this.h.c()) {
                f = 11.0f;
            } else {
                f = 15.0f;
            }
            view2.setPadding(paddingLeft, ScreenUtil.dip2px(f), this.g.getPaddingRight(), this.g.getPaddingBottom());
        }
        TextView textView = this.s;
        if (textView != null) {
            textView.setText(R.string.wallet_pay_support_quick_bind_promotion);
            this.s.setVisibility(z ? 0 : 8);
        }
        x(c0940b);
        if (this.c != null) {
            j(cardInfo, v(true));
        }
    }

    private int v(boolean z) {
        int i;
        if (z) {
            i = 4;
        } else {
            i = 28;
        }
        TextView textView = this.s;
        if (textView != null && textView.getVisibility() == 0) {
            i = 72;
        } else {
            TextView textView2 = this.t;
            if (textView2 != null && textView2.getVisibility() == 0) {
                i = 68;
            } else {
                View view = this.r;
                if (view != null && view.getVisibility() == 0) {
                    i = Math.max(20, i);
                }
            }
        }
        int dip2px = ScreenUtil.dip2px(i);
        w(this.c, dip2px);
        w(this.d, dip2px);
        this.h.d(dip2px);
        return dip2px;
    }

    private static void w(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
            marginLayoutParams.rightMargin = i;
            view.setLayoutParams(marginLayoutParams);
        }
    }

    private void x(b.C0940b c0940b) {
        if (c0940b.b) {
            TextView textView = this.t;
            if (textView != null) {
                l.O(textView, com.xunmeng.pinduoduo.wallet.common.c.a.c(R.string.wallet_pay_select_pay_method, this.u));
                this.t.setVisibility(0);
            }
            View view = this.r;
            if (view != null) {
                l.T(view, 8);
            }
            if (this.e != null) {
                l.T(this.e, 8);
            }
            TextView textView2 = this.s;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
    }

    private void y(PayTypeData payTypeData, b.C0940b c0940b, boolean z) {
        boolean z2;
        PayPromotion payPromotion;
        if (!TextUtils.isEmpty(payTypeData.subTitle)) {
            this.h.b();
            return;
        }
        List<PayPromotionInfo> list = null;
        if (c0940b.e) {
            PayPromotionMap payPromotionMap = payTypeData.payPromotionMap;
            if (payPromotionMap != null) {
                if (z) {
                    payPromotion = payPromotionMap.normal;
                } else {
                    if (!com.xunmeng.pinduoduo.wallet.pay.internal.c.a.d() && !com.xunmeng.pinduoduo.wallet.pay.internal.c.d.o(payTypeData)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (c0940b.d && z2) {
                        payPromotion = payPromotionMap.combine;
                    } else {
                        payPromotion = payPromotionMap.normal;
                    }
                }
                if (payPromotion != null) {
                    list = payPromotion.promotionInfoList;
                }
            }
        } else {
            list = payTypeData.promotionInfoList;
        }
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < Math.min(2, l.u(list)); i++) {
                PayPromotionInfo payPromotionInfo = (PayPromotionInfo) l.y(list, i);
                if (payPromotionInfo != null && !TextUtils.isEmpty(payPromotionInfo.simpleDisplayMsg)) {
                    arrayList.add(payPromotionInfo.simpleDisplayMsg);
                }
            }
            this.h.a(arrayList);
            return;
        }
        this.h.b();
    }

    private void z(PayPromotionCard payPromotionCard) {
        List<String> list = payPromotionCard.promotionList;
        if (list != null) {
            this.h.a(list);
        } else {
            this.h.b();
        }
    }

    public f(View view, String str) {
        super(view);
        this.r = view.findViewById(R.id.pdd_res_0x7f0908ee);
        this.s = (TextView) view.findViewById(R.id.pdd_res_0x7f0908da);
        this.t = (TextView) view.findViewById(R.id.pdd_res_0x7f091b2d);
        this.u = str;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.b
    public void i() {
        super.i();
        if (this.e != null) {
            l.T(this.e, 8);
        }
        View view = this.r;
        if (view != null) {
            l.T(view, 8);
        }
        this.h.b();
        TextView textView = this.s;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.t;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.b
    public void k(CardInfo cardInfo, b.C0940b c0940b, b.a aVar) {
        super.k(cardInfo, c0940b, aVar);
        View view = this.r;
        if (view != null) {
            l.T(view, 8);
        }
        if (cardInfo instanceof PayTypeData) {
            y((PayTypeData) cardInfo, c0940b, false);
        }
        if (this.g != null) {
            this.g.setPadding(this.g.getPaddingLeft(), ScreenUtil.dip2px(15.0f), this.g.getPaddingRight(), this.g.getPaddingBottom());
        }
        x(c0940b);
        j(cardInfo, v(false));
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.b
    public void m(String str, b.C0940b c0940b, b.a aVar) {
        super.m(str, c0940b, aVar);
        TextView textView = this.s;
        if (textView != null) {
            textView.setText(R.string.wallet_pay_support_quick_bind);
            this.s.setVisibility(0);
        }
        View view = this.r;
        if (view != null) {
            l.T(view, 0);
        }
        x(c0940b);
        com.xunmeng.pinduoduo.wallet.common.util.l.c(this.c, com.pushsdk.a.d, com.pushsdk.a.d, str, v(false));
    }

    public void p(CharSequence charSequence, String str, CardInfo cardInfo, b.C0940b c0940b, b.a aVar) {
        n(charSequence, str, c0940b, aVar);
        View view = this.r;
        if (view != null) {
            l.T(view, 8);
        }
        if (cardInfo instanceof PayTypeData) {
            y((PayTypeData) cardInfo, c0940b, true);
        }
        x(c0940b);
        v(false);
    }
}
