package com.xunmeng.pinduoduo.social.common.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.bx;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PriceAndFollowBuyView extends FrameLayout {
    private final TextView c;
    private final LinearLayout d;
    private final ImageView e;
    private final FlexibleTextView f;
    private final FlexibleIconView g;

    public PriceAndFollowBuyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(Moment.Goods goods, boolean z, boolean z2, int i, int i2) {
        b(goods, true, true, z, z2, i, i2);
    }

    public void b(Moment.Goods goods, boolean z, boolean z2, boolean z3, boolean z4, int i, int i2) {
        int i3;
        int i4;
        CharSequence h;
        if (goods == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000751u", "0");
            setVisibility(8);
            return;
        }
        setVisibility(0);
        if (com.xunmeng.pinduoduo.social.common.util.y.C() && goods.isSoldOut()) {
            this.d.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.e, 8);
            this.g.setVisibility(8);
            this.f.getRender().aI(-6513508);
            this.f.getRender().aJ(-6513508);
            this.f.setText(ImString.getString((int) R.string.app_social_common_goods_sold_out_hint));
        } else {
            this.g.setVisibility(0);
            LinearLayout linearLayout = this.d;
            if (z2) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            linearLayout.setVisibility(i3);
            ImageView imageView = this.e;
            if (z3) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i4);
            this.f.getRender().aI(-2085340);
            this.f.getRender().aJ(-3858924);
            if (z4) {
                if (i != 107 && i != 403) {
                    this.f.setText(ImString.getString((int) R.string.app_social_common_buy_again));
                } else {
                    this.f.setText(ImString.getString((int) R.string.app_social_common_share_moment_group_order));
                }
            } else {
                this.f.setText(ImString.getString((int) R.string.app_social_common_follow_buy));
            }
        }
        if (com.xunmeng.pinduoduo.social.common.view.a.a.b(null)) {
            int d = i2 - com.xunmeng.pinduoduo.social.common.f.d(z2, z3, z4, i);
            if (goods.getCacheGoodsPriceSpan() != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, goods.getCacheGoodsPriceSpan());
                return;
            }
            CharSequence f = com.xunmeng.pinduoduo.social.common.view.a.a.e(this.c.getContext(), goods, d).q(z).v().f();
            goods.setCacheGoodsPriceSpan(f);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, f);
            return;
        }
        com.xunmeng.pinduoduo.social.common.entity.m priceTextSizeEntity = goods.getPriceTextSizeEntity();
        if (priceTextSizeEntity == null) {
            priceTextSizeEntity = bx.b(goods, z, i2 - com.xunmeng.pinduoduo.social.common.f.d(z2, z3, z4, i));
        }
        if (priceTextSizeEntity != null) {
            int i5 = priceTextSizeEntity.f21819a;
            int i6 = priceTextSizeEntity.b;
            int i7 = priceTextSizeEntity.c;
            int i8 = priceTextSizeEntity.d;
            String goodsReservation = goods.getGoodsReservation();
            boolean isEmpty = TextUtils.isEmpty(goodsReservation);
            this.c.setVisibility(0);
            TextView textView = this.c;
            if (!isEmpty) {
                h = com.xunmeng.pinduoduo.social.common.util.aa.c(goodsReservation, i6);
            } else {
                h = com.xunmeng.pinduoduo.social.common.util.aa.h(goods, z, i6, i7, i8);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, h);
            this.c.setTextSize(1, i5);
            return;
        }
        PLog.logI("PriceAndFollowBuyView", "updateGoods tvPrice setVisibility gone, maxWidth = " + i2 + ", priceMaxWidth = " + (i2 - com.xunmeng.pinduoduo.social.common.f.d(z2, z3, z4, i)), "0");
        this.c.setVisibility(8);
    }

    public void setFollowBuyOnClickListener(View.OnClickListener onClickListener) {
        this.d.setOnClickListener(onClickListener);
    }

    public PriceAndFollowBuyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c0583, (ViewGroup) this, true);
        this.c = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091251);
        this.d = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f09124f);
        this.f = (FlexibleTextView) inflate.findViewById(R.id.pdd_res_0x7f09124d);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f09124e);
        this.e = imageView;
        this.g = (FlexibleIconView) inflate.findViewById(R.id.pdd_res_0x7f091250);
        com.xunmeng.pinduoduo.social.common.util.e.a(context).diskCacheStrategy(DiskCacheStrategy.SOURCE).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load("https://promotion.pddpic.com/promo/pxqgmv/out_red/4381824f-c09d-414f-a7cd-8685bc6dc29b.png.slim.png").into(imageView);
    }
}
