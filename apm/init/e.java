package com.xunmeng.pinduoduo.apm.init;

import android.os.Build;
import android.text.TextUtils;
import android.util.Printer;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.util.aj;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e implements com.xunmeng.pinduoduo.apm.caton.d {
    private boolean k() {
        JSONArray optJSONArray;
        String l = PddPapmHelper.l("apm.caton_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return false;
        }
        try {
            optJSONArray = new JSONObject(l).optJSONArray("model_white_list");
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Caton.Plugin.Callback", com.pushsdk.a.d, th);
        }
        if (optJSONArray == null) {
            return false;
        }
        int length = optJSONArray.length();
        for (int i = 0; i < length; i++) {
            String optString = optJSONArray.optString(i);
            if (!TextUtils.isEmpty(optString) && optString.equalsIgnoreCase(Build.MODEL)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.apm.caton.d
    public int d() {
        String l = PddPapmHelper.l("apm.caton_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 0;
        }
        try {
            return new JSONObject(l).optInt("caton_capture_cd_time");
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Caton.Plugin.Callback", com.pushsdk.a.d, e);
            return 0;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.caton.d
    public int e() {
        String l = PddPapmHelper.l("apm.caton_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return VideoResolutionLevel.DEFAULT_MAX_SOFT_ENCODE_KBPS;
        }
        try {
            return com.xunmeng.pinduoduo.aop_defensor.k.a(l).optInt("caton_time_threshold");
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
            return VideoResolutionLevel.DEFAULT_MAX_SOFT_ENCODE_KBPS;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.caton.d
    public int f() {
        String l = PddPapmHelper.l("apm.caton_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(l)) {
            return 100;
        }
        try {
            return new JSONObject(l).optInt("msg_count_in_deque", 100);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Caton.Plugin.Callback", com.pushsdk.a.d, e);
            return 100;
        }
    }

    @Override // com.xunmeng.pinduoduo.apm.caton.d
    public boolean g() {
        return PddPapmHelper.j("ab_frame_monitor_enable_5900", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.caton.d
    public int[] h() {
        JSONArray optJSONArray;
        String l = PddPapmHelper.l("apm.caton_config", com.pushsdk.a.d);
        int[] iArr = {25, 14, 7, 3, 1, 0};
        if (TextUtils.isEmpty(l)) {
            return iArr;
        }
        try {
            optJSONArray = new JSONObject(l).optJSONArray("drop_frame_level");
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.Caton.Plugin.Callback", com.pushsdk.a.d, e);
        }
        if (optJSONArray == null) {
            return iArr;
        }
        int length = optJSONArray.length();
        iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = optJSONArray.getInt(i);
        }
        return iArr;
    }

    @Override // com.xunmeng.pinduoduo.apm.caton.d
    public Map<String, String> i(boolean z) {
        String str;
        HashMap hashMap = new HashMap();
        if (z) {
            try {
                str = com.xunmeng.pinduoduo.apollo.a.l().I().g("FPS");
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Caton.Plugin.Callback", "customData error.", th);
                str = null;
            }
        } else {
            try {
                str = com.xunmeng.pinduoduo.apollo.a.l().I().g("LAG");
            } catch (Throwable th2) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Caton.Plugin.Callback", "customData error.", th2);
                str = null;
            }
            try {
                if (PddPapmHelper.h("papm_enable_lag_report_gc_info_6091", false)) {
                    String e = com.xunmeng.pinduoduo.apm.d.c.a().e();
                    if (!TextUtils.isEmpty(e)) {
                        hashMap.put("gc_trace_history", e);
                    }
                }
            } catch (Throwable th3) {
                com.xunmeng.pinduoduo.apm.common.b.e("Papm.Caton.Plugin.Callback", "get GcTrace record error.", th3);
            }
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "vids", str);
        return hashMap;
    }

    @Override // com.xunmeng.pinduoduo.apm.caton.d
    public com.xunmeng.pinduoduo.apm.e.c j() {
        return new com.xunmeng.pinduoduo.apm.e.c() { // from class: com.xunmeng.pinduoduo.apm.init.e.1
            @Override // com.xunmeng.pinduoduo.apm.e.c
            public void d(final com.xunmeng.pinduoduo.apm.e.b bVar) {
                com.xunmeng.pinduoduo.app_status.c.c(new com.aimi.android.common.g.a() { // from class: com.xunmeng.pinduoduo.apm.init.e.1.1
                    @Override // com.aimi.android.common.g.a
                    public void onAppBackground() {
                        bVar.a();
                    }

                    @Override // com.aimi.android.common.g.a
                    public void onAppFront() {
                        bVar.b();
                    }

                    @Override // com.aimi.android.common.g.a
                    public void onAppExit() {
                        com.aimi.android.common.g.b.c(this);
                    }

                    @Override // com.aimi.android.common.g.a
                    public void onAppStart() {
                        com.aimi.android.common.g.b.a(this);
                    }
                });
            }

            @Override // com.xunmeng.pinduoduo.apm.e.c
            public com.xunmeng.pinduoduo.apm.d.a f() {
                return (com.xunmeng.pinduoduo.apm.d.a) com.xunmeng.pinduoduo.apm.common.utils.g.d(com.xunmeng.pinduoduo.e.i.b("ab_gc_trace_record_config_6091", com.pushsdk.a.d), com.xunmeng.pinduoduo.apm.d.a.class);
            }

            @Override // com.xunmeng.pinduoduo.apm.e.c
            public com.xunmeng.pinduoduo.apm.e.e b() {
                return PddPapmHelper.m();
            }

            @Override // com.xunmeng.pinduoduo.apm.e.c
            public void c(Printer printer) {
                aj.a().b(printer);
            }

            @Override // com.xunmeng.pinduoduo.apm.e.c
            public boolean e() {
                return com.xunmeng.pinduoduo.app_status.c.a();
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.apm.caton.d
    public boolean a() {
        if (k()) {
            return true;
        }
        return PddPapmHelper.j("ab_caton_tracker_enable_5130", true);
    }

    @Override // com.xunmeng.pinduoduo.apm.caton.d
    public boolean b() {
        if (k()) {
            return true;
        }
        return PddPapmHelper.j("ab_caton_upload_enable_5290", false);
    }

    @Override // com.xunmeng.pinduoduo.apm.caton.d
    public void c(Printer printer) {
        aj.a().b(printer);
    }
}
