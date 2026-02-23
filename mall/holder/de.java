package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.support.v7.widget.AppCompatTextView;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.MallFullbackActInfo;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class de extends bh {
    private static final int g = ScreenUtil.dip2px(207.0f);
    private AppCompatTextView h;
    private AppCompatTextView i;
    private LinearLayout j;
    private View k;
    private IconSVGView l;

    public de(Context context, View view, boolean z) {
        super(view, context, z, g);
        this.h = (AppCompatTextView) view.findViewById(R.id.pdd_res_0x7f0907ee);
        this.i = (AppCompatTextView) view.findViewById(R.id.pdd_res_0x7f0907ef);
        this.j = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0907e9);
        this.k = view.findViewById(R.id.pdd_res_0x7f0907ea);
        this.l = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0908d0);
        NewEventTrackerUtils.with(context).pageElSn(3511032).impr().track();
    }

    private void m(boolean z) {
        int i;
        int b;
        int b2;
        View view = this.itemView;
        int i2 = -1;
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        view.setBackgroundColor(i);
        AppCompatTextView appCompatTextView = this.h;
        if (z) {
            b = -1;
        } else {
            b = com.xunmeng.pinduoduo.mall.c.ac.b("#e02e24");
        }
        appCompatTextView.setTextColor(b);
        if (this.i.getVisibility() == 0) {
            AppCompatTextView appCompatTextView2 = this.i;
            if (!z) {
                i2 = com.xunmeng.pinduoduo.mall.c.ac.b("#e02e24");
            }
            appCompatTextView2.setTextColor(i2);
        }
        IconSVGView iconSVGView = this.l;
        if (z) {
            b2 = -1711276033;
        } else {
            b2 = com.xunmeng.pinduoduo.mall.c.ac.b("#9c9c9c");
        }
        iconSVGView.setTextColor(b2);
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.bh
    public void c(Object obj, boolean z, boolean z2) {
        int i;
        super.c(obj, z, z2);
        final MallFullbackActInfo mallFullbackActInfo = (MallFullbackActInfo) obj;
        for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(mallFullbackActInfo.getNameList()); i2++) {
            if (i2 == 0) {
                this.h.setText((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(mallFullbackActInfo.getNameList(), i2));
            } else if (i2 == 1) {
                this.i.setText((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(mallFullbackActInfo.getNameList(), i2));
            }
        }
        AppCompatTextView appCompatTextView = this.i;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(mallFullbackActInfo.getNameList()) > 1) {
            i = 0;
        } else {
            i = 8;
        }
        appCompatTextView.setVisibility(i);
        this.j.removeAllViews();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(mallFullbackActInfo.getNameList()) > 1) {
            e(this.j, this.h, this.i, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(mallFullbackActInfo.getNameList(), 0), (String) com.xunmeng.pinduoduo.aop_defensor.l.y(mallFullbackActInfo.getNameList(), 1), mallFullbackActInfo.getGoods(), z2);
        } else {
            d(this.j, this.h, mallFullbackActInfo.getName(), mallFullbackActInfo.getGoods(), z2);
        }
        this.k.setOnClickListener(new View.OnClickListener(this, mallFullbackActInfo) { // from class: com.xunmeng.pinduoduo.mall.holder.df

            /* renamed from: a  reason: collision with root package name */
            private final de f17731a;
            private final MallFullbackActInfo b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17731a.f(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17731a = this;
                this.b = mallFullbackActInfo;
            }
        });
        m(z2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(MallFullbackActInfo mallFullbackActInfo, View view) {
        if (!TextUtils.isEmpty(mallFullbackActInfo.getLink())) {
            RouterService.getInstance().go(this.b, mallFullbackActInfo.getLink(), NewEventTrackerUtils.with(this.b).pageElSn(3511032).click().track());
        }
    }
}
