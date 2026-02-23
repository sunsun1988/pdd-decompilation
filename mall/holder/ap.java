package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.graphics.PorterDuff;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ap extends RecyclerView.ViewHolder {
    private static final int d = ScreenUtil.dip2px(15.0f);
    private RoundedImageView e;
    private TextView f;
    private Context g;
    private com.xunmeng.pinduoduo.mall.a.n h;
    private int i;

    public void a(final GoodsCategoryEntity goodsCategoryEntity) {
        if (goodsCategoryEntity != null) {
            if (!TextUtils.isEmpty(goodsCategoryEntity.getCatUrl())) {
                this.e.setVisibility(0);
                GlideUtils.with(this.g).load(goodsCategoryEntity.getCatUrl()).placeholder(R.drawable.pdd_res_0x7f0702ba).build().into(this.e);
                this.e.setColorFilter(117440512, PorterDuff.Mode.SRC_OVER);
            } else {
                this.e.setVisibility(4);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, goodsCategoryEntity.getName());
            this.itemView.setOnClickListener(new View.OnClickListener(this, goodsCategoryEntity) { // from class: com.xunmeng.pinduoduo.mall.holder.aq

                /* renamed from: a  reason: collision with root package name */
                private final ap f17658a;
                private final GoodsCategoryEntity b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f17658a.c(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17658a = this;
                    this.b = goodsCategoryEntity;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(GoodsCategoryEntity goodsCategoryEntity, View view) {
        com.xunmeng.pinduoduo.mall.a.n nVar = this.h;
        if (nVar != null) {
            nVar.a(goodsCategoryEntity, 4062237, b(goodsCategoryEntity));
        }
    }

    public ap(Context context, int i, View view, com.xunmeng.pinduoduo.mall.a.n nVar) {
        super(view);
        this.g = context;
        this.h = nVar;
        this.i = i;
        j(view);
    }

    public static int b(GoodsCategoryEntity goodsCategoryEntity) {
        if (goodsCategoryEntity.getLevelFlag() != 0) {
            return 1;
        }
        if (goodsCategoryEntity.isSecondLevel()) {
            return 2;
        }
        return 3;
    }

    private void j(View view) {
        this.e = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f091577);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091578);
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = this.i / 3;
            layoutParams.height = layoutParams.width - (d * 2);
            this.e.setLayoutParams(layoutParams);
        }
    }
}
