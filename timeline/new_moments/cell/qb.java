package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.content.Context;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.transforms.CircleAvatarTransform;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class qb extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.social.new_moments.a.as> {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24235a;
    private static final int h = ScreenUtil.dip2px(22.0f);
    private final Context l;
    private final TextView m;
    private final View.OnClickListener n;

    private static com.xunmeng.pinduoduo.app_base_ui.widget.f o(Context context, int i, String str, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, new Integer(i), str, new Integer(i2)}, null, f24235a, true, 23889);
        if (c.f1422a) {
            return (com.xunmeng.pinduoduo.app_base_ui.widget.f) c.b;
        }
        return com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(i2).o(i).n(com.xunmeng.pinduoduo.social.common.util.by.a(context)).q().r().s(str, 0);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: f */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.as asVar) {
        boolean z;
        boolean z2;
        boolean z3;
        if (com.android.efix.d.c(new Object[]{asVar}, this, f24235a, false, 23887).f1422a) {
            return;
        }
        if (this.y != null && (this.y instanceof com.xunmeng.pinduoduo.timeline.new_moments.c.a)) {
            com.xunmeng.pinduoduo.timeline.new_moments.c.a aVar = (com.xunmeng.pinduoduo.timeline.new_moments.c.a) this.y;
            z2 = aVar.aV();
            z = aVar.aW();
        } else {
            z = false;
            z2 = false;
        }
        List<User> a2 = asVar.a();
        boolean z4 = !a2.isEmpty();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075k0\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z2), Boolean.valueOf(z4), Boolean.valueOf(z));
        if (!z2) {
            z(false);
        } else if (this.x != null && this.x.t() == 3) {
            z(true);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, ImString.getString((int) R.string.app_timeline_feed_empty_v6));
            this.m.setOnClickListener(null);
        } else if (!z4) {
            if (z) {
                z(true);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, ImString.getString((int) R.string.app_timeline_feed_empty_v5));
                this.m.setOnClickListener(null);
                return;
            }
            z(false);
        } else {
            z(true);
            ArrayList arrayList = new ArrayList(0);
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(a2);
            while (true) {
                if (V.hasNext()) {
                    User user = (User) V.next();
                    if (user != null && !TextUtils.isEmpty(user.getAvatar())) {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) >= 3) {
                            z3 = true;
                            break;
                        }
                        arrayList.add(user.getAvatar());
                    }
                } else {
                    z3 = false;
                    break;
                }
            }
            g.a d = com.xunmeng.pinduoduo.rich.g.d(this.l);
            StringBuilder sb = new StringBuilder();
            String string = ImString.getString((int) R.string.app_timeline_aggregate_prefix_tip);
            sb.append(string);
            int length = sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(string);
            int length2 = sb.length();
            d.n(length, length2, new AbsoluteSizeSpan(16, true));
            d.n(length, length2, new ForegroundColorSpan(-10987173));
            d.n(length, length2, new com.xunmeng.pinduoduo.rich.span.r(-10987173, -15395562, 0, this.n));
            sb.append("#");
            int length3 = sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#");
            int length4 = sb.length();
            CircleAvatarTransform circleAvatarTransform = new CircleAvatarTransform(this.l, ScreenUtil.dip2px(0.5f), 167772160, ScreenUtil.dip2px(1.0f), -723724);
            int color = this.l.getResources().getColor(R.color.pdd_res_0x7f060218);
            TextView textView = this.m;
            int dip2px = ScreenUtil.dip2px(1.0f);
            int i = h;
            d.n(length3, length4, new com.xunmeng.pinduoduo.rich.span.a(textView, arrayList, z3, dip2px, color, i, i, (int) (i * 0.25f), circleAvatarTransform));
            d.n(length3, length4, new com.xunmeng.pinduoduo.rich.span.r(0, 0, 0, this.n));
            String string2 = ImString.getString((int) R.string.app_timeline_aggregate_suffix_tip);
            sb.append(string2);
            int length5 = sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m(string2);
            int length6 = sb.length();
            d.n(length5, length6, new AbsoluteSizeSpan(16, true));
            d.n(length5, length6, new ForegroundColorSpan(-10987173));
            d.n(length5, length6, new com.xunmeng.pinduoduo.rich.span.r(-10987173, -15395562, 0, this.n));
            sb.append("#");
            int length7 = sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#");
            int length8 = sb.length();
            int dip2px2 = ScreenUtil.dip2px(12.0f);
            com.xunmeng.pinduoduo.app_base_ui.widget.f o = o(this.l, dip2px2, "\ue617", -10987173);
            o.setBounds(0, 0, dip2px2, dip2px2);
            com.xunmeng.pinduoduo.app_base_ui.widget.f o2 = o(this.l, dip2px2, "\ue617", -15395562);
            o2.setBounds(0, 0, dip2px2, dip2px2);
            d.n(length7, length8, new com.xunmeng.pinduoduo.rich.span.q(o, o2));
            d.n(length7, length8, new com.xunmeng.pinduoduo.rich.span.r(-10987173, -15395562, 0, this.n));
            d.d(sb.toString());
            d.l(new com.xunmeng.pinduoduo.social.common.s.e());
            d.q(this.m);
        }
    }

    public qb(View view) {
        super(view);
        this.n = qc.f24236a;
        this.l = view.getContext();
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f091709);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.b.j(view.getContext(), "active");
    }
}
