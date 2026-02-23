package com.xunmeng.pinduoduo.timeline.momentchat.b;

import com.android.efix.d;
import com.android.efix.e;
import com.xunmeng.pinduoduo.aj.b;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23776a;

    public static String b() {
        e c = d.c(new Object[0], null, f23776a, true, 16716);
        if (c.f1422a) {
            return (String) c.b;
        }
        return e() + "/api/social/other_user/batch/base/info";
    }

    public static String c() {
        e c = d.c(new Object[0], null, f23776a, true, 16718);
        if (c.f1422a) {
            return (String) c.b;
        }
        return e() + "/api/social/red/envelope/chat/query/red/envelope/opened/detail";
    }

    public static String d() {
        e c = d.c(new Object[0], null, f23776a, true, 16719);
        if (c.f1422a) {
            return (String) c.b;
        }
        return e() + "/api/social/friend/query/chat/share/friend/list";
    }

    private static String e() {
        e c = d.c(new Object[0], null, f23776a, true, 16715);
        if (c.f1422a) {
            return (String) c.b;
        }
        return b.a(NewBaseApplication.getContext());
    }
}
