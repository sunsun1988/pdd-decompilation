package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.view.MomentQuickReplyLayout;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ca extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.bh> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23937a;
    private final MomentQuickReplyLayout g;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.bh bhVar) {
        if (com.android.efix.d.c(new Object[]{bhVar}, this, f23937a, false, 23616).f1422a) {
            return;
        }
        Moment moment = bhVar.f22316a;
        if (moment == null) {
            this.g.setVisibility(8);
            return;
        }
        this.g.setVisibility(0);
        this.g.a(moment);
    }

    public ca(View view) {
        super(view);
        this.g = (MomentQuickReplyLayout) view.findViewById(R.id.pdd_res_0x7f090dce);
    }
}
