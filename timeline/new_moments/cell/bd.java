package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bd extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.bc> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23914a;
    private final TextView g;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.bc bcVar) {
        int i;
        float f;
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{bcVar}, this, f23914a, false, 23581).f1422a) {
            return;
        }
        if (bcVar.f22316a == null) {
            this.g.setVisibility(8);
            return;
        }
        String str = bcVar.f;
        List<User> g = bcVar.g();
        UniversalDetailConDef universalDetailConDef = bcVar.b;
        if (universalDetailConDef != null) {
            Integer marginTop = universalDetailConDef.getMarginTop();
            if (marginTop != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.p.b(marginTop);
            } else {
                i = -1;
            }
            List<UniversalElementDef> content = universalDetailConDef.getContent();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.g.getLayoutParams();
            if (-1 != i) {
                f = i;
            } else {
                f = 12.0f;
            }
            marginLayoutParams.topMargin = ScreenUtil.dip2px(f);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(content);
            while (V.hasNext()) {
                UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
                if (universalElementDef != null) {
                    String text = universalElementDef.getText();
                    int fontSize = universalElementDef.getFontSize();
                    int m = com.xunmeng.pinduoduo.social.common.util.c.m(universalElementDef.getFontColor(), -15395562);
                    if (!TextUtils.isEmpty(text)) {
                        this.g.setVisibility(0);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, text);
                        this.g.setTextSize(1, fontSize);
                        this.g.setTextColor(m);
                    }
                }
            }
        } else if (TextUtils.isEmpty(str) && (g == null || g.isEmpty())) {
            this.g.setVisibility(8);
        } else if (!TextUtils.isEmpty(str)) {
            this.g.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, str);
        } else if (g != null && !g.isEmpty()) {
            this.g.setVisibility(0);
            StringBuilder sb = new StringBuilder();
            sb.append(ImString.get(R.string.app_timeline_need_recommend_remind_list_head));
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(g);
            while (V2.hasNext()) {
                User user = (User) V2.next();
                if (user != null) {
                    if (z) {
                        sb.append(user.getDisplayName());
                        z = false;
                    } else {
                        sb.append("，");
                        sb.append(user.getDisplayName());
                    }
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, sb);
        }
    }

    public bd(View view) {
        super(view);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f09170b);
    }
}
