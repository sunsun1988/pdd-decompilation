package com.xunmeng.pinduoduo.sensitive_api_impl.storage;

import android.os.Build;
import com.xunmeng.core.log.Logger;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    protected static String f20601a = ".nomedia";
    private String e = null;
    private boolean f = false;
    private boolean g = false;

    public static boolean b() {
        if (com.aimi.android.common.build.a.v <= 28 && Build.VERSION.SDK_INT <= 28) {
            return false;
        }
        return true;
    }

    private String j() {
        try {
            return com.xunmeng.pinduoduo.sensitive_api.storage.b.d();
        } catch (NullPointerException | Exception unused) {
            return com.pushsdk.a.d;
        }
    }

    public boolean d() {
        if (!this.f) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074OS", "0");
        }
        return this.f;
    }

    private void h() {
        boolean z;
        boolean equals = "mounted".equals(j());
        this.f = equals;
        if (equals) {
            try {
                String path = com.xunmeng.pinduoduo.sensitive_api.storage.b.b().getPath();
                if (this.g && path.equals(this.e)) {
                    return;
                }
                this.e = path;
                if (!b() && !i()) {
                    z = false;
                } else {
                    z = true;
                }
                this.g = z;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074OJ\u0005\u0007%s\u0005\u0007%s", "0", this.e, Boolean.valueOf(z));
                return;
            } catch (Exception e) {
                Logger.e("ExternalStorage", "loadStorageState", e);
                return;
            }
        }
        this.e = null;
        this.g = false;
    }

    private boolean i() {
        if (!d()) {
            return false;
        }
        File file = new File(this.e + "/Pindd/");
        if (file.exists() && !file.isDirectory()) {
            file.delete();
        }
        this.g = true;
        return true;
    }

    public void c() {
        h();
    }
}
