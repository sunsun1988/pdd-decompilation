package com.xunmeng.pinduoduo.goods.holder;

import android.view.View;
import android.view.animation.Animation;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends LoadingFooterHolder {
    private final int d;
    private final int e;
    private final int f;
    private View g;

    public void a(boolean z) {
        Animation animation = this.loadingImage.getAnimation();
        if (animation != null) {
            animation.cancel();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.loadingImage, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.loadingView, 8);
        this.noMoreView.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 0);
        if (z) {
            this.noMoreView.setText(this.f);
        } else {
            this.noMoreView.setText(this.e);
        }
    }

    public void b() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 8);
    }

    public void c() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.g, 0);
    }

    public b(View view) {
        super(view);
        this.d = R.string.app_goods_detail_recommend_footer_tip;
        this.e = R.string.app_goods_detail_recommend_fail_tip;
        this.f = R.string.app_goods_detail_recommend_succ_tip;
        this.g = view.findViewById(R.id.pdd_res_0x7f09022a);
        setNoMoreViewText(ImString.get(R.string.app_goods_detail_recommend_footer_tip));
    }
}
