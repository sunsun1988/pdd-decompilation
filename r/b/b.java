package com.xunmeng.pinduoduo.r.b;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.arch.vita.k;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class b {
    public Map<String, String> e() {
        HashMap hashMap = new HashMap();
        List<LocalComponentInfo> v = k.a().v();
        if (v != null) {
            Iterator V = l.V(v);
            while (V.hasNext()) {
                LocalComponentInfo localComponentInfo = (LocalComponentInfo) V.next();
                l.I(hashMap, localComponentInfo.uniqueName, localComponentInfo.version);
            }
        }
        return hashMap;
    }

    public void f(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String g(String str) {
        if (p.g(com.xunmeng.pinduoduo.bridge.a.x("scan_debugger.component_scan_debugger_switch"))) {
            String h = com.aimi.android.a.a.h(str);
            if (!TextUtils.isEmpty(h)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073fa\u0005\u0007%s", "0", h);
                return h;
            }
            return null;
        }
        return null;
    }

    public String c(String str) {
        return k.a().C(str);
    }

    public void d(String str) {
        if (!TextUtils.isEmpty(str)) {
            k.a().A(str);
        }
    }
}
