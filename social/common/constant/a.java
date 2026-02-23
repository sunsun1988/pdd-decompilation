package com.xunmeng.pinduoduo.social.common.constant;

import android.net.Uri;
import com.xunmeng.pinduoduo.aj.b;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static String b() {
        return a() + "/api/social/timeline/v3/trigger/comment";
    }

    public static String c() {
        return a() + "/api/social/front/point";
    }

    public static String d() {
        return a() + "/api/social/timeline/impr/broadcast";
    }

    public static String e() {
        return a() + "/api/social/star/friend/add_star";
    }

    public static String f() {
        return a() + "/api/social/contact/v3/contact/list";
    }

    public static String g() {
        return a() + "/api/social/star/friend/batch_add_star";
    }

    public static String h() {
        return a() + "/api/social/star/friend/batch_remove_star";
    }

    public static String i() {
        return a() + "/api/social/star/friend/remove_star";
    }

    public static String j() {
        return a() + "/api/social/star/friend/enable/notification";
    }

    public static String k() {
        return a() + "/api/social/star/friend/disable/notification";
    }

    public static String l() {
        return a() + "/api/social/star/friend/mark/enter/other/timeline";
    }

    public static String m() {
        return a() + "/api/social/subscribe/friend/timeline/info";
    }

    public static String n() {
        return a() + "/api/social/timeline/friend/application/batch/operate";
    }

    public static String o() {
        return a() + "/api/social/timeline/batch/query/rec/friend";
    }

    public static String q() {
        return a() + "/api/social/timeline/map/remind";
    }

    public static String r() {
        return a() + "/api/social/timeline/mall/update/window";
    }

    public static String a() {
        return b.a(NewBaseApplication.getContext());
    }

    public static String p(String str, String str2, String str3) {
        String a2;
        Uri a3 = r.a(str);
        Set<String> queryParameterNames = a3.getQueryParameterNames();
        Uri.Builder clearQuery = a3.buildUpon().clearQuery();
        for (String str4 : queryParameterNames) {
            if (l.R(str4, str2)) {
                a2 = str3;
            } else {
                a2 = q.a(a3, str4);
            }
            clearQuery.appendQueryParameter(str4, a2);
        }
        return clearQuery.build().toString();
    }
}
