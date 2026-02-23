package com.xunmeng.pinduoduo.search.apm;

import android.text.TextUtils;
import com.android.efix.a;
import com.android.efix.d;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_apm_page.apm.page.ApmViewModel;
import com.xunmeng.pinduoduo.app_apm_page.apm.page.c;
import com.xunmeng.pinduoduo.app_search_common.g.s;
import java.util.HashMap;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchResultApmViewModel extends ApmViewModel {
    private static Boolean A;
    public static a b;
    private boolean B;
    private float T;
    private int U;
    private long C = -1;
    private long D = -1;
    private long E = -1;
    private long F = -1;
    private long G = -1;
    private long H = -1;
    private long I = -1;
    private long J = -1;
    private long K = -1;
    private long L = -1;
    private long M = -1;
    private long N = -1;
    private long O = -1;
    private long P = -1;
    private long Q = -1;
    private long R = -1;
    private long S = -1;
    private boolean V = false;
    private boolean W = false;
    private boolean X = false;
    private boolean Y = false;

    public void e() {
        if (d.c(new Object[0], this, b, false, 11073).f1422a || this.P != -1) {
            return;
        }
        this.P = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    public void f() {
        if (d.c(new Object[0], this, b, false, 11074).f1422a || this.Q != -1) {
            return;
        }
        this.Q = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    public void g() {
        if (d.c(new Object[0], this, b, false, 11075).f1422a || this.R != -1) {
            return;
        }
        this.R = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    public void h() {
        if (d.c(new Object[0], this, b, false, 11076).f1422a || this.S != -1) {
            return;
        }
        this.S = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    public void i() {
        if (d.c(new Object[0], this, b, false, 11077).f1422a || this.E != -1) {
            return;
        }
        this.E = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    public void j() {
        if (d.c(new Object[0], this, b, false, 11078).f1422a || this.H != -1) {
            return;
        }
        this.H = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    public void k() {
        if (d.c(new Object[0], this, b, false, 11079).f1422a || this.I != -1) {
            return;
        }
        this.I = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    public void l() {
        if (d.c(new Object[0], this, b, false, 11080).f1422a || this.I == -1 || this.J != -1) {
            return;
        }
        this.J = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    public void m() {
        if (d.c(new Object[0], this, b, false, 11081).f1422a) {
            return;
        }
        A = Boolean.valueOf(A == null);
        if (this.C != -1) {
            return;
        }
        this.C = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    public void s() {
        if (d.c(new Object[0], this, b, false, 11082).f1422a || this.D != -1) {
            return;
        }
        this.D = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    public void t() {
        if (d.c(new Object[0], this, b, false, 11083).f1422a || this.K != -1) {
            return;
        }
        long a2 = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
        this.K = a2;
        if (this.L != -1) {
            this.L = a2;
            Z();
        }
    }

    public void v() {
        if (d.c(new Object[0], this, b, false, 11084).f1422a || this.L != -1) {
            return;
        }
        this.L = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
        if (this.K != -1) {
            Z();
        }
    }

    public void y() {
        if (d.c(new Object[0], this, b, false, 11085).f1422a) {
            return;
        }
        this.B = com.xunmeng.pinduoduo.search.l.a.b;
        if (this.F != -1) {
            return;
        }
        this.F = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    public void z() {
        if (d.c(new Object[0], this, b, false, 11086).f1422a || this.G != -1) {
            return;
        }
        this.G = com.xunmeng.pinduoduo.app_apm_page.apm.a.a();
    }

    private void Z() {
        float f;
        float f2;
        float f3;
        float f4;
        String str;
        if (!d.c(new Object[0], this, b, false, 11087).f1422a && this.V && !this.W) {
            if (this.J == -1) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00074JP", "0");
                return;
            }
            long fragmentAttachedTimeMills = getFragmentAttachedTimeMills();
            float f5 = (float) (this.J - fragmentAttachedTimeMills);
            if (f5 >= 0.0f && f5 <= 1000.0f) {
                float f6 = (float) (this.E - fragmentAttachedTimeMills);
                float f7 = (float) (this.H - fragmentAttachedTimeMills);
                float f8 = (float) (this.K - fragmentAttachedTimeMills);
                float f9 = (float) (this.L - fragmentAttachedTimeMills);
                float f10 = (float) (this.F - fragmentAttachedTimeMills);
                float f11 = (float) (this.G - fragmentAttachedTimeMills);
                float f12 = (float) (this.P - fragmentAttachedTimeMills);
                float f13 = (float) (this.Q - fragmentAttachedTimeMills);
                float f14 = (float) (this.R - fragmentAttachedTimeMills);
                float f15 = (float) (this.S - fragmentAttachedTimeMills);
                float f16 = f7 - f6;
                HashMap hashMap = new HashMap();
                l.I(hashMap, "search_result_fragment_created_time_v2", Float.valueOf((float) (getFragmentCreatedTimeMills() - fragmentAttachedTimeMills)));
                l.I(hashMap, "search_result_fragment_resumed_time_v2", Float.valueOf((float) (getFragmentResumedTimeMills() - fragmentAttachedTimeMills)));
                l.I(hashMap, "search_result_init_view_start_time_v2", Float.valueOf((float) (getFragmentInitViewStartTimeMills() - fragmentAttachedTimeMills)));
                l.I(hashMap, "search_result_init_view_end_time_v2", Float.valueOf((float) (getFragmentInitViewEndTimeMills() - fragmentAttachedTimeMills)));
                l.I(hashMap, "search_result_init_views_start_time_v2", Float.valueOf((float) (this.C - fragmentAttachedTimeMills)));
                l.I(hashMap, "search_result_init_views_end_time_v2", Float.valueOf((float) (this.D - fragmentAttachedTimeMills)));
                l.I(hashMap, "search_result_request_time_v2", Float.valueOf(f6));
                l.I(hashMap, "search_result_response_time_v2", Float.valueOf(f7));
                l.I(hashMap, "search_result_pre_process_response_end_time_v2", Float.valueOf((float) (this.I - fragmentAttachedTimeMills)));
                l.I(hashMap, "search_result_page_cost_time_v2", Float.valueOf(f5));
                l.I(hashMap, "search_result_no_pic_time", Float.valueOf(f8));
                l.I(hashMap, "no_pic_v2", Float.valueOf(1.0f));
                l.I(hashMap, "search_result_has_pic_time", Float.valueOf(f9));
                l.I(hashMap, "search_result_response_end_callback_time", Float.valueOf(f10));
                l.I(hashMap, "search_result_response_end_model_time", Float.valueOf(f11));
                long j = this.M;
                if (j != -1) {
                    l.I(hashMap, "server_time", Float.valueOf((float) j));
                }
                long j2 = this.N;
                if (j2 != -1) {
                    l.I(hashMap, "parse_time", Float.valueOf((float) j2));
                }
                long j3 = this.O;
                if (j3 != -1) {
                    l.I(hashMap, "thread_switch_time", Float.valueOf((float) j3));
                }
                float f17 = this.T;
                float f18 = 0.0f;
                if (f17 != 0.0f) {
                    l.I(hashMap, "org", Float.valueOf(f17));
                }
                if (this.P != -1) {
                    l.I(hashMap, "search_result_lego_card_bind_start_time", Float.valueOf(f12));
                    l.I(hashMap, "search_result_lego_card_bind_end_time", Float.valueOf(f13));
                }
                l.I(hashMap, "search_result_goods_card_bind_start_time", Float.valueOf(f14));
                l.I(hashMap, "search_result_goods_card_bind_end_time", Float.valueOf(f15));
                l.I(hashMap, "req_res_time", Float.valueOf(f16));
                l.I(hashMap, "search_result_page_enable_pre_request", Float.valueOf(1.0f));
                l.I(hashMap, "search_result_page_enable_guess_you_want_delay", Float.valueOf(1.0f));
                if (this.X) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                l.I(hashMap, "search_result_page_exist_top_lego_view", Float.valueOf(f));
                if (this.Y) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                l.I(hashMap, "search_result_page_single_col_style", Float.valueOf(f2));
                if (s.a()) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                l.I(hashMap, "search_result_page_elder_mode", Float.valueOf(f3));
                Boolean bool = A;
                if (bool != null && p.g(bool)) {
                    f4 = 1.0f;
                } else {
                    f4 = 0.0f;
                }
                l.I(hashMap, "search_result_cold_boot", Float.valueOf(f4));
                Boolean bool2 = A;
                l.I(hashMap, "search_result_has_deserialize_entity", Float.valueOf((bool2 == null || !p.g(bool2) || this.B) ? 1.0f : 1.0f));
                com.xunmeng.pinduoduo.app_apm_page.apm.page.d.a("main_search_result_v2", hashMap);
                if (c.a()) {
                    HashMap hashMap2 = new HashMap();
                    l.I(hashMap2, "unified_router", 0L);
                    l.I(hashMap2, "page_display", 0L);
                    l.I(hashMap2, "start_request", 0L);
                    l.I(hashMap2, "end_request", 0L);
                    l.I(hashMap2, "start_render", 0L);
                    l.I(hashMap2, "end_render", 0L);
                    l.I(hashMap2, "end_render_without_image", Long.valueOf(f8));
                    l.I(hashMap2, "no_pic_v2", 1L);
                    l.I(hashMap2, "end_render_with_image", Long.valueOf(f9));
                    int i = this.U;
                    if (i == 1) {
                        str = "搜索一组";
                    } else if (i == 2) {
                        str = "搜索二组";
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        com.xunmeng.pinduoduo.app_apm_page.apm.page.d.g(null, "10015", hashMap2, false, str);
                    }
                }
                this.W = true;
            }
        }
    }

    public void n(long j) {
        if (this.M != -1) {
            return;
        }
        this.M = j;
    }

    public void o(long j) {
        if (this.N != -1) {
            return;
        }
        this.N = j;
    }

    public void p(long j) {
        if (this.O != -1) {
            return;
        }
        this.O = j;
    }

    public boolean u() {
        if (this.K == -1) {
            return true;
        }
        return false;
    }

    public boolean w() {
        if (this.L == -1) {
            return true;
        }
        return false;
    }

    public void c(boolean z) {
        this.X = z;
    }

    public void d(boolean z) {
        this.Y = z;
    }

    public void q(float f) {
        this.T = f;
    }

    public void r(int i) {
        this.U = i;
    }

    public void x(boolean z) {
        this.V = z;
    }
}
