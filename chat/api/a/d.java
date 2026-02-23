package com.xunmeng.pinduoduo.chat.api.a;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.support.v4.app.Fragment;
import android.util.Log;
import com.aimi.android.common.stat.EventStat;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f8951a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final d f8952a = new d();
    }

    public void c(Fragment fragment) {
        if (com.android.efix.d.c(new Object[]{fragment}, this, f8951a, false, 4853).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_sn", "10051");
        l.I(hashMap, "page_el_sn", "99495");
        EventTrackSafetyUtils.trackEvent(fragment, EventStat.Event.CHAT_LIST_FRIENDS_IMPR, hashMap);
    }

    public void d(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f8951a, false, 4854).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_sn", "10051");
        l.I(hashMap, "page_el_sn", "99494");
        EventTrackSafetyUtils.trackEvent(context, EventStat.Event.CHAT_LIST_FRIENDS_CLK, hashMap);
    }

    public void e(Fragment fragment) {
        if (com.android.efix.d.c(new Object[]{fragment}, this, f8951a, false, 4855).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_sn", "10051");
        l.I(hashMap, "page_el_sn", "99493");
        EventTrackSafetyUtils.trackEvent(fragment, EventStat.Event.CHAT_LIST_FRIENDS_IMPR, hashMap);
    }

    public void f(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f8951a, false, 4856).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_sn", "10051");
        l.I(hashMap, "page_el_sn", "99492");
        EventTrackSafetyUtils.trackEvent(context, EventStat.Event.CHAT_LIST_FRIENDS_CLK, hashMap);
    }

    public void g(Context context, String str) {
        if (com.android.efix.d.c(new Object[]{context, str}, this, f8951a, false, 4857).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_sn", "10041");
        l.I(hashMap, "page_el_sn", "99256");
        l.I(hashMap, "mall_id", str);
        EventTrackSafetyUtils.trackEvent(context, EventStat.Event.CHAT_DETAIL_FRIEND_CLK, hashMap);
    }

    public void h(Exception exc) {
        if (com.android.efix.d.c(new Object[]{exc}, this, f8951a, false, 4858).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "exception_name", exc.getClass().getName());
        l.I(hashMap, "exception_message", Log.getStackTraceString(exc));
        l.I(hashMap, "user_id", com.aimi.android.common.auth.b.g());
        if (exc instanceof SQLiteException) {
            EventTrackSafetyUtils.trackError(NewBaseApplication.getContext(), 10069, hashMap);
        } else {
            EventTrackSafetyUtils.trackError(NewBaseApplication.getContext(), 10097, hashMap);
        }
    }

    public void i(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f8951a, false, 4859).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "error_message", str);
        l.I(hashMap, "user_id", com.aimi.android.common.auth.b.g());
        EventTrackSafetyUtils.trackError(NewBaseApplication.getContext(), 10079, hashMap);
    }

    public void j(Exception exc) {
        if (com.android.efix.d.c(new Object[]{exc}, this, f8951a, false, 4860).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "exception_name", exc.getClass().getName());
        l.I(hashMap, "exception_message", Log.getStackTraceString(exc));
        l.I(hashMap, "user_id", com.aimi.android.common.auth.b.g());
        EventTrackSafetyUtils.trackError(NewBaseApplication.getContext(), 10078, hashMap);
    }

    public void k(Exception exc) {
        if (com.android.efix.d.c(new Object[]{exc}, this, f8951a, false, 4861).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "exception_name", exc.getClass().getName());
        l.I(hashMap, "exception_message", Log.getStackTraceString(exc));
        l.I(hashMap, "user_id", com.aimi.android.common.auth.b.g());
        EventTrackSafetyUtils.trackError(NewBaseApplication.getContext(), 10076, hashMap);
    }

    public void l(Context context, String str) {
        if (com.android.efix.d.c(new Object[]{context, str}, this, f8951a, false, 4864).f1422a) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_sn", "10041");
        l.I(hashMap, "page_el_sn", "99074");
        l.I(hashMap, "order_sn", str);
        EventTrackSafetyUtils.trackEvent(context, EventStat.Event.CHAT_DETAIL_FRIEND_CLK, hashMap);
    }

    private d() {
    }

    public static final d b() {
        return a.f8952a;
    }
}
