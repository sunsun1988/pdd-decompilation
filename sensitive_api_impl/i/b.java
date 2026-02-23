package com.xunmeng.pinduoduo.sensitive_api_impl.i;

import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sa.e.f;
import com.xunmeng.pinduoduo.sa.e.h;
import com.xunmeng.pinduoduo.sensitive_api.l.c;
import com.xunmeng.pinduoduo.sensitive_api_impl.d;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements c {
    private boolean a(String str, long j, a aVar) {
        if (aVar.d().contains(str)) {
            return true;
        }
        Set<Long> set = aVar.b().get(str);
        if (set == null) {
            return false;
        }
        return set.contains(Long.valueOf(j));
    }

    @Override // com.xunmeng.pinduoduo.sensitive_api.l.c
    public boolean b(String str, long j, String str2) {
        a b = d.b();
        if (j < b.a()) {
            return false;
        }
        if (a(str2, j, b)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074NK\u0005\u0007%s", "0", str2);
            return false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074NL\u0005\u0007%s\u0005\u0007%s", "0", str2, Long.valueOf(j));
        h.b(str, str2, j);
        if (!com.xunmeng.pinduoduo.sensitive_api.e.b.c()) {
            if (TextUtils.isEmpty(b.c())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074Og", "0");
                return false;
            }
            boolean isTrue = AbTest.isTrue(b.c(), false);
            if (isTrue) {
                f.b(str, str2, j);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Oi\u0005\u0007%s", "0", Boolean.valueOf(isTrue));
            return isTrue;
        }
        throw new RuntimeException("vibrateLong should apply first");
    }
}
