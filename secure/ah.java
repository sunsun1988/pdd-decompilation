package com.xunmeng.pinduoduo.secure;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ah {
    private static boolean c;

    /* JADX INFO: Access modifiers changed from: protected */
    public static void a(JSONObject jSONObject) {
        if (c) {
            return;
        }
        String optString = jSONObject.optString("ds");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(optString);
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R("1", a2.optString("on"))) {
                return;
            }
            c = true;
            if (AbTest.isTrue("ab_close_secure_dyconfig_6910", false)) {
                return;
            }
            final HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "bl", ak.f(a2.optJSONArray("bl")));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "co", a2.optString("co"));
            ArrayList arrayList = new ArrayList();
            arrayList.add("dyn_config");
            com.xunmeng.pinduoduo.dynamic_so.d.h(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.secure.ah.1
                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onFailed(String str, String str2) {
                    Logger.logE("Pdd.SDYC", "onFailed:" + str2, "0");
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onReady(String str) {
                    try {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074MD", "0");
                        Map<String, Object> b = ah.b(str, NewBaseApplication.getContext(), hashMap);
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put("version", "1");
                        if (b != null) {
                            for (String str2 : b.keySet()) {
                                hashMap2.put(str2, com.pushsdk.a.d + com.xunmeng.pinduoduo.aop_defensor.l.h(b, str2));
                            }
                        } else {
                            hashMap2.put("code", "-1");
                        }
                        ak.d("15", hashMap2);
                    } catch (Throwable th) {
                        Logger.logE("Pdd.SDYC", "checkAndLoadSo %s" + th, "0", str);
                    }
                }

                @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
                public void onLocalSoCheckEnd(boolean z, List list) {
                    com.xunmeng.pinduoduo.dynamic_so.v.a(this, z, list);
                }
            });
        } catch (JSONException unused) {
        }
    }

    public static Map<String, Object> b(String str, Context context, Map<String, Object> map) {
        try {
            com.aimi.android.common.util.k.n(NewBaseApplication.getContext(), str);
            return SecureNative.dsi(context, map);
        } catch (Throwable th) {
            Logger.logE("Pdd.SDYC", "dsi err %s" + th, "0");
            return null;
        }
    }
}
