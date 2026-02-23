package com.xunmeng.pinduoduo.favbase.apm;

import com.android.efix.a;
import com.android.efix.d;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_apm_page.apm.page.ApmViewModel;
import com.xunmeng.pinduoduo.app_apm_page.apm.page.c;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FavApmViewModel extends ApmViewModel {
    public static a b;
    private final String n = "goods_favorite_";
    private long o = -1;
    private long p = -1;
    private long q = -1;
    private long r = -1;
    private long s = -1;
    private long t = -1;
    private long u = -1;
    private long v = -1;
    private boolean w = false;
    private boolean x = AbTest.instance().isFlowControl("ab_fav_goods_no_pic_draw_60100", false);

    public void g() {
        if (d.c(new Object[0], this, b, false, 6303).f1422a || this.o != -1) {
            return;
        }
        this.o = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    public void h() {
        if (d.c(new Object[0], this, b, false, 6307).f1422a || this.p != -1) {
            return;
        }
        this.p = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    public void i() {
        if (d.c(new Object[0], this, b, false, 6310).f1422a || this.r != -1) {
            return;
        }
        this.r = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
        if (this.q != -1) {
            y();
        }
    }

    public void k() {
        if (d.c(new Object[0], this, b, false, 6314).f1422a || this.q != -1) {
            return;
        }
        this.q = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
        if (this.r != -1) {
            y();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_apm_page.apm.page.ApmViewModel
    public void setBindViewHolderTimeMills() {
        if (!d.c(new Object[0], this, b, false, 6317).f1422a && getBindViewHolderTimeMills() == -1) {
            super.setBindViewHolderTimeMills();
        }
    }

    private void y() {
        float f;
        float f2;
        String str;
        if (d.c(new Object[0], this, b, false, 6319).f1422a || this.w) {
            return;
        }
        long routerTimeTimeMills = getRouterTimeTimeMills();
        if (routerTimeTimeMills == -1) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073u1", "0");
            return;
        }
        float bindViewHolderTimeMills = (float) (getBindViewHolderTimeMills() - routerTimeTimeMills);
        if (bindViewHolderTimeMills > 0.0f && bindViewHolderTimeMills <= 2000.0f) {
            float f3 = (float) (this.o - routerTimeTimeMills);
            float f4 = (float) (this.p - routerTimeTimeMills);
            float processDataEndTimeMills = (float) (getProcessDataEndTimeMills() - routerTimeTimeMills);
            float f5 = (float) (this.q - routerTimeTimeMills);
            float f6 = (float) (this.r - routerTimeTimeMills);
            HashMap hashMap = new HashMap(6);
            l.I(hashMap, "goods_favorite_start_activity_time", Float.valueOf((float) (getBeforeStartActivityTimeMills() - routerTimeTimeMills)));
            l.I(hashMap, "goods_favorite_activity_created_time", Float.valueOf((float) (getActivityCreatedTimeMills() - routerTimeTimeMills)));
            l.I(hashMap, "goods_favorite_activity_resumed_time", Float.valueOf((float) (getActivityResumedTimeMills() - routerTimeTimeMills)));
            l.I(hashMap, "goods_favorite_fav_mall_frag_attached_time", Float.valueOf((float) (getFragmentAttachedTimeMills() - routerTimeTimeMills)));
            l.I(hashMap, "goods_favorite_fav_mall_frag_created_time", Float.valueOf((float) (getFragmentCreatedTimeMills() - routerTimeTimeMills)));
            l.I(hashMap, "goods_favorite_fav_mall_frag_resumed_time", Float.valueOf((float) (getFragmentResumedTimeMills() - routerTimeTimeMills)));
            l.I(hashMap, "goods_favorite_fav_mall_frag_init_view_start_time", Float.valueOf((float) (getFragmentInitViewStartTimeMills() - routerTimeTimeMills)));
            l.I(hashMap, "goods_favorite_fav_mall_frag_init_view_end_time", Float.valueOf((float) (getFragmentInitViewEndTimeMills() - routerTimeTimeMills)));
            boolean b2 = com.xunmeng.pinduoduo.favbase.n.a.b("fav_list");
            if (b2) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            l.I(hashMap, "goods_favorite_is_preload", Float.valueOf(f));
            if (com.xunmeng.pinduoduo.favbase.n.a.c()) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            l.I(hashMap, "goods_favorite_is_preload_before_intercept", Float.valueOf(f2));
            if (!b2) {
                l.I(hashMap, "goods_favorite_fav_mall_request_time", Float.valueOf(f3));
            }
            l.I(hashMap, "goods_favorite_fav_mall_response_time", Float.valueOf(f4));
            l.I(hashMap, "goods_favorite_pre_process_response_end_time", Float.valueOf(processDataEndTimeMills));
            l.I(hashMap, "goods_favorite_first_bind_holder_time", Float.valueOf(bindViewHolderTimeMills));
            l.I(hashMap, "goods_favorite_no_pic_time", Float.valueOf(f5));
            l.I(hashMap, "goods_favorite_has_pic_time", Float.valueOf(f6));
            long j = this.s;
            if (j > 0) {
                l.I(hashMap, "server_time", Float.valueOf((float) j));
            }
            long j2 = this.t;
            if (j2 > 0) {
                l.I(hashMap, "parse_time", Float.valueOf((float) j2));
            }
            long j3 = this.u;
            if (j3 > 0) {
                l.I(hashMap, "thread_switch_time", Float.valueOf((float) j3));
            }
            long j4 = this.v;
            if (j4 > 0) {
                l.I(hashMap, "req_res_time", Float.valueOf((float) j4));
            }
            HashMap hashMap2 = new HashMap();
            if (!this.x) {
                str = "0";
            } else {
                str = "1";
            }
            l.I(hashMap2, "no_pic_v2", str);
            com.xunmeng.pinduoduo.app_apm_page.apm.page.d.b("goods_favorite", hashMap2, hashMap);
            if (c.a()) {
                HashMap hashMap3 = new HashMap();
                l.I(hashMap3, "unified_router", 0L);
                l.I(hashMap3, "page_display", 0L);
                l.I(hashMap3, "start_request", 0L);
                l.I(hashMap3, "end_request", Long.valueOf(f4));
                l.I(hashMap3, "start_render", 0L);
                l.I(hashMap3, "end_render", 0L);
                l.I(hashMap3, "end_render_without_image", Long.valueOf(f5));
                l.I(hashMap3, "end_render_with_image", Long.valueOf(f6));
                com.xunmeng.pinduoduo.app_apm_page.apm.page.d.f(null, "10034", hashMap3, false);
            }
            this.w = true;
            return;
        }
        PLog.logE("FavApmViewModel", "invalid fistBindHolderTime time" + bindViewHolderTimeMills, "0");
    }

    public void c(long j) {
        if (this.s != -1) {
            return;
        }
        this.s = j;
    }

    public void d(long j) {
        if (this.t != -1) {
            return;
        }
        this.t = j;
    }

    public void e(long j) {
        if (this.u != -1) {
            return;
        }
        this.u = j;
    }

    public void f(long j) {
        if (this.v != -1) {
            return;
        }
        this.v = j;
    }

    public boolean j() {
        if (this.r == -1) {
            return true;
        }
        return false;
    }

    public boolean l() {
        if (this.q == -1) {
            return true;
        }
        return false;
    }

    public boolean m() {
        return this.x;
    }

    public String toString() {
        return "FavApmViewModel{}";
    }
}
