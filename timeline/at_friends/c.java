package com.xunmeng.pinduoduo.timeline.at_friends;

import android.content.Context;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.transforms.CircleAvatarTransform;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.rich.span.q;
import com.xunmeng.pinduoduo.rich.span.r;
import com.xunmeng.pinduoduo.social.common.util.by;
import com.xunmeng.pinduoduo.widget.o;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final int f22942a = ScreenUtil.dip2px(22.0f);

    public static void b(int i, TextView textView, List<String> list, String str, String str2, View.OnClickListener onClickListener) {
        PLog.logI("AtFriendsBroadcastUtil", "showView: contentText = " + str, "0");
        g.a d = com.xunmeng.pinduoduo.rich.g.d(textView.getContext());
        StringBuilder sb = new StringBuilder();
        sb.append("#");
        int length = sb.length() - l.m("#");
        int length2 = sb.length();
        int i2 = f22942a;
        d.n(length, length2, new com.xunmeng.pinduoduo.rich.span.a(textView, list, i2, i2, (int) (i2 * 0.3f), new CircleAvatarTransform(textView.getContext(), ScreenUtil.dip2px(0.5f), 167772160, ScreenUtil.dip2px(1.0f), -1)));
        d.n(length, length2, new r(0, 0, 0, onClickListener));
        sb.append("#");
        d.n(sb.length() - l.m("#"), sb.length(), new o(ScreenUtil.dip2px(4.0f)));
        sb.append(str);
        int length3 = sb.length() - l.m(str);
        int length4 = sb.length();
        d.n(length3, length4, new AbsoluteSizeSpan(i, true));
        d.n(length3, length4, new ForegroundColorSpan(-15395562));
        d.n(length3, length4, new r(-15395562, -10987173, 0, onClickListener));
        sb.append(str2);
        int length5 = sb.length() - l.m(str2);
        int length6 = sb.length();
        d.n(length5, length6, new AbsoluteSizeSpan(i, true));
        d.n(length5, length6, new ForegroundColorSpan(-2085340));
        d.n(length5, length6, new r(-2085340, -3858924, 0, onClickListener));
        sb.append("#");
        int length7 = sb.length() - l.m("#");
        int length8 = sb.length();
        int dip2px = ScreenUtil.dip2px(i);
        com.xunmeng.pinduoduo.app_base_ui.widget.f c = c(textView.getContext(), dip2px, "\ue617", -2085340);
        c.setBounds(0, 0, dip2px, dip2px);
        com.xunmeng.pinduoduo.app_base_ui.widget.f c2 = c(textView.getContext(), dip2px, "\ue617", -3858924);
        c2.setBounds(0, 0, dip2px, dip2px);
        d.n(length7, length8, new q(c, c2));
        d.n(length7, length8, new r(-2085340, -3858924, 0, onClickListener));
        d.d(sb.toString());
        d.l(new com.xunmeng.pinduoduo.social.common.s.e());
        d.q(textView);
    }

    private static com.xunmeng.pinduoduo.app_base_ui.widget.f c(Context context, int i, String str, int i2) {
        return com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(i2).o(i).n(by.a(context)).q().r().s(str, 0);
    }
}
