package com.xunmeng.pinduoduo.search.r;

import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class af {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20369a;

    public static Map<String, String> b(BaseFragment baseFragment, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{baseFragment, new Integer(i)}, null, f20369a, true, 11689);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return c(baseFragment, i, null);
    }

    public static Map<String, String> c(BaseFragment baseFragment, int i, Map<String, String> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{baseFragment, new Integer(i), map}, null, f20369a, true, 11692);
        if (c.f1422a) {
            return (Map) c.b;
        }
        if (baseFragment == null) {
            return new HashMap();
        }
        return f(baseFragment).pageElSn(i).append(map).impr().track();
    }

    public static Map<String, String> d(BaseFragment baseFragment, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{baseFragment, new Integer(i)}, null, f20369a, true, 11694);
        if (c.f1422a) {
            return (Map) c.b;
        }
        return e(baseFragment, i, null);
    }

    public static Map<String, String> e(BaseFragment baseFragment, int i, Map<String, String> map) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{baseFragment, new Integer(i), map}, null, f20369a, true, 11695);
        if (c.f1422a) {
            return (Map) c.b;
        }
        if (baseFragment == null) {
            return new HashMap();
        }
        return f(baseFragment).pageElSn(i).append(map).click().track();
    }

    public static EventTrackSafetyUtils.Builder f(BaseFragment baseFragment) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{baseFragment}, null, f20369a, true, 11697);
        if (c.f1422a) {
            return (EventTrackSafetyUtils.Builder) c.b;
        }
        return EventTrackSafetyUtils.with(baseFragment, EventTrackSafetyUtils.FragmentType.CURRENT).append(com.xunmeng.pinduoduo.app_search_common.f.c.a(baseFragment));
    }
}
