package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a;

import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.chat.base.db.d;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.b.f;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.e;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.g;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static synchronized c a(String str) {
        c gVar;
        synchronized (a.class) {
            if (d(str)) {
                gVar = new com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.b.b(str);
            } else {
                gVar = new g(str);
            }
        }
        return gVar;
    }

    public static synchronized b b(String str) {
        b bVar;
        synchronized (a.class) {
            if (d(str)) {
                bVar = new com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.b.a(str);
            } else {
                bVar = new com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.b(str);
            }
        }
        return bVar;
    }

    public static void c(String str, List<Class> list) {
        if (d(str)) {
            f.b(str).c(list);
        } else {
            e.b(str).c(list);
        }
    }

    private static boolean d(String str) {
        if (!d.a() || AbTest.isTrue("ab_chat_disable_datasdk_wcdb_6750", false)) {
            return false;
        }
        return true;
    }
}
