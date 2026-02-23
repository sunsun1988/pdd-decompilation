package com.xunmeng.pinduoduo.s;

import com.xunmeng.basiccomponent.connectivity.a.j;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.ab.api.e;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.config.d;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import java.util.Arrays;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.aimi.android.common.a.a {
    private static boolean h = false;
    private static int i = 20000;

    @Override // com.aimi.android.common.a.a
    public boolean d(String str, String str2) {
        return str2 != null && f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a(str2).b("android.permission.ACCESS_FINE_LOCATION")) == f.a.d;
    }

    static {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073hT", "0");
        f();
        MessageCenter.getInstance().register(b.f20052a, Arrays.asList(BotMessageConstants.APP_GO_TO_FRONT, BotMessageConstants.APP_GO_TO_BACK));
        AbTest.instance().addAbChangeListener(new e() { // from class: com.xunmeng.pinduoduo.s.a.1
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                a.f();
            }
        });
        Configuration.getInstance().registerListener("base.net_cache_refresh_interval", new d() { // from class: com.xunmeng.pinduoduo.s.a.2
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                a.f();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(Message0 message0) {
        if (l.R(BotMessageConstants.APP_GO_TO_FRONT, message0.name)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073gU", "0");
            com.xunmeng.basiccomponent.connectivity.a.d.f(true);
        } else if (l.R(BotMessageConstants.APP_GO_TO_BACK, message0.name)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073hu", "0");
            com.xunmeng.basiccomponent.connectivity.a.d.f(false);
            j.b();
        }
    }

    @Override // com.aimi.android.common.a.a
    public void a(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073gi", "0");
        Message0 message0 = new Message0();
        message0.name = BotMessageConstants.NETWORK_STATUS_CHANGE;
        message0.put("available", Boolean.valueOf(z));
        MessageCenter.getInstance().send(message0);
    }

    static void f() {
        h = AbTest.instance().isFlowControl("ab_report_active_network_cost_5920", false);
        i = com.xunmeng.pinduoduo.basekit.commonutil.b.a(Configuration.getInstance().getConfiguration("base.net_cache_refresh_interval", Integer.toString(20000)));
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073fE\u0005\u0007%b\u0005\u0007%d", "0", Boolean.valueOf(h), Integer.valueOf(i));
    }

    @Override // com.aimi.android.common.a.a
    public int b() {
        return i;
    }

    @Override // com.aimi.android.common.a.a
    public boolean c() {
        return h;
    }

    @Override // com.aimi.android.common.a.a
    public boolean e() {
        return true;
    }
}
