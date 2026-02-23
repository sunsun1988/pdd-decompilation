package com.xunmeng.pinduoduo.almighty.e;

import android.os.Bundle;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends cc.suitalk.ipcinvoker.event.a<Bundle> {
    private static final e f = new e();

    public static void d(final String str, final String str2) {
        Logger.logD(com.pushsdk.a.d, "\u0005\u00071Sj", "0");
        ThreadPool.getInstance().ioTask(ThreadBiz.Almighty, "Almighty#ConfigChange", new Runnable(str, str2) { // from class: com.xunmeng.pinduoduo.almighty.e.f

            /* renamed from: a  reason: collision with root package name */
            private final String f6332a;
            private final String b;

            @Override // java.lang.Runnable
            public void run() {
                e.e(this.f6332a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6332a = str;
                this.b = str2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("checkUpdate", str);
        bundle.putString("updateResult", str2);
        f.c(bundle);
    }
}
