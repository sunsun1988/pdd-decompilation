package com.xunmeng.pinduoduo.classification.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.classification.entity.BrandDiscountEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BrandDiscountItem extends FrameLayout {
    private TextView b;
    private TextView c;
    private ImageView d;

    public void a(BrandDiscountEntity brandDiscountEntity) {
        l.O(this.b, brandDiscountEntity.getBrandDiscount());
        l.O(this.c, brandDiscountEntity.getBrandName());
        GlideUtils.with(getContext()).load(brandDiscountEntity.getBrandLogo()).placeHolder(R.drawable.pdd_res_0x7f0706b1).error(R.drawable.pdd_res_0x7f0706b1).build().into(this.d);
    }

    public BrandDiscountItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e(context);
    }

    public BrandDiscountItem(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        e(context);
    }

    private void e(Context context) {
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c017a, (ViewGroup) this, true);
        this.b = (TextView) findViewById(R.id.pdd_res_0x7f0905c0);
        this.c = (TextView) findViewById(R.id.name);
        this.d = (ImageView) findViewById(R.id.pdd_res_0x7f090fd9);
    }
}
