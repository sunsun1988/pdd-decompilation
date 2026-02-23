package com.xunmeng.pinduoduo.social.topic.c;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.topic.entity.FriendZoneInfo;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ae extends aa {
    private final TextView s;
    private final FlexibleTextView t;

    public static ae r(ViewGroup viewGroup) {
        return new ae(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05c4, viewGroup, false));
    }

    private void u(View view, TopicMoment topicMoment) {
        FriendZoneInfo friendZoneInfo;
        if (view != null && topicMoment != null && (friendZoneInfo = (FriendZoneInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(topicMoment).h(ag.f22419a).j(null)) != null && friendZoneInfo.getUser() != null) {
            User user = friendZoneInfo.getUser();
            if (TextUtils.isEmpty(user.getLinkUrl())) {
                return;
            }
            RouterService.getInstance().builder(view.getContext(), user.getLinkUrl()).t(com.xunmeng.pinduoduo.social.topic.b.al.a(view.getContext(), topicMoment).pageElSn(7344943).click().track()).r();
        }
    }

    public ae(View view) {
        super(view);
        this.s = (TextView) view.findViewById(R.id.pdd_res_0x7f0916ac);
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f091c3f);
        this.t = flexibleTextView;
        if (this.m != null) {
            this.m.setOnClickListener(this);
        }
        if (flexibleTextView != null) {
            flexibleTextView.setOnClickListener(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        if (view.getId() == R.id.pdd_res_0x7f0909d4 || view.getId() == R.id.pdd_res_0x7f091c3f) {
            u(view, this.o);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.c.aa
    protected void q(FriendZoneInfo friendZoneInfo) {
        int i;
        int i2;
        User user = friendZoneInfo.getUser();
        int i3 = 0;
        if (this.n != null) {
            TextView textView = this.n;
            if (user != null) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.n, friendZoneInfo.getActionText());
        }
        TextView textView2 = this.s;
        if (textView2 != null) {
            if (user != null) {
                i = 8;
            } else {
                i = 0;
            }
            textView2.setVisibility(i);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.s, friendZoneInfo.getActionText());
        }
        FlexibleTextView flexibleTextView = this.t;
        if (flexibleTextView != null) {
            if (user == null) {
                i3 = 8;
            }
            flexibleTextView.setVisibility(i3);
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(user).h(af.f22418a).j(null);
            if (!TextUtils.isEmpty(str)) {
                this.t.setText(str);
            }
        }
    }
}
