package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class nf extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.ar> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24176a;
    private final TextView g;
    private final View h;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.ar arVar) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{arVar}, this, f24176a, false, 23827).f1422a) {
            return;
        }
        TextView textView = this.g;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, arVar.f22321a);
        }
        View view = this.h;
        if (view != null) {
            if (!arVar.b) {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    public nf(View view) {
        super(view);
        this.g = (TextView) view.findViewById(R.id.tv_title);
        this.h = view.findViewById(R.id.pdd_res_0x7f0905ce);
    }
}
