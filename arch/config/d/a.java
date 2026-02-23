package com.xunmeng.pinduoduo.arch.config.d;

import android.app.PddActivityThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.bean.LocalConfigVer;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.i;
import com.xunmeng.pinduoduo.arch.config.internal.a.c;
import com.xunmeng.pinduoduo.arch.config.internal.c.b;
import com.xunmeng.pinduoduo.arch.config.internal.d;
import com.xunmeng.pinduoduo.arch.config.internal.util.g;
import com.xunmeng.pinduoduo.arch.config.m;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private static volatile a f;
    private Map<String, LocalConfigVer> g = new ConcurrentHashMap();
    private g h = new g("save_config_lock_file");
    private c i = c.f8166a;

    private synchronized void k() {
        String f2 = d.b().f("mango.local_config_version", com.pushsdk.a.d);
        if (f2 == null) {
            d.b().u("mango.local_config_version");
        } else if (this.g.containsKey(f2)) {
        } else {
            LocalConfigVer localConfigVer = (LocalConfigVer) com.xunmeng.pinduoduo.arch.config.internal.util.a.c(f2, LocalConfigVer.class);
            if (localConfigVer != null && localConfigVer.isValid()) {
                Logger.logI("PinRC.LocalConfigFile", "Init LocalConfigVer: " + localConfigVer.toString(), "0");
                l.I(this.g, f2, localConfigVer);
            }
        }
    }

    private synchronized boolean m(String str, String str2) {
        boolean z;
        LocalConfigVer localConfigVer = new LocalConfigVer(str, str2);
        z = false;
        if (localConfigVer.isValid()) {
            boolean e = d.b().e("mango.local_config_version", com.xunmeng.pinduoduo.arch.config.internal.util.a.a(localConfigVer));
            n(localConfigVer);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072mQ\u0005\u0007%s", "0", localConfigVer.toString());
            z = e;
        }
        return z;
    }

    public static a a() {
        if (f == null) {
            synchronized (a.class) {
                if (f == null) {
                    f = new a();
                }
            }
        }
        return f;
    }

    private boolean l(String str) {
        com.xunmeng.pinduoduo.arch.config.e.d dVar = new com.xunmeng.pinduoduo.arch.config.e.d(str);
        if (!dVar.b()) {
            return false;
        }
        String str2 = e().cv;
        if (TextUtils.isEmpty(str2) || !com.xunmeng.pinduoduo.arch.config.e.d.d(str2, true)) {
            return true;
        }
        return dVar.h(new com.xunmeng.pinduoduo.arch.config.e.d(str2));
    }

    private void n(LocalConfigVer localConfigVer) {
        if (this.i.f()) {
            this.i.b(localConfigVer);
            return;
        }
        LocalConfigVer e = e();
        if (e.equals(localConfigVer)) {
            return;
        }
        this.i.e(true);
        this.i.b(localConfigVer);
        i.b("configVerError", localConfigVer.toString(), e.toString());
    }

    public byte[] b(boolean z) {
        try {
            com.xunmeng.pinduoduo.arch.config.internal.c.a aVar = (com.xunmeng.pinduoduo.arch.config.internal.c.a) com.xunmeng.pinduoduo.arch.config.internal.util.a.c(m.d().s("base-support", true).get().f("2245023265AE4CF87D02C8B6BA991139", com.pushsdk.a.d), com.xunmeng.pinduoduo.arch.config.internal.c.a.class);
            if (aVar != null) {
                String str = aVar.b;
                SecretKeySpec secretKeySpec = new SecretKeySpec(aVar.c.getBytes(), "AES");
                if (str != null) {
                    byte[] f2 = com.xunmeng.pinduoduo.arch.config.e.a.f(new File(str));
                    Logger.logI("PinRC.LocalConfigFile", "load new data size: " + f2.length, "0");
                    if (z) {
                        return com.xunmeng.pinduoduo.arch.config.e.a.o(f2, secretKeySpec);
                    }
                    return f2;
                }
            }
        } catch (Exception e) {
            i.d(ErrorCode.LoadDataError.code, l.s(e), "config");
            Logger.e("PinRC.LocalConfigFile", "load local config data fail", e);
        }
        return new byte[0];
    }

    public void c(byte[] bArr, boolean z, String str, String str2) throws IOException {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072mz", "0");
        this.h.a();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!l(str)) {
            this.h.c();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072mA", "0");
            return;
        }
        b.c("2245023265AE4CF87D02C8B6BA991139", bArr, str);
        com.xunmeng.pinduoduo.sensitive_api.storage.l.e(j(), "BS");
        b.b();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072mB", "0");
        if (m(str, str2)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072mC", "0");
            com.xunmeng.pinduoduo.arch.config.internal.i.a("save_to_local_file_version", elapsedRealtime);
            d.b().g("save_config_file_process_lock_flag", false);
            boolean c = this.h.c();
            Logger.logI("PinRC.LocalConfigFile", "saveData isSuccess: " + c, "0");
            return;
        }
        d.b().g("save_config_file_process_lock_flag", false);
        this.h.c();
        throw new IOException("[saveData] Fail to upgrade localVersion");
    }

    public boolean d() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072mD", "0");
        String a2 = b.a("2245023265AE4CF87D02C8B6BA991139");
        if (a2 == null) {
            return false;
        }
        File file = new File(a2);
        if (!l.G(file) || file.length() == 0) {
            return false;
        }
        return true;
    }

    public LocalConfigVer e() {
        LocalConfigVer c;
        if (this.i.f() && (c = this.i.c()) != null && c.isValid()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072mF\u0005\u0007%s", "0", c);
            return c;
        }
        String f2 = d.b().f("mango.local_config_version", null);
        if (f2 == null) {
            return LocalConfigVer.empty();
        }
        if (!this.g.containsKey(f2)) {
            k();
        }
        LocalConfigVer localConfigVer = (LocalConfigVer) l.h(this.g, f2);
        if (localConfigVer == null) {
            return LocalConfigVer.empty();
        }
        return localConfigVer;
    }

    private a() {
    }

    private File j() {
        return PddActivityThread.getApplication().getDir("mango", 0);
    }
}
