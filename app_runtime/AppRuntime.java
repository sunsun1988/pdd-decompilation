package com.xunmeng.pinduoduo.app_runtime;

import android.app.Application;
import android.app.PddActivityThread;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.aimi.android.common.util.n;
import com.android.efix.e;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_runtime.AppRuntime;
import com.xunmeng.pinduoduo.app_runtime.a.c;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AppRuntime implements MessageReceiver {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f7766a;
    private static volatile AppRuntime o;
    public boolean c;
    private boolean p;
    private boolean q;
    private Boolean r;
    private boolean s;
    public int b = 2;
    private Boolean t = null;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public class a_3 extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f7767a;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String str;
            if (com.android.efix.d.c(new Object[]{context, intent}, this, f7767a, false, 4058).f1422a) {
                return;
            }
            if (intent != null) {
                str = intent.getAction();
            } else {
                str = null;
            }
            if (str == null) {
                return;
            }
            char c = 65535;
            switch (l.i(str)) {
                case -2128145023:
                    if (l.R(str, "android.intent.action.SCREEN_OFF")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1886648615:
                    if (l.R(str, "android.intent.action.ACTION_POWER_DISCONNECTED")) {
                        c = 4;
                        break;
                    }
                    break;
                case -1454123155:
                    if (l.R(str, "android.intent.action.SCREEN_ON")) {
                        c = 1;
                        break;
                    }
                    break;
                case 823795052:
                    if (l.R(str, "android.intent.action.USER_PRESENT")) {
                        c = 0;
                        break;
                    }
                    break;
                case 1019184907:
                    if (l.R(str, "android.intent.action.ACTION_POWER_CONNECTED")) {
                        c = 3;
                        break;
                    }
                    break;
            }
            if (c != 0 && c != 1 && c != 2) {
                if (c != 3) {
                    if (c == 4) {
                        AppRuntime.this.c = false;
                        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "Pdd.AppRuntime", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_runtime.d

                            /* renamed from: a  reason: collision with root package name */
                            private final AppRuntime.a_3 f7771a;

                            @Override // java.lang.Runnable
                            public void run() {
                                this.f7771a.c();
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f7771a = this;
                            }
                        });
                        return;
                    }
                    return;
                }
                AppRuntime.this.c = true;
                ThreadPool.getInstance().computeTask(ThreadBiz.CS, "Pdd.AppRuntime", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_runtime.c

                    /* renamed from: a  reason: collision with root package name */
                    private final AppRuntime.a_3 f7770a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f7770a.d();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f7770a = this;
                    }
                });
                return;
            }
            if (l.R("android.intent.action.USER_PRESENT", str)) {
                AppRuntime.this.b = 2;
            } else if (l.R("android.intent.action.SCREEN_ON", str)) {
                AppRuntime.this.b = 0;
            } else {
                AppRuntime.this.b = 1;
            }
            ThreadPool.getInstance().computeTask(ThreadBiz.CS, "Pdd.AppRuntime", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_runtime.b

                /* renamed from: a  reason: collision with root package name */
                private final AppRuntime.a_3 f7769a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7769a.e();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7769a = this;
                }
            });
        }

        private a_3() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c() {
            com.xunmeng.pinduoduo.app_runtime.a.a.a().b(new c.a(AppRuntime.this.c));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d() {
            com.xunmeng.pinduoduo.app_runtime.a.a.a().b(new c.a(AppRuntime.this.c));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e() {
            com.xunmeng.pinduoduo.app_runtime.a.a.a().b(new c.C0418c(AppRuntime.this.b));
        }
    }

    public static AppRuntime d() {
        e c = com.android.efix.d.c(new Object[0], null, f7766a, true, 4059);
        if (c.f1422a) {
            return (AppRuntime) c.b;
        }
        if (o == null) {
            synchronized (AppRuntime.class) {
                if (o == null) {
                    o = new AppRuntime();
                }
            }
        }
        return o;
    }

    public static int k(Context context) {
        e c = com.android.efix.d.c(new Object[]{context}, null, f7766a, true, 4069);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return ScreenUtil.getScreenState();
    }

    public static boolean l(Context context) {
        Intent intent = null;
        e c = com.android.efix.d.c(new Object[]{context}, null, f7766a, true, 4070);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        try {
            intent = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Throwable th) {
            Logger.e("Pdd.AppRuntime", th);
        }
        if (intent == null) {
            return false;
        }
        int b = j.b(intent, "status", -1);
        return b == 2 || b == 5;
    }

    private boolean u() {
        e c = com.android.efix.d.c(new Object[0], this, f7766a, false, 4065);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Boolean bool = this.r;
        if (bool == null) {
            bool = Boolean.valueOf(!n.d(PddActivityThread.getApplication(), com.aimi.android.common.build.a.b));
            this.r = bool;
        }
        return p.g(bool);
    }

    private void v(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f7766a, false, 4067).f1422a || this.p) {
            return;
        }
        a_3 a_3Var = new a_3();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SCREEN_OFF");
        intentFilter.addAction("android.intent.action.SCREEN_ON");
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        intentFilter.addAction("android.intent.action.ACTION_POWER_CONNECTED");
        intentFilter.addAction("android.intent.action.ACTION_POWER_DISCONNECTED");
        try {
            context.registerReceiver(a_3Var, intentFilter);
        } catch (Throwable th) {
            Logger.e("Pdd.AppRuntime", th);
        }
        this.p = true;
    }

    public int e() {
        e c = com.android.efix.d.c(new Object[0], this, f7766a, false, 4060);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (this.s) {
            return this.b;
        }
        return ScreenUtil.getScreenState();
    }

    public boolean f() {
        e c = com.android.efix.d.c(new Object[0], this, f7766a, false, 4061);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return e() != 1;
    }

    public boolean g() {
        boolean z = false;
        e c = com.android.efix.d.c(new Object[0], this, f7766a, false, 4062);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (!this.s) {
            return AppUtils.a(PddActivityThread.getApplication());
        }
        if (this.q && n.d(PddActivityThread.getApplication(), com.aimi.android.common.build.a.b)) {
            z = true;
        }
        this.q = z;
        return z;
    }

    public boolean h() {
        e c = com.android.efix.d.c(new Object[0], this, f7766a, false, 4063);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.s) {
            return this.c;
        }
        return l(PddActivityThread.getApplication());
    }

    public boolean i() {
        e c = com.android.efix.d.c(new Object[0], this, f7766a, false, 4064);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return u();
    }

    public void j(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f7766a, false, 4066).f1422a) {
            return;
        }
        u();
        this.q = z;
        if (!m()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072gr", "0");
            return;
        }
        Application application = PddActivityThread.getApplication();
        this.b = k(application);
        this.c = l(application);
        v(application);
        MessageCenter.getInstance().register(this, Arrays.asList(BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072gA", "0");
        this.s = true;
    }

    public boolean m() {
        boolean z = false;
        e c = com.android.efix.d.c(new Object[0], this, f7766a, false, 4071);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Boolean bool = this.t;
        if (bool == null) {
            bool = Boolean.valueOf((com.aimi.android.common.build.a.f883a || AbTest.instance().isFlowControl("app_runtime_4910", true)) ? true : true);
            this.t = bool;
        }
        return p.g(bool);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, f7766a, false, 4068).f1422a) {
            return;
        }
        Logger.logI("Pdd.AppRuntime", "receive msg: " + JSONFormatUtils.toJson(message0), "0");
        final boolean z = this.q;
        this.q = StringUtil.isEqualIgnoreBroadSense(BotMessageConstants.APP_GO_TO_FRONT, message0.name);
        ThreadPool.getInstance().computeTask(ThreadBiz.CS, "Pdd.AppRuntime", new Runnable(this, z) { // from class: com.xunmeng.pinduoduo.app_runtime.a

            /* renamed from: a  reason: collision with root package name */
            private final AppRuntime f7768a;
            private final boolean b;

            @Override // java.lang.Runnable
            public void run() {
                this.f7768a.n(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7768a = this;
                this.b = z;
            }
        });
    }

    private AppRuntime() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(boolean z) {
        boolean z2;
        com.xunmeng.pinduoduo.app_runtime.a.a.a().b(new c.b(this.q));
        if (!z && this.q) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && AbTest.instance().isFlowControl("fix_state_loss_freeze_4910", true) && this.b != 2) {
            this.b = 2;
            com.xunmeng.pinduoduo.app_runtime.a.a.a().b(new c.C0418c(this.b));
        }
    }
}
