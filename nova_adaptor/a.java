package com.xunmeng.pinduoduo.nova_adaptor;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.util.k;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static final MessageReceiver e = c.f18587a;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.nova_adaptor.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0761a implements com.xunmeng.basiccomponent.nova_adaptor.a {
        @Override // com.xunmeng.basiccomponent.nova_adaptor.a
        public boolean a(Context context, final String str) {
            try {
                if (k.r(context, str)) {
                    k.n(context, str);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074eg\u0005\u0007%s", "0", str);
                    return true;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074eh\u0005\u0007%s", "0", str);
                d.h(new ArrayList<String>(str) { // from class: com.xunmeng.pinduoduo.nova_adaptor.NovaAdaptorHelper$CNovaAdaptorDelegate$1
                    final /* synthetic */ String val$libName;

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.val$libName = str;
                        add(str);
                    }
                }, new d.a() { // from class: com.xunmeng.pinduoduo.nova_adaptor.a.a.1
                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onFailed(String str2, String str3) {
                        Object[] objArr = new Object[2];
                        objArr[0] = str2;
                        if (str3 == null) {
                            str3 = com.pushsdk.a.d;
                        }
                        objArr[1] = str3;
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00074ea\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onReady(String str2) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074e9\u0005\u0007%s", "0", str2);
                        a.b();
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onLocalSoCheckEnd(boolean z, List list) {
                        v.a(this, z, list);
                    }
                });
                return false;
            } catch (Throwable th) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074eo\u0005\u0007%s", "0", Log.getStackTraceString(th));
                return false;
            }
        }

        @Override // com.xunmeng.basiccomponent.nova_adaptor.a
        public void b(int i, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, HashMap<String, Long> hashMap3) {
            long j;
            if (i == 0) {
                j = 91539;
            } else if (1 == i) {
                j = 91540;
            } else {
                j = -1;
            }
            if (j > 0) {
                ITracker.PMMReport().customReport(new c.a().q(j).l(hashMap).n(hashMap2).o(hashMap3).p(new HashMap()).v());
            }
        }

        @Override // com.xunmeng.basiccomponent.nova_adaptor.a
        public void c(int i, String str, HashMap<String, String> hashMap, HashMap<String, String> hashMap2, HashMap<String, Long> hashMap3) {
            ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(i).p(str).q(30002).A(hashMap).B(hashMap2).C(hashMap3).F());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(Message0 message0) {
        if (message0 != null) {
            com.xunmeng.basiccomponent.nova_adaptor.b.d(message0.name);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d() {
        int c = com.xunmeng.basiccomponent.nova_adaptor.b.c(NewBaseApplication.getContext(), new C0761a(), k.g("titan"));
        if (c == 0) {
            g();
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074fr\u0005\u0007%d", "0", Integer.valueOf(c));
        }
    }

    private static boolean f() {
        boolean isFlowControl;
        boolean z = com.aimi.android.common.build.a.q;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        if (z) {
            isFlowControl = h.g(m.j().y("ab_monica_nova_adaptor_init_enable_lite_61100", "false"));
            String D = m.j().D("ab_monica_nova_adaptor_init_enable_lite_61100");
            if (TextUtils.isEmpty(D)) {
                D = "null";
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074eQ\u0005\u0007%s\u0005\u0007%s", "0", D, Boolean.valueOf(isFlowControl));
            l.K(hashMap, "mc_exp_vid_nova_adaptor_init", D);
        } else {
            isFlowControl = AbTest.instance().isFlowControl("ab_nova_adaptor_init_enbale_59800", false);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074eS\u0005\u0007%s\u0005\u0007%s", "0", "ab_nova_adaptor_init_enbale_59800", Boolean.valueOf(isFlowControl));
        }
        l.K(hashMap, "module_c_nova_adaptor_init", String.valueOf(true));
        l.K(hashMap, "app_lite", String.valueOf(z));
        l.K(hashMap, "enable_nova_adaptor_init", String.valueOf(isFlowControl));
        h(hashMap, hashMap2, hashMap3);
        return isFlowControl;
    }

    private static void h(HashMap<String, String> hashMap, HashMap<String, String> hashMap2, HashMap<String, Long> hashMap3) {
        ITracker.PMMReport().customReport(new c.a().q(10638L).l(hashMap).n(hashMap2).o(hashMap3).p(new HashMap()).v());
    }

    public static void a(Context context) {
        if (f()) {
            String g = k.g("titan");
            if (TextUtils.isEmpty(g)) {
                g = "libtitan.so";
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074ej\u0005\u0007%s", "0", g);
            int c = com.xunmeng.basiccomponent.nova_adaptor.b.c(context, new C0761a(), g);
            if (c == 0) {
                g();
                return;
            } else {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00074ek\u0005\u0007%d", "0", Integer.valueOf(c));
                return;
            }
        }
        Logger.logW(com.pushsdk.a.d, "\u0005\u00074em", "0");
    }

    public static void b() {
        ThreadPool.getInstance().ioTask(ThreadBiz.Network, "NovaAdaptor#Init", b.f18586a);
    }

    private static void g() {
        MessageCenter messageCenter = MessageCenter.getInstance();
        MessageReceiver messageReceiver = e;
        messageCenter.register(messageReceiver, "type_meco_nova");
        MessageCenter.getInstance().register(messageReceiver, "type_x5_nova");
        MessageCenter.getInstance().register(messageReceiver, "type_system_nova");
    }
}
