package com.xunmeng.pinduoduo.classification.e;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.classification.entity.ThreeLevelClassification;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m extends o<ThreeLevelClassification> {
    private ImageView c;
    private TextView d;
    private TextView e;
    private ThreeLevelClassification f;

    public m(View view, View.OnClickListener onClickListener) {
        super(view, onClickListener);
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ae1);
        this.d = (TextView) view.findViewById(R.id.tv_title);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091821);
    }

    public static m a(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
        return new m(layoutInflater.inflate(R.layout.pdd_res_0x7f0c017d, viewGroup, false), onClickListener);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: b */
    public void bindData(ThreeLevelClassification threeLevelClassification) {
        super.bindData(threeLevelClassification);
        this.f = threeLevelClassification;
        if (threeLevelClassification == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, threeLevelClassification.getOptName());
        this.c.setScaleType(ImageView.ScaleType.FIT_XY);
        GlideUtils.with(this.k).load(threeLevelClassification.getImageUrl()).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).placeHolder(R.color.pdd_res_0x7f060074).build().into(this.c);
    }
}
