package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.view.View;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class aa extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.i> {
    private final TextView g;

    public aa(View view) {
        super(view);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091811);
        this.g = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_timeline_profile_friends_entrance_title));
        view.setOnClickListener(ab.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(View view) {
        NewEventTrackerUtils.with(view.getContext()).pageElSn(7980431).click().track();
        com.xunmeng.pinduoduo.timeline.b.ar.p(view.getContext());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.i iVar) {
    }
}
