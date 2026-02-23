package com.xunmeng.pinduoduo.mall.holder;

import android.graphics.PorterDuff;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.entity.MallComRelatedGood;
import com.xunmeng.pinduoduo.mall.holder.br;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bn extends RecyclerView.ViewHolder {
    private RoundedImageView c;
    private TextView d;
    private TextView e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(br.a aVar, MallComRelatedGood mallComRelatedGood, com.xunmeng.pinduoduo.mall.a.a aVar2, int i, View view) {
        if (aVar != null && !TextUtils.isEmpty(mallComRelatedGood.getLinkUrl())) {
            aVar.a(mallComRelatedGood.getLinkUrl());
        }
        if (aVar2 != null) {
            aVar2.h(3495573, false, mallComRelatedGood, i);
        }
    }

    public void a(final MallComRelatedGood mallComRelatedGood, final br.a aVar, final com.xunmeng.pinduoduo.mall.a.a aVar2, final int i) {
        if (mallComRelatedGood != null) {
            String imageUrl = mallComRelatedGood.getImageUrl();
            if (!TextUtils.isEmpty(imageUrl)) {
                GlideUtils.with(this.itemView.getContext()).load(imageUrl).build().into(this.c);
                this.c.setColorFilter(117440512, PorterDuff.Mode.SRC_OVER);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, mallComRelatedGood.getReviewTip());
            if (mallComRelatedGood.priceType == 2) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, com.xunmeng.pinduoduo.mall.c.ae.d(mallComRelatedGood.getPrice(), 11.0f, 9.0f, 9.0f, 13.0f));
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, com.xunmeng.pinduoduo.mall.c.ae.c(mallComRelatedGood.getPrice(), 9.0f, 9.0f, 13.0f));
            }
            this.itemView.setOnClickListener(new View.OnClickListener(aVar, mallComRelatedGood, aVar2, i) { // from class: com.xunmeng.pinduoduo.mall.holder.bo

                /* renamed from: a  reason: collision with root package name */
                private final br.a f17678a;
                private final MallComRelatedGood b;
                private final com.xunmeng.pinduoduo.mall.a.a c;
                private final int d;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    bn.b(this.f17678a, this.b, this.c, this.d, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17678a = aVar;
                    this.b = mallComRelatedGood;
                    this.c = aVar2;
                    this.d = i;
                }
            });
        }
    }

    public bn(View view) {
        super(view);
        this.c = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090817);
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f090819);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f090814);
        ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
        int dip2px = ScreenUtil.dip2px(84.0f);
        layoutParams.width = dip2px;
        layoutParams.height = dip2px;
        this.c.setLayoutParams(layoutParams);
    }
}
