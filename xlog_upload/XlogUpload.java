package com.xunmeng.pinduoduo.xlog_upload;

import android.content.Context;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.xlog_upload.XlogUpload;
import com.xunmeng.pinduoduo.xlog_upload.i;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class XlogUpload {
    static WeakReference<Context> i;

    /* renamed from: a  reason: collision with root package name */
    public static b f26246a = b.f26252a;
    static d b = d.f26253a;
    static com.xunmeng.pinduoduo.xlog_upload.a c = new com.xunmeng.pinduoduo.xlog_upload.a() { // from class: com.xunmeng.pinduoduo.xlog_upload.XlogUpload.1
        @Override // com.xunmeng.pinduoduo.xlog_upload.a
        public String getLogHost() {
            return "log.pinduoduo.com";
        }

        @Override // com.xunmeng.pinduoduo.xlog_upload.a
        public String getReportXlogHost() {
            return "apm-a.pinduoduo.com";
        }
    };
    static boolean d = false;
    static int e = 1;
    static int f = 3;
    static String g = "unknown";
    static int h = 5;
    static String j = "default-beginUploadStr";
    static String k = com.pushsdk.a.d;
    public static String l = "pmm-log";

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static final class a {
        private static final AtomicBoolean j = new AtomicBoolean(false);

        public a g(int i) {
            if (i < 1) {
                i = 1;
            }
            XlogUpload.h = i;
            Logger.logI("XlogUpload", "init max upload count：" + i, "0");
            return this;
        }

        public a a(b bVar) {
            if (bVar != null) {
                XlogUpload.f26246a = bVar;
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00076d2", "0");
            }
            return this;
        }

        public a b(long j2, int i) {
            if (j2 > 0 && i > 0) {
                g.c(j2);
                g.a(i);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076di\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(j2), Integer.valueOf(i));
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076dj", "0");
            }
            return this;
        }

        public a c(long j2, long j3) {
            if (j2 > 0 && j3 > 0) {
                g.d(j2);
                g.b(j3);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076dH\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(j2), Long.valueOf(j3));
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076dI", "0");
            }
            return this;
        }

        public a d(String str) {
            XlogUpload.k = str;
            Logger.logI("XlogUpload", "init fileDir：" + str, "0");
            return this;
        }

        public a e(String str) {
            XlogUpload.g = str;
            Logger.logI("XlogUpload", "init app_version：" + str, "0");
            return this;
        }

        public a f(int i) {
            i = (i < 0 || i > 10) ? 10 : 10;
            e.f26254a = i;
            Logger.logI("XlogUpload", "init recordMaxExpired：" + i, "0");
            return this;
        }

        public void h() {
            boolean isTrue = AbTest.isTrue("ab_enable_use_sticky_listener_for_xlog", true);
            if (j.compareAndSet(false, true)) {
                if (isTrue) {
                    com.xunmeng.pinduoduo.command_center.a.c().h("pull_app_log", new XlogUploadCommandListener());
                } else {
                    com.xunmeng.pinduoduo.command_center.a.c().g("pull_app_log", new XlogUploadCommandListener());
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076dW\u0005\u0007%s", "0", Boolean.valueOf(isTrue));
            XlogUpload.d = true;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void i() {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076dX", "0");
            ThreadPool.getInstance().getWorkerHandler(ThreadBiz.Network).post("XlogUpload#retry", new Runnable() { // from class: com.xunmeng.pinduoduo.xlog_upload.XlogUpload.a.1
                @Override // java.lang.Runnable
                public void run() {
                    e.b().f();
                }
            });
        }

        a(Context context, int i, com.xunmeng.pinduoduo.xlog_upload.a aVar) {
            XlogUpload.i = new WeakReference<>(context);
            XlogUpload.f = i;
            XlogUpload.c = aVar;
            com.aimi.android.common.util.j.w(new com.xunmeng.basiccomponent.connectivity.a(this) { // from class: com.xunmeng.pinduoduo.xlog_upload.f

                /* renamed from: a  reason: collision with root package name */
                private final XlogUpload.a f26255a;

                @Override // com.xunmeng.basiccomponent.connectivity.a
                public void onNetworkChanged() {
                    this.f26255a.i();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f26255a = this;
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public enum Scenes {
        COMMON(0),
        FEEDBACK(1),
        CUSTOMER_SERVICE(2),
        ACTIVE_PULL(3),
        NETWORK_DIAGNOSIS(4),
        HTQ_UPLOAD(5),
        AFTER_CRASH(6);
        
        public final int value;

        Scenes(int i) {
            this.value = i;
        }
    }

    public static a m(Context context, int i2, com.xunmeng.pinduoduo.xlog_upload.a aVar) {
        return new a(context, i2, aVar);
    }

    public static i.a o(String str) {
        return new i.a(str);
    }

    public static void p(d dVar) {
        if (dVar == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076d3", "0");
        } else {
            b = dVar;
        }
    }

    @Deprecated
    public static void n(int i2) {
        e = i2;
    }
}
