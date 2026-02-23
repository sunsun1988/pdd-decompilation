package com.xunmeng.pinduoduo.search.q.b;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.search.common_mall.ui_tag.MallHeaderTagManager;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends SimpleHolder<com.xunmeng.pinduoduo.search.q.a.d> implements com.xunmeng.pinduoduo.search.k.e {

    /* renamed from: a  reason: collision with root package name */
    protected Context f20363a;
    protected RoundedImageView b;
    protected LinearLayout c;
    protected com.xunmeng.pinduoduo.search.common_mall.c d;
    private int g;

    public void f(MallHeaderTagManager mallHeaderTagManager, com.xunmeng.pinduoduo.search.q.a.d dVar) {
        com.xunmeng.pinduoduo.search.common_mall.c g;
        if (dVar != null && (g = dVar.g()) != null) {
            l.T(this.itemView, 0);
            GlideUtils.with(this.f20363a).load(g.b()).isWebp(true).build().into(this.b);
            if (this.c.getChildCount() == 0 || !g.equals(this.d)) {
                mallHeaderTagManager.a(this);
                mallHeaderTagManager.d(this.c, this.g, g.getDisplayItemsFirstLine(), com.xunmeng.pinduoduo.app_search_common.b.a.g);
            }
            this.d = g;
            return;
        }
        this.d = null;
        l.T(this.itemView, 8);
    }

    private b(View view) {
        super(view);
        this.f20363a = view.getContext();
        this.b = (RoundedImageView) findById(R.id.pdd_res_0x7f090b31);
        this.c = (LinearLayout) findById(R.id.pdd_res_0x7f091055);
        this.g = (ScreenUtil.getDisplayWidth(this.f20363a) - (com.xunmeng.pinduoduo.app_search_common.b.a.I * 2)) - com.xunmeng.pinduoduo.app_search_common.b.a.j;
    }

    public static b e(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04e0, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.search.k.e
    public LinearLayout h() {
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.search.k.e
    public LinearLayout i() {
        return null;
    }
}
