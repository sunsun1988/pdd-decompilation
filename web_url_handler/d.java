package com.xunmeng.pinduoduo.web_url_handler;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.web_url_handler.UnoDynamicUrlConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f26165a;
    private static volatile d j;
    private volatile UnoDynamicUrlConfig l;
    private final boolean k = com.xunmeng.pinduoduo.apollo.a.l().s("ab_enable_host_dynamic_switch_5140", true);
    private volatile List<String> m = new ArrayList();
    private volatile List<String> n = new ArrayList();

    private void o(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f26165a, false, 18976).f1422a) {
            return;
        }
        this.l = (UnoDynamicUrlConfig) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.apollo.a.l().y("uno.host_dynamic_switch_config", null), UnoDynamicUrlConfig.class);
        ArrayList arrayList = new ArrayList();
        this.m.add("mobile.yangkeduo.com");
        this.m.add("m.pinduoduo.net");
        if (this.l != null) {
            if (this.l.getPddDomainList() != null) {
                this.m = this.l.getPddDomainList();
            }
            if (this.l.getPddDomainListExtra() != null) {
                arrayList.addAll(this.l.getPddDomainListExtra());
                Logger.logI("Uno.UnoDynamicUrlHandler", "init config remote allDomainList : " + arrayList, "0");
            }
        }
        arrayList.addAll(this.m);
        this.n = Collections.unmodifiableList(arrayList);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000769Z\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", this.l, this.m, this.n);
        if (z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076a0", "0");
            MessageCenter.getInstance().send(new Message0("HOST_SWITCH_CONFIG_CHANGE"));
        }
    }

    private String p(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f26165a, false, 18981);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (this.l != null && this.l.getHostSwitchList() != null) {
            if (!this.l.getHostSwitchList().containsKey(str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076b5\u0005\u0007%s", "0", str);
                return str;
            }
            List<UnoDynamicUrlConfig.SwitchRule> list = this.l.getHostSwitchList().get(str);
            if (list != null && l.u(list) != 0) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    UnoDynamicUrlConfig.SwitchRule switchRule = (UnoDynamicUrlConfig.SwitchRule) V.next();
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00076bp\u0005\u0007%s", "0", switchRule);
                    if (com.xunmeng.pinduoduo.apollo.a.l().s(switchRule.getAb(), false)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00076bP\u0005\u0007%s", "0", switchRule.getHost());
                        return switchRule.getHost();
                    }
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00076bQ\u0005\u0007%s", "0", str);
                return str;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076bo\u0005\u0007%s", "0", str);
            return str;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076b4\u0005\u0007%s", "0", str);
        return str;
    }

    public boolean c() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f26165a, false, 18977);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Logger.logD(com.pushsdk.a.d, "\u0005\u00076an\u0005\u0007%s", "0", Boolean.valueOf(this.k));
        return this.k;
    }

    public String d(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f26165a, false, 18978);
        if (c.f1422a) {
            return (String) c.b;
        }
        String b = c.b(str);
        String p = p(b);
        if (TextUtils.equals(b, p)) {
            return str;
        }
        String c2 = c.c(str, p);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00076ao\u0005\u0007%s\u0005\u0007%s", "0", str, c2);
        return c2;
    }

    public String e(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f26165a, false, 18979);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (h().contains(c.b(str))) {
            String c2 = c.c(str, "mobile.yangkeduo.com");
            Logger.logV(com.pushsdk.a.d, "\u0005\u00076ap\u0005\u0007%s\u0005\u0007%s", "0", str, c2);
            return c2;
        }
        return str;
    }

    public String f() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f26165a, false, 18980);
        if (c.f1422a) {
            return (String) c.b;
        }
        String c2 = com.xunmeng.pinduoduo.aj.a.a().c();
        String b = c.b(c2);
        if (TextUtils.equals(b, "mobile.yangkeduo.com")) {
            String c3 = c.c(c2, p(b));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00076aJ\u0005\u0007%s\u0005\u0007%s", "0", c2, c3);
            return c3;
        }
        return c2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(String str, String str2, String str3) {
        o(true);
    }

    public static synchronized d b() {
        synchronized (d.class) {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f26165a, true, 18975);
            if (c.f1422a) {
                return (d) c.b;
            }
            if (j == null) {
                synchronized (d.class) {
                    if (j == null) {
                        j = new d();
                    }
                }
            }
            return j;
        }
    }

    private d() {
        if (!c()) {
            return;
        }
        o(false);
        com.xunmeng.pinduoduo.apollo.a.l().w("uno.host_dynamic_switch_config", new com.xunmeng.pinduoduo.apollo.g.f(this) { // from class: com.xunmeng.pinduoduo.web_url_handler.e

            /* renamed from: a  reason: collision with root package name */
            private final d f26166a;

            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                this.f26166a.i(str, str2, str3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f26166a = this;
            }
        });
    }

    public List<String> g() {
        return this.m;
    }

    public List<String> h() {
        return this.n;
    }
}
