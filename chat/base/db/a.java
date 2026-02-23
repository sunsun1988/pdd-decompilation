package com.xunmeng.pinduoduo.chat.base.db;

import android.util.Log;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private static Set<String> c = new CopyOnWriteArraySet();

    public static void a(Exception exc, int i) {
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "errorStack", b(exc));
        com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).d(i).g(hashMap).l();
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_database_error_report_to_rhino_5870", false)) {
            String exc2 = exc.toString();
            if (!c.contains(exc2)) {
                c.add(exc2);
                com.xunmeng.pinduoduo.apm.crash.core.a.l().x(exc);
            }
        }
        if (com.xunmeng.pinduoduo.chat.api.debug.a.a()) {
            com.xunmeng.pinduoduo.chat.api.debug.a.c(NewBaseApplication.getContext(), hashMap.toString());
        }
    }

    public static String b(Throwable th) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_clip_db_exception_5880", true)) {
            StackTraceElement[] stackTrace = th.getStackTrace();
            StringBuilder sb = new StringBuilder();
            sb.append(th);
            int length = sb.length();
            int i = 0;
            for (StackTraceElement stackTraceElement : stackTrace) {
                String stackTraceElement2 = stackTraceElement.toString();
                length += l.m(stackTraceElement2) + 5;
                if (length >= 2000 || i >= 15) {
                    break;
                }
                sb.append("\n\tat ");
                sb.append(stackTraceElement2);
                i++;
            }
            return sb.toString();
        }
        return Log.getStackTraceString(th);
    }
}
