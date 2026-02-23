package com.xunmeng.pinduoduo.popup.ab;

import android.app.Activity;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.commonutil.VersionUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b implements com.xunmeng.pinduoduo.popup.base.a.a {
    private static volatile b f;
    public int b = -1;
    private boolean g = false;
    private com.xunmeng.pinduoduo.aa.b h = new com.xunmeng.pinduoduo.aa.b() { // from class: com.xunmeng.pinduoduo.popup.ab.b.1
        @Override // com.xunmeng.pinduoduo.aa.b
        public void f(Activity activity) {
            if (!b.this.e() && b.this.b != -1) {
                b.this.d();
            }
        }
    };

    public static b c() {
        if (f == null) {
            synchronized (b.class) {
                if (f == null) {
                    f = new b();
                }
            }
        }
        return f;
    }

    public void d() {
        if (this.g) {
            return;
        }
        String versionName = VersionUtils.getVersionName(NewBaseApplication.getContext());
        if (TextUtils.isEmpty(versionName)) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074wB\u0005\u0007%s", "0", versionName);
        com.xunmeng.pinduoduo.popup.ac.a.b("string_popup_last_app_version", versionName);
        this.g = true;
    }

    private b() {
        com.xunmeng.pinduoduo.aa.a.a().f(this.h);
    }

    @Override // com.xunmeng.pinduoduo.popup.base.a.a
    public int a() {
        String versionName = VersionUtils.getVersionName(NewBaseApplication.getContext());
        if (this.b != -1) {
            if (!e()) {
                d();
            }
            return this.b;
        }
        String a2 = com.xunmeng.pinduoduo.popup.ac.a.a("string_popup_last_app_version");
        if (TextUtils.isEmpty(a2)) {
            this.b = 0;
        } else if (!TextUtils.equals(a2, versionName)) {
            this.b = 1;
        } else {
            this.b = 2;
        }
        if (!e()) {
            d();
        }
        return this.b;
    }

    public boolean e() {
        return com.xunmeng.pinduoduo.aa.a.a().b() instanceof com.xunmeng.pinduoduo.base.activity.a;
    }
}
