package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.view.View;
import com.xunmeng.pinduoduo.social.common.view.template.ReferUsersTypeView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class cb extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.bi> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23938a;
    private final ReferUsersTypeView g;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.bi biVar) {
        if (com.android.efix.d.c(new Object[]{biVar}, this, f23938a, false, 23615).f1422a) {
            return;
        }
        if (biVar.b == null) {
            this.g.setVisibility(8);
        } else {
            this.g.a(biVar.b);
        }
    }

    public cb(View view) {
        super(view);
        this.g = (ReferUsersTypeView) view.findViewById(R.id.pdd_res_0x7f0913ab);
    }
}
