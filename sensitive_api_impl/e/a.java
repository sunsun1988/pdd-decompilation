package com.xunmeng.pinduoduo.sensitive_api_impl.e;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.xunmeng.pinduoduo.sensitive_api.c.a {
    private final com.xunmeng.pinduoduo.sensitive_api.c.a f = new c();
    private final com.xunmeng.pinduoduo.sensitive_api.c.a g = new d();

    private com.xunmeng.pinduoduo.sensitive_api.c.a h() {
        if (!i()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074NH\u0005\u0007%s", "0", this.g.a());
            return this.g;
        } else if (!com.xunmeng.pinduoduo.sensitive_api.e.b.f() && com.xunmeng.pinduoduo.sensitive_api_impl.c.F()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074NM\u0005\u0007%s", "0", this.g.a());
            return this.g;
        } else {
            return this.f;
        }
    }

    private boolean i() {
        if (!com.xunmeng.pinduoduo.sa.b.a.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ok", "0");
            return false;
        } else if (com.xunmeng.pinduoduo.sensitive_api_impl.c.d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ol", "0");
            return false;
        } else {
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.c.a
    public List<PackageInfo> b(PackageManager packageManager, int i, String str) {
        return h().b(packageManager, i, str);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.c.a
    public List<ApplicationInfo> c(PackageManager packageManager, int i, String str) {
        return h().c(packageManager, i, str);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.c.a
    public List<ResolveInfo> d(PackageManager packageManager, Intent intent, int i, String str) {
        if (com.xunmeng.pinduoduo.sa.b.a.b() && !com.xunmeng.pinduoduo.sa.b.a.a()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Of", "0");
            return new ArrayList();
        }
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b(GalerieService.APPID_OTHERS, "queryIntentActivities", str);
        return packageManager.queryIntentActivities(intent, i);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.c.a
    public Intent e(PackageManager packageManager, String str, String str2) {
        if (!com.xunmeng.pinduoduo.sa.b.a.a()) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Oj", "0");
            return null;
        }
        com.xunmeng.pinduoduo.sensitive_api_impl.b.b(GalerieService.APPID_OTHERS, "getLaunchIntentForPackage", str2);
        return packageManager.getLaunchIntentForPackage(str);
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.c.a
    public String a() {
        return com.pushsdk.a.d;
    }
}
