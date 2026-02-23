package com.xunmeng.pinduoduo.m2.core;

import android.text.TextUtils;
import com.xunmeng.basiccomponent.pnet.jni.struct.StQuicConfig;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static volatile int aD = -1;
    private static volatile int aE = -1;
    private static volatile int aF = -1;
    private static volatile int aG = -1;
    private static volatile int aH = -1;
    private static volatile int aI = -1;
    private static volatile int aJ = -1;
    private static volatile int aK = -1;
    private static volatile int aL = -1;
    public static volatile int b = -1;
    public static volatile int c = -1;
    public static volatile int d = -1;

    /* renamed from: a  reason: collision with root package name */
    public boolean f17249a = false;
    public static String e = com.xunmeng.pinduoduo.lego.dependency.a.g().v("lego.pre_static_obj_init_new_size", "-1");
    private static volatile int aM = -1;
    private static volatile int aN = -1;
    private static volatile int aO = -1;
    private static volatile int aP = -1;
    private static volatile int aQ = -1;
    private static volatile int aR = -1;
    private static volatile int aS = -1;
    private static volatile int aT = -1;
    private static volatile int aU = -1;
    private static volatile int aV = -1;
    private static volatile int aW = -1;
    private static volatile int aX = -1;
    private static volatile int aY = -1;
    private static volatile int aZ = -1;
    private static volatile int ba = -1;
    private static volatile int bb = -1;
    private static volatile int bc = -1;
    private static volatile int bd = -1;
    private static volatile int be = -1;
    private static volatile int bf = -1;
    private static volatile int bg = -1;
    private static volatile int bh = -1;
    private static volatile int bi = -1;
    private static volatile int bj = -1;
    private static volatile int bk = -1;
    private static volatile int bl = -1;
    private static volatile int bm = -1;
    private static volatile int bn = -1;
    private static volatile int bo = -1;
    private static volatile int bp = -1;
    private static volatile int bq = -1;
    private static volatile int br = -1;

    public static boolean A() {
        if (aU == -1) {
            aU = com.xunmeng.pinduoduo.lego.v8.utils.k.d("ab_lego_enable_use_constant_variable_6940", false) ? 1 : 0;
        }
        if (aU != 1) {
            return false;
        }
        return true;
    }

    public static int B() {
        if (aV == -1) {
            String v = com.xunmeng.pinduoduo.lego.dependency.a.g().v("lego.successive_track_gap", com.pushsdk.a.d);
            if (TextUtils.isEmpty(v)) {
                aV = StQuicConfig.PNET_QUIC_DEFAULT_IDLE_TIMEOUT;
            } else {
                try {
                    aV = Math.max(Integer.parseInt(v), 5000);
                } catch (Exception unused) {
                    aV = StQuicConfig.PNET_QUIC_DEFAULT_IDLE_TIMEOUT;
                }
            }
        }
        return aV;
    }

    public static boolean C() {
        if (aW == -1) {
            aW = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_fix_undefined_length_6980", "false", false, e.b));
        }
        if (aW != 1) {
            return false;
        }
        return true;
    }

    public static boolean D() {
        if (aX == -1) {
            aX = com.xunmeng.pinduoduo.lego.v8.utils.k.d("ab_lego_enable_update_dynamic_ratio_6900", true) ? 1 : 0;
        }
        if (aX == 1) {
            return true;
        }
        return false;
    }

    public static boolean E() {
        if (aY == -1) {
            aY = com.xunmeng.pinduoduo.lego.v8.utils.k.d("ab_lego_android_change_dp_display_width_init_6900", false) ? 1 : 0;
        }
        if (aY != 1) {
            return false;
        }
        return true;
    }

    public static boolean F() {
        if (aZ == -1) {
            aZ = com.xunmeng.pinduoduo.lego.v8.utils.k.d("ab_lego_android_report_call_function_error_6980", false) ? 1 : 0;
        }
        if (aZ != 1) {
            return false;
        }
        return true;
    }

    public static boolean G() {
        if (ba == -1) {
            ba = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_enable_release_animation_value_6920", "false", false, f.b));
        }
        if (ba != 1) {
            return false;
        }
        return true;
    }

    public static int H() {
        if (bb == -1) {
            bb = com.xunmeng.el.v8.c.f.c(com.xunmeng.pinduoduo.lego.dependency.a.g().v("ab_lego_android_vm_watch_strategy_6910", com.pushsdk.a.d), 0);
            if (bb > 0) {
                com.xunmeng.el.v8.core.g.a();
            }
        }
        return bb;
    }

    public static boolean J() {
        if (bc == -1) {
            bc = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_enable_use_finalize_watch_6940", "false", false, g.b));
        }
        if (bc != 1) {
            return false;
        }
        return true;
    }

    public static boolean K() {
        if (bd == -1) {
            bd = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_use_new_animation_listener_6920", "false", false, h.b));
        }
        if (bd != 1) {
            return false;
        }
        return true;
    }

    public static boolean L() {
        if (be == -1) {
            be = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_weak_lifecycle_observer_6940", "false", false, i.b));
        }
        if (be != 1) {
            return false;
        }
        return true;
    }

    public static boolean M() {
        if (bf == -1) {
            bf = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_opt_compute_task_6950", "false", false, j.b));
        }
        if (bf != 1) {
            return false;
        }
        return true;
    }

    public static boolean N() {
        if (bg == -1) {
            bg = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_fix_custom_property_leak_6950", "true", false, k.b));
        }
        if (bg != 1) {
            return false;
        }
        return true;
    }

    public static boolean O() {
        if (bh == -1) {
            bh = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_fix_expression_destroy_6950", "false", false, l.b));
        }
        if (bh != 1) {
            return false;
        }
        return true;
    }

    public static boolean P() {
        if (bi == -1) {
            bi = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_report_attribute_use_6990", "false", false, m.b));
        }
        if (bi != 1) {
            return false;
        }
        return true;
    }

    public static boolean Q() {
        if (bj == -1) {
            bj = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_fix_init_vm_multiple_6990", "false", false, o.b));
        }
        if (bj != 1) {
            return false;
        }
        return true;
    }

    public static boolean R() {
        if (bk == -1) {
            bk = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_skip_display_metrics_6980", "false", false, p.b));
        }
        if (bk != 1) {
            return false;
        }
        return true;
    }

    public static int S() {
        if (bl == -1) {
            bl = com.xunmeng.el.v8.c.f.c(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_read_file_mode_6990", "0", false, q.b), 0);
        }
        return bl;
    }

    public static boolean T() {
        if (bm == -1) {
            bm = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_record_root_func_7000", "false", false, r.b));
        }
        if (bm != 1) {
            return false;
        }
        return true;
    }

    public static boolean U() {
        if (bn == -1) {
            bn = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_auto_release_js_function_6990", "false", false, s.b));
        }
        if (bn != 1) {
            return false;
        }
        return true;
    }

    public static boolean V() {
        if (bo == -1) {
            bo = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_flat_transform_7000", "false", false, t.b));
        }
        if (bo != 1) {
            return false;
        }
        return true;
    }

    public static boolean W() {
        if (bp == -1) {
            bp = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_report_parser_long_error_6990", "false", false, u.b));
        }
        if (bp != 1) {
            return false;
        }
        return true;
    }

    public static boolean X() {
        if (bq == -1) {
            bq = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_fix_multi_render_track_7000", "false", false, v.b));
        }
        if (bq != 1) {
            return false;
        }
        return true;
    }

    public static boolean Y() {
        if (br == -1) {
            br = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_opt_measure_text_element_7100", "false", false, w.b));
        }
        if (br != 1) {
            return false;
        }
        return true;
    }

    private static int bs(String str) {
        return "true".equals(str) ? 1 : 0;
    }

    public static boolean f() {
        if (aD == -1) {
            aD = com.xunmeng.pinduoduo.lego.v8.utils.k.d("ab_lego_android_report_page_url_6900", false) ? 1 : 0;
        }
        if (aD != 1) {
            return false;
        }
        return true;
    }

    public static boolean g() {
        if (aE == -1) {
            aE = com.xunmeng.pinduoduo.lego.v8.utils.k.d("ab_lego_android_block_m1_cache_6900", false) ? 1 : 0;
        }
        if (aE != 1) {
            return false;
        }
        return true;
    }

    public static boolean h() {
        if (aF == -1) {
            aF = com.xunmeng.pinduoduo.lego.v8.utils.k.d("lego_vm_qsort_6950", false) ? 1 : 0;
        }
        if (aF != 1) {
            return false;
        }
        return true;
    }

    public static boolean i() {
        if (aG == -1) {
            aG = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("lego_promise_thread_check_6990", "false", false, b.b));
        }
        if (aG != 1) {
            return false;
        }
        return true;
    }

    public static boolean j() {
        if (aH == -1) {
            aH = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("lego_vm_native_desc_7010", "false", false, c.b));
        }
        if (aH != 1) {
            return false;
        }
        return true;
    }

    public static boolean k() {
        if (aI == -1) {
            aI = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("lego_vm_function_name_6960", "false", false, n.b));
        }
        if (aI != 1) {
            return false;
        }
        return true;
    }

    public static boolean l() {
        if (aJ == -1) {
            aJ = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("lego_promise_queue_6960", "false", false, x.b));
        }
        if (aJ != 1) {
            return false;
        }
        return true;
    }

    public static boolean m() {
        if (aK == -1) {
            aK = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_op_jni_calln_6970", "false", false, y.b));
        }
        if (aK != 1) {
            return false;
        }
        return true;
    }

    public static boolean n() {
        if (aL == -1) {
            if (com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
                aL = com.xunmeng.pinduoduo.lego.v8.utils.k.d("lego_vm_leak_debug_6890", false) ? 1 : 0;
            } else {
                aL = com.xunmeng.pinduoduo.lego.v8.utils.k.d("lego_vm_leak_6890", false) ? 1 : 0;
            }
        }
        if (aL != 1) {
            return false;
        }
        return true;
    }

    public static boolean o() {
        if (b == 1) {
            return true;
        }
        return false;
    }

    public static boolean p() {
        if (c == 1) {
            return true;
        }
        return false;
    }

    public static boolean q() {
        if (d == -1) {
            d = com.xunmeng.pinduoduo.lego.v8.utils.k.d("ab_lego_fix_clear_view_anr_6890", true) ? 1 : 0;
        }
        if (d == 1) {
            return true;
        }
        return false;
    }

    public static boolean r() {
        return !TextUtils.isEmpty(e);
    }

    public static boolean s() {
        if (aM == -1) {
            aM = com.xunmeng.pinduoduo.lego.v8.utils.k.d("ab_lego_android_opt_jni_caller_6850", com.xunmeng.pinduoduo.lego.dependency.a.g().e()) ? 1 : 0;
        }
        if (aM == 1) {
            return true;
        }
        return false;
    }

    public static boolean t() {
        if (aN == -1) {
            aN = com.xunmeng.pinduoduo.lego.v8.utils.k.d("ab_lego_android_track_deserialize_length_6830", false) ? 1 : 0;
        }
        if (aN != 1) {
            return false;
        }
        return true;
    }

    public static boolean u() {
        if (aO == -1) {
            aO = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_enable_use_new_op_function_6990", "false", false, z.b));
        }
        if (aO != 1) {
            return false;
        }
        return true;
    }

    public static boolean v() {
        if (aP == -1) {
            aP = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_enable_check_init_native_7100", "false", false, aa.b));
        }
        if (aP != 1 && !com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
            return false;
        }
        return true;
    }

    public static boolean w() {
        if (aQ == -1) {
            aQ = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_enable_use_new_op_function_7000", "false", false, ab.b));
        }
        if (aQ != 1) {
            return false;
        }
        return true;
    }

    public static boolean x() {
        if (aR == -1) {
            aR = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_enable_use_new_op_function_7100", "false", false, ac.b));
        }
        if (aR != 1) {
            return false;
        }
        return true;
    }

    public static boolean y() {
        if (aS == -1) {
            aS = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_check_function_with_state_6930", "false", false, ad.b));
        }
        if (aS != 1) {
            return false;
        }
        return true;
    }

    public static boolean z() {
        if (aT == -1) {
            aT = bs(com.xunmeng.pinduoduo.lego.v8.utils.k.e("ab_lego_android_report_function_with_state_6930", "false", false, d.b));
        }
        if (aT != 1) {
            return false;
        }
        return true;
    }

    public static boolean I() {
        if (H() > 0) {
            return true;
        }
        return false;
    }

    public static void Z() {
        H();
        J();
        h();
        D();
        s();
        i();
        j();
        y();
        L();
        N();
        m();
        U();
        Y();
        V();
        R();
        t();
        A();
        M();
        S();
    }
}
