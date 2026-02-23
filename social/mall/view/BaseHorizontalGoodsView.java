package com.xunmeng.pinduoduo.social.mall.view;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleRelativeLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.a.a;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.aa;
import com.xunmeng.pinduoduo.social.common.view.GoodsLayout;
import com.xunmeng.pinduoduo.social.common.view.SocialStrokeButton;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class BaseHorizontalGoodsView extends FlexibleRelativeLayout {

    /* renamed from: a  reason: collision with root package name */
    protected static final int f22311a = ScreenUtil.dip2px(154.0f);
    protected GoodsLayout b;
    protected TextView c;
    protected TextView d;
    protected SocialStrokeButton e;
    protected float f;

    public BaseHorizontalGoodsView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    protected abstract int getLayoutId();

    public void h(Moment.Goods goods, int i) {
        if (goods != null && !TextUtils.isEmpty(goods.getHdThumbUrl())) {
            setVisibility(0);
            this.b.a(goods);
            l.O(this.c, goods.getGoodsName());
            i(goods, i);
            return;
        }
        setVisibility(8);
    }

    protected void i(Moment.Goods goods, int i) {
        int i2;
        CharSequence e;
        String charSequence;
        String charSequence2;
        int i3 = i - f22311a;
        String goodsReservation = goods.getGoodsReservation();
        boolean isEmpty = TextUtils.isEmpty(goodsReservation);
        if (!isEmpty) {
            i2 = 15;
        } else {
            i2 = 17;
        }
        if (!isEmpty) {
            e = aa.b(goodsReservation);
        } else {
            e = aa.e(goods);
        }
        if (e == null) {
            charSequence = null;
        } else {
            charSequence = e.toString();
        }
        int dip2px = ScreenUtil.dip2px(20.0f);
        this.f = j(charSequence, i2);
        int i4 = 13;
        int i5 = 13;
        int i6 = 12;
        while (Math.max(0.0f, this.f - dip2px) > i3) {
            i2--;
            i6--;
            i4--;
            i5--;
            if (!isEmpty) {
                e = aa.c(goodsReservation, i6);
            } else {
                e = aa.g(goods, i6, i4, i5);
            }
            if (e == null) {
                charSequence2 = null;
            } else {
                charSequence2 = e.toString();
            }
            this.f = j(charSequence2, i2);
        }
        l.O(this.d, e);
        this.d.setTextSize(1, i2);
    }

    public BaseHorizontalGoodsView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        g(LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void g(View view) {
        float dip2px;
        this.b = (GoodsLayout) view.findViewById(R.id.pdd_res_0x7f090837);
        this.c = (TextView) view.findViewById(R.id.tv_title);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6f);
        this.e = (SocialStrokeButton) view.findViewById(R.id.pdd_res_0x7f09156c);
        a.C0344a as = getRender().as();
        if (isInEditMode()) {
            dip2px = 12.0f;
        } else {
            dip2px = ScreenUtil.dip2px(4.0f);
        }
        as.a(dip2px).f(ContextCompat.getColor(getContext(), R.color.pdd_res_0x7f060241)).j(ContextCompat.getColor(getContext(), R.color.pdd_res_0x7f060236)).o();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public float j(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return 0.0f;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(ScreenUtil.dip2px(i));
        return textPaint.measureText(str);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        super.setOnClickListener(onClickListener);
        this.e.setOnClickListener(onClickListener);
    }
}
