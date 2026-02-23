package com.xunmeng.pinduoduo.timeline.h;

import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.Order;
import com.xunmeng.pinduoduo.social.common.entity.ShareOrder;
import com.xunmeng.pinduoduo.social.common.view.GoodsLayout;
import com.xunmeng.pinduoduo.timeline.extension.utils.ExtensionMeasureUtils;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class q extends be {
    private static final int g = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(178.0f);
    private static final boolean h;
    private static final int i;
    private Moment P;
    private ShareOrder Q;
    private String R;
    private final FlexibleLinearLayout j;
    private final GoodsLayout k;
    private final LinearLayout l;
    private final TextView m;
    private final TextView n;
    private final TextView o;
    private final TextView p;
    private final TextView q;
    private final ImageView r;
    private final TextView s;
    private final View t;

    private void S(boolean z, boolean z2) {
        int i2;
        int i3;
        float f;
        float f2;
        float f3;
        FlexibleLinearLayout flexibleLinearLayout = this.j;
        int i4 = 0;
        if (z) {
            i2 = i;
        } else {
            i2 = 0;
        }
        if (z2) {
            i3 = i;
        } else {
            i3 = 0;
        }
        flexibleLinearLayout.setPadding(0, i2, 0, i3);
        com.xunmeng.pinduoduo.amui.flexibleview.a.a render = this.j.getRender();
        float f4 = 0.0f;
        if (z) {
            f = i;
        } else {
            f = 0.0f;
        }
        if (z) {
            f2 = i;
        } else {
            f2 = 0.0f;
        }
        if (z2) {
            f3 = i;
        } else {
            f3 = 0.0f;
        }
        if (z2) {
            f4 = i;
        }
        render.an(f, f2, f3, f4).as().o();
        View view = this.t;
        if (z2) {
            i4 = 4;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i4);
    }

    private void T(Moment.Goods goods) {
        this.k.a(goods);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, goods.getGoodsName());
        com.xunmeng.pinduoduo.social.common.util.ad.f(this.l, goods.getTags().getLeft());
    }

    private void V(Order order) {
        int i2;
        float f;
        ImageView imageView = this.r;
        if (order.isHasCoupon()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i2);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, W(order));
        TextView textView = this.q;
        boolean z = h;
        float f2 = 12.0f;
        if (z) {
            f = 12.0f;
        } else {
            f = 13.0f;
        }
        textView.setTextSize(1, f);
        if (order.isPayLater() && order.getPayLaterStatus() == 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.s, X(order));
            TextView textView2 = this.s;
            if (!z) {
                f2 = 13.0f;
            }
            textView2.setTextSize(1, f2);
            this.s.setVisibility(0);
            return;
        }
        this.s.setVisibility(8);
    }

    private CharSequence W(Order order) {
        long orderAmount;
        int i2;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (order.isPayLater()) {
            spannableStringBuilder.append((CharSequence) ImString.getString((int) R.string.app_timeline_share_order_pay_later_tag));
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
        }
        spannableStringBuilder.append((CharSequence) ImString.getString((int) R.string.app_timeline_share_order_price_tag));
        spannableStringBuilder.append((CharSequence) "#");
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "¥");
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(10, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("¥"), spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "#");
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
        if (order.isPayLater() && order.getPayLaterStatus() != 2) {
            orderAmount = 0;
        } else {
            orderAmount = order.getOrderAmount();
        }
        String regularFormatPrice = SourceReFormat.regularFormatPrice(orderAmount);
        spannableStringBuilder.append((CharSequence) regularFormatPrice);
        if (h) {
            i2 = 14;
        } else {
            i2 = 17;
        }
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(i2, true), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(regularFormatPrice), spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    private CharSequence X(Order order) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) "(");
        spannableStringBuilder.append((CharSequence) ImString.getString((int) R.string.app_timeline_share_order_pay_later_tip));
        spannableStringBuilder.append((CharSequence) "#");
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) "¥");
        spannableStringBuilder.append((CharSequence) "#");
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(2.0f)), spannableStringBuilder.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), spannableStringBuilder.length(), 33);
        spannableStringBuilder.append((CharSequence) SourceReFormat.regularFormatPrice(order.getOrderAmount()));
        spannableStringBuilder.append((CharSequence) ")");
        return spannableStringBuilder;
    }

    public static q a(ViewGroup viewGroup) {
        return new q(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c06d9, viewGroup, false));
    }

    public void e(Moment moment, ShareOrder shareOrder, String str, boolean z, boolean z2) {
        this.P = moment;
        this.Q = shareOrder;
        this.R = str;
        if (shareOrder != null && shareOrder.getGoods() != null && shareOrder.getOrder() != null) {
            Moment.Goods goods = shareOrder.getGoods();
            Order order = shareOrder.getOrder();
            S(z, z2);
            T(goods);
            U(order);
            V(order);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view, View view2) {
        ShareOrder shareOrder = this.Q;
        if (shareOrder != null && shareOrder.getGoods() != null && this.Q.getOrder() != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075da", "0");
            Moment.Goods goods = this.Q.getGoods();
            Order order = this.Q.getOrder();
            String goodsLinkUrl = goods.getGoodsLinkUrl();
            if (!TextUtils.isEmpty(goodsLinkUrl)) {
                RouterService.getInstance().builder(view.getContext(), goodsLinkUrl).t(com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.P).pageElSn(8586507).append("goods_id", goods.getGoodsId()).append("idx", this.Q.getPosition()).append("order_sn", order.getOrderSn()).click().track()).r();
            }
            if (!TextUtils.equals(this.R, "-1")) {
                com.xunmeng.pinduoduo.social.common.util.z.b(view.getContext(), "click", this.R, String.valueOf(8586507), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.P).h(s.f23376a).h(t.f23377a).j(com.pushsdk.a.d), goods.getGoodsId(), com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.P).h(u.f23378a).j(0L)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.P).h(v.f23379a).j(com.pushsdk.a.d));
            }
        }
    }

    static {
        boolean z;
        if (ScreenUtil.getDisplayWidth() < ScreenUtil.dip2px(360.0f)) {
            z = true;
        } else {
            z = false;
        }
        h = z;
        i = ScreenUtil.dip2px(2.0f);
    }

    protected q(final View view) {
        super(view);
        int dip2px;
        this.R = "-1";
        this.j = (FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f0907a2);
        this.k = (GoodsLayout) view.findViewById(R.id.pdd_res_0x7f090837);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f84);
        this.l = linearLayout;
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c2);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091bb1);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f091ba0);
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f0916d4);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a47);
        this.r = imageView;
        this.s = (TextView) view.findViewById(R.id.pdd_res_0x7f091be7);
        this.t = view.findViewById(R.id.pdd_res_0x7f091dda);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            if (!RomOsUtil.d() && !RomOsUtil.c()) {
                dip2px = 0;
            } else {
                dip2px = ScreenUtil.dip2px(1.0f);
            }
            layoutParams2.topMargin = dip2px;
            linearLayout.setLayoutParams(layoutParams2);
        }
        com.xunmeng.pinduoduo.social.common.util.e.a(view.getContext()).load(ImString.getString((int) R.string.app_timeline_share_order_coupon_icon_url)).centerCrop().into(imageView);
        view.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, view) { // from class: com.xunmeng.pinduoduo.timeline.h.r
            private final q b;
            private final View c;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.f(this.c, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = view;
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public long getFastClickInterval() {
                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
            }

            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        });
    }

    private void U(Order order) {
        float f;
        String h2 = com.xunmeng.pinduoduo.aop_defensor.h.h(ImString.get(R.string.app_timeline_share_order_amount), Integer.valueOf(order.getGoodsNumber()));
        if (order.getGoodsNumber() > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, h2);
            this.p.setVisibility(0);
        } else {
            this.p.setVisibility(8);
        }
        String statusDesc = order.getStatusDesc();
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, statusDesc);
        if (!TextUtils.isEmpty(order.getSpecs())) {
            TextPaint paint = this.o.getPaint();
            if (order.getGoodsNumber() > 0) {
                statusDesc = h2 + statusDesc;
            }
            int measureText = (int) paint.measureText(statusDesc);
            int i2 = g;
            if (order.getGoodsNumber() > 0) {
                f = 4.0f;
            } else {
                f = 0.0f;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, ExtensionMeasureUtils.ellipsizeWithPointer(paint, (i2 - ScreenUtil.dip2px(f + 2.0f)) - measureText, order.getSpecs(), false));
            this.o.setVisibility(0);
            return;
        }
        this.o.setVisibility(8);
    }
}
