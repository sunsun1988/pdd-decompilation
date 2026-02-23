package com.xunmeng.pinduoduo.longlink;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TTitanLogLevel;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {
    private static j g;

    /* renamed from: a  reason: collision with root package name */
    public boolean f17241a;
    public boolean b;
    public String c;
    public String d;

    public static j e() {
        if (g == null) {
            synchronized (j.class) {
                if (g == null) {
                    g = new j();
                }
            }
        }
        return g;
    }

    private int h() {
        try {
            if (this.f17241a && !TextUtils.isEmpty(this.d)) {
                return Integer.parseInt(this.d);
            }
            if (this.b && !TextUtils.isEmpty(this.c)) {
                return Integer.parseInt(this.c);
            }
            return TTitanLogLevel.kTLLevelUnknown;
        } catch (Throwable unused) {
            return TTitanLogLevel.kTLLevelUnknown;
        }
    }

    private j() {
        this.f17241a = false;
        this.b = false;
        this.c = com.pushsdk.a.d;
        this.d = com.pushsdk.a.d;
        this.f17241a = AbTest.instance().isFlowControl("ab_enable_use_special_titan_logLevel_55800", false);
        this.b = AbTest.instance().isFlowControl("ab_enable_use_titan_logLevel_55800", false);
        this.c = Configuration.getInstance().getConfiguration("Network.config_key_titan_logLevel_55800", com.pushsdk.a.d);
        this.d = Configuration.getInstance().getConfiguration("Network.config_key_special_titan_logLevel_55800", com.pushsdk.a.d);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Sj\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(this.f17241a), Boolean.valueOf(this.b), this.c, this.d);
        f();
        AbTest.instance().addAbChangeListener(new com.xunmeng.core.ab.api.e() { // from class: com.xunmeng.pinduoduo.longlink.j.1
            @Override // com.xunmeng.core.ab.api.e
            public void b() {
                boolean z = j.this.b;
                j.this.b = AbTest.instance().isFlowControl("ab_enable_use_titan_logLevel_55800", false);
                boolean z2 = j.this.f17241a;
                j.this.f17241a = AbTest.instance().isFlowControl("ab_enable_use_special_titan_logLevel_55800", false);
                if (z != j.this.b || z2 != j.this.f17241a) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Si\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Boolean.valueOf(j.this.b), Boolean.valueOf(z2), Boolean.valueOf(j.this.f17241a));
                    j.this.f();
                }
            }
        });
        Configuration.getInstance().registerListener("Network.config_key_titan_logLevel_55800", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.longlink.j.2
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (TextUtils.equals(str, "Network.config_key_titan_logLevel_55800")) {
                    String str4 = j.this.c;
                    j.this.c = Configuration.getInstance().getConfiguration("Network.config_key_titan_logLevel_55800", com.pushsdk.a.d);
                    if (!TextUtils.equals(j.this.c, str4)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Sh\u0005\u0007%s\u0005\u0007%s", "0", str4, j.this.c);
                        j.this.f();
                    }
                }
            }
        });
        Configuration.getInstance().registerListener("Network.config_key_special_titan_logLevel_55800", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.longlink.j.3
            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (TextUtils.equals(str, "Network.config_key_special_titan_logLevel_55800")) {
                    String str4 = j.this.d;
                    j.this.d = Configuration.getInstance().getConfiguration("Network.config_key_special_titan_logLevel_55800", com.pushsdk.a.d);
                    if (!TextUtils.equals(str4, j.this.d)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Se\u0005\u0007%s\u0005\u0007%s", "0", str4, j.this.d);
                        j.this.f();
                    }
                }
            }
        });
    }

    public void f() {
        int h = h();
        if (h >= TTitanLogLevel.kTLLevelUnknown && h <= TTitanLogLevel.kTLLevelNone) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Sq\u0005\u0007%d", "0", Integer.valueOf(h));
            com.xunmeng.basiccomponent.titan.i.j(h);
        }
    }
}
