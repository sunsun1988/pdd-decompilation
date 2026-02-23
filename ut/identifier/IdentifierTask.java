package com.xunmeng.pinduoduo.ut.identifier;

import android.content.Context;
import com.aimi.android.common.build.b;
import com.android.efix.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class IdentifierTask implements com.xunmeng.pinduoduo.appinit.annotations.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25174a;

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(final Context context) {
        if (!d.c(new Object[]{context}, this, f25174a, false, 17976).f1422a && b.k()) {
            ThreadPool.getInstance().computeTask(ThreadBiz.CS, "IdentifierTask#new_install_pull_up", new Runnable(context) { // from class: com.xunmeng.pinduoduo.ut.identifier.a

                /* renamed from: a  reason: collision with root package name */
                private final Context f25175a;

                @Override // java.lang.Runnable
                public void run() {
                    IdentifierTask.b(this.f25175a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25175a = context;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(Context context) {
        try {
            com.xunmeng.pinduoduo.ut.a.a.b(context);
            com.xunmeng.pinduoduo.ut.a.a.c(context);
        } catch (Exception e) {
            Logger.e("Identifier", e);
        }
    }
}
