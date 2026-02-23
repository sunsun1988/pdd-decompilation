package com.xunmeng.pinduoduo.app_dynamic_view.e;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k {
    public static Map<String, String> a(Context context, JSONObject jSONObject, Map<String, Object> map, int i) {
        return h(context, jSONObject, map, i, true);
    }

    public static Map<String, String> b(Fragment fragment, JSONObject jSONObject, Map<String, Object> map, int i, boolean z) {
        return i(fragment, jSONObject, map, i, z, true);
    }

    public static Map<String, String> c(Context context, JSONObject jSONObject, Map<String, ? extends Object> map, int i) {
        return h(context, jSONObject, map, i, false);
    }

    public static Map<String, String> d(Fragment fragment, JSONObject jSONObject, Map<String, ? extends Object> map, int i) {
        return i(fragment, jSONObject, map, i, false, false);
    }

    public static Map<String, String> e(Fragment fragment, JSONObject jSONObject, Map<String, ? extends Object> map, int i, boolean z) {
        return i(fragment, jSONObject, map, i, z, false);
    }

    private static Map<String, String> h(Context context, JSONObject jSONObject, Map<String, ? extends Object> map, int i, boolean z) {
        if (context == null) {
            return null;
        }
        if (jSONObject == null && map == null) {
            return null;
        }
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(context);
        if (i != -1) {
            with.idx(i);
        }
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    with.appendSafely(next, (Object) jSONObject.optString(next, com.pushsdk.a.d));
                } catch (Exception e) {
                    Logger.logE("TrackUtils", l.s(e), "0");
                }
            }
        }
        if (map != null) {
            for (String str : map.keySet()) {
                with.appendSafely(str, l.h(map, str));
            }
        }
        if (z) {
            return with.click().track();
        }
        return with.impr().track();
    }

    private static Map<String, String> i(Fragment fragment, JSONObject jSONObject, Map<String, ? extends Object> map, int i, boolean z, boolean z2) {
        EventTrackSafetyUtils.FragmentType fragmentType;
        if (fragment == null) {
            return null;
        }
        if (jSONObject == null && map == null) {
            return null;
        }
        if (z) {
            fragmentType = EventTrackSafetyUtils.FragmentType.CURRENT;
        } else {
            fragmentType = EventTrackSafetyUtils.FragmentType.ROOT;
        }
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(fragment, fragmentType);
        if (i != -1) {
            with.idx(i);
        }
        if (jSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    with.appendSafely(next, (Object) jSONObject.optString(next, com.pushsdk.a.d));
                } catch (Exception e) {
                    Logger.logE("TrackUtils", l.s(e), "0");
                }
            }
        }
        if (map != null) {
            for (String str : map.keySet()) {
                with.appendSafely(str, l.h(map, str));
            }
        }
        if (z2) {
            return with.click().track();
        }
        return with.impr().track();
    }

    public static void f(Map<String, String> map, DynamicViewEntity dynamicViewEntity) {
        if (map != null && dynamicViewEntity != null) {
            try {
                String pageId = dynamicViewEntity.getPageId();
                String moduleSn = dynamicViewEntity.getModuleSn();
                String templateSn = dynamicViewEntity.getTemplateSn();
                if (!TextUtils.isEmpty(pageId)) {
                    map.put("refer_template_page_id", pageId);
                }
                if (!TextUtils.isEmpty(moduleSn)) {
                    map.put("refer_module_sn", moduleSn);
                }
                if (!TextUtils.isEmpty(templateSn)) {
                    map.put("refer_template_sn", templateSn);
                }
                String str = (String) l.h(map, "p_rec");
                if (!TextUtils.isEmpty(str)) {
                    map.put("refer_p_rec", str);
                }
            } catch (Exception e) {
                PLog.logE("TrackUtils", l.s(e), "0");
            }
        }
    }

    public static void g(JSONObject jSONObject, DynamicViewEntity dynamicViewEntity) {
        if (jSONObject != null && dynamicViewEntity != null) {
            try {
                String pageId = dynamicViewEntity.getPageId();
                String moduleSn = dynamicViewEntity.getModuleSn();
                String templateSn = dynamicViewEntity.getTemplateSn();
                if (!TextUtils.isEmpty(pageId)) {
                    jSONObject.put("template_page_id", pageId);
                }
                if (!TextUtils.isEmpty(moduleSn)) {
                    jSONObject.put("module_sn", moduleSn);
                }
                if (!TextUtils.isEmpty(templateSn)) {
                    jSONObject.put("template_sn", templateSn);
                }
            } catch (Exception e) {
                PLog.logE("TrackUtils", l.s(e), "0");
            }
        }
    }
}
