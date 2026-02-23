package com.xunmeng.pinduoduo.power_monitor.frame;

import android.os.Build;
import android.text.TextUtils;
import com.aimi.android.common.util.n;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.ErrorReportParams;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.power_monitor.data.g;
import com.xunmeng.pinduoduo.power_monitor.data.l;
import com.xunmeng.pinduoduo.power_monitor.frame.PowerContribution;
import com.xunmeng.pinduoduo.power_monitor.frame.PowerFrameExtraInfo;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d {
    public static void a(l lVar) {
        Logger.logI("PDD.PowerFrameReport", "storePowerFrameList powerStack == " + lVar, "0");
        if (lVar != null && lVar.j != null) {
            e.a(lVar.j, lVar);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Ab", "0");
        }
    }

    public static void b() {
        List<PowerFrame> g = e.g();
        if (g.isEmpty()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Ac", "0");
            return;
        }
        PowerFrameExtraInfo c = c();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eventType", "POWER");
            jSONObject.put("msg", com.pushsdk.a.d);
            jSONObject.put("traceId", com.xunmeng.pinduoduo.power_monitor.utils.c.l());
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject(JSONFormatUtils.toJson(c));
            JSONArray jSONArray = new JSONArray(JSONFormatUtils.toJson(g));
            jSONObject2.put("extraInfo", jSONObject3);
            jSONObject2.put("attributions", jSONArray);
            jSONObject.put("payload", jSONObject2.toString());
            Logger.logI("PDD.PowerFrameReport", "jsonObject: " + jSONObject.toString(), "0");
            if (com.xunmeng.pinduoduo.power.base.a.b.B()) {
                PowerHttpCall.httpCallByRequestBodyString(d(), jSONObject.toString());
            }
            if (com.xunmeng.pinduoduo.power.base.a.b.G()) {
                g(g, jSONArray);
                if (com.xunmeng.pinduoduo.power.base.a.b.I()) {
                    h(g, jSONArray, jSONObject);
                }
            } else {
                f(jSONArray);
            }
            e.h();
        } catch (Exception e) {
            Logger.logE("PDD.PowerFrameReport", "json exception: " + e, "0");
        }
    }

    public static PowerFrameExtraInfo c() {
        String str;
        PowerFrameExtraInfo.a aVar = new PowerFrameExtraInfo.a();
        PowerFrameExtraInfo.a N = aVar.E(5).D("POWER").H(com.aimi.android.common.build.a.h).L(com.xunmeng.pinduoduo.basekit.commonutil.b.b(com.xunmeng.pinduoduo.apm.common.utils.b.i(NewBaseApplication.getContext()))).F(com.xunmeng.pinduoduo.basekit.a.b.b().c()).G(com.aimi.android.common.auth.b.g()).J(com.xunmeng.pinduoduo.power_monitor.utils.c.n()).M(com.xunmeng.pinduoduo.basekit.a.b.b().e()).I(com.aimi.android.common.build.a.o).N(String.valueOf(Build.VERSION.SDK_INT));
        if (n.j()) {
            str = "64";
        } else {
            str = "32";
        }
        N.U(str).V(com.xunmeng.pinduoduo.power_monitor.utils.c.o()).P(Build.BRAND).R(Build.MODEL).Q(Build.MANUFACTURER).O("Android").T(com.xunmeng.pinduoduo.power_monitor.utils.c.p()).S(com.xunmeng.pinduoduo.power_monitor.utils.c.q()).K(com.xunmeng.pinduoduo.power_monitor.utils.c.e()).W(System.currentTimeMillis());
        return aVar.X();
    }

    public static String d() {
        Logger.logI("PDD.PowerFrameReport", "return url one: https://apm.pinduoduo.com/api/pmm/scene", "0");
        return "https://apm.pinduoduo.com/api/pmm/scene";
    }

    public static Map<String, String> e(List<PowerFrame> list) {
        HashMap hashMap = new HashMap();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            PowerFrame powerFrame = (PowerFrame) V.next();
            List<PowerContribution> list2 = powerFrame.contributions;
            try {
                hashMap.put("attr." + powerFrame.attribution, new JSONArray(JSONFormatUtils.toJson(list2)).toString());
            } catch (Exception e) {
                Logger.e("PDD.PowerFrameReport", e);
            }
        }
        return hashMap;
    }

    private static void f(JSONArray jSONArray) {
        Logger.logI("PDD.PowerFrameReport", "reportFrame2Pmm array == " + jSONArray, "0");
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "attributions", jSONArray.toString());
        ITracker.PMMReport().customReport(new c.a().l(hashMap).q(91454L).v());
    }

    private static void h(List<PowerFrame> list, JSONArray jSONArray, JSONObject jSONObject) {
        Logger.logI("PDD.PowerFrameReport", "reportFrame2PmmError jo == " + jSONObject + ", ja == " + jSONArray, "0");
        boolean isEmpty = list.isEmpty();
        String str = com.pushsdk.a.d;
        if (isEmpty) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Aq", "0");
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "attributions", jSONArray.toString());
        if (com.xunmeng.pinduoduo.power.base.a.b.L()) {
            Map<String, String> e = e(list);
            if (!e.isEmpty()) {
                hashMap.putAll(e);
            }
        }
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            PowerFrame powerFrame = (PowerFrame) V.next();
            if (!powerFrame.contributions.isEmpty()) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(powerFrame.contributions);
                while (true) {
                    if (V2.hasNext()) {
                        PowerContribution powerContribution = (PowerContribution) V2.next();
                        if (!TextUtils.isEmpty(powerContribution.otherData)) {
                            str = powerContribution.otherData;
                            break;
                        }
                    }
                }
            }
        }
        PowerContribution.OtherData otherData = (PowerContribution.OtherData) JSONFormatUtils.fromJson(str, PowerContribution.OtherData.class);
        Logger.logI("PDD.PowerFrameReport", "otherData == " + otherData, "0");
        if (otherData != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "mp", otherData.mp);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "background", String.valueOf(otherData.background));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "hpNotice", String.valueOf(otherData.hpNotice));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "threshold", Float.valueOf((float) otherData.threshold));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "totalPower", Float.valueOf((float) otherData.totalPower));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "final_threshold", Long.valueOf(g.d(otherData.threshold)));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "powerLevel", Long.valueOf(otherData.powerLevel));
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, Consts.DURATION, Long.valueOf(otherData.duration));
        }
        Logger.logI("PDD.PowerFrameReport", "reportFrame2PmmError tagsMap == " + hashMap + ", longValueMap == " + hashMap3 + ", floatValueMap == " + hashMap2, "0");
        ITracker.PMMReport().errorReport(new ErrorReportParams.a().q(100423).o(10001).p("power exception item").A(hashMap).D(hashMap2).C(hashMap3).F());
    }

    private static void g(List<PowerFrame> list, JSONArray jSONArray) {
        String str;
        Iterator it;
        Map map;
        PowerContribution.OtherData otherData;
        if (com.xunmeng.pinduoduo.power.base.a.b.K()) {
            str = UUID.randomUUID().toString();
        } else {
            str = com.pushsdk.a.d;
        }
        String str2 = str;
        Logger.logI("PDD.PowerFrameReport", "reportFrame2PmmNew exceedId == " + str2, "0");
        Logger.logI("PDD.PowerFrameReport", "reportFrame2PmmNew array == " + list, "0");
        Map hashMap = new HashMap();
        if (com.xunmeng.pinduoduo.power.base.a.b.L()) {
            hashMap = e(list);
        }
        Map map2 = hashMap;
        boolean J = com.xunmeng.pinduoduo.power.base.a.b.J();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            PowerFrame powerFrame = (PowerFrame) V.next();
            if (powerFrame != null) {
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(powerFrame.contributions);
                while (V2.hasNext()) {
                    PowerContribution powerContribution = (PowerContribution) V2.next();
                    if (powerContribution != null) {
                        HashMap hashMap2 = new HashMap();
                        HashMap hashMap3 = new HashMap();
                        HashMap hashMap4 = new HashMap();
                        if (!TextUtils.isEmpty(str2)) {
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "exceedId", str2);
                        }
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "attributions", jSONArray.toString());
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "attribution", powerFrame.attribution);
                        if (!map2.isEmpty()) {
                            hashMap2.putAll(map2);
                        }
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "item", powerContribution.item);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "name", powerContribution.name);
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "power", Long.valueOf(powerContribution.power));
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "eventTime", Long.valueOf(powerContribution.eventTime));
                        if (J) {
                            try {
                                it = V;
                                map = map2;
                                try {
                                    hashMap2.put("formatEventTime", new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(powerContribution.eventTime)));
                                } catch (Exception e) {
                                    e = e;
                                    Logger.e("PDD.PowerFrameReport", e);
                                    if (!TextUtils.isEmpty(powerContribution.otherData)) {
                                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "mp", otherData.mp);
                                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "background", String.valueOf(otherData.background));
                                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap4, "threshold", Float.valueOf((float) otherData.threshold));
                                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "final_threshold", Long.valueOf(g.d(otherData.threshold)));
                                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap4, "totalPower", Float.valueOf((float) otherData.totalPower));
                                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "powerLevel", Long.valueOf(otherData.powerLevel));
                                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, Consts.DURATION, Long.valueOf(otherData.duration));
                                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "hpNotice", String.valueOf(otherData.hpNotice));
                                    }
                                    Logger.logI("PDD.PowerFrameReport", "reportFrame2PmmNew tagsMap == " + hashMap2 + ", longValueMap == " + hashMap3 + ", floatValueMap == " + hashMap4, "0");
                                    ITracker.PMMReport().customReport(new c.a().l(hashMap2).o(hashMap3).p(hashMap4).q(91454L).v());
                                    V = it;
                                    map2 = map;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                it = V;
                                map = map2;
                            }
                        } else {
                            it = V;
                            map = map2;
                        }
                        if (!TextUtils.isEmpty(powerContribution.otherData) && (otherData = (PowerContribution.OtherData) JSONFormatUtils.fromJson(powerContribution.otherData, PowerContribution.OtherData.class)) != null) {
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "mp", otherData.mp);
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "background", String.valueOf(otherData.background));
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap4, "threshold", Float.valueOf((float) otherData.threshold));
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "final_threshold", Long.valueOf(g.d(otherData.threshold)));
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap4, "totalPower", Float.valueOf((float) otherData.totalPower));
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, "powerLevel", Long.valueOf(otherData.powerLevel));
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap3, Consts.DURATION, Long.valueOf(otherData.duration));
                            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "hpNotice", String.valueOf(otherData.hpNotice));
                        }
                        Logger.logI("PDD.PowerFrameReport", "reportFrame2PmmNew tagsMap == " + hashMap2 + ", longValueMap == " + hashMap3 + ", floatValueMap == " + hashMap4, "0");
                        ITracker.PMMReport().customReport(new c.a().l(hashMap2).o(hashMap3).p(hashMap4).q(91454L).v());
                        V = it;
                        map2 = map;
                    }
                }
            }
        }
    }
}
