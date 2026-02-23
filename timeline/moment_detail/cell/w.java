package com.xunmeng.pinduoduo.timeline.moment_detail.cell;

import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class w extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.moment_detail.b.c> {
    private final TextView f;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.moment_detail.b.c cVar) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, ImString.get(R.string.app_timeline_detail_friend_recommend_goods_title));
    }

    public w(View view) {
        super(view);
        this.f = (TextView) view.findViewById(R.id.tv_title);
    }
}
