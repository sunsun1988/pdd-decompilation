package com.xunmeng.pinduoduo.social.common.util;

import android.text.TextUtils;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.tencent.mars.xlog.PLog;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class am {
    private com.xunmeng.pinduoduo.popup.template.base.a l;
    private HashMap<String, String> m = new HashMap<>();
    private EventStat.Op n;
    private boolean o;

    public static am a(com.xunmeng.pinduoduo.popup.template.base.a aVar) {
        return new am(aVar);
    }

    public am b(int i) {
        com.xunmeng.pinduoduo.aop_defensor.l.K(this.m, "page_el_sn", String.valueOf(i));
        return this;
    }

    public am c(String str, String str2) {
        com.xunmeng.pinduoduo.aop_defensor.l.K(this.m, str, str2);
        return this;
    }

    public am d(String str, Object obj) {
        com.xunmeng.pinduoduo.aop_defensor.l.K(this.m, str, String.valueOf(obj));
        return this;
    }

    public am e(String str, int i) {
        com.xunmeng.pinduoduo.aop_defensor.l.K(this.m, str, String.valueOf(i));
        return this;
    }

    public am h() {
        return j(EventStat.Op.CLICK);
    }

    public am i() {
        return j(EventStat.Op.IMPR);
    }

    public Map<String, String> k() {
        if (this.n == null && com.aimi.android.common.build.a.f883a) {
            throw new IllegalArgumentException("event track op is null");
        }
        EventWrapper wrap = EventWrapper.wrap(this.n, this.o);
        if (wrap != null) {
            com.xunmeng.pinduoduo.popup.template.base.a aVar = this.l;
            if (aVar != null) {
                aVar.trackEvent(wrap, this.m);
            } else {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000750w", "0");
            }
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000750x", "0");
        }
        return this.m;
    }

    public am(com.xunmeng.pinduoduo.popup.template.base.a aVar) {
        HashMap<String, String> a2;
        this.l = aVar;
        if ((aVar instanceof com.xunmeng.pinduoduo.social.common.interfaces.f) && (a2 = ((com.xunmeng.pinduoduo.social.common.interfaces.f) aVar).a()) != null) {
            this.m.putAll(a2);
        }
    }

    public am f(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(this.m, str, str2);
        }
        return this;
    }

    public am g(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(this.m, str, String.valueOf(obj));
        }
        return this;
    }

    public am j(EventStat.Op op) {
        this.n = op;
        return this;
    }
}
