package com.xunmeng.pinduoduo.timeline.share.c;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.social.common.entity.User;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j extends a {
    private Context t;
    private TextView u;
    private ImageView v;
    private JSONObject w;

    @Override // com.xunmeng.pinduoduo.timeline.share.c.a
    public void f(List<User> list, JSONObject jSONObject) {
        this.f24866a = list;
        this.w = jSONObject;
        com.xunmeng.pinduoduo.social.common.util.e.c(this.t).load((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(k.f24869a).j(com.pushsdk.a.d)).build().into(this.v);
        this.u.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.u, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).h(l.f24870a).j(com.pushsdk.a.d));
    }

    @Override // com.xunmeng.pinduoduo.timeline.share.c.a
    public void j(String str) {
        if (this.w != null && this.f24866a != null) {
            p(this.t, str, this.w, "group_card");
        } else {
            l(this.t);
        }
    }

    public j(Context context) {
        this.t = context;
    }

    @Override // com.xunmeng.pinduoduo.timeline.share.c.a
    public void d(View view) {
        this.u = (TextView) view.findViewById(R.id.pdd_res_0x7f091811);
        this.v = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
    }
}
