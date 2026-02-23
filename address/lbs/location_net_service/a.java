package com.xunmeng.pinduoduo.address.lbs.location_net_service;

import android.location.Location;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.address.lbs.location.e;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.secure_interface.d;
import java.util.ConcurrentModificationException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    public static String b(boolean z, int i, e eVar) {
        byte[] bArr;
        byte[] r;
        JSONObject jSONObject = new JSONObject();
        c(jSONObject, z, i, eVar);
        try {
            bArr = jSONObject.toString().getBytes();
        } catch (ConcurrentModificationException unused) {
            bArr = null;
        }
        if (bArr == null || (r = d.a().r(bArr, com.xunmeng.pinduoduo.address.lbs.location.a.f6146a, com.xunmeng.pinduoduo.address.lbs.location.a.f6146a)) == null) {
            return null;
        }
        String encodeToString = Base64.encodeToString(r, 0);
        if (TextUtils.isEmpty(encodeToString)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Qh", "0");
            return null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071QF\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(bArr.length), Integer.valueOf(r.length), Integer.valueOf(l.m(encodeToString)));
        return encodeToString;
    }

    public static void a(Location location, String str, e eVar) {
        int i;
        if (AbTest.instance().isFlowControl("ab_location_report_cache_5780", true) && location == null) {
            location = com.xunmeng.pinduoduo.secure.a.a().e();
            i = 0;
        } else {
            i = 1;
        }
        if (location == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071PF", "0");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("is_realtime", i);
            jSONObject2.put("longitude", location.getLongitude());
            jSONObject2.put("latitude", location.getLatitude());
            jSONObject2.put("horizontal_accuracy", location.getAccuracy());
            if (Build.VERSION.SDK_INT >= 26) {
                jSONObject2.put("vertical_accuracy", location.getVerticalAccuracyMeters());
            }
            jSONObject2.put("altitude", location.getAltitude());
            jSONObject2.put("speed", location.getSpeed());
            jSONObject2.put("provider", location.getProvider());
            jSONObject2.put(BaseFragment.EXTRA_KEY_SCENE, str);
            c(jSONObject2, true, CommandConfig.VIDEO_DUMP, eVar);
            jSONObject.put("location", jSONObject2);
        } catch (JSONException unused) {
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Q7", "0");
        try {
            com.xunmeng.pinduoduo.i.a.d(10, jSONObject);
        } catch (ConcurrentModificationException unused2) {
        }
    }

    private static void c(JSONObject jSONObject, boolean z, int i, e eVar) {
        try {
            JSONArray g = eVar.g(i);
            jSONObject.put("wifi_list", g);
            if (g.length() > 0 && !z) {
                return;
            }
            jSONObject.put("cell_info_list", eVar.i());
        } catch (JSONException unused) {
        }
    }
}
