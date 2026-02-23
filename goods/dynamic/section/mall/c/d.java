package com.xunmeng.pinduoduo.goods.dynamic.section.mall.c;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.goods.model.ae;
import com.xunmeng.pinduoduo.util.aa;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends c implements View.OnClickListener {
    private Context l;
    private View m;
    private TextView n;
    private com.xunmeng.pinduoduo.goods.dynamic.section.mall.b.a o;
    private int p;

    @Override // com.xunmeng.pinduoduo.goods.dynamic.section.mall.c.c, com.xunmeng.pinduoduo.goods.dynamic.section.mall.c.a
    public void a(ae aeVar, com.xunmeng.pinduoduo.goods.dynamic.section.mall.b.a aVar) {
        View view;
        if (this.f != null && aeVar != null && aVar != null) {
            this.o = aVar;
            this.p = aVar.e;
            super.a(aeVar, aVar);
            String str = aVar.d;
            if (!TextUtils.isEmpty(str) && (view = this.m) != null) {
                l.T(view, 0);
            } else {
                View view2 = this.m;
                if (view2 != null) {
                    l.T(view2, 8);
                }
            }
            com.xunmeng.pinduoduo.goods.utils.b.q(this.n, str);
            return;
        }
        l.T(this.itemView, 8);
    }

    public d(View view) {
        super(view);
        this.l = view.getContext();
        this.m = view.findViewById(R.id.pdd_res_0x7f090de9);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f091c56);
        com.xunmeng.pinduoduo.goods.utils.b.h(this.m, this);
    }

    public static d k(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new d(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0790, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.goods.dynamic.section.mall.c.c, com.xunmeng.pinduoduo.goods.dynamic.section.mall.c.a
    public void c() {
        super.c();
        com.xunmeng.pinduoduo.goods.utils.track.b.b(this.l).b(7197911).f("button_type", this.p).o().p();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!aa.a() && this.o != null) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.l).b(7197911).f("button_type", this.p).n().p();
            String str = this.o.c;
            Logger.logI("GoodsDetail.MallReductionHolder", "onClick, url=" + str, "0");
            if (!TextUtils.isEmpty(str)) {
                RouterService.getInstance().go(this.l, str, null);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.dynamic.section.mall.c.c, com.xunmeng.pinduoduo.goods.dynamic.section.mall.c.a
    public int b() {
        return 1;
    }
}
