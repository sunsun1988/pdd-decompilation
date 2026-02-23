package com.xunmeng.pinduoduo.appstartup.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.g;
import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.e.l;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static volatile boolean f8080a;
    private final MessageReceiver e = new MessageReceiver(this) { // from class: com.xunmeng.pinduoduo.appstartup.a.c

        /* renamed from: a  reason: collision with root package name */
        private final b f8082a;

        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            this.f8082a.d(message0);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f8082a = this;
        }
    };

    public void b(int i) {
        if (i == 1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072lO\u0005\u0007%s\u0005\u0007%d\u0005\u0007%b\u0005\u0007%b", "0", com.aimi.android.common.build.a.o, Integer.valueOf(com.aimi.android.common.build.a.P), Boolean.valueOf(com.aimi.android.common.build.a.q), Boolean.valueOf(com.aimi.android.common.build.a.s));
        }
        if (i == 2) {
            g.c(new i() { // from class: com.xunmeng.pinduoduo.appstartup.a.b.1
                @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.i
                public void b(boolean z) {
                    ThreadPool.getInstance().ioTask(ThreadBiz.Startup, "AppChangedReporter#AppChangedTask", new Runnable() { // from class: com.xunmeng.pinduoduo.appstartup.a.b.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            b.this.c();
                        }
                    });
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(Message0 message0) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072mo", "0");
        if (TextUtils.isEmpty(com.xunmeng.pinduoduo.basekit.a.b.b().e())) {
            return;
        }
        MessageCenter.getInstance().unregister(this.e, "PDD_ID_CONFIRM_4540");
        ThreadPool.getInstance().ioTask(ThreadBiz.Startup, "AppChangedReporter#AppChangedTask", new e());
    }

    public void c() {
        String b = l.a().b("last_report_info_6070");
        if (TextUtils.equals(b, com.aimi.android.common.build.a.o + com.aimi.android.common.build.a.P + com.aimi.android.common.build.a.q + com.aimi.android.common.build.a.s)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072lQ", "0");
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072lR", "0");
        f8080a = true;
        com.xunmeng.pinduoduo.mmkv.a a2 = l.a();
        a2.putString("last_report_info_6070", com.aimi.android.common.build.a.o + com.aimi.android.common.build.a.P + com.aimi.android.common.build.a.q + com.aimi.android.common.build.a.s);
        if (TextUtils.isEmpty(com.xunmeng.pinduoduo.basekit.a.b.b().e())) {
            MessageCenter.getInstance().register(this.e, "PDD_ID_CONFIRM_4540");
        } else {
            new e().run();
        }
    }
}
