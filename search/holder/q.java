package com.xunmeng.pinduoduo.search.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q extends LoadingFooterHolder {
    private View e;
    private boolean f;

    public void b() {
        this.f = true;
    }

    public void d() {
        this.f = false;
    }

    public void c() {
        View view = this.e;
        if (view == null) {
            return;
        }
        if (this.f) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }

    public q(View view) {
        super(view);
        this.f = false;
        View findViewById = view.findViewById(R.id.pdd_res_0x7f091d33);
        this.e = findViewById;
        if (findViewById != null) {
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            layoutParams.height = com.xunmeng.pinduoduo.app_search_common.b.a.aa / 2;
            this.e.setLayoutParams(layoutParams);
        }
    }

    public static q a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new q(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0493, viewGroup, false));
    }
}
