package com.xunmeng.pinduoduo.app_favorite_mall.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.ui.widget.RatioRoundedImageView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class RecPinHeadView extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    RatioRoundedImageView f7468a;
    Context b;

    private void d(Context context) {
        this.b = context;
        LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0235, (ViewGroup) this, true);
        this.f7468a = (RatioRoundedImageView) findViewById(R.id.pdd_res_0x7f091bd5);
    }

    public void c(String str) {
        GlideUtils.with(this.b).load(str).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).build().into(this.f7468a);
    }

    public RecPinHeadView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        d(context);
    }

    public RecPinHeadView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        d(context);
    }
}
