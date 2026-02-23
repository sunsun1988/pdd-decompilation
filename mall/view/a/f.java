package com.xunmeng.pinduoduo.mall.view.a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.mall.combiner_order.CombinedOrderModel;
import com.xunmeng.pinduoduo.mall.combiner_order.q;
import com.xunmeng.pinduoduo.mall.entity.p;
import com.xunmeng.pinduoduo.mall.view.MallGoodFavView;
import com.xunmeng.pinduoduo.ui.widget.gnl.ViewPressedStateTintUtil;
import java.util.Collections;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends b {
    private ImageView p;
    private View q;
    private TextView r;
    private View.OnClickListener s;

    @Override // com.xunmeng.pinduoduo.mall.view.a.b, com.xunmeng.pinduoduo.mall.view.a.a
    public void b(com.xunmeng.pinduoduo.mall.i.c cVar, Context context, PDDFragment pDDFragment) {
        long j;
        if (cVar instanceof com.xunmeng.pinduoduo.mall.i.a) {
            this.d = (com.xunmeng.pinduoduo.mall.i.a) cVar;
        }
        this.e = context;
        this.f = pDDFragment;
        if (this.f17911a.g != null) {
            j = this.f17911a.g.e.e(this.f17911a.d, cVar.goods_id, 0L);
        } else {
            j = 0;
        }
        if (!cVar.isFav()) {
            this.r.setVisibility(8);
        } else if (j == 0) {
            this.r.setVisibility(8);
        } else {
            this.r.setVisibility(0);
            if (j < 100) {
                l.O(this.r, String.valueOf(j));
            } else {
                this.r.setText(R.string.app_mall_fav_99_plus);
            }
        }
        ImageView imageView = this.p;
        if (imageView != null) {
            l.U(imageView, 0);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.view.a.b
    protected void i() {
        this.p = (ImageView) this.f17911a.findViewById(R.id.pdd_res_0x7f091049);
        this.q = this.f17911a.findViewById(R.id.pdd_res_0x7f09104a);
        this.r = (TextView) this.f17911a.findViewById(R.id.pdd_res_0x7f091048);
        this.s = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.view.a.g

            /* renamed from: a  reason: collision with root package name */
            private final f f17916a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17916a.o(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17916a = this;
            }
        };
        this.p.setImageDrawable(ViewPressedStateTintUtil.getPressedStateTintDrawable(this.f17911a.getContext(), (int) R.drawable.pdd_res_0x7f070553, 17170443, 17170443));
        this.p.setOnClickListener(this.s);
        this.q.setOnClickListener(this.s);
        this.f17911a.setOnClickListener(this.s);
    }

    @Override // com.xunmeng.pinduoduo.mall.view.a.b
    public void j() {
        ImageView imageView = this.p;
        if (imageView != null) {
            l.U(imageView, 8);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.view.a.b
    public void m() {
        p pVar = this.f17911a.d;
        CombinedOrderModel combinedOrderModel = this.f17911a.g;
        if (this.d != null && !TextUtils.isEmpty(this.d.goods_id) && combinedOrderModel != null && pVar != null) {
            Set<String> m = combinedOrderModel.m(pVar);
            if (m == null || m.isEmpty()) {
                q.g(pVar, true, Collections.singletonList(this.d.goods_id), combinedOrderModel.n(pVar), null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(View view) {
        h(this.f17911a.g.e.e(this.f17911a.d, this.d.goods_id, 0L));
    }

    public f(MallGoodFavView mallGoodFavView) {
        super(mallGoodFavView);
    }

    @Override // com.xunmeng.pinduoduo.mall.view.a.b
    protected View l() {
        return this.p;
    }
}
