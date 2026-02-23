package com.xunmeng.pinduoduo.timeline.share.c;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class u extends a {
    private Context r;
    private FriendInfo s;
    private View t;
    private TextView u;

    private boolean v(User user) {
        if (this.s != null && user != null && !TextUtils.isEmpty(user.getScid())) {
            return com.xunmeng.pinduoduo.timeline.momentchat.c.a.c(this.r, this.s, user.getScid());
        }
        l(this.r);
        return false;
    }

    @Override // com.xunmeng.pinduoduo.timeline.share.c.a
    public void f(List<User> list, JSONObject jSONObject) {
        this.f24866a = list;
        this.s = (FriendInfo) JSONFormatUtils.fromJson(jSONObject, FriendInfo.class);
        this.u.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.u, ImString.getString(R.string.app_timeline_share_chat_profile_card, com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.s).h(v.f24871a).j(com.pushsdk.a.d)));
    }

    public u(Context context) {
        this.r = context;
    }

    @Override // com.xunmeng.pinduoduo.timeline.share.c.a
    public void d(View view) {
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090e2c);
        this.t = findViewById;
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
        this.u = (TextView) view.findViewById(R.id.pdd_res_0x7f091a8b);
    }

    @Override // com.xunmeng.pinduoduo.timeline.share.c.a
    public void g(User user, String str, boolean z) {
        boolean v = v(user);
        if (v) {
            k(this.r, user.getScid(), str);
        }
        if (z) {
            n(this.r, v);
        }
    }
}
