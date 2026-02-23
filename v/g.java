package com.xunmeng.pinduoduo.v;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.data_reporter.d.a;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.h;
import java.util.Arrays;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class g implements com.xunmeng.pinduoduo.data_reporter.d.c {
    private static d l;

    /* renamed from: a  reason: collision with root package name */
    boolean f25223a = false;
    private final com.xunmeng.pinduoduo.data_reporter.d.d h;
    private final int i;
    private final int j;
    private final int k;
    private final MessageReceiver m;

    private int n(int i) {
        if (i == 1) {
            return 1000;
        }
        if (TextUtils.equals("true", m.j().y("ab_cs_tracker_disperse_enable_60400", "false"))) {
            com.xunmeng.pinduoduo.cs_disperse.a b = com.xunmeng.pinduoduo.cs_disperse.e.a().b("cs_tracker");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073gP\u0005\u0007%s", "0", b);
            if (!b.f13873a) {
                long realLocalTimeV2 = b.b - TimeStamp.getRealLocalTimeV2();
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073gQ\u0005\u0007%s", "0", Long.valueOf(realLocalTimeV2));
                return (int) realLocalTimeV2;
            } else if (TextUtils.equals("true", m.j().y("ab_cs_tracker_check_7_disperse_61000", "false"))) {
                com.xunmeng.pinduoduo.cs_disperse.h.a("cs_tracker", "config_cs_tracker_disperse_check_time", "7:0:0-30,8:0:0-30").b();
            }
        }
        if (this.f25223a) {
            return 1000;
        }
        Context context = NewBaseApplication.getContext();
        if (!com.aimi.android.common.util.j.l(context)) {
            return this.k;
        }
        if (com.aimi.android.common.util.j.j(context)) {
            return this.i;
        }
        return this.j;
    }

    @Override // com.xunmeng.pinduoduo.data_reporter.d.c
    public com.xunmeng.pinduoduo.data_reporter.d.a d(String str, final int i) {
        com.xunmeng.pinduoduo.data_reporter.d.a aVar = new com.xunmeng.pinduoduo.data_reporter.d.a();
        if (!AbTest.instance().isFlowControl("ab_set_cs_tracker_interval_600", true)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073gn", "0");
            return aVar;
        }
        aVar.d(new a.InterfaceC0604a(this, i) { // from class: com.xunmeng.pinduoduo.v.i
            private final g b;
            private final int c;

            @Override // com.xunmeng.pinduoduo.data_reporter.d.a.InterfaceC0604a
            public int a(int i2) {
                return this.b.f(this.c, i2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = i;
            }
        });
        return aVar;
    }

    @Override // com.xunmeng.pinduoduo.data_reporter.d.c
    public void e(String str, int i, Map<String, String> map) {
        d dVar = l;
        if (dVar != null) {
            dVar.a(str, i, map);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public g() {
        MessageReceiver messageReceiver = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.v.g.1
            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(Message0 message0) {
                Logger.logI("CsTracker.TrackerConfig", "receive msg: " + message0.name, "0");
                if (TextUtils.equals(message0.name, BotMessageConstants.APP_GO_TO_FRONT)) {
                    g.this.f25223a = true;
                } else if (TextUtils.equals(message0.name, BotMessageConstants.APP_GO_TO_BACK)) {
                    g.this.f25223a = false;
                }
                if (AbTest.instance().isFlowControl("ab_notify_when_foreground_change_610", true)) {
                    a.d();
                }
            }
        };
        this.m = messageReceiver;
        com.xunmeng.pinduoduo.data_reporter.d.d dVar = new com.xunmeng.pinduoduo.data_reporter.d.d();
        this.h = dVar;
        dVar.a("cs_tracker");
        int e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(m.j().y("config_cs_tracker_interval_wifi", com.pushsdk.a.d), 60000);
        this.i = e;
        int e2 = com.xunmeng.pinduoduo.basekit.commonutil.b.e(m.j().y("config_cs_tracker_interval_other", com.pushsdk.a.d), 300000);
        this.j = e2;
        int e3 = com.xunmeng.pinduoduo.basekit.commonutil.b.e(m.j().y("config_cs_tracker_interval_other", com.pushsdk.a.d), 300000);
        this.k = e3;
        Logger.logI("CsTracker.TrackerConfig", "intervalWifi: " + e + ", intervalOther: " + e2 + ", intervalOffline: " + e3, "0");
        com.xunmeng.pinduoduo.util.h.b(new h.a(this) { // from class: com.xunmeng.pinduoduo.v.h
            private final g b;

            @Override // com.xunmeng.pinduoduo.util.h.a
            public void a(boolean z) {
                this.b.g(z);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        MessageCenter.getInstance().register(messageReceiver, Arrays.asList(BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK));
        if (j.a("cstrk.data_chk_seq_6430", true)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073gm", "0");
            synchronized (g.class) {
                if (l == null) {
                    l = new d();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.data_reporter.d.c
    public PddHandler b() {
        return ThreadPool.getInstance().getWorkerHandler(ThreadBiz.CS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int f(int i, int i2) {
        int n = n(i);
        if (i2 > 0 && !this.f25223a) {
            n = i2 < 3 ? i2 * 5000 : Math.max(n, 75000);
        }
        Logger.logI("CsTracker.TrackerConfig", "interval " + n + ", prio " + i + ", fg " + this.f25223a + ", fail " + i2, "0");
        return n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(boolean z) {
        this.f25223a = z;
    }

    @Override // com.xunmeng.pinduoduo.data_reporter.d.c
    public com.xunmeng.pinduoduo.data_reporter.d.d c() {
        return this.h;
    }
}
