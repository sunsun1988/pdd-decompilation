package com.xunmeng.pinduoduo.social.common.util;

import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.social.common.entity.CommonFriendInfo;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aw {
    public static void a(TextView textView, String str, String str2, String str3, CommonFriendInfo commonFriendInfo, boolean z, int i) {
        int i2;
        int i3;
        if (textView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            textView.setVisibility(0);
            com.xunmeng.pinduoduo.rich.g.a(str).c().q(textView);
        } else if (!TextUtils.isEmpty(str2)) {
            textView.setVisibility(8);
        } else if (b(commonFriendInfo)) {
            g.a d = com.xunmeng.pinduoduo.rich.g.d(textView.getContext());
            StringBuilder sb = new StringBuilder();
            String str4 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonFriendInfo).h(ax.f22122a).h(ay.f22123a).j(com.pushsdk.a.d);
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonFriendInfo).h(az.f22124a).j(1));
            int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonFriendInfo).h(ba.f22125a).j(0));
            if (b == 1 && b2 > 1) {
                if (z) {
                    i3 = c(textView, commonFriendInfo, d, sb);
                } else {
                    i3 = 0;
                }
                String format = ImString.format(R.string.app_social_common_show_common_friends_number, Integer.valueOf(b2));
                sb.append(TextUtils.ellipsize(str4, textView.getPaint(), Math.max((((i - com.xunmeng.pinduoduo.util.ak.b(textView, format)) - i3) - textView.getPaddingLeft()) - textView.getPaddingRight(), 0.0f), TextUtils.TruncateAt.END));
                sb.append(format);
            } else {
                String format2 = ImString.format(R.string.app_social_common_show_highest, com.pushsdk.a.d);
                float b3 = com.xunmeng.pinduoduo.util.ak.b(textView, format2);
                sb.append(format2);
                if (z) {
                    i2 = c(textView, commonFriendInfo, d, sb);
                } else {
                    i2 = 0;
                }
                sb.append(TextUtils.ellipsize(str4, textView.getPaint(), Math.max((((i - b3) - i2) - textView.getPaddingLeft()) - textView.getPaddingRight(), 0.0f), TextUtils.TruncateAt.END));
            }
            textView.setVisibility(0);
            d.d(sb.toString()).q(textView);
        } else if (!TextUtils.isEmpty(str3)) {
            textView.setVisibility(0);
            com.xunmeng.pinduoduo.rich.g.a(str3).c().q(textView);
        } else {
            textView.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.im_label_recommend_hint));
        }
    }

    public static boolean b(CommonFriendInfo commonFriendInfo) {
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonFriendInfo).h(bd.f22128a).h(be.f22129a).j(com.pushsdk.a.d);
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonFriendInfo).h(bf.f22130a).j(0));
        if (commonFriendInfo == null || b <= 0 || TextUtils.isEmpty(str)) {
            return false;
        }
        return true;
    }

    private static int c(TextView textView, CommonFriendInfo commonFriendInfo, g.a aVar, StringBuilder sb) {
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(commonFriendInfo).h(bb.f22126a).h(bc.f22127a).j(com.pushsdk.a.d);
        int length = sb.length();
        sb.append("#");
        int length2 = sb.length();
        com.xunmeng.pinduoduo.rich.span.e eVar = new com.xunmeng.pinduoduo.rich.span.e(textView, str, ScreenUtil.dip2px(18.0f), ScreenUtil.dip2px(18.0f), new com.xunmeng.pinduoduo.glide.d(textView.getContext(), ScreenUtil.dip2px(9.0f), ScreenUtil.dip2px(0.5f), ContextCompat.getColor(textView.getContext(), R.color.pdd_res_0x7f060205)));
        eVar.k(0, ScreenUtil.dip2px(2.0f));
        aVar.n(length, length2, eVar);
        return ScreenUtil.dip2px(18.0f);
    }
}
