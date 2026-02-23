package com.xunmeng.pinduoduo.wallet.common.error;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d {
    public static Map<String, String> a(String str, int i) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_el_sn", str);
        l.I(hashMap, Consts.ERRPR_CODE, String.valueOf(i));
        return hashMap;
    }

    public static void e(Context context, Map<String, String> map) {
        EventTrackSafetyUtils.trackEvent(context, EventWrapper.wrap(EventStat.Op.IMPR), map);
    }

    public static void f(Context context, Map<String, String> map) {
        EventTrackSafetyUtils.trackEvent(context, EventWrapper.wrap(EventStat.Op.CLICK), map);
    }

    public static void b(Map<String, String> map, int i) {
        l.I(map, "action_type_ok", String.valueOf(i));
    }

    public static void c(Map<String, String> map, int i) {
        l.I(map, "action_type_cancel", String.valueOf(i));
    }

    public static void d(Map<String, String> map, int i) {
        l.I(map, "quit_type", String.valueOf(i));
    }

    public static void g(Context context, int i, Action action, String str) {
        if (!TextUtils.isEmpty(str)) {
            Map<String, String> a2 = a(str, i);
            int type = action.getType(action.confirmAction);
            if (type != -1) {
                b(a2, type);
            }
            int type2 = action.getType(action.cancelAction);
            if (type2 != -1) {
                c(a2, type2);
            }
            e(context, a2);
        }
    }

    public static void h(Context context, String str, boolean z, int i, int i2, int i3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Map<String, String> a2 = a(str, i2);
        if (z) {
            b(a2, i3);
        } else {
            c(a2, i3);
        }
        d(a2, i);
        f(context, a2);
    }
}
