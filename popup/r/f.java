package com.xunmeng.pinduoduo.popup.r;

import android.app.Activity;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.entity.PageStack;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.popup.template.app.activity.ActivityPopupDataEntity;
import com.xunmeng.pinduoduo.util.ac;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {
    private static float l = 0.0f;
    private static float m = 1.0f;
    private static float n = 2.0f;
    private static float o = 3.0f;
    private static float p = 4.0f;
    private static float q = 5.0f;
    private static float r = 6.0f;
    private static float s = 7.0f;
    private static float t = 8.0f;
    private static float u = 9.0f;

    public static void a(com.xunmeng.pinduoduo.popup.network.b bVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074uw\u0005\u0007%s", "0", bVar.u());
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        l.I(hashMap2, "type", Float.valueOf(r));
        l.I(hashMap, "page_sn", bVar.u());
        l.I(hashMap, "launch_type", String.valueOf(bVar.s()));
        l.I(hashMap3, "tag_page_sn", bVar.u());
        l.I(hashMap3, "tag_type", "6");
        v(hashMap3, hashMap, hashMap2);
    }

    public static void b(PopupEntity popupEntity) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074uR\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), popupEntity.getPopupName());
        try {
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            int a2 = j.d().a();
            String pageSn = popupEntity.getPageSn();
            hashMap.put("page_sn", pageSn);
            hashMap.put("rid", popupEntity.getRequestId());
            hashMap.put("launch_type", a2 + com.pushsdk.a.d);
            hashMap2.put("count", Float.valueOf(1.0f));
            hashMap.put("popups", popupEntity.getReadableKey());
            hashMap2.put("type", Float.valueOf(l));
            hashMap2.put("request_cost", Float.valueOf((float) popupEntity.getRequestTime()));
            w(popupEntity, pageSn, hashMap, hashMap2);
        } catch (Throwable th) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00074v3\u0005\u0007%s", "0", Log.getStackTraceString(th));
        }
    }

    public static void c(com.xunmeng.pinduoduo.popup.base.c cVar) {
        d(cVar, 0);
    }

    public static void e(PopupEntity popupEntity, String str) {
        PageStack pageStack;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074vA\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), str, popupEntity.getPopupName());
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "type", Float.valueOf(n));
        l.I(hashMap, "msg", str);
        l.I(hashMap, "page_sn", popupEntity.getPageSn());
        l.I(hashMap2, "request_cost", Float.valueOf((float) popupEntity.getRequestTime()));
        com.xunmeng.pinduoduo.popup.p.a.b d = popupEntity.getPopupSession().b().d("PAGE_VISIBLE");
        if (d != null) {
            l.I(hashMap2, "page_visible_time", Float.valueOf((float) (System.currentTimeMillis() - d.a())));
        }
        Activity b = com.xunmeng.pinduoduo.aa.a.a().b();
        if ((b instanceof BaseActivity) && (pageStack = ((BaseActivity) b).getPageStack()) != null && !ac.d(pageStack.page_url)) {
            l.I(hashMap, "page_url", pageStack.page_url);
            l.I(hashMap, "page_url_path", com.xunmeng.pinduoduo.net_base.hera.a.f.a(pageStack.page_url));
        }
        if (b != null) {
            l.I(hashMap, "page_class", b.getClass().getSimpleName());
        }
        if (System.currentTimeMillis() - com.xunmeng.pinduoduo.popup.template.cipher.a.LAST_CIPHER_FORWARD_TIME < 2000) {
            l.I(hashMap, "cipher_jump", "1");
            l.I(hashMap, "cipher_land_page", com.xunmeng.pinduoduo.popup.template.cipher.a.LAST_CIPHER_LAND_PAGE);
        } else {
            l.I(hashMap, "cipher_jump", "0");
        }
        w(popupEntity, popupEntity.getPageSn(), hashMap, hashMap2);
    }

    public static void f(PopupEntity popupEntity, String str) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074vI\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), str, popupEntity.getPopupName());
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "type", Float.valueOf(t));
        l.I(hashMap, Consts.ERROR_MSG, str);
        l.I(hashMap, "page_sn", popupEntity.getPageSn());
        w(popupEntity, popupEntity.getPageSn(), hashMap, hashMap2);
    }

    public static void g(PopupEntity popupEntity) {
        h(popupEntity, 0);
    }

    public static void h(PopupEntity popupEntity, int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074w6\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), popupEntity.getPopupName(), Long.valueOf(popupEntity.getLoadTime()), Integer.valueOf(i));
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "type", Float.valueOf(o));
        l.I(hashMap, "page_sn", popupEntity.getPageSn());
        l.I(hashMap, "sub_type", String.valueOf(i));
        l.I(hashMap2, "impr_time", Float.valueOf((float) popupEntity.getLoadTime()));
        w(popupEntity, popupEntity.getPageSn(), hashMap, hashMap2);
    }

    public static void i(PopupEntity popupEntity, int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074wc\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), popupEntity.getReadableKey(), Integer.valueOf(i));
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "type", Float.valueOf(q));
        l.I(hashMap, "page_sn", popupEntity.getPageSn());
        l.I(hashMap2, "dismiss_time", Float.valueOf((float) popupEntity.getCloseImprDuration()));
        l.I(hashMap2, "dismiss_type", Float.valueOf(i));
        w(popupEntity, popupEntity.getPageSn(), hashMap, hashMap2);
    }

    public static void j(PopupEntity popupEntity, ForwardModel forwardModel) {
        Object[] objArr = {popupEntity.getPageSn(), popupEntity, forwardModel};
        String str = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074wz\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", objArr);
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "type", Float.valueOf(s));
        l.I(hashMap2, "dismiss_time", Float.valueOf((float) popupEntity.getConfirmImprDuration()));
        l.I(hashMap, "page_sn", popupEntity.getPageSn());
        if (forwardModel != null) {
            str = forwardModel.getUrl();
        }
        l.I(hashMap, "landing_url", str);
        w(popupEntity, popupEntity.getPageSn(), hashMap, hashMap2);
    }

    public static void k(PopupEntity popupEntity, int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074wJ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), popupEntity.getPopupName(), Integer.valueOf(i), Long.valueOf(popupEntity.getLandPageLoadTime()));
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "type", Float.valueOf(u));
        l.I(hashMap2, "impr_duration", Float.valueOf((float) popupEntity.getConfirmImprDuration()));
        l.I(hashMap, "page_sn", popupEntity.getPageSn());
        l.I(hashMap, "pv_type", String.valueOf(i));
        if (i == 0) {
            l.I(hashMap2, "pv_time", Float.valueOf((float) popupEntity.getLandPageLoadTime()));
        }
        w(popupEntity, popupEntity.getPageSn(), hashMap, hashMap2);
    }

    private static void v(Map<String, String> map, Map<String, String> map2, Map<String, Float> map3) {
        float f;
        String str;
        if (com.aimi.android.common.build.a.f883a) {
            return;
        }
        if (map2 == null) {
            try {
                map2 = new HashMap<>();
            } catch (Throwable th) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00074uv\u0005\u0007%s", "0", Log.getStackTraceString(th));
                return;
            }
        }
        if (map3 == null) {
            map3 = new HashMap<>();
        }
        if (NewAppConfig.e()) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        map3.put("lite", Float.valueOf(f));
        boolean containsKey = map3.containsKey("count");
        if (!containsKey && !map3.containsKey("pull_time")) {
            map3.put("pull_time", Float.valueOf(-1.0f));
        }
        if (!containsKey && !map3.containsKey("show_time")) {
            map3.put("show_time", Float.valueOf(-1.0f));
        }
        if (containsKey) {
            str = "request";
        } else {
            str = ActivityPopupDataEntity.ActivityElementConfigData.ELEMENT_POPUP;
        }
        Logger.logD("Popup.PopupCmtvMonitor", str + "[Popup.tagMap]" + map, "0");
        Logger.logD("Popup.PopupCmtvMonitor", str + "[Popup.stringMap]" + map2, "0");
        Logger.logD("Popup.PopupCmtvMonitor", str + "[Popup.floatParams]" + map3, "0");
        int e = com.xunmeng.pinduoduo.basekit.commonutil.b.e((String) l.h(map, "tag_page_sn"), 0);
        c.a p2 = new c.a().q(10019L).l(map).n(map2).p(map3);
        p2.r(e);
        ITracker.PMMReport().customReport(p2.v());
    }

    public static void d(com.xunmeng.pinduoduo.popup.base.c cVar, int i) {
        PopupEntity popupEntity = cVar.getPopupEntity();
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074v4\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", popupEntity.getPageSn(), popupEntity.getPopupName(), Integer.valueOf(i));
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        l.I(hashMap2, "type", Float.valueOf(m));
        l.I(hashMap, "page_sn", popupEntity.getPageSn());
        l.I(hashMap, "sub_type", String.valueOf(i));
        l.I(hashMap, "view_group_host", String.valueOf(cVar.getPopupTemplateHost() instanceof com.xunmeng.pinduoduo.popup.i.g));
        w(popupEntity, popupEntity.getPageSn(), hashMap, hashMap2);
    }

    private static void w(PopupEntity popupEntity, String str, Map<String, String> map, Map<String, Float> map2) {
        String str2;
        String str3;
        l.I(map, "module", popupEntity.getModuleId());
        l.I(map, "global_id", String.valueOf(popupEntity.getGlobalId()));
        l.I(map, "render_id", String.valueOf(popupEntity.getRenderId()));
        l.I(map, "template_id", popupEntity.getTemplateId());
        l.I(map, "popup_id", popupEntity.getId());
        l.I(map, "occasion", String.valueOf(popupEntity.getOccasion()));
        if (!popupEntity.isColdStart()) {
            str2 = "0";
        } else {
            str2 = "1";
        }
        l.I(map, "cold_start", str2);
        l.I(map, "new_window", String.valueOf(com.xunmeng.pinduoduo.popup.constant.a.e(popupEntity)));
        l.I(map, "new_window_type", String.valueOf(popupEntity.getFullscreenControl().getNewWindow()));
        HashMap hashMap = new HashMap();
        l.I(hashMap, "tag_page_sn", str);
        if (map2.containsKey("type")) {
            str3 = String.valueOf(((Float) l.h(map2, "type")).intValue());
        } else {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00074x7\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(popupEntity.getGlobalId()), popupEntity.getModuleId());
            str3 = "-1";
        }
        l.I(hashMap, "tag_type", str3);
        l.I(hashMap, "tag_identity", popupEntity.getPopupName());
        l.I(hashMap, "tag_popup_name", popupEntity.getPopupNameForPMM());
        l.I(hashMap, "tag_source", String.valueOf(popupEntity.getSource()));
        l.I(hashMap, "tag_render_id", String.valueOf(popupEntity.getRenderId()));
        l.I(hashMap, "tag_occasion", String.valueOf(popupEntity.getOccasion()));
        l.I(hashMap, "tag_display_type", String.valueOf(popupEntity.getDisplayType()));
        v(hashMap, map, map2);
    }
}
