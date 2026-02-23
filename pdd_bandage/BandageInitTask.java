package com.xunmeng.pinduoduo.pdd_bandage;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class BandageInitTask implements com.xunmeng.pinduoduo.appinit.annotations.a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18951a;
    private boolean f = false;

    private void g() {
        if (!com.android.efix.d.c(new Object[0], this, f18951a, false, 10377).f1422a && i()) {
            HashMap hashMap = new HashMap();
            long h = com.aimi.android.common.build.b.h() / 1000;
            l.I(hashMap, "bandage_load_config_cost", Long.valueOf(h));
            com.aimi.android.common.cmt.a.a().x(10776L, null, null, hashMap);
            Logger.logE("Pdd.BandageInitTask", "load config time:" + h, "0");
        }
    }

    private void h() {
        if (!com.android.efix.d.c(new Object[0], this, f18951a, false, 10378).f1422a && i()) {
            HashMap hashMap = new HashMap();
            long h = com.aimi.android.common.build.b.h() / 1000;
            l.I(hashMap, "load_first_bandage_data_cost", Long.valueOf(h));
            com.aimi.android.common.cmt.a.a().x(10776L, null, null, hashMap);
            Logger.logE("Pdd.BandageInitTask", "load first bandage data cost time:" + h, "0");
        }
    }

    private boolean i() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f18951a, false, 10379);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.e.e.a("ab_monitor_bandage_load_config_cost_5700", false, true);
    }

    /* renamed from: b */
    public void e() {
        if (com.android.efix.d.c(new Object[0], this, f18951a, false, 10380).f1422a) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String stringValue = AbTest.getStringValue("bandage_dynamic_exception_6990", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(stringValue) && !l.R("{}", stringValue)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074iJ\u0005\u0007%s", "0", stringValue);
            List fromJson2List = JSONFormatUtils.fromJson2List(stringValue, com.xunmeng.pinduoduo.l.d.b.class);
            if (!fromJson2List.isEmpty()) {
                arrayList.addAll(fromJson2List);
            }
        }
        String configuration = Configuration.getInstance().getConfiguration("bandage.dynamic_abtest_6990", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(configuration) && !l.R("{}", configuration)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074jg\u0005\u0007%s", "0", configuration);
            List fromJson2List2 = JSONFormatUtils.fromJson2List(configuration, String.class);
            if (!fromJson2List2.isEmpty()) {
                Iterator V = l.V(fromJson2List2);
                while (V.hasNext()) {
                    String str = (String) V.next();
                    if (!TextUtils.isEmpty(str)) {
                        String stringValue2 = AbTest.getStringValue(str, com.pushsdk.a.d);
                        if (!TextUtils.isEmpty(stringValue2) && !l.R("{}", stringValue2)) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00074jj\u0005\u0007%s\u0005\u0007%s", "0", str, stringValue2);
                            List fromJson2List3 = JSONFormatUtils.fromJson2List(stringValue2, com.xunmeng.pinduoduo.l.d.b.class);
                            if (!fromJson2List3.isEmpty()) {
                                arrayList.addAll(fromJson2List3);
                            }
                        }
                    }
                }
            }
        }
        String configuration2 = Configuration.getInstance().getConfiguration("bandage.dynamic_exception_5600", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(configuration2) && !l.R("{}", configuration2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074jS\u0005\u0007%s", "0", configuration2);
            List fromJson2List4 = JSONFormatUtils.fromJson2List(configuration2, com.xunmeng.pinduoduo.l.d.b.class);
            if (!fromJson2List4.isEmpty()) {
                arrayList.addAll(fromJson2List4);
            }
        }
        com.xunmeng.pinduoduo.l.a.c().p(arrayList);
        if (!this.f && !arrayList.isEmpty()) {
            this.f = true;
            h();
        }
    }

    public void c() {
        if (com.android.efix.d.c(new Object[0], this, f18951a, false, 10381).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.l.a.c().q((com.xunmeng.pinduoduo.l.d.c) JSONFormatUtils.fromJson(Configuration.getInstance().getConfiguration("bandage.page_bandage_config_5900", com.pushsdk.a.d), com.xunmeng.pinduoduo.l.d.c.class));
    }

    public void d(com.xunmeng.pinduoduo.l.b bVar) {
        if (com.android.efix.d.c(new Object[]{bVar}, this, f18951a, false, 10382).f1422a) {
            return;
        }
        bVar.b(AbTest.instance().isFlowControl("ab_bandage_enable_59700", true));
        bVar.d(AbTest.instance().isFlowControl("ab_handle_crash_by_bandage_5600", false));
    }

    @Override // com.xunmeng.pinduoduo.appinit.annotations.a
    public void run(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f18951a, false, 10376).f1422a) {
            return;
        }
        final c cVar = new c();
        AbTest.instance().addAbChangeListener(new com.xunmeng.core.ab.api.e() { // from class: com.xunmeng.pinduoduo.pdd_bandage.BandageInitTask.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18952a;

            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                if (com.android.efix.d.c(new Object[0], this, f18952a, false, 10371).f1422a) {
                    return;
                }
                BandageInitTask.this.d(cVar);
            }
        });
        d(cVar);
        com.xunmeng.pinduoduo.l.a.c().e(cVar).f(context);
        e();
        g();
        Configuration.getInstance().registerListener("bandage.dynamic_exception_5600", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.pdd_bandage.BandageInitTask.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f18953a;

            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (!com.android.efix.d.c(new Object[]{str, str2, str3}, this, f18953a, false, 10372).f1422a && l.R("bandage.dynamic_exception_5600", str)) {
                    ThreadPool.getInstance().ioTask(ThreadBiz.HX, "BandageInitTask#onConfigChanged#dynamicBandage", new Runnable() { // from class: com.xunmeng.pinduoduo.pdd_bandage.BandageInitTask.2.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f18954a;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (com.android.efix.d.c(new Object[0], this, f18954a, false, 10373).f1422a) {
                                return;
                            }
                            BandageInitTask.this.e();
                        }
                    });
                }
            }
        });
        AbTest.registerKeyChangeListener("bandage_dynamic_exception_6990", false, new com.xunmeng.core.ab.api.d(this) { // from class: com.xunmeng.pinduoduo.pdd_bandage.a

            /* renamed from: a  reason: collision with root package name */
            private final BandageInitTask f18958a;

            @Override // com.xunmeng.core.ab.api.b
            public void c() {
                this.f18958a.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18958a = this;
            }
        });
        if (cVar.k()) {
            c();
            Configuration.getInstance().registerListener("bandage.page_bandage_config_5900", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.pdd_bandage.BandageInitTask.3

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f18955a;

                @Override // com.xunmeng.core.config.d
                public void onConfigChanged(String str, String str2, String str3) {
                    if (!com.android.efix.d.c(new Object[]{str, str2, str3}, this, f18955a, false, 10375).f1422a && l.R("bandage.page_bandage_config_5900", str)) {
                        ThreadPool.getInstance().ioTask(ThreadBiz.HX, "BandageInitTask#onConfigChanged#pageBandage", new Runnable() { // from class: com.xunmeng.pinduoduo.pdd_bandage.BandageInitTask.3.1

                            /* renamed from: a  reason: collision with root package name */
                            public static com.android.efix.a f18956a;

                            @Override // java.lang.Runnable
                            public void run() {
                                if (com.android.efix.d.c(new Object[0], this, f18956a, false, 10374).f1422a) {
                                    return;
                                }
                                BandageInitTask.this.c();
                            }
                        });
                    }
                }
            });
        }
        com.xunmeng.pinduoduo.y.a.a();
    }
}
