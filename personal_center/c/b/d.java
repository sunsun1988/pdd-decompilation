package com.xunmeng.pinduoduo.personal_center.c.b;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Scroller;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_login.interfaces.j;
import com.xunmeng.pinduoduo.app_base_ui.widget.ProductListView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.personal_center.entity.k;
import com.xunmeng.pinduoduo.personal_center.widget.SpringListView;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends a {
    private ProductListView C;
    private j D;
    private View E;
    private View F;
    private View G;
    private ViewGroup H;

    private void I() {
        Logger.logI("LogoutViewHolderNew", "viewType:" + this.D.getViewType(), "0");
        int viewType = this.D.getViewType();
        if (viewType != 0) {
            if (viewType != 1) {
                if (viewType == 2) {
                    J(173, false, 24);
                    return;
                }
                return;
            }
            J(CommandConfig.VIDEO_DUMP, false, 20);
            return;
        }
        J(101, true, 31);
    }

    private void J(final int i, boolean z, int i2) {
        int i3;
        View view = this.E;
        int i4 = 0;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        l.T(view, i3);
        View view2 = this.F;
        if (z) {
            i4 = 8;
        }
        l.T(view2, i4);
        Logger.logI("LogoutViewHolderNew", "view height:" + i + ", isShowLineShort:" + z + ", marginTop:" + i2, "0");
        ViewGroup.LayoutParams layoutParams = this.G.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = ScreenUtil.dip2px(i);
            this.G.setLayoutParams(layoutParams);
        }
        if (this.H.getLayoutParams() instanceof LinearLayout.LayoutParams) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.H.getLayoutParams();
            layoutParams2.topMargin = ScreenUtil.dip2px(i2);
            this.H.setLayoutParams(layoutParams2);
        }
        double d = 265 - i;
        Double.isNaN(d);
        final double d2 = 30.0d / d;
        if (this.C instanceof SpringListView) {
            ((SpringListView) this.C).a(new SpringListView.a() { // from class: com.xunmeng.pinduoduo.personal_center.c.b.d.1
                @Override // com.xunmeng.pinduoduo.personal_center.widget.SpringListView.a
                public void b(Context context) {
                    this.i = new Scroller(context, new com.xunmeng.pinduoduo.personal_center.widget.d());
                    this.h = 1150;
                    this.f = ScreenUtil.dip2px(i);
                    this.g = ScreenUtil.dip2px(265.0f);
                    this.j = 1.0d - d2;
                    this.k = true;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.personal_center.c.b.a
    public void x(k kVar, JSONObject jSONObject, com.xunmeng.pinduoduo.personal_center.entity.f fVar) {
        j jVar;
        if (kVar.c && (jVar = this.D) != null) {
            jVar.show();
            I();
        }
    }

    public d(View view, ProductListView productListView, com.xunmeng.pinduoduo.arch.foundation.a.e eVar) {
        super(view);
        com.xunmeng.pinduoduo.api_login.interfaces.d q;
        this.C = productListView;
        this.E = this.itemView.findViewById(R.id.pdd_res_0x7f090d02);
        this.F = this.itemView.findViewById(R.id.pdd_res_0x7f090d01);
        this.G = this.itemView.findViewById(R.id.pdd_res_0x7f091d73);
        this.H = (ViewGroup) this.itemView.findViewById(R.id.pdd_res_0x7f090fd3);
        com.xunmeng.pinduoduo.api_login.interfaces.c b = com.xunmeng.pinduoduo.api_login.b.a.a().b();
        if (b != null && (q = b.q()) != null) {
            this.D = q.d((PDDFragment) eVar.get(), this.H, "17");
        }
    }

    @Override // com.xunmeng.pinduoduo.personal_center.c.b.a
    public void w() {
    }
}
