package com.xunmeng.pinduoduo.chat.mallsdk.impl;

import android.database.DefaultDatabaseErrorHandler;
import android.database.sqlite.SQLiteBlobTooBigException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.os.Process;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashSet;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f11879a;
    private static final Integer g = 2;

    public static void b() {
        if (com.android.efix.d.c(new Object[0], null, f11879a, true, 5498).f1422a) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "DBExceptionMonitor#onSuccess", c.f11880a);
    }

    public static void c(final Exception exc) {
        if (com.android.efix.d.c(new Object[]{exc}, null, f11879a, true, 5499).f1422a) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "DBExceptionMonitor#onException", new Runnable(exc) { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.d

            /* renamed from: a  reason: collision with root package name */
            private final Exception f11881a;

            @Override // java.lang.Runnable
            public void run() {
                b.e(this.f11881a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f11881a = exc;
            }
        });
    }

    private static void h(Exception exc) {
        if (com.android.efix.d.c(new Object[]{exc}, null, f11879a, true, 5500).f1422a) {
            return;
        }
        i(exc);
        if (exc instanceof SQLiteDatabaseCorruptException) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_database_corrupt_delete_5500", true)) {
                d();
            }
            com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.d.c();
        }
    }

    private static void i(Exception exc) {
        String str;
        Set set;
        if (com.android.efix.d.c(new Object[]{exc}, null, f11879a, true, 5501).f1422a) {
            return;
        }
        if (exc instanceof SQLiteCantOpenDatabaseException) {
            str = "cant_open";
        } else if ((exc instanceof SQLiteBlobTooBigException) && com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_blob_too_big_handle_5100", true)) {
            str = "blob_too_big";
        } else {
            return;
        }
        String k = k(j(str));
        if (TextUtils.isEmpty(k)) {
            set = new HashSet();
        } else {
            set = (Set) com.xunmeng.pinduoduo.chat.api.foundation.f.b(k, new TypeToken<Set<Integer>>() { // from class: com.xunmeng.pinduoduo.chat.mallsdk.impl.DBExceptionMonitor$1
            }.getType());
        }
        set.add(Integer.valueOf(Process.myPid()));
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.b("DBExceptionMonitor", "checkException, size: %s", Integer.valueOf(set.size()));
        if (set.size() >= p.b(g)) {
            l(j(str), com.pushsdk.a.d);
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_mall_database_exception_delete_5210", true)) {
                d();
            }
            com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.d.c();
            return;
        }
        l(j(str), com.xunmeng.pinduoduo.chat.api.foundation.f.e(set));
    }

    private static String j(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f11879a, true, 5503);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "mall_db_exception_record_" + str + "_" + com.aimi.android.common.auth.b.g();
    }

    private static String k(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f11879a, true, 5504);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.chat.sync.b.b.y().b(str);
    }

    private static void l(String str, String str2) {
        if (com.android.efix.d.c(new Object[]{str, str2}, null, f11879a, true, 5505).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.sync.b.b.y().putString(str, str2);
    }

    public static void d() {
        if (com.android.efix.d.c(new Object[0], null, f11879a, true, 5502).f1422a) {
            return;
        }
        try {
            new DefaultDatabaseErrorHandler().onCorruption(com.orm.c.a().f(false).a());
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("DBExceptionMonitor", "deleteDB");
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.mallsdk.b.a.c("DBExceptionMonitor", l.s(e));
            com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.d.b(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f() {
        l(j("cant_open"), com.pushsdk.a.d);
        l(j("blob_too_big"), com.pushsdk.a.d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(Exception exc) {
        com.xunmeng.pinduoduo.chat.mallsdk.impl.orm.d.b(exc);
        h(exc);
    }
}
