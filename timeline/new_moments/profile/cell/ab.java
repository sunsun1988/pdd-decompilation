package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.view.View;

/* loaded from: classes6.dex */
public final /* synthetic */ class ab implements com.xunmeng.pinduoduo.social.common.view.q {
    static final com.xunmeng.pinduoduo.social.common.view.q b = new ab();

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        aa.f(view);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
    }

    private ab() {
    }
}
