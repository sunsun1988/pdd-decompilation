package com.xunmeng.pinduoduo.classification.e;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.classification.entity.BrandEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k extends o<BrandEntity> {
    private ImageView c;

    public k(View view, View.OnClickListener onClickListener) {
        super(view, onClickListener);
        this.c = (ImageView) findById(R.id.pdd_res_0x7f0909fe);
    }

    public static k a(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
        return new k(layoutInflater.inflate(R.layout.pdd_res_0x7f0c017c, viewGroup, false), onClickListener);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: b */
    public void bindData(BrandEntity brandEntity) {
        super.bindData(brandEntity);
        if (brandEntity == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        GlideUtils.with(this.k).load(brandEntity.getImageUrl()).isWebp(true).width(360).quality(GlideUtils.ImageQuality.DEFAULT).placeHolder(R.color.pdd_res_0x7f060074).build().into(this.c);
    }
}
