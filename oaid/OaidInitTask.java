package com.xunmeng.pinduoduo.oaid;

import android.content.Context;
import com.android.efix.d;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.oaid.proxy.Logger;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OaidInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a, MessageReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18609a;

    private void c(final Context context) {
        if (d.c(new Object[]{context}, this, f18609a, false, 10128).f1422a) {
            return;
        }
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "OaidInitTask#run", new Runnable(context) { // from class: com.xunmeng.pinduoduo.oaid.a

            /* renamed from: a  reason: collision with root package name */
            private final Context f18610a;

            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.sensitive_api.k.b.c(com.xunmeng.pinduoduo.supplier.a.b(), this.f18610a, "com.xunmeng.pinduoduo.oaid.OaidInitTask");
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18610a = context;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (d.c(new Object[]{message0}, this, f18609a, false, 10129).f1422a) {
            return;
        }
        String str = message0.name;
        Logger.i("Pdd.OaidInitTask", "onReceive message: %s", str);
        if (l.R("privacy_dialog_finish", str)) {
            c(NewBaseApplication.getContext());
        }
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        if (d.c(new Object[]{context}, this, f18609a, false, 10126).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.sensitive_api.e.b.d()) {
            c(context);
            return;
        }
        Logger.i("Pdd.OaidInitTask", "not privacyPassed");
        MessageCenter.getInstance().register(this, "privacy_dialog_finish");
    }
}
