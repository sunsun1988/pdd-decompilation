package com.xunmeng.pinduoduo.classification.e;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.classification.entity.BannerEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends o<BannerEntity> {
    private ImageView c;
    private ImageView d;
    private BannerEntity e;

    private void f(String str) {
        int i;
        ImageView imageView;
        boolean contains = str.contains(".gif");
        ImageView imageView2 = this.c;
        int i2 = 0;
        if (contains) {
            i = 0;
        } else {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView2, i);
        ImageView imageView3 = this.d;
        if (contains) {
            i2 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView3, i2);
        GlideUtils.Builder build = GlideUtils.with(this.itemView.getContext()).isWebp(true).placeHolder(R.color.pdd_res_0x7f060074).load(str).build();
        if (contains) {
            imageView = this.c;
        } else {
            imageView = this.d;
        }
        build.into(imageView);
    }

    public a(View view, View.OnClickListener onClickListener) {
        super(view, onClickListener);
        this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909e1);
        this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f091389);
    }

    public static a a(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
        return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0178, viewGroup, false), onClickListener);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: b */
    public void bindData(BannerEntity bannerEntity) {
        super.bindData(bannerEntity);
        this.e = bannerEntity;
        if (bannerEntity == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 4);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        this.itemView.setTag(this.e);
        f(this.e.getImageUrl());
    }
}
