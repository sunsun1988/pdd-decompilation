package com.xunmeng.pinduoduo.timeline.moment_list.cell;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.moment_list.b.a> {
    private TextView f;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.moment_list.b.a aVar) {
        String string;
        if (!TextUtils.isEmpty(aVar.f23716a)) {
            string = aVar.f23716a;
        } else {
            string = ImString.getString((int) R.string.app_timeline_friends_order_popup_empty_moment);
        }
        TextView textView = this.f;
        if (textView != null) {
            l.O(textView, string);
        }
    }

    public a(View view) {
        super(view);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091839);
        l.O(this.f, ImString.getString((int) R.string.app_timeline_friends_order_popup_empty_moment));
        ((IconView) view.findViewById(R.id.pdd_res_0x7f090a69)).setText(ImString.getString((int) R.string.app_timeline_star_friend_empty_icon));
    }
}
