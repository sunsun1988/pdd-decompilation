package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.support.v4.app.Fragment;
import android.view.View;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.view.bo;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.a> {
    private bo f;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.a aVar) {
        bo boVar = this.f;
        if (boVar != null) {
            boVar.c(aVar.b());
            this.f.d(true);
        }
    }

    public a(View view) {
        super(view);
        Fragment d = d();
        if (d instanceof BaseSocialFragment) {
            this.f = new bo(view, (BaseSocialFragment) d, "10190");
        }
    }
}
