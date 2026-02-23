package com.xunmeng.pinduoduo.c_galerie;

import android.text.TextUtils;
import com.pushsdk.a;
import com.xunmeng.basiccomponent.titan.i;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.basekit.http.dns.HttpDns;
import com.xunmeng.pinduoduo.common.upload.b.b;
import com.xunmeng.pinduoduo.common.upload.b.c;
import com.xunmeng.pinduoduo.common.upload.constants.UploadFileConstant;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.secure_interface.d;
import okhttp3.q;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class CGalerieConfigManager implements c {
    private static final String TAG = "Galerie.Upload.CGalerieConfigManager";
    private String appId;
    private String appVersionStr;
    private q dns;
    private boolean isDebug;
    private int networkEnvironment;

    @Override // com.xunmeng.pinduoduo.common.upload.b.c
    public b getApplicationHostStrategy() {
        return new b() { // from class: com.xunmeng.pinduoduo.c_galerie.CGalerieConfigManager.1
            @Override // com.xunmeng.pinduoduo.common.upload.b.b
            public String b() {
                if (CGalerieConfigManager.this.isDebug) {
                    return "apiv2.hutaojie.com";
                }
                return "api.pinduoduo.com";
            }

            @Override // com.xunmeng.pinduoduo.common.upload.b.b
            public String c() {
                if (CGalerieConfigManager.this.isDebug) {
                    return "apiv2.hutaojie.com";
                }
                return "api.pinduoduo.com";
            }

            @Override // com.xunmeng.pinduoduo.common.upload.b.b
            public String d() {
                if (CGalerieConfigManager.this.isDebug) {
                    return "file.hutaojie.com";
                }
                return "file.pinduoduo.com";
            }
        };
    }

    public CGalerieConfigManager() {
        this.appId = a.d;
        this.appVersionStr = a.d;
        Logger.logI(a.d, "\u0005\u00072Og", "0");
        this.appId = GalerieService.APPID_C;
        this.isDebug = NewAppConfig.c();
        this.networkEnvironment = 0;
        this.appVersionStr = VersionUtils.getVersionName(NewBaseApplication.b);
        this.dns = new HttpDns();
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.c
    public String getNewAccesstoken() {
        String f = com.aimi.android.common.auth.b.f();
        Logger.logI(a.d, "\u0005\u00072P8\u0005\u0007%s", "0", com.xunmeng.pinduoduo.net_base.hera.a.b.a(f));
        if (f == null) {
            return a.d;
        }
        return f;
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.c
    public String getSecureShortAntiToken() {
        return d.a().i(NewBaseApplication.getContext(), com.xunmeng.pinduoduo.basekit.a.b.b().e());
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.c
    public String getUAInfo() {
        String b = com.xunmeng.pinduoduo.basekit.a.b.b().b();
        if (!TextUtils.isEmpty(b)) {
            Logger.logI(a.d, "\u0005\u00072Os\u0005\u0007%s", "0", b);
            return okhttp3.internal.c.N(b);
        }
        String a2 = com.xunmeng.pinduoduo.user_agent.c.a();
        Logger.logI(a.d, "\u0005\u00072OS\u0005\u0007%s", "0", a2);
        if (!TextUtils.isEmpty(a2)) {
            return okhttp3.internal.c.N(a2);
        }
        return okhttp3.internal.d.a();
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.c
    public boolean isForceIpv6Domain() {
        if (i.T() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.c
    public String getAppId() {
        return this.appId;
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.c
    public String getAppVersionStr() {
        return this.appVersionStr;
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.c
    public com.xunmeng.pinduoduo.common.upload.b.d getCustomReporter() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.c
    public q getDns() {
        return this.dns;
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.c
    public boolean getIsDebug() {
        return this.isDebug;
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.c
    public int getNetworkEnvironment() {
        return this.networkEnvironment;
    }

    @Override // com.xunmeng.pinduoduo.common.upload.b.c
    public UploadFileConstant.UploadPathEnvironment getUploadPathEnvironment() {
        return UploadFileConstant.UploadPathEnvironment.DEFAULT_ENVIRONMENT;
    }
}
