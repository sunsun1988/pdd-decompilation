package com.xunmeng.pinduoduo.vita.patch.inner;

import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.arch.vita.j;
import com.xunmeng.pinduoduo.vita.patch.b.d;
import com.xunmeng.pinduoduo.vita.patch.exception.VitaPatchSecureException;
import okio.ByteString;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    private final j f;
    private String e = null;
    private final android.support.v4.util.a<String, byte[]> g = new android.support.v4.util.a<>();

    public static boolean c(int i) {
        return 1 == i || 2 == i;
    }

    public String a() {
        j jVar = this.f;
        if (jVar == null) {
            return null;
        }
        try {
            if (this.e == null) {
                this.e = String.valueOf(jVar.a());
            }
        } catch (Error e) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075yh\u0005\u0007%s", "0", e.getMessage());
        }
        return this.e;
    }

    public int b() {
        boolean z;
        if (this.f != null) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075yi\u0005\u0007%b", "0", Boolean.valueOf(z));
        if (z) {
            return 1;
        }
        return 0;
    }

    public byte[] d(String str) throws VitaPatchSecureException {
        if (this.f == null || d.b(str)) {
            return null;
        }
        if (this.g.containsKey(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075yx", "0");
            return this.g.get(str);
        }
        ByteString decodeBase64 = ByteString.decodeBase64(str);
        if (decodeBase64 == null) {
            return null;
        }
        try {
            byte[] b = this.f.b(decodeBase64.toByteArray());
            if (b != null && b.length > 0) {
                this.g.put(str, b);
            }
            return b;
        } catch (Error e) {
            throw new VitaPatchSecureException(e.getMessage());
        }
    }

    public a(j jVar) {
        this.f = jVar;
    }
}
