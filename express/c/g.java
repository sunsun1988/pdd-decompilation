package com.xunmeng.pinduoduo.express.c;

import android.view.View;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleRelativeLayout;
import com.xunmeng.pinduoduo.express.entry.NewShipping;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends e implements View.OnClickListener {
    public void d(com.xunmeng.pinduoduo.express.interfaces.c cVar, NewShipping newShipping) {
        if (!e.c(newShipping, 1)) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
        FlexibleRelativeLayout flexibleRelativeLayout = (FlexibleRelativeLayout) this.itemView.findViewById(R.id.pdd_res_0x7f0913bf);
        if (flexibleRelativeLayout != null) {
            flexibleRelativeLayout.setOnClickListener(this);
        }
        this.f14751a = cVar;
        b(newShipping);
        IconSVGView iconSVGView = (IconSVGView) this.itemView.findViewById(R.id.pdd_res_0x7f090971);
        if (iconSVGView != null) {
            iconSVGView.setOnClickListener(this);
        }
        IconSVGView iconSVGView2 = (IconSVGView) this.itemView.findViewById(R.id.pdd_res_0x7f090972);
        if (iconSVGView2 != null) {
            iconSVGView2.setOnClickListener(this);
        }
        IconSVGView iconSVGView3 = (IconSVGView) this.itemView.findViewById(R.id.pdd_res_0x7f090973);
        if (iconSVGView3 != null) {
            iconSVGView3.setOnClickListener(this);
        }
        IconSVGView iconSVGView4 = (IconSVGView) this.itemView.findViewById(R.id.pdd_res_0x7f090974);
        if (iconSVGView4 != null) {
            iconSVGView4.setOnClickListener(this);
        }
        IconSVGView iconSVGView5 = (IconSVGView) this.itemView.findViewById(R.id.pdd_res_0x7f090975);
        if (iconSVGView5 != null) {
            iconSVGView5.setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0913bf) {
            if (this.f14751a != null) {
                this.f14751a.m("APP_LOGISTICS_SIGNED_PAGE", -1);
            }
        } else if (id == R.id.pdd_res_0x7f090971) {
            if (this.f14751a != null) {
                this.f14751a.m("APP_LOGISTICS_SIGNED_PAGE", 0);
            }
        } else if (id == R.id.pdd_res_0x7f090972) {
            if (this.f14751a != null) {
                this.f14751a.m("APP_LOGISTICS_SIGNED_PAGE", 1);
            }
        } else if (id == R.id.pdd_res_0x7f090973) {
            if (this.f14751a != null) {
                this.f14751a.m("APP_LOGISTICS_SIGNED_PAGE", 2);
            }
        } else if (id == R.id.pdd_res_0x7f090974) {
            if (this.f14751a != null) {
                this.f14751a.m("APP_LOGISTICS_SIGNED_PAGE", 3);
            }
        } else if (id == R.id.pdd_res_0x7f090975 && this.f14751a != null) {
            this.f14751a.m("APP_LOGISTICS_SIGNED_PAGE", 4);
        }
    }

    public g(View view) {
        super(view);
    }
}
