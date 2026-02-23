package com.xunmeng.pinduoduo.volantis.b;

import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.foundation.c;
import com.xunmeng.pinduoduo.arch.foundation.e;
import com.xunmeng.pinduoduo.arch.quickcall.QuickCall;
import com.xunmeng.pinduoduo.common_upgrade.upgrade.bean.PatchUpgradeInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static volatile a c;

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        }
        return c;
    }

    private <T> void d(HttpUrl.Builder builder, e.a aVar, boolean z, QuickCall.b<T> bVar) {
        QuickCall L = QuickCall.n(builder.r().toString()).E(z).u(aVar.c()).w(1).L();
        if (bVar != null) {
            L.w(bVar);
        } else {
            L.x();
        }
    }

    public void b(String str, long j, long j2, Map<String, Object> map, QuickCall.b<List<PatchUpgradeInfo>> bVar) {
        boolean isFlowControl = AbTest.instance().isFlowControl("ab_upgrade_tinker_basic_dims_6200", false);
        e.a d = c.c().g().d();
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        l.I(hashMap, "patch_type", String.valueOf(0));
        l.I(hashMap, "patch_version", String.valueOf(j));
        l.I(hashMap, "commit_id", str);
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "patch_type", String.valueOf(3));
        l.I(hashMap2, "patch_version", String.valueOf(j2));
        l.I(hashMap2, "commit_id", str);
        if (isFlowControl) {
            if (map == null) {
                map = new HashMap<>();
            }
            l.I(hashMap, "basic_dims", map);
            l.I(hashMap2, "basic_dims", map);
        } else if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (!TextUtils.isEmpty(key) && value != null) {
                    d.a(key, value);
                }
            }
            d.a("commit_id", str);
        }
        arrayList.add(hashMap);
        arrayList.add(hashMap2);
        d.a("manufacturer", Build.MANUFACTURER).a("inner_pacth_list", arrayList).a("apk_arch", com.xunmeng.pinduoduo.common_upgrade.c.a.a()).a("runtime_arch", com.xunmeng.pinduoduo.common_upgrade.c.a.b());
        if (isFlowControl) {
            Logger.logI("Upgrade.HttpClient", "request patch(with basic_dims): " + arrayList, "0");
        } else {
            Logger.logI("Upgrade.HttpClient", "request patch: " + arrayList, "0");
        }
        d(HttpUrl.y("https://meta.pinduoduo.com/api/app/v2/patch/upgrade").w(), d, false, bVar);
    }

    private a() {
    }
}
