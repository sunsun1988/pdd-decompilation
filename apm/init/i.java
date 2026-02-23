package com.xunmeng.pinduoduo.apm.init;

import android.app.Application;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.dynamic_so.d;
import com.xunmeng.pinduoduo.dynamic_so.v;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i implements com.xunmeng.pinduoduo.apm.nleak.b.d {
    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public String[] o() {
        try {
            String[] c = com.aimi.android.common.util.so.f.c(true);
            if (c != null) {
                if (c.length != 0) {
                    return c;
                }
            }
            return null;
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.PddNLeakPluginCallback", "allAppSo error!", e);
            return null;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public String[] p() {
        return new String[]{"#Papm.NLeak"};
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public boolean b() {
        return PddPapmHelper.j("ab_papm_allow_hook_all_so_630", true);
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public String[] c() {
        JSONArray optJSONArray;
        String l = PddPapmHelper.l("apm.nleak_config", com.pushsdk.a.d);
        String[] strArr = null;
        if (TextUtils.isEmpty(l)) {
            return null;
        }
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(l);
            if (!a2.has("hookedSo") || (optJSONArray = a2.optJSONArray("hookedSo")) == null || optJSONArray.length() <= 0) {
                return null;
            }
            String[] strArr2 = new String[optJSONArray.length()];
            try {
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    strArr2[i] = optJSONArray.getString(i);
                }
                return strArr2;
            } catch (JSONException e) {
                e = e;
                strArr = strArr2;
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.PddNLeakPluginCallback", "hookedSo format json error.", e);
                return strArr;
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public boolean d() {
        return PddPapmHelper.j("ab_papm_allow_hook_all_methods_630", true);
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public String[] e() {
        JSONArray optJSONArray;
        String l = PddPapmHelper.l("apm.nleak_config", com.pushsdk.a.d);
        String[] strArr = null;
        if (TextUtils.isEmpty(l)) {
            return null;
        }
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(l);
            if (!a2.has("hookedMethod") || (optJSONArray = a2.optJSONArray("hookedMethod")) == null || optJSONArray.length() <= 0) {
                return null;
            }
            String[] strArr2 = new String[optJSONArray.length()];
            try {
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    strArr2[i] = optJSONArray.getString(i);
                }
                return strArr2;
            } catch (JSONException e) {
                e = e;
                strArr = strArr2;
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.PddNLeakPluginCallback", "hookedMethod format json error.", e);
                return strArr;
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public boolean f() {
        return PddPapmHelper.j("ab_papm_enable_unreachable_analyze_630", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public int g() {
        String l = PddPapmHelper.l("apm.nleak_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 512;
        }
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(l);
            if (!a2.has("leakSizeThreshold")) {
                return 512;
            }
            return a2.optInt("leakSizeThreshold");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return 512;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public int h() {
        String l = PddPapmHelper.l("apm.nleak_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 100;
        }
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(l);
            if (!a2.has("leakTimeThreshold")) {
                return 100;
            }
            return a2.optInt("leakTimeThreshold");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return 100;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public int j() {
        String l = PddPapmHelper.l("apm.nleak_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 300000;
        }
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(l);
            if (!a2.has("timeMillis")) {
                return 300000;
            }
            return a2.optInt("timeMillis");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return 300000;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public int k() {
        if (com.aimi.android.common.build.a.U) {
            return 120000;
        }
        String l = PddPapmHelper.l("apm.nleak_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 720000;
        }
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(l);
            if (!a2.has("monitorIntervalMillis")) {
                return 720000;
            }
            return a2.optInt("monitorIntervalMillis");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return 720000;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public int l() {
        String l = PddPapmHelper.l("apm.nleak_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 100;
        }
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(l);
            if (!a2.has("leakSamplePercent")) {
                return 100;
            }
            return a2.optInt("leakSamplePercent");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return 100;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public int m() {
        String l = PddPapmHelper.l("apm.nleak_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 3;
        }
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(l);
            if (!a2.has("traceCount")) {
                return 3;
            }
            return a2.optInt("traceCount");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return 3;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public int n() {
        String l = PddPapmHelper.l("apm.nleak_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 4194304;
        }
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(l);
            if (!a2.has("allocByte")) {
                return 4194304;
            }
            return a2.optInt("allocByte");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return 4194304;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public boolean a() {
        if (!com.xunmeng.pinduoduo.apm.common.d.c()) {
            com.xunmeng.pinduoduo.apm.common.b.a("Papm.PddNLeakPluginCallback", "is not 64 process, return false!");
            return false;
        } else if (!com.xunmeng.pinduoduo.apm.common.c.h().u()) {
            com.xunmeng.pinduoduo.apm.common.b.a("Papm.PddNLeakPluginCallback", "is not main process, return false!");
            return false;
        } else if (com.aimi.android.common.build.a.U && com.aimi.android.common.build.a.T) {
            return true;
        } else {
            if (com.xunmeng.pinduoduo.apm.common.d.b()) {
                com.xunmeng.pinduoduo.apm.common.b.a("Papm.PddNLeakPluginCallback", "is below Q! return false!");
                return false;
            } else if (com.aimi.android.common.build.a.U) {
                if (com.xunmeng.pinduoduo.apm.common.protocol.a.a().j() || com.xunmeng.pinduoduo.apm.common.c.h().o().h()) {
                    return true;
                }
                return PddPapmHelper.j("ab_enable_nleak_test", false);
            } else if (com.xunmeng.pinduoduo.apm.common.protocol.a.a().f()) {
                com.xunmeng.pinduoduo.apm.common.b.a("Papm.PddNLeakPluginCallback", "local develop app, return false!");
                return false;
            } else if (com.xunmeng.pinduoduo.apm.common.utils.c.l(com.xunmeng.pinduoduo.apm.common.c.h().n()) < 20) {
                com.xunmeng.pinduoduo.apm.common.b.a("Papm.PddNLeakPluginCallback", "benchmark level < 20, return false!");
                return false;
            } else {
                return PddPapmHelper.j("ab_enable_nleak_monitor_630", false);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public boolean q() {
        Application n = com.xunmeng.pinduoduo.apm.common.c.h().n();
        if (com.aimi.android.common.util.k.r(n, "papmLeak")) {
            try {
                com.aimi.android.common.util.k.n(n, "c++_shared");
                com.aimi.android.common.util.k.n(n, "papmLeak");
                com.xunmeng.pinduoduo.apm.common.b.f("Papm.NLeak.DynSoManager", "%s so load success!", "papmLeak");
                return true;
            } catch (Throwable unused) {
                return false;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("papmLeak");
        com.xunmeng.pinduoduo.dynamic_so.d.i(arrayList, new d.a() { // from class: com.xunmeng.pinduoduo.apm.init.i.1
            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onFailed(String str, String str2) {
                String str3 = r2;
                Object[] objArr = new Object[2];
                objArr[0] = str;
                if (str2 == null) {
                    str2 = com.pushsdk.a.d;
                }
                objArr[1] = str2;
                com.xunmeng.pinduoduo.apm.common.b.k(str3, "%s so fetch fail, msg:%s", objArr);
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onReady(String str) {
                com.xunmeng.pinduoduo.apm.common.b.f(r2, "%s so fetch success", str);
            }

            @Override // com.xunmeng.pinduoduo.dynamic_so.d.a
            public void onLocalSoCheckEnd(boolean z, List list) {
                v.a(this, z, list);
            }
        }, com.aimi.android.common.build.a.T);
        return false;
    }

    @Override // com.xunmeng.pinduoduo.apm.nleak.b.d
    public int i() {
        return -1;
    }
}
