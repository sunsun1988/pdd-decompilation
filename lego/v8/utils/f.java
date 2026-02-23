package com.xunmeng.pinduoduo.lego.v8.utils;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import org.json.JSONArray;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends com.xunmeng.pinduoduo.a.b implements com.aimi.android.common.g.a {
    private long f;
    private boolean g;
    private Runnable h;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final f f16941a = new f();
    }

    private boolean i() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("rmx3125");
        arrayList.add("rmx3121");
        arrayList.add("rmx3122");
        arrayList.add("pemm20");
        String b = com.xunmeng.pinduoduo.e.i.b("lego.pre_create_text_black_config_6950", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(b)) {
            try {
                JSONArray jSONArray = new JSONArray(b);
                arrayList.clear();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(jSONArray.optString(i));
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }
        return arrayList.contains(Build.MODEL);
    }

    public Runnable c() {
        if (this.h == null) {
            this.h = new Runnable() { // from class: com.xunmeng.pinduoduo.lego.v8.utils.f.3
                @Override // java.lang.Runnable
                public void run() {
                    com.xunmeng.pinduoduo.lego.v8.c.b.p().q();
                }
            };
        }
        return this.h;
    }

    private f() {
        this.f = 180000L;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a() {
        /*
            r8 = this;
            boolean r0 = com.xunmeng.pinduoduo.m2.core.a.r()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L54
            com.xunmeng.pinduoduo.m2.m2function.M2Jni.init()
            boolean r0 = xmg.mobilebase.lego.c_m2.bridge.VmBinder.b()
            if (r0 == 0) goto L54
            com.xunmeng.pinduoduo.lego.v8.c.c r0 = com.xunmeng.pinduoduo.lego.v8.c.c.f()
            java.lang.String r3 = com.xunmeng.pinduoduo.m2.core.a.e
            r0.e(r3)
            xmg.mobilebase.lego.c_m2.bridge.VmBinder.c()
            java.lang.String r0 = "ab_lego_enable_dynamic_register_jni_6870"
            boolean r0 = com.xunmeng.pinduoduo.e.i.a(r0, r2)
            if (r0 == 0) goto L28
            xmg.mobilebase.lego.c_m2.VMState.registerJniInterface()
        L28:
            com.xunmeng.pinduoduo.lego.v8.c.c r3 = com.xunmeng.pinduoduo.lego.v8.c.c.f()
            java.lang.Runnable r3 = r3.g()
            r3.run()
            java.lang.String r3 = "ab_lego_enable_pre_load_res_6900"
            boolean r3 = com.xunmeng.pinduoduo.e.i.a(r3, r2)
            if (r3 == 0) goto L41
            com.xunmeng.el.v8.core.Parser.Node.undefinedNode()
            com.xunmeng.pinduoduo.m2.core.a.Z()
        L41:
            if (r0 == 0) goto L48
            xmg.mobilebase.lego.c_m2.VMTValue.registerJniInterface()
            xmg.mobilebase.lego.c_m2.VMTValue.o = r2
        L48:
            java.lang.String r0 = "ab_lego_enable_dynamic_register_vm_array_jni_6940"
            boolean r0 = com.xunmeng.pinduoduo.e.i.a(r0, r1)
            if (r0 == 0) goto L55
            xmg.mobilebase.lego.c_m2.VMArray.registerJniInterface()
            goto L55
        L54:
            r3 = 0
        L55:
            java.lang.String r0 = "lego.pre_static_view_size_config_6950"
            java.lang.String r4 = ""
            java.lang.String r0 = com.xunmeng.pinduoduo.e.i.b(r0, r4)
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            java.lang.String r6 = "0"
            java.lang.String r7 = "\u0005\u00073Nw"
            if (r5 != 0) goto Lac
            boolean r1 = r8.i()
            if (r1 != 0) goto L84
            if (r3 == 0) goto L84
            xmg.mobilebase.lego.c_m2.op.ag r3 = xmg.mobilebase.lego.c_m2.op.ag.a()
            r3.b()
            android.content.Context r3 = com.xunmeng.pinduoduo.putils.NewBaseApplication.getContext()
            com.xunmeng.pinduoduo.lego.v8.core.c r3 = com.xunmeng.pinduoduo.lego.util.a.c(r3)
            xmg.mobilebase.lego.c_m2.utils.f.b(r3)
            com.tencent.mars.xlog.PLog.logI(r4, r7, r6)
        L84:
            com.xunmeng.pinduoduo.m2.core.a.b = r2
            com.xunmeng.pinduoduo.m2.core.a.c = r2
            com.xunmeng.pinduoduo.lego.v8.c.b r2 = com.xunmeng.pinduoduo.lego.v8.c.b.p()
            android.app.Application r3 = com.xunmeng.pinduoduo.putils.NewBaseApplication.c()
            r2.r(r0, r3, r1)
            com.xunmeng.pinduoduo.lego.v8.c.b r0 = com.xunmeng.pinduoduo.lego.v8.c.b.p()
            java.lang.Runnable r0 = r0.u()
            r0.run()
            if (r1 != 0) goto Lf2
            com.xunmeng.pinduoduo.lego.v8.c.b r0 = com.xunmeng.pinduoduo.lego.v8.c.b.p()
            java.lang.Runnable r0 = r0.v()
            r0.run()
            goto Lf2
        Lac:
            java.lang.String r0 = "lego.pre_static_view_init_new_size"
            java.lang.String r0 = com.xunmeng.pinduoduo.e.i.b(r0, r4)
            boolean r5 = android.text.TextUtils.isEmpty(r0)
            if (r5 != 0) goto Lf2
            if (r3 == 0) goto Lcf
            xmg.mobilebase.lego.c_m2.op.ag r3 = xmg.mobilebase.lego.c_m2.op.ag.a()
            r3.b()
            android.content.Context r3 = com.xunmeng.pinduoduo.putils.NewBaseApplication.getContext()
            com.xunmeng.pinduoduo.lego.v8.core.c r3 = com.xunmeng.pinduoduo.lego.util.a.c(r3)
            xmg.mobilebase.lego.c_m2.utils.f.b(r3)
            com.tencent.mars.xlog.PLog.logI(r4, r7, r6)
        Lcf:
            com.xunmeng.pinduoduo.m2.core.a.b = r2
            com.xunmeng.pinduoduo.lego.v8.c.b r2 = com.xunmeng.pinduoduo.lego.v8.c.b.p()
            android.app.Application r3 = com.xunmeng.pinduoduo.putils.NewBaseApplication.c()
            r2.r(r0, r3, r1)
            com.xunmeng.pinduoduo.lego.v8.c.b r0 = com.xunmeng.pinduoduo.lego.v8.c.b.p()
            java.lang.Runnable r0 = r0.u()
            r0.run()
            com.xunmeng.pinduoduo.lego.v8.c.b r0 = com.xunmeng.pinduoduo.lego.v8.c.b.p()
            java.lang.Runnable r0 = r0.v()
            r0.run()
        Lf2:
            com.xunmeng.pinduoduo.threadpool.ThreadPool r0 = com.xunmeng.pinduoduo.threadpool.ThreadPool.getInstance()
            com.xunmeng.pinduoduo.threadpool.ThreadBiz r1 = com.xunmeng.pinduoduo.threadpool.ThreadBiz.Lego
            com.xunmeng.pinduoduo.lego.v8.utils.f$1 r2 = new com.xunmeng.pinduoduo.lego.v8.utils.f$1
            r2.<init>()
            java.lang.String r3 = "LegoViewPoolLifecycleManager#register"
            r0.uiTask(r1, r3, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.utils.f.a():void");
    }

    public void b() {
        ThreadPool.getInstance().addMainIdleHandler(new MainIdleTask(ThreadBiz.Lego, "LegoViewPoolLifecycleManager#registerCallbacks") { // from class: com.xunmeng.pinduoduo.lego.v8.utils.f.2
            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                PLog.logD(com.pushsdk.a.d, "\u0005\u00073Nx", "0");
                com.xunmeng.pinduoduo.a.a.a().d(f.this);
                com.xunmeng.pinduoduo.app_status.c.c(f.this);
                return false;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.a.b, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        super.onActivityCreated(activity, bundle);
        if (com.xunmeng.pinduoduo.m2.core.a.o()) {
            com.xunmeng.pinduoduo.lego.v8.c.b.p().s(true);
        }
    }

    @Override // com.aimi.android.common.g.a
    public void onAppBackground() {
        if (com.xunmeng.pinduoduo.m2.core.a.o()) {
            if (!this.g) {
                this.g = true;
                String v = com.xunmeng.pinduoduo.lego.dependency.a.g().v("lego.pre_static_view_clear_time", com.pushsdk.a.d);
                if (!TextUtils.isEmpty(v)) {
                    this.f = com.xunmeng.el.v8.c.f.b(v, this.f);
                }
            }
            if (com.xunmeng.pinduoduo.m2.core.a.q()) {
                HandlerBuilder.shareHandler(ThreadBiz.Lego).postDelayed("LegoActivityLifecycleManager#registerAppForegroundChange", c(), this.f);
            } else {
                ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Lego, "LegoActivityLifecycleManager#registerAppForegroundChange", c(), this.f);
            }
        }
    }

    @Override // com.aimi.android.common.g.a
    public void onAppFront() {
        if (com.xunmeng.pinduoduo.m2.core.a.o()) {
            if (com.xunmeng.pinduoduo.m2.core.a.q()) {
                HandlerBuilder.shareHandler(ThreadBiz.Lego).removeCallbacks(c());
            } else {
                ThreadPool.getInstance().removeUiTask(c());
            }
        }
    }

    public static f d() {
        return a.f16941a;
    }

    @Override // com.xunmeng.pinduoduo.a.b
    public String e() {
        return "LegoActivityLifecycleManager";
    }

    @Override // com.aimi.android.common.g.a
    public void onAppExit() {
        com.aimi.android.common.g.b.c(this);
    }

    @Override // com.aimi.android.common.g.a
    public void onAppStart() {
        com.aimi.android.common.g.b.a(this);
    }
}
