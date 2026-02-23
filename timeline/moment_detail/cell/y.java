package com.xunmeng.pinduoduo.timeline.moment_detail.cell;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.timeline.entity.BroadcastSeparateInfo;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class y extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.moment_detail.b.e> {
    private final TextView f;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.moment_detail.b.e eVar) {
        BroadcastSeparateInfo broadcastSeparateInfo = eVar.f23646a;
        if (broadcastSeparateInfo != null && !TextUtils.isEmpty(broadcastSeparateInfo.getText())) {
            z(true);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, broadcastSeparateInfo.getText());
            return;
        }
        z(false);
    }

    public y(View view) {
        super(view);
        this.f = (TextView) view.findViewById(R.id.tv_title);
    }
}
