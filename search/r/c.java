package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.util.Log;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_search_common.hot.HotQueryEntity;
import com.xunmeng.pinduoduo.app_search_common.hot.KnowHotQueryEntity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.entity.SearchResponse;
import com.xunmeng.pinduoduo.search.fragment.SearchInputFragment;
import com.xunmeng.pinduoduo.search.search_mall.j;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20370a;

    public static Map<String, String> b(Fragment fragment, String str, String str2, String str3, String str4, String str5, JsonElement jsonElement) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fragment, str, str2, str3, str4, str5, jsonElement}, null, f20370a, true, 11713);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return y(fragment, "99884", "keyboard_search", str, str2, str3, str4, null, str5, jsonElement);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0064, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r15, "HOT_SORT") == false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map<java.lang.String, java.lang.String> e(com.xunmeng.pinduoduo.base.fragment.BaseFragment r14, java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.String r18, java.util.Map<java.lang.String, java.lang.String> r19, java.lang.String r20, java.lang.String r21, com.google.gson.JsonElement r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.r.c.e(com.xunmeng.pinduoduo.base.fragment.BaseFragment, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.util.Map, java.lang.String, java.lang.String, com.google.gson.JsonElement, java.lang.String):java.util.Map");
    }

    public static void g(Context context, com.xunmeng.pinduoduo.search.search_mall.j jVar, Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{context, jVar, map}, null, f20370a, true, 11724).f1422a) {
            return;
        }
        try {
            EventTrackSafetyUtils.with(context).op(EventStat.Op.EVENT).subOp("search").appendTrans("p_search", jVar.f()).append("req_params", (Object) new JSONObject(map)).pddId().track();
        } catch (Exception e) {
            PLog.logE("Pdd.SearchTracker", Log.getStackTraceString(e), "0");
        }
    }

    public static void h(Fragment fragment, String str, String str2, com.xunmeng.pinduoduo.search.b.c cVar) {
        if (com.android.efix.d.c(new Object[]{fragment, str, str2, cVar}, null, f20370a, true, 11727).f1422a) {
            return;
        }
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap("main", "corrected_query");
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_el_sn", "99877");
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "target_query", str2);
        if (cVar != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "q_opt", String.valueOf(cVar.g()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "qc_level", String.valueOf(cVar.f()));
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "qc_query", cVar.j());
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "qc_type", String.valueOf(cVar.d()));
        }
        EventTrackSafetyUtils.trackEvent(fragment, EventStat.Event.SEARCH_CORRECTED_QUERY_CLICK, pageMap);
    }

    public static void i(Fragment fragment, String str) {
        if (com.android.efix.d.c(new Object[]{fragment, str}, null, f20370a, true, 11731).f1422a) {
            return;
        }
        EventTrackSafetyUtils.with(fragment).click().pageElSn(367081).append("target_query", str).track();
    }

    public static Map<String, String> j(BaseFragment baseFragment, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{baseFragment, str}, null, f20370a, true, 11733);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return af.f(baseFragment).click().pageSection("history_query_list").pageElSn(403045).append("target_query", str).track();
    }

    public static void k(Map<String, String> map, String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{map, str, str2}, null, f20370a, true, 11736).f1422a && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str) && map != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, str, str2);
        }
    }

    public static void l(Context context, j.a aVar, int i) {
        String str;
        int i2;
        if (com.android.efix.d.c(new Object[]{context, aVar, new Integer(i)}, null, f20370a, true, 11738).f1422a || aVar == null) {
            return;
        }
        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(context).impr().pageElSn(373286).appendSafely("p_search", (Object) aVar.o()).appendSafely("mall_id", aVar.e()).append("mall_idx", i);
        if (aVar.u()) {
            str = "1";
        } else {
            str = "0";
        }
        append.append("mallname_overlength", str).appendSafely("mall_type", aVar.j()).track();
        com.xunmeng.pinduoduo.search.search_mall.c k = aVar.k();
        if (k != null) {
            EventTrackSafetyUtils.Builder impr = EventTrackSafetyUtils.with(context).impr();
            if (k.a() == 0) {
                i2 = 2948651;
            } else {
                i2 = 4368737;
            }
            impr.pageElSn(i2).appendSafely("mall_id", aVar.e()).append("mall_idx", i).appendSafely("mall_type", aVar.j()).appendSafely("board_id", k.h()).appendTrans("track_data", k.b()).track();
        }
        com.xunmeng.pinduoduo.search.search_mall.k r = aVar.r();
        if (r != null) {
            EventTrackSafetyUtils.with(context).impr().pageElSn(4655369).appendSafely("mall_id", aVar.e()).append("mall_idx", i).appendTrans("track_data", r.b()).track();
        }
    }

    public static void m(Context context, ForwardProps forwardProps) {
        JSONObject jSONObject = null;
        if (!com.android.efix.d.c(new Object[]{context, forwardProps}, null, f20370a, true, 11745).f1422a && context != null && forwardProps != null) {
            String props = forwardProps.getProps();
            if (!TextUtils.isEmpty(props)) {
                try {
                    jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(props);
                } catch (JSONException e) {
                    PLog.logE("Pdd.SearchTracker", e.getMessage(), "0");
                }
                if (jSONObject != null) {
                    String optString = jSONObject.optString("channel");
                    if (!TextUtils.isEmpty(optString)) {
                        EventTrackSafetyUtils.with(context).op(EventStat.Op.EVENT).subOp("jump").pddId().append("channel", optString).track();
                    }
                }
            }
        }
    }

    public static String n(List<String> list) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, null, f20370a, true, 11753);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                sb.append("{");
                sb.append("\"query\":");
                sb.append("\"");
                sb.append((String) V.next());
                sb.append("\",");
                sb.append("\"idx\":");
                sb.append(i);
                sb.append("}");
                if (i != com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1) {
                    sb.append(",");
                }
                i++;
            }
            sb.append("]");
            return sb.toString();
        }
        return com.pushsdk.a.d;
    }

    public static void o(BaseFragment baseFragment, int i, String str, int i2, com.xunmeng.pinduoduo.app_search_common.history.internal.a aVar, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{baseFragment, new Integer(i), str, new Integer(i2), aVar, str2, str3, str4}, null, f20370a, true, 11756).f1422a || aVar == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int min = Math.min(aVar.getCount(), i2);
        for (int i3 = 0; i3 < min; i3++) {
            arrayList.add(aVar.getItem(i3));
        }
        z(baseFragment, i, str, arrayList, str2, str3, str4);
    }

    public static EventTrackSafetyUtils.Builder p(BaseFragment baseFragment, int i, HotQueryEntity hotQueryEntity, String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{baseFragment, new Integer(i), hotQueryEntity, str}, null, f20370a, true, 11761);
        if (c.f1422a) {
            return (EventTrackSafetyUtils.Builder) c.b;
        }
        EventTrackSafetyUtils.Builder click = af.f(baseFragment).pageElSn(615206).idx(i).append("entrance_name", hotQueryEntity.getQuery()).append("entrance_type", com.xunmeng.pinduoduo.search.i.c.a(hotQueryEntity)).appendSafely("q_search", (Object) hotQueryEntity.getQ_search()).appendSafely("req_id", str).click();
        if (hotQueryEntity instanceof KnowHotQueryEntity) {
            click.appendTrans("p_rec", ((KnowHotQueryEntity) hotQueryEntity).getPrec());
        }
        click.track();
        return click;
    }

    public static void q(BaseFragment baseFragment, int i, com.xunmeng.pinduoduo.search.i.a aVar, String str, MainSearchViewModel mainSearchViewModel) {
        if (!com.android.efix.d.c(new Object[]{baseFragment, new Integer(i), aVar, str, mainSearchViewModel}, null, f20370a, true, 11765).f1422a && baseFragment != null && aVar != null && aVar.getCount() > 0 && i > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            int min = Math.min(aVar.getCount(), i);
            for (int i2 = 0; i2 < min; i2++) {
                HotQueryEntity item = aVar.getItem(i2);
                if (item != null) {
                    sb.append("{");
                    sb.append("\"query\":");
                    sb.append("\"");
                    sb.append(item.getQuery());
                    sb.append("\",");
                    sb.append("\"type\":\"");
                    sb.append(com.xunmeng.pinduoduo.search.i.c.a(item));
                    sb.append("\"");
                    sb.append("}");
                    if (i2 != min - 1) {
                        sb.append(",");
                    }
                }
            }
            sb.append("]");
            EventTrackSafetyUtils.Builder impr = af.f(baseFragment).pageElSn(615195).append("entrance_name_list", sb.toString()).append("search_type", str).appendSafely("req_id", mainSearchViewModel.C().c()).appendSafely("q_search", mainSearchViewModel.C().f()).impr();
            HotQueryEntity item2 = aVar.getItem(0);
            if (item2 instanceof KnowHotQueryEntity) {
                impr.appendTrans("p_rec", ((KnowHotQueryEntity) item2).getPrec());
            }
            com.xunmeng.pinduoduo.search.s.x.d(impr, mainSearchViewModel.K(), 615195);
            impr.track();
        }
    }

    public static void r(BaseFragment baseFragment, boolean z) {
        String str;
        if (com.android.efix.d.c(new Object[]{baseFragment, new Byte(z ? (byte) 1 : (byte) 0)}, null, f20370a, true, 11773).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_section", "history_query_list");
        if (z) {
            str = "0";
        } else {
            str = "1";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_selected", str);
        af.c(baseFragment, 604579, hashMap);
    }

    public static void s(BaseFragment baseFragment, boolean z, String str) {
        String str2;
        if (com.android.efix.d.c(new Object[]{baseFragment, new Byte(z ? (byte) 1 : (byte) 0), str}, null, f20370a, true, 11775).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_section", "history_query_list");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "search_type", str);
        if (z) {
            str2 = "0";
        } else {
            str2 = "1";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "is_selected", str2);
        af.e(baseFragment, 604579, hashMap);
    }

    public static void t(BaseFragment baseFragment, String str) {
        if (com.android.efix.d.c(new Object[]{baseFragment, str}, null, f20370a, true, 11778).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_section", "history_query_list");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "search_type", str);
        af.c(baseFragment, 604565, hashMap);
    }

    public static void u(BaseFragment baseFragment, String str) {
        if (com.android.efix.d.c(new Object[]{baseFragment, str}, null, f20370a, true, 11779).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_section", "history_query_list");
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "search_type", str);
        af.e(baseFragment, 604565, hashMap);
    }

    public static void v(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, null, f20370a, true, 11780).f1422a) {
            return;
        }
        EventTrackSafetyUtils.with(context).pageElSn(294115).impr().track();
    }

    public static String w(Map<String, String> map, com.xunmeng.pinduoduo.search.entity.r rVar) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{map, rVar}, null, f20370a, true, 11781);
        if (c.f1422a) {
            return (String) c.b;
        }
        StringBuilder sb = new StringBuilder();
        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "refer_page_id");
        if (!TextUtils.isEmpty(str)) {
            sb.append("refer_page_id,");
            sb.append(str);
            sb.append(";");
        }
        if (rVar.K() >= 0) {
            sb.append("refer_search_met_pos,");
            sb.append(rVar.K());
        }
        String sb2 = sb.toString();
        if (!TextUtils.isEmpty(sb2) && sb2.endsWith(";")) {
            return com.xunmeng.pinduoduo.aop_defensor.i.b(sb2, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(sb2) - 1);
        }
        return sb2;
    }

    public static Map<String, String> x(Context context, int i, boolean z, String str, String str2) {
        String str3;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, new Integer(i), new Byte(z ? (byte) 1 : (byte) 0), str, str2}, null, f20370a, true, 11782);
        if (c.f1422a) {
            return (Map) c.b;
        }
        EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(context).pageElSn(951301).append("back_type", i);
        if (z) {
            str3 = "1";
        } else {
            str3 = "0";
        }
        return append.append("is_waiting", str3).append("target_page_name", str).append("target_page_sn", str2).click().track();
    }

    private static void z(BaseFragment baseFragment, int i, String str, List<String> list, String str2, String str3, String str4) {
        if (com.android.efix.d.c(new Object[]{baseFragment, new Integer(i), str, list, str2, str3, str4}, null, f20370a, true, 11750).f1422a) {
            return;
        }
        EventTrackSafetyUtils.Builder impr = af.f(baseFragment).pageElSn(i).pageSection(str).append("query_list", n(list)).append("search_type", str2).append("his_source", str3).impr();
        com.xunmeng.pinduoduo.search.s.x.d(impr, str4, i);
        impr.track();
    }

    public static Map<String, String> c(Fragment fragment, String str, String str2, String str3, String str4, String str5, String str6, JsonElement jsonElement) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fragment, str, str2, str3, str4, str5, str6, jsonElement}, null, f20370a, true, 11714);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return y(fragment, "99885", "search", str, str2, str3, str4, str5, str6, jsonElement);
    }

    public static Map<String, String> d(BaseFragment baseFragment, String str, String str2, String str3, String str4, Map<String, String> map, String str5, JsonElement jsonElement) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{baseFragment, str, str2, str3, str4, map, str5, jsonElement}, null, f20370a, true, 11715);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return e(baseFragment, str, str2, str3, str4, map, str5, null, null, null);
    }

    public static void f(Context context, SearchResponse searchResponse, boolean z, Map<String, String> map, Map<String, String> map2) {
        if (com.android.efix.d.c(new Object[]{context, searchResponse, new Byte(z ? (byte) 1 : (byte) 0), map, map2}, null, f20370a, true, 11720).f1422a) {
            return;
        }
        try {
            long parseStartTime = searchResponse.getParseStartTime() - searchResponse.getRequestStartTime();
            long parseEndTime = searchResponse.getParseEndTime() - searchResponse.getParseStartTime();
            EventTrackSafetyUtils.Builder subOp = EventTrackSafetyUtils.with(context).op(EventStat.Op.EVENT).subOp("search");
            subOp.appendTrans("p_search", searchResponse.getP_search()).append("req_params", (Object) new JSONObject(map)).append("new_ret_page_mark", z).pddId();
            if (map2 != null && map2.containsKey("yak-timeinfo")) {
                subOp.append("yak-timeinfo", (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map2, "yak-timeinfo"));
            }
            if (parseStartTime > 0 && parseEndTime > 0) {
                subOp.append("req_t", String.valueOf(parseStartTime));
                subOp.append("par_t", String.valueOf(parseEndTime));
            }
            subOp.track();
        } catch (Exception e) {
            PLog.logE("Pdd.SearchTracker", Log.getStackTraceString(e), "0");
        }
    }

    private static Map<String, String> y(Fragment fragment, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, JsonElement jsonElement) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fragment, str, str2, str3, str4, str5, str6, str7, str8, jsonElement}, null, f20370a, true, 11712);
        if (c.f1422a) {
            return (Map) c.b;
        }
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap("main", str2);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_el_sn", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "bottom_word", str6);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "target_query", str3);
        if (!TextUtils.isEmpty(str7)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "search_type", str7);
        }
        if (jsonElement != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "q_search", jsonElement.toString());
        }
        if (!TextUtils.isEmpty(str5)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "paste_word", str5);
        }
        if (!TextUtils.isEmpty(str8)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "req_id", str8);
        }
        if (!TextUtils.isEmpty(str3)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "query", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "search_met", str4);
        }
        if (fragment instanceof SearchInputFragment) {
            af.f((SearchInputFragment) fragment).append(pageMap).click().track();
        } else {
            EventTrackSafetyUtils.trackEvent(fragment, EventStat.Event.SEARCH_CLICK_QUERY, pageMap);
        }
        return pageMap;
    }
}
