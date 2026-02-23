package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class kx extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.aq> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24132a;
    private final TextView g;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.aq aqVar) {
        TextView textView;
        if (!com.android.efix.d.c(new Object[]{aqVar}, this, f24132a, false, 23806).f1422a && (textView = this.g) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, aqVar.f22320a);
        }
    }

    public kx(View view) {
        super(view);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f0918ed);
    }
}
