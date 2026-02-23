package com.xunmeng.pinduoduo.dynamic_so;

import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.build.SoBuildInfo;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.dynamic_so.d;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aj {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a() {
        String str;
        SoBuildInfo soBuildInfo;
        try {
            if (com.aimi.android.common.util.n.j()) {
                str = "component.dynamic_so_fix_6910_v64";
            } else {
                str = "component.dynamic_so_fix_6910_v7a";
            }
            String configuration = Configuration.getInstance().getConfiguration(str, com.pushsdk.a.d);
            Logger.logI("SoAdvancedFixTask", "loadSoFixConfig configStr:" + configuration, "0");
            Map map = (Map) JSONFormatUtils.c(configuration, new TypeToken<Map<String, String>>() { // from class: com.xunmeng.pinduoduo.dynamic_so.g_2$1
            });
            if (map != null && !map.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                for (String str2 : map.keySet()) {
                    String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str2);
                    if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && (soBuildInfo = (SoBuildInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(com.aimi.android.common.util.so.f.a(), str2)) != null && ad.f(soBuildInfo.version, str3)) {
                        arrayList.add(new Pair(soBuildInfo, str3));
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                c(arrayList);
            }
        } catch (Exception e) {
            Logger.e("SoAdvancedFixTask", "checkSoFixConfig", e);
        }
    }

    public static Pair<Boolean, String> b(String[] strArr, String str, SoBuildInfo soBuildInfo, String str2) {
        String str3 = "lib" + soBuildInfo.soName + "_" + soBuildInfo.virtualVersion + "_";
        for (String str4 : strArr) {
            if (str4.startsWith(str3)) {
                String f = d.f(str + "/" + str4);
                if (ad.f(f, str2)) {
                    continue;
                } else {
                    if (com.xunmeng.pinduoduo.aop_defensor.l.G(new File(str + "/" + str4, "lib" + soBuildInfo.soName + ".so"))) {
                        return new Pair<>(true, f);
                    }
                }
            }
        }
        return new Pair<>(false, com.pushsdk.a.d);
    }

    private static void c(List<Pair<SoBuildInfo, String>> list) {
        String[] b = d.b();
        if (b.length == 0) {
            return;
        }
        final String c = com.aimi.android.common.util.k.c();
        if (TextUtils.isEmpty(c)) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Pair pair = (Pair) V.next();
            final SoBuildInfo soBuildInfo = (SoBuildInfo) pair.first;
            final String str = (String) pair.second;
            Pair<Boolean, String> b2 = b(b, c, soBuildInfo, str);
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) b2.first)) {
                Logger.logI("SoAdvancedFixTask", "checkFetch soName:" + soBuildInfo.soName + ",target version:" + str + ",already find version:" + ((String) b2.second), "0");
            } else {
                Logger.logI("SoAdvancedFixTask", "checkFetch soName:" + soBuildInfo.soName + ",target version:" + str + ",start", "0");
                ak.d(GestureAction.ACTION_START, soBuildInfo, str, null);
                d.m(Arrays.asList(soBuildInfo.soName), new d.a() { // from class: com.xunmeng.pinduoduo.dynamic_so.aj.1
                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onReady(String str2) {
                        String str3;
                        Pair<Boolean, String> b3 = aj.b(d.b(), c, soBuildInfo, str);
                        Logger.logI("SoAdvancedFixTask", "checkFetch soName:" + soBuildInfo.soName + ",result:" + b3.first + ",target version:" + str + ",find version:" + ((String) b3.second), "0");
                        if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) b3.first)) {
                            str3 = "success";
                        } else {
                            str3 = "fake_success";
                        }
                        ak.d(str3, soBuildInfo, str, (String) b3.second);
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onFailed(String str2, String str3) {
                    }

                    @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                    public void onLocalSoCheckEnd(boolean z, List list2) {
                        v.a(this, z, list2);
                    }
                }, "BS", true, true, 20000L, true);
            }
        }
    }
}
