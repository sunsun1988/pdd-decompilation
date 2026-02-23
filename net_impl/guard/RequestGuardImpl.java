package com.xunmeng.pinduoduo.net_impl.guard;

import android.util.Pair;
import com.aimi.android.common.build.a;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.net_base.hera.a.f;
import com.xunmeng.pinduoduo.net_interface.hera.guard.IRequestGuard;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class RequestGuardImpl implements IRequestGuard {
    private static final String TAG = "RequestGuardImpl";

    /* JADX INFO: Access modifiers changed from: private */
    public void reportPmm(String str, String str2, Map<String, String> map) {
        String str3;
        try {
            String b = f.b(str);
            String a2 = f.a(str);
            String c = f.c(str);
            HashMap hashMap = new HashMap();
            hashMap.put("host", b);
            hashMap.put("blackHeaderKey", str2);
            hashMap.put("guard", "HeadersGuard");
            hashMap.put("scheme", c);
            HashMap hashMap2 = new HashMap();
            hashMap2.put(BaseFragment.EXTRA_KEY_PUSH_URL, str);
            hashMap2.put("path", a2);
            if (!a.f883a && !com.xunmeng.pinduoduo.bridge.a.f()) {
                str3 = "false";
                hashMap2.put("isInnerUser", str3);
                if (map != null && map.size() > 0) {
                    hashMap2.putAll(map);
                }
                ITracker.PMMReport().customReport(new c.a().q(91261L).l(hashMap).n(hashMap2).v());
            }
            str3 = "true";
            hashMap2.put("isInnerUser", str3);
            if (map != null) {
                hashMap2.putAll(map);
            }
            ITracker.PMMReport().customReport(new c.a().q(91261L).l(hashMap).n(hashMap2).v());
        } catch (Throwable th) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074aQ\u0005\u0007%s", "0", l.r(th));
        }
    }

    @Override // com.xunmeng.pinduoduo.net_interface.hera.guard.IRequestGuard
    public void monitorBeforeSendRequest(final Map<String, List<String>> map, final String str, final Map<String, String> map2) {
        com.xunmeng.pinduoduo.net_interface.hera.c.a().postDelayed("RequestGuardImpl#monitorBeforeSendRequest", new Runnable() { // from class: com.xunmeng.pinduoduo.net_impl.guard.RequestGuardImpl.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Pair<Boolean, String> c = HeadersGuard.d().c(map, str);
                    if (!((Boolean) c.first).booleanValue()) {
                        RequestGuardImpl.this.reportPmm(str, (String) c.second, map2);
                    }
                } catch (Throwable th) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00074aP\u0005\u0007%s", "0", l.r(th));
                }
            }
        }, 5000L);
    }
}
