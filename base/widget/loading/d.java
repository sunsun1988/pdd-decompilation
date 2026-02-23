package com.xunmeng.pinduoduo.base.widget.loading;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends g {
    private int m = 0;

    @Override // com.xunmeng.pinduoduo.base.widget.loading.g
    protected int a() {
        int i = this.m;
        if (i == 0) {
            return R.layout.pdd_res_0x7f0c00c0;
        }
        if (i > 6) {
            return R.layout.pdd_res_0x7f0c00c3;
        }
        return R.layout.pdd_res_0x7f0c00c2;
    }

    @Override // com.xunmeng.pinduoduo.base.widget.loading.g
    protected TextView c(View view) {
        if (this.m == 0) {
            return null;
        }
        return (TextView) view.findViewById(R.id.pdd_res_0x7f09195d);
    }

    @Override // com.xunmeng.pinduoduo.base.widget.loading.g
    public void d(ViewGroup viewGroup, String str) {
        if (str != null) {
            this.m = l.m(str);
        }
        super.d(viewGroup, str);
    }

    @Override // com.xunmeng.pinduoduo.base.widget.loading.g
    protected ImageView b(View view) {
        return (ImageView) view.findViewById(R.id.pdd_res_0x7f09094d);
    }
}
