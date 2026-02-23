package com.xunmeng.pinduoduo.web.modules.abnormal_detect;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.core.track.api.pmm.params.c;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import com.xunmeng.pinduoduo.web.modules.abnormal_detect.algorithm.b;
import com.xunmeng.pinduoduo.web_util.s;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static BackPressAbnormalDetectModel g;
    private int f;
    private int h = 0;
    private Page i;
    private b j;

    private int k() {
        int i;
        int i2;
        b bVar = this.j;
        if (bVar != null) {
            i = bVar.b();
            double d = 0;
            double d2 = g.recentIntervalFactor;
            double d3 = i;
            Double.isNaN(d3);
            Double.isNaN(d);
            i2 = (int) (d + (d2 * d3));
        } else {
            i = 0;
            i2 = 0;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075YZ\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(this.f), Integer.valueOf(i2), Integer.valueOf(i));
        if (i2 >= this.f) {
            this.f = i2;
        }
        return i2;
    }

    private void l(Map<String, String> map, Map<String, String> map2, Map<String, Long> map3) {
        l.I(map, "page_sn", this.i.C());
        l.I(map, "page_path", com.xunmeng.pinduoduo.web_url_handler.b.a.b(this.i.o()));
        l.I(map, "web_view_type", s.b(this.i));
        l.I(map, "meco_core_version", mecox.c.a.h());
        l.I(map2, "page_url", this.i.o());
    }

    private String m(Page page) {
        String str;
        if (page != null) {
            str = com.xunmeng.pinduoduo.web_url_handler.b.a.l(page.o());
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return "null";
        }
        return str;
    }

    public void a(long j) {
        int i = this.h + 1;
        this.h = i;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075YX\u0005\u0007%s", "0", Integer.valueOf(i));
        b bVar = this.j;
        if (bVar != null) {
            bVar.a(j);
        }
    }

    public void c() {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        l.I(hashMap3, "max_score", Long.valueOf(this.f));
        l(hashMap, hashMap2, hashMap3);
        String str = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zu\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2, hashMap3);
        Page page = this.i;
        if (page != null) {
            str = page.o();
        }
        ITracker.PMMReport().customReport(new c.a().q(70179L).l(hashMap).n(hashMap2).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(str)).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str)).o(hashMap3).v());
    }

    public void d() {
        int i = this.h;
        if (i != 0 && i != 1) {
            String m = m(this.i);
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            HashMap hashMap3 = new HashMap();
            l(hashMap, hashMap2, hashMap3);
            l.I(hashMap, "page_url_path", m);
            l.I(hashMap3, "consume_count", Long.valueOf(this.h));
            com.aimi.android.common.cmt.a.a().E(10712L, hashMap, null, hashMap3);
        }
    }

    public void e() {
        String str;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        HashMap hashMap3 = new HashMap();
        int k = k();
        if (k <= 60) {
            str = "<= 60";
        } else if (k <= 70) {
            str = "<= 70";
        } else if (k <= 80) {
            str = "<= 80";
        } else if (k <= 90) {
            str = "<= 90";
        } else if (k <= 100) {
            str = "<= 100";
        } else {
            str = "> 100";
        }
        l.I(hashMap, "score_level", str);
        l.I(hashMap3, "score", Long.valueOf(k));
        l(hashMap, hashMap2, hashMap3);
        String str2 = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Zw\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", hashMap, hashMap2, hashMap3);
        Page page = this.i;
        if (page != null) {
            str2 = page.o();
        }
        ITracker.PMMReport().customReport(new c.a().q(70171L).t(com.xunmeng.pinduoduo.web_url_handler.b.a.u(str2)).s(com.xunmeng.pinduoduo.web_url_handler.b.a.k(str2)).l(hashMap).n(hashMap2).o(hashMap3).v());
    }

    static {
        BackPressAbnormalDetectModel backPressAbnormalDetectModel = (BackPressAbnormalDetectModel) JSONFormatUtils.fromJson(m.j().y("back_press_abnormal_detector_5990", com.pushsdk.a.d), BackPressAbnormalDetectModel.class);
        g = backPressAbnormalDetectModel;
        if (backPressAbnormalDetectModel == null) {
            g = new BackPressAbnormalDetectModel();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007603\u0005\u0007%s", "0", g);
    }

    public a(Page page) {
        if (g.recentIntervalFactor != 0.0d && g.recentIntervalModel != null) {
            this.j = new b(g.recentIntervalModel);
        }
        this.i = page;
    }

    public boolean b() {
        if (k() >= g.discriminantScore) {
            return g.enableBackPressAbnormalDetect;
        }
        return false;
    }
}
