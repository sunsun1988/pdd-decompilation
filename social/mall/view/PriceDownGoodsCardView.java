package com.xunmeng.pinduoduo.social.mall.view;

import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.aa;
import com.xunmeng.pinduoduo.social.common.util.e;
import com.xunmeng.pinduoduo.ui.widget.RatioRoundedImageView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PriceDownGoodsCardView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    protected static final int f22313a = ScreenUtil.dip2px(24.0f);
    private RatioRoundedImageView e;
    private TextView f;
    private TextView g;

    public PriceDownGoodsCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void h(Moment.Goods goods, int i) {
        CharSequence g;
        String charSequence;
        int dip2px = i - ScreenUtil.dip2px(8.0f);
        String goodsReservation = goods.getGoodsReservation();
        boolean isEmpty = TextUtils.isEmpty(goodsReservation);
        int i2 = 14;
        if (!isEmpty) {
            g = aa.c(goodsReservation, 14);
        } else {
            g = aa.g(goods, 14, 14, 14);
        }
        if (g == null) {
            charSequence = null;
        } else {
            charSequence = g.toString();
        }
        int dip2px2 = ScreenUtil.dip2px(20.0f);
        CharSequence charSequence2 = g;
        String str = charSequence;
        int i3 = 14;
        int i4 = 14;
        int i5 = 14;
        while (Math.max(0.0f, d(str, i2) - dip2px2) > dip2px) {
            i2--;
            i3--;
            i4--;
            i5--;
            if (!isEmpty) {
                charSequence2 = aa.c(goodsReservation, i3);
            } else {
                charSequence2 = aa.g(goods, i3, i4, i5);
            }
            if (charSequence2 == null) {
                str = null;
            } else {
                str = charSequence2.toString();
            }
        }
        l.O(this.g, charSequence2);
        this.g.setTextSize(1, i2);
    }

    public void c(Moment.Goods goods, int i) {
        if (goods != null && !TextUtils.isEmpty(goods.getHdThumbUrl())) {
            setVisibility(0);
            e.c(getContext()).load(goods.getHdThumbUrl()).centerCrop().imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).into(this.e);
            i(goods, i);
            h(goods, i);
            return;
        }
        setVisibility(8);
    }

    public PriceDownGoodsCardView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b(LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c059e, (ViewGroup) this, true));
    }

    private void i(Moment.Goods goods, int i) {
        if (goods.getDiscountAmount() != null) {
            int i2 = i - f22313a;
            String string = ImString.getString(R.string.app_social_mall_price_down, SourceReFormat.regularFormatPrice(p.c(goods.getDiscountAmount())));
            int i3 = 14;
            while (i2 > 10 && d(string, i3) > i2) {
                i3--;
            }
            l.O(this.f, string);
            this.f.setTextSize(1, i3);
            this.f.setVisibility(0);
            return;
        }
        this.f.setVisibility(8);
    }

    protected void b(View view) {
        this.e = (RatioRoundedImageView) view.findViewById(R.id.pdd_res_0x7f09138d);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091a77);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        GlideUtils.with(view.getContext()).load(ImString.get(R.string.app_social_mall_price_down_white_icon_url)).into((ImageView) view.findViewById(R.id.pdd_res_0x7f090ba1));
        setOrientation(1);
    }

    protected float d(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(ScreenUtil.dip2px(i));
        return textPaint.measureText(str);
    }
}
