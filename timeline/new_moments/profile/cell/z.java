package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class z extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.c> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24352a;
    private final TextView g;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.c cVar) {
        TextView textView;
        if (!com.android.efix.d.c(new Object[]{cVar}, this, f24352a, false, 17355).f1422a && (textView = this.g) != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_timeline_profile_bottom_rec_friend_title));
        }
    }

    public z(View view) {
        super(view);
        this.g = (TextView) view.findViewById(R.id.tv_title);
    }
}
