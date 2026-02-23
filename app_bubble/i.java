package com.xunmeng.pinduoduo.app_bubble;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventStat;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i {
    public static Class a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return MultiUserBubbleData.class;
            }
            return TitanRichTextBubbleData.class;
        }
        return TitanPlainBubbleData.class;
    }

    public static List<l> b(String str, h hVar) {
        JSONObject jSONObject;
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception e) {
            PLog.e("BubbleUtil", e);
        }
        if (!TextUtils.equals(jSONObject.optString("p"), hVar.b)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u0007200", "0");
            return null;
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("m");
        if (optJSONArray != null && optJSONArray.length() > 0) {
            int length = optJSONArray.length();
            ArrayList arrayList = new ArrayList(length);
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    int optInt = optJSONObject.optInt("type", -1);
                    if (!hVar.h(optInt)) {
                        PLog.logI("BubbleUtil", "bubble type not supported: " + optInt, "0");
                    } else {
                        l i2 = i(optJSONObject, optInt);
                        if (i2 != null) {
                            arrayList.add(i2);
                        }
                    }
                }
            }
            return arrayList;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000720q", "0");
        return null;
    }

    public static void d(h hVar, boolean z) {
        String str;
        if (TextUtils.isEmpty(hVar.b)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000720u", "0");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("page_sn", hVar.b);
            if (z) {
                str = "IN";
            } else {
                str = "OUT";
            }
            jSONObject.put("page_action", str);
            Map<String, String> f = hVar.f();
            if (f != null) {
                jSONObject.put("ext", new JSONObject(f));
            }
        } catch (JSONException e) {
            PLog.e("BubbleUtil", e);
        } catch (Exception e2) {
            PLog.e("BubbleUtil", e2);
        }
        PLog.logI("BubbleUtil", "notifyVisiblePage page_sn=" + hVar.b + " enter=" + z, "0");
        StringBuilder sb = new StringBuilder();
        sb.append(com.xunmeng.pinduoduo.aj.b.a(hVar.e));
        sb.append("/api/luther/user/status/update");
        HttpCall.get().method("POST").url(sb.toString()).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.app_bubble.i.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: a */
            public void onResponseSuccess(int i, String str2) {
                if (str2 == null) {
                    str2 = com.pushsdk.a.d;
                }
                PLog.logI("BubbleUtil", str2, "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                PLog.e("BubbleUtil", exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                String str2;
                super.onResponseError(i, httpError);
                if (("code=" + i + " httpError=" + httpError) != null) {
                    str2 = httpError.toString();
                } else {
                    str2 = "null";
                }
                PLog.logE("BubbleUtil", str2, "0");
            }
        }).build().execute();
    }

    public static void g(h hVar, String str, String str2) {
        HashMap hashMap = new HashMap(3);
        if (hVar != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_sn", hVar.b);
        }
        if (str != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "p_goods_id", str);
        }
        if (str2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "b_goods_id", str2);
        }
        h(100, "Goods id inconsistent.", hashMap);
    }

    public static void h(int i, String str, Map<String, String> map) {
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().o(i).q(30004).p(str).B(map).i(NewBaseApplication.getContext()).F());
    }

    public static List<l> c(String str) {
        l i;
        try {
            JSONArray c = com.xunmeng.pinduoduo.aop_defensor.k.c(str);
            if (c.length() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < c.length(); i2++) {
                    JSONObject optJSONObject = c.optJSONObject(i2);
                    if (optJSONObject != null && (i = i(optJSONObject, optJSONObject.optInt("type", -1))) != null) {
                        arrayList.add(i);
                    }
                }
                return arrayList;
            }
            return null;
        } catch (JSONException e) {
            Logger.e("BubbleUtil", e);
            return null;
        }
    }

    public static Map<String, String> e(u uVar) {
        JsonElement statData = uVar.getStatData();
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", "570743");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "bubble_type", uVar.getBubbleType() + com.pushsdk.a.d);
        if (statData != null && statData.isJsonObject()) {
            try {
                HashMap<String, String> json2Map = JSONFormatUtils.json2Map(com.xunmeng.pinduoduo.aop_defensor.k.a(statData.toString()));
                if (json2Map != null) {
                    hashMap.putAll(json2Map);
                }
            } catch (JSONException e) {
                PLog.e("BubbleUtil", e);
            }
            return hashMap;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u000720Y", "0");
        return hashMap;
    }

    public static void f(Context context, u uVar) {
        Map<String, String> e;
        if (uVar.shouldStatExposure() && (e = e(uVar)) != null) {
            EventTrackSafetyUtils.trackEvent(context, EventStat.Event.GENERAL_IMPR, e);
        }
    }

    private static l i(JSONObject jSONObject, int i) {
        Class a2 = a(i);
        if (a2 == null) {
            PLog.logE("BubbleUtil", "bubbleClass is null for type " + i, "0");
            return null;
        }
        Object fromJson = JSONFormatUtils.fromJson(jSONObject, a2);
        if (fromJson == null || !(fromJson instanceof l)) {
            return null;
        }
        return (l) fromJson;
    }
}
