package com.xunmeng.pinduoduo.timeline.moment_detail.cell;

import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.moment_detail.b.a> {
    private final TextView f;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.moment_detail.b.a aVar) {
        String str;
        if (aVar.f23644a == 69903) {
            str = ImString.get(R.string.app_timeline_moments_comment_rick_control_modify);
        } else {
            str = ImString.get(R.string.app_timeline_moments_comment_fail_text);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, str);
    }

    public a(View view) {
        super(view);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091beb);
    }
}
