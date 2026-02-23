package com.xunmeng.pinduoduo.app_lego;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.lego.v8.core.ac;
import com.xunmeng.pinduoduo.lego.v8.core.ad;
import com.xunmeng.pinduoduo.lego.v8.core.ae;
import com.xunmeng.pinduoduo.lego.v8.core.ak;
import com.xunmeng.pinduoduo.lego.v8.core.ao;
import com.xunmeng.pinduoduo.lego.v8.core.q;
import com.xunmeng.pinduoduo.lego.v8.utils.k;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public final class a implements ac {
    private PDDFragment aC;
    private boolean aD;
    private long aE;
    private long aF;
    private String aG;
    private String aH;
    private int aS;
    private boolean aT;
    private float aU;
    private float aV;
    private float aW;
    private float aX;
    public String d;
    public String e;
    public final List<String> g;
    public final Map<String, String> h;
    public String i;
    public boolean j;
    public boolean k;

    /* renamed from: a  reason: collision with root package name */
    public Map<String, Float> f7505a = new ConcurrentHashMap();
    public Map<String, String> b = new ConcurrentHashMap();
    public Map<String, String> c = new ConcurrentHashMap();
    private boolean aI = false;
    private boolean aJ = false;
    private boolean aK = false;
    private int aL = 0;
    private float aM = 0.0f;
    private int aN = 0;
    private float aO = 0.0f;
    private int aP = 0;
    private int aQ = 0;
    private float aR = 0.0f;
    Map<String, float[]> f = new HashMap();

    private a(Context context, PDDFragment pDDFragment, String str, boolean z, boolean z2, boolean z3, long j, long j2, long j3) {
        String str2;
        float f;
        float f2;
        LinkedList linkedList = new LinkedList();
        this.g = linkedList;
        this.h = new HashMap();
        this.i = com.pushsdk.a.d;
        this.aS = Integer.MIN_VALUE;
        this.aT = false;
        this.j = false;
        this.aU = 0.0f;
        this.aV = 0.0f;
        this.aW = -1.0f;
        this.k = false;
        this.aX = 0.0f;
        this.aC = pDDFragment;
        this.aG = str;
        if (pDDFragment != null) {
            str2 = "lego_fragment";
        } else {
            str2 = "lego_view_container";
        }
        this.aH = str2;
        this.e = com.pushsdk.a.d;
        this.d = "unknown";
        this.aF = j;
        this.aE = j2;
        Map<String, Float> map = this.f7505a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        l.I(map, "le_v8_page_is_restored", Float.valueOf(f));
        Map<String, Float> map2 = this.f7505a;
        if (z2) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        l.I(map2, "le_v8_page_is_nested", Float.valueOf(f2));
        l.I(this.f7505a, "le_v8_page_is_highlayer", Float.valueOf(z3 ? 1.0f : 0.0f));
        aY(context, z, z2, z3, j3);
        linkedList.clear();
        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
            com.xunmeng.pinduoduo.lego.v8.e.a.b().f("navigationStart", (SystemClock.elapsedRealtime() - (System.currentTimeMillis() - this.aE)) * 1000);
        }
    }

    public void G() {
        double currentTimeMillis = System.currentTimeMillis() - com.aimi.android.common.build.b.b;
        Double.isNaN(currentTimeMillis);
        float c = com.xunmeng.pinduoduo.basekit.commonutil.b.c(h.h("%.1f", Double.valueOf(currentTimeMillis / 1000.0d)));
        l.I(this.f7505a, "process_lifetime", Float.valueOf(c));
        D("process_lifetime", c + "ms");
    }

    public void R(long j) {
        H("le_v8_fp_duration", (float) j);
    }

    public void V() {
        af(true);
    }

    public void af(boolean z) {
        String str;
        this.aI = true;
        if (z) {
            str = "page_render_success";
        } else {
            str = "page_render_failed";
        }
        A(str, 1.0f);
        if (this.f7505a.containsKey("page_render_success")) {
            this.f7505a.remove("page_render_failed");
        }
    }

    public void ar(String str, String str2, String str3, String str4, boolean z, String str5, ao aoVar, int i) {
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.PTracker", h.h("ssr preload, ssrPath=%s ssr_version=%s cached_version=%s vita_version=%s current_version=%s", str, str2, str3, str4, str5));
        Map<String, String> map = this.b;
        if (str2 == null) {
            str6 = com.pushsdk.a.d;
        } else {
            str6 = str2;
        }
        l.I(map, "le_version_ssr", str6);
        Map<String, String> map2 = this.b;
        if (str3 == null) {
            str7 = com.pushsdk.a.d;
        } else {
            str7 = str3;
        }
        l.I(map2, "le_version_cache", str7);
        Map<String, String> map3 = this.b;
        if (str4 == null) {
            str8 = com.pushsdk.a.d;
        } else {
            str8 = str4;
        }
        l.I(map3, "le_version_vita", str8);
        Map<String, String> map4 = this.b;
        if (str5 == null) {
            str9 = com.pushsdk.a.d;
        } else {
            str9 = str5;
        }
        l.I(map4, "le_version_current", str9);
        if (i > 0) {
            Map<String, String> map5 = this.c;
            l.I(map5, "le_v8_cache_boot_state", i + com.pushsdk.a.d);
        }
        if (aoVar != null) {
            l.I(this.f7505a, "le_v8_lds_json_parse", Float.valueOf((float) aoVar.L));
            l.I(this.f7505a, "le_v8_lds_thread_switch", Float.valueOf((float) aoVar.M));
            l.I(this.f7505a, "le_v8_lds_service", Float.valueOf((float) aoVar.N));
            l.I(this.f7505a, "le_v8_lds_network_request", Float.valueOf((float) aoVar.O));
            z("le_v8_get_config_start", aoVar.P);
            H("le_v8_get_config_duration", (float) aoVar.Q);
            H("le_v8_has_cs_preload_key", aoVar.R);
            H("le_v8_use_cs_preload_key", aoVar.S);
        }
        D("le_version_ssr", TextUtils.isEmpty(str2) ? "null" : str2);
        if (TextUtils.isEmpty(str3)) {
            str10 = "null";
        } else {
            str10 = str3;
        }
        D("le_version_cache", str10);
        if (TextUtils.isEmpty(str4)) {
            str11 = "null";
        } else {
            str11 = str4;
        }
        D("le_version_vita", str11);
        D("le_version_current", TextUtils.isEmpty(str5) ? "null" : str5);
        if (aoVar != null) {
            D("le_v8_lds_json_parse", com.pushsdk.a.d + aoVar.L);
            D("le_v8_lds_thread_switch", com.pushsdk.a.d + aoVar.M);
            D("le_v8_lds_service", com.pushsdk.a.d + aoVar.N);
            D("le_v8_lds_network_request", com.pushsdk.a.d + aoVar.O);
        }
    }

    public void t(long j) {
        u(j, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000b, code lost:
        if (r10 > 0) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void aY(android.content.Context r6, boolean r7, boolean r8, boolean r9, long r10) {
        /*
            r5 = this;
            if (r7 == 0) goto L3
            return
        L3:
            r0 = 0
            r2 = -1
            if (r9 == 0) goto Le
            int r6 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r6 <= 0) goto L76
            goto L77
        Le:
            if (r8 != 0) goto L76
            boolean r7 = r6 instanceof android.app.Activity
            if (r7 == 0) goto L76
            android.app.Activity r6 = (android.app.Activity) r6
            android.content.Intent r7 = r6.getIntent()
            if (r7 == 0) goto L76
            android.content.Intent r7 = r6.getIntent()
            android.os.Bundle r7 = com.xunmeng.pinduoduo.aop_defensor.j.n(r7)
            if (r7 == 0) goto L76
            android.content.Intent r7 = r6.getIntent()
            android.os.Bundle r7 = com.xunmeng.pinduoduo.aop_defensor.j.n(r7)
            java.lang.String r8 = "_lego_router"
            boolean r7 = r7.containsKey(r8)
            java.lang.String r9 = "router_time"
            if (r7 != 0) goto L46
            android.content.Intent r7 = r6.getIntent()
            android.os.Bundle r7 = com.xunmeng.pinduoduo.aop_defensor.j.n(r7)
            boolean r7 = r7.containsKey(r9)
            if (r7 == 0) goto L76
        L46:
            android.content.Intent r7 = r6.getIntent()
            android.os.Bundle r7 = com.xunmeng.pinduoduo.aop_defensor.j.n(r7)
            r10 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r7 = r7.getLong(r8, r10)
            android.content.Intent r4 = r6.getIntent()
            android.os.Bundle r4 = com.xunmeng.pinduoduo.aop_defensor.j.n(r4)
            long r9 = r4.getLong(r9, r10)
            long r10 = java.lang.Math.min(r7, r9)
            android.content.Intent r6 = r6.getIntent()
            android.os.Bundle r6 = com.xunmeng.pinduoduo.aop_defensor.j.n(r6)
            java.lang.String r7 = "_lego_preload_end"
            long r2 = r6.getLong(r7, r2)
            goto L77
        L76:
            r10 = r2
        L77:
            int r6 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r6 <= 0) goto Lce
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = "use router time: "
            r6.append(r7)
            r6.append(r10)
            java.lang.String r7 = ", ignored pageStartTime: "
            r6.append(r7)
            long r7 = r5.aF
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = "LegoV8.PTracker"
            com.xunmeng.pinduoduo.lego.log.d.f(r7, r6)
            r5.aF = r10
            int r6 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r6 <= 0) goto Lc2
            long r2 = r2 - r10
            java.util.Map<java.lang.String, java.lang.Float> r6 = r5.f7505a
            float r8 = (float) r2
            java.lang.Float r8 = java.lang.Float.valueOf(r8)
            java.lang.String r9 = "le_v8_pre_ssr_cost"
            com.xunmeng.pinduoduo.aop_defensor.l.I(r6, r9, r8)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r8 = "preload cost: "
            r6.append(r8)
            r6.append(r2)
            java.lang.String r6 = r6.toString()
            com.xunmeng.pinduoduo.lego.log.d.f(r7, r6)
        Lc2:
            long r6 = java.lang.System.currentTimeMillis()
            long r8 = android.os.SystemClock.elapsedRealtime()
            long r8 = r8 - r10
            long r6 = r6 - r8
            r5.aE = r6
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.app_lego.a.aY(android.content.Context, boolean, boolean, boolean, long):void");
    }

    public static void aq(String str, float f) {
        final HashMap hashMap = new HashMap();
        final HashMap hashMap2 = new HashMap();
        l.I(hashMap2, str, Float.valueOf(f));
        ThreadPool.getInstance().ioTask(ThreadBiz.Lego, "LegoNewPageTracker#reportPreInitLegoVm", new Runnable() { // from class: com.xunmeng.pinduoduo.app_lego.a.2
            @Override // java.lang.Runnable
            public void run() {
                com.aimi.android.common.cmt.a.a().C(10278L, hashMap, hashMap2);
            }
        });
    }

    public static a l(Context context, PDDFragment pDDFragment, boolean z, boolean z2, boolean z3, long j, long j2, long j3) {
        return new a(context, pDDFragment, "lego_container", z, z2, z3, j, j2, j3);
    }

    public static a m(Context context, PDDFragment pDDFragment, long j, long j2) {
        return new a(context, pDDFragment, "lego_component", false, true, false, j, j2, -1L);
    }

    public void D(String str, String str2) {
        List<String> list = this.g;
        list.add(str + "," + CommandConfig.VIDEO_DUMP + "," + str2);
    }

    public void E(String str, String str2) {
        Map<String, String> map = this.h;
        l.I(map, str, str + "," + CommandConfig.VIDEO_DUMP + "," + str2);
    }

    public void F(float f) {
        l.I(this.f7505a, "le_v8_el_parser", Float.valueOf(f));
        D("le_v8_el_parser", f + "ms");
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void H(String str, float f) {
        l.I(this.f7505a, str, Float.valueOf(f));
        D(str, f + "ms");
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void I(String str, float f, boolean z) {
        if (str == null) {
            return;
        }
        float[] fArr = (float[]) l.h(this.f, str);
        if (fArr == null) {
            fArr = new float[4];
            l.I(this.f, str, fArr);
        }
        if (z) {
            fArr[2] = l.d(fArr, 2) + 1.0f;
            fArr[3] = l.d(fArr, 3) + f;
            return;
        }
        fArr[0] = l.d(fArr, 0) + 1.0f;
        fArr[1] = l.d(fArr, 1) + f;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void J() {
        this.aM += 1.0f;
        E("le_v8_click_count", this.aM + com.pushsdk.a.d);
    }

    public void K(long j) {
        if (j <= 0) {
            j = SystemClock.elapsedRealtime();
        }
        z("le_v8_main", j);
    }

    public void L(long j) {
        if (j <= 0) {
            j = SystemClock.elapsedRealtime();
        }
        z("le_v8_pre_task", j);
    }

    public void M(long j) {
        if (j > 0) {
            z("le_v8_get_config", j);
        }
    }

    public void N(long j) {
        if (j - this.aF < 1000) {
            ac("le_v8_fp_1");
        }
        z("le_v8_fp", j);
        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
            com.xunmeng.pinduoduo.lego.v8.e.a.b().f("firstPaint", SystemClock.elapsedRealtime() * 1000);
        }
    }

    public void O(long j) {
        z("le_v8_fp_start", j);
    }

    public void P(float f) {
        H("le_v8_fp_expr_duration", f);
    }

    public void Q(float f) {
        H("le_v8_fp_render", f);
    }

    public void S(float f) {
        l.I(this.f7505a, "le_v8_fp_view_pool_hit", Float.valueOf(f));
    }

    public void T(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        l.I(this.f7505a, "le_v8_view_pool_hit", Float.valueOf(cVar.aq()));
        l.I(this.f7505a, "le_v8_view_pool_hit_text", Float.valueOf(cVar.ar(0)));
        l.I(this.f7505a, "le_v8_view_pool_hit_text2", Float.valueOf(cVar.ar(1)));
        l.I(this.f7505a, "le_v8_view_pool_hit_image", Float.valueOf(cVar.ar(2)));
        l.I(this.f7505a, "le_v8_view_pool_hit_yoga", Float.valueOf(cVar.ar(3)));
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void Y(int i) {
        if (i <= this.aS) {
            return;
        }
        this.aS = i;
        this.aT = true;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        z("le_v8_lcp_a", elapsedRealtime);
        if (((float) (elapsedRealtime - this.aF)) < 1000.0f) {
            ac("le_v8_lcp_1");
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void aa(String str) {
        this.aP++;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ab(String str, float f, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int i;
        this.aR += f;
        this.aP--;
        this.aQ++;
        if (this.aK && (i = this.aL) > 0) {
            int i2 = i - 1;
            this.aL = i2;
            if (i2 == 0) {
                Z(cVar);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ac(String str) {
        A(str, 1.0f);
    }

    public void ag() {
        if (!this.aJ && !this.aI && !this.aT) {
            l.I(this.f7505a, "exit_when_loading", Float.valueOf(1.0f));
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.aF;
            PLog.logI("LegoV8.PTracker", "record back event: " + elapsedRealtime, "0");
            if (elapsedRealtime < 1000) {
                l.I(this.f7505a, "exit_when_loading_1", Float.valueOf(1.0f));
            } else if (elapsedRealtime < 2000) {
                l.I(this.f7505a, "exit_when_loading_2", Float.valueOf(1.0f));
            } else if (elapsedRealtime < 3000) {
                l.I(this.f7505a, "exit_when_loading_3", Float.valueOf(1.0f));
            } else if (elapsedRealtime < 5000) {
                l.I(this.f7505a, "exit_when_loading_5", Float.valueOf(1.0f));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ai(ac acVar) {
        if (acVar instanceof q) {
            this.aP += acVar.aj();
            aA(((q) acVar).a());
        }
    }

    public void ak(String str, int i, int i2) {
        if (i == 1) {
            A("bundle_vita", 1.0f);
            A("bundle_cache_time", i2);
            this.aW = 3.0f;
        } else if (i == 2) {
            A("bundle_cache", 1.0f);
            A("bundle_cache_time", i2);
            this.aW = 0.0f;
        } else if (i == 3) {
            A("bundle_download", 1.0f);
            A("bundle_download_time", i2);
            this.aW = 2.0f;
        } else if (i == 4) {
            A("bundle_persistent_cache", 1.0f);
            A("bundle_persistent_cache_time", i2);
            this.aW = 0.0f;
        } else if (i == 5) {
            A("bundle_lds_vita", 1.0f);
            A("bundle_lds_vita_time", i2);
            this.aW = 3.0f;
        } else if (i == 6) {
            A("bundle_content", 1.0f);
            A("bundle_content_time", i2);
            this.aW = 1.0f;
        } else if (i == 7) {
            A("bundle_template", 1.0f);
            A("bundle_template_time", i2);
            this.aW = 4.0f;
        } else {
            A("bundle_error", 1.0f);
        }
        PLog.logI("LegoV8.PTracker", "recordBundleLoad: " + str + ", loadType=" + i + ", timeCost=" + i2, "0");
    }

    public void al(String str) {
        l.I(this.b, "keyboard_monitor_url", str);
    }

    public void am(final int i, final String str, final String str2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        if (!this.aJ) {
            if (this.aD || this.aC != null) {
                int i2 = 1;
                if (!this.f.isEmpty()) {
                    try {
                        LinkedList<Map.Entry> linkedList = new LinkedList();
                        for (Map.Entry<String, float[]> entry : this.f.entrySet()) {
                            linkedList.add(entry);
                        }
                        Collections.sort(linkedList, b.f7510a);
                        float f8 = 0.0f;
                        float f9 = 0.0f;
                        float f10 = 0.0f;
                        float f11 = 0.0f;
                        int i3 = 0;
                        for (Map.Entry entry2 : linkedList) {
                            String str3 = (String) entry2.getKey();
                            float[] fArr = (float[]) entry2.getValue();
                            f8 += l.d(fArr, 0);
                            f10 += l.d(fArr, i2);
                            f9 += l.d(fArr, 2);
                            f11 += l.d(fArr, 3);
                            if (i3 < 10) {
                                float d = l.d(fArr, 0) + l.d(fArr, 2);
                                float d2 = l.d(fArr, i2) + l.d(fArr, 3);
                                int i4 = i3 + 1;
                                this.b.put("le_cell_type_" + i3, str3);
                                this.f7505a.put("le_cell_render_cnt_" + i3, Float.valueOf(d));
                                Map<String, Float> map = this.f7505a;
                                String str4 = "le_cell_render_cost_" + i3;
                                if (d > 0.0f) {
                                    f3 = d2 / d;
                                } else {
                                    f3 = 0.0f;
                                }
                                map.put(str4, Float.valueOf(f3));
                                this.f7505a.put("le_cell_build_cnt_" + i3, Float.valueOf(l.d(fArr, 0)));
                                Map<String, Float> map2 = this.f7505a;
                                String str5 = "le_cell_build_cost_" + i3;
                                if (l.d(fArr, 0) > 0.0f) {
                                    f4 = l.d(fArr, 1) / l.d(fArr, 0);
                                } else {
                                    f4 = 0.0f;
                                }
                                map2.put(str5, Float.valueOf(f4));
                                this.f7505a.put("le_cell_bind_cnt_" + i3, Float.valueOf(l.d(fArr, 2)));
                                Map<String, Float> map3 = this.f7505a;
                                String str6 = "le_cell_bind_cost_" + i3;
                                if (l.d(fArr, 2) > 0.0f) {
                                    f5 = l.d(fArr, 3) / l.d(fArr, 2);
                                } else {
                                    f5 = 0.0f;
                                }
                                map3.put(str6, Float.valueOf(f5));
                                i3 = i4;
                            }
                            i2 = 1;
                        }
                        float f12 = f8 + f9;
                        float f13 = f10 + f11;
                        this.f7505a.put("le_cell_render_cnt", Float.valueOf(f12));
                        Map<String, Float> map4 = this.f7505a;
                        if (f12 > 0.0f) {
                            f = f13 / f12;
                        } else {
                            f = 0.0f;
                        }
                        map4.put("le_cell_render_cost", Float.valueOf(f));
                        this.f7505a.put("le_cell_build_cnt", Float.valueOf(f8));
                        Map<String, Float> map5 = this.f7505a;
                        if (f8 > 0.0f) {
                            f2 = f10 / f8;
                        } else {
                            f2 = 0.0f;
                        }
                        map5.put("le_cell_build_cost", Float.valueOf(f2));
                        this.f7505a.put("le_cell_bind_cnt", Float.valueOf(f9));
                        this.f7505a.put("le_cell_bind_cost", Float.valueOf(f9 > 0.0f ? f11 / f9 : 0.0f));
                    } catch (Exception unused) {
                    }
                }
                Map<String, Float> map6 = this.f7505a;
                int i5 = this.aN;
                if (i5 > 0) {
                    f6 = this.aO / i5;
                } else {
                    f6 = 0.0f;
                }
                l.I(map6, "le_v8_cell_render", Float.valueOf(f6));
                Map<String, Float> map7 = this.f7505a;
                int i6 = this.aQ;
                if (i6 > 0) {
                    f7 = this.aR / i6;
                } else {
                    f7 = 0.0f;
                }
                l.I(map7, "le_v8_pic_download", Float.valueOf(f7));
                l.I(this.f7505a, "le_v8_click_count", Float.valueOf(this.aM));
                l.I(this.f7505a, "le_v8_clicked", Float.valueOf(this.aM > 0.0f ? 1.0f : 0.0f));
                if (!TextUtils.isEmpty(this.e)) {
                    l.I(this.c, "page_name", this.e);
                }
                l.I(this.c, "expr_type", this.d);
                l.I(this.b, "le_v8_sub_type", this.aG);
                l.I(this.b, "le_host_type", this.aH);
                l.I(this.c, "lego_ssr_api", this.i);
                l.I(this.f7505a, "le_v8_lego_cache_enable", Float.valueOf(this.j ? 1.0f : 0.0f));
                l.I(this.f7505a, "le_v8_router_preload", Float.valueOf(this.aU));
                l.I(this.f7505a, "le_v8_is_direct_reach", Float.valueOf(this.aX));
                if (this.aW != -1.0f) {
                    if (this.k) {
                        this.aW = 5.0f;
                    }
                    l.I(this.c, "le_v8_bundle_source", String.valueOf((int) this.aW));
                }
                com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.PTracker", "tags: " + this.c.toString() + ", floatMap: " + this.f7505a.toString() + ", stringMap: " + this.b.toString());
                ThreadPool.getInstance().ioTask(ThreadBiz.Lego, "LegoNewPageTracker#trackPage", new Runnable() { // from class: com.xunmeng.pinduoduo.app_lego.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        com.xunmeng.pinduoduo.lego.dependency.a.g().ab(10278L, a.this.c, a.this.b, null, a.this.f7505a, null, null);
                        if (l.R("cm2", a.this.d) && k.g("ab_lego_android_cm2_pmm_6770", false, a.this.e)) {
                            com.xunmeng.pinduoduo.lego.dependency.a.g().ab(91365L, a.this.c, a.this.b, null, a.this.f7505a, null, null);
                        }
                        if (i != 0) {
                            com.xunmeng.pinduoduo.lego.dependency.a.g().ab(i, a.this.c, a.this.b, null, a.this.f7505a, str, str2);
                        }
                    }
                });
                this.aJ = true;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void an(JSONObject jSONObject) {
        JSONObject optJSONObject = jSONObject.optJSONObject("params");
        JSONObject optJSONObject2 = jSONObject.optJSONObject("tags");
        String optString = jSONObject.optString("pageName");
        int optInt = jSONObject.optInt(GroupMemberFTSPO.GROUP_ID, 10278);
        if (e.b(jSONObject.opt("uploadNow")) && optJSONObject != null) {
            ao(optInt, optString, optJSONObject, optJSONObject2);
            return;
        }
        if (optJSONObject != null) {
            try {
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object opt = optJSONObject.opt(next);
                    if (opt instanceof Number) {
                        this.f7505a.put(next, Float.valueOf(e.a(opt)));
                    } else if (opt instanceof String) {
                        this.b.put(next, (String) opt);
                    }
                }
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                return;
            }
        }
        if (optJSONObject2 != null) {
            Iterator<String> keys2 = optJSONObject2.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                this.c.put(next2, String.valueOf(optJSONObject2.opt(next2)));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ao(int i, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        try {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt = jSONObject.opt(next);
                if (opt instanceof Number) {
                    hashMap2.put(next, Float.valueOf(e.a(opt)));
                } else if (opt instanceof String) {
                    hashMap.put(next, (String) opt);
                }
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        HashMap hashMap3 = new HashMap();
        if (TextUtils.isEmpty(str)) {
            str = this.e;
        }
        l.I(hashMap3, "page_name", str);
        l.I(hashMap3, "lego_ssr_api", this.i);
        l.I(hashMap3, "expr_type", this.d);
        if (jSONObject2 != null) {
            Iterator<String> keys2 = jSONObject2.keys();
            while (keys2.hasNext()) {
                String next2 = keys2.next();
                l.I(hashMap3, next2, String.valueOf(jSONObject2.opt(next2)));
            }
        }
        com.xunmeng.pinduoduo.lego.dependency.a.g().ab(i, hashMap3, hashMap, null, hashMap2, null, null);
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.PTracker", "trackNow groupId: " + i + ", tagMap: " + hashMap3.toString() + ", stringMap: " + hashMap.toString() + ", floatMap: " + hashMap2.toString());
    }

    public void as(boolean z) {
        float f;
        String str;
        Map<String, Float> map = this.f7505a;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        l.I(map, "le_version_reset", Float.valueOf(f));
        if (z) {
            str = "true";
        } else {
            str = "false";
        }
        D("le_version_reset", str);
    }

    public void au(ae aeVar) {
        if (aeVar != null) {
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            for (Integer num : aeVar.o().values()) {
                int b = p.b(num);
                i5++;
                if (b == 1) {
                    i3++;
                } else if (b == 2) {
                    i++;
                } else if (b == 3) {
                    i2++;
                } else if (b == -2) {
                    i6++;
                } else if (b == 8) {
                    i4++;
                }
            }
            int p = aeVar.p();
            A("le_v8_lib_disk_count", i);
            A("le_v8_lib_network_count", i2);
            A("le_v8_lib_vita_count", i3);
            A("le_v8_lib_mem_count", i4);
            A("le_v8_lib_count", i5 + p);
            A("le_v8_lib_inline_count", i6);
            A("le_v8_lib_downloadfailed_count", p);
        }
    }

    public void av(Bundle bundle) {
        if (bundle != null && bundle.containsKey("route_preload_id")) {
            this.aU = 1.0f;
        }
    }

    public void aw(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        this.aX = f;
    }

    public void ax(final String str, final String str2, final int i) {
        final HashMap hashMap = new HashMap();
        final HashMap hashMap2 = new HashMap();
        l.I(hashMap, "lego_ssr_api", this.i);
        l.I(hashMap2, "page_entered", Float.valueOf(1.0f));
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.PTracker", "reportPageEnter:  tags: " + hashMap.toString() + ", floatMap: " + hashMap2.toString());
        ThreadPool.getInstance().ioTask(ThreadBiz.Lego, "LegoNewPageTracker#reportPageEnter", new Runnable() { // from class: com.xunmeng.pinduoduo.app_lego.a.3
            @Override // java.lang.Runnable
            public void run() {
                com.xunmeng.pinduoduo.lego.dependency.a.g().ab(10278L, hashMap, null, null, hashMap2, null, null);
                if (i != 0) {
                    com.xunmeng.pinduoduo.lego.dependency.a.g().ab(i, hashMap, null, null, hashMap2, str, str2);
                }
            }
        });
    }

    public void o(String str, String str2) {
        this.d = str;
        if (l.R("m1", str)) {
            C(str2);
        }
    }

    public void p(String str) {
        if (str == null) {
            str = com.pushsdk.a.d;
        }
        this.i = str;
    }

    public void s(String str, String str2) {
        if (str != null) {
            q(com.xunmeng.pinduoduo.aop_defensor.q.a(r.a(l.l(str)), "pageName"));
        }
        if (str2 != null && TextUtils.isEmpty(this.e)) {
            q(com.xunmeng.pinduoduo.aop_defensor.q.a(r.a(l.l(str2)), "pageName"));
        }
    }

    public void u(long j, boolean z) {
        A("page_start", 1.0f);
        if (!this.f7505a.containsKey("le_v8_oncreate")) {
            float f = (float) (j - this.aF);
            l.I(this.f7505a, "le_v8_oncreate", Float.valueOf(f));
            if (z) {
                l.I(this.f7505a, "le_v8_is_child_page", Float.valueOf(1.0f));
            }
            D("le_v8_oncreate", f + "ms");
        }
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.PTracker", "page start time: " + this.aF);
    }

    public void v() {
        l.I(this.f7505a, "le_v8_invalid_pre_id", Float.valueOf(1.0f));
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public Map<String, Object> y() {
        HashMap hashMap = new HashMap();
        Map<String, Float> map = this.f7505a;
        if (map != null) {
            hashMap.putAll(map);
        }
        Map<String, String> map2 = this.b;
        if (map2 != null) {
            hashMap.putAll(map2);
        }
        Map<String, String> map3 = this.c;
        if (map3 != null) {
            hashMap.putAll(map3);
        }
        return hashMap;
    }

    public void z(String str, long j) {
        if (this.f7505a.containsKey(str)) {
            return;
        }
        float f = (float) (j - this.aF);
        com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.PTracker", "recordTimeStamp: " + str + " = " + f);
        if (f > 0.0f) {
            l.I(this.f7505a, str, Float.valueOf(f));
            D(str, f + "ms");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ int az(Map.Entry entry, Map.Entry entry2) {
        float[] fArr = (float[]) entry.getValue();
        float[] fArr2 = (float[]) entry2.getValue();
        return (int) ((l.d(fArr2, 0) + l.d(fArr2, 2)) - (l.d(fArr, 0) + l.d(fArr, 2)));
    }

    public void A(String str, float f) {
        if (!TextUtils.isEmpty(str)) {
            l.I(this.f7505a, str, Float.valueOf(f));
        }
        D(str, f + com.pushsdk.a.d);
    }

    public void B(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            l.I(this.c, str, str2);
        }
        D(str, str2);
    }

    public void C(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String replaceAll = str.replaceAll("&?_lego_data_model=[^&]*", com.pushsdk.a.d);
        l.I(this.b, "lego_route_url", replaceAll);
        D("lego_route_url", replaceAll);
    }

    public void U(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        float f;
        if (com.xunmeng.pinduoduo.m2.core.a.P()) {
            Map<String, Float> map = this.f7505a;
            if (cVar.b) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            l.I(map, "le_key_attribute_use_style", Float.valueOf(f));
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void W(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.aK = true;
        this.aL = this.aP;
        if (((float) (elapsedRealtime - this.aF)) < 1000.0f) {
            ac("le_v8_fmp_1");
        }
        z("le_v8_fmp", elapsedRealtime);
        af(true);
        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
            com.xunmeng.pinduoduo.lego.v8.e.a.b().f("firstMeaningfulPaint", SystemClock.elapsedRealtime() * 1000);
        }
        if (this.aL == 0) {
            Z(cVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void X() {
        z("le_v8_lcp", SystemClock.elapsedRealtime());
    }

    public void Z(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.aF < 1000) {
            ac("le_v8_onload_1");
        }
        z("le_v8_onload", elapsedRealtime);
        A("le_v8_pic_count", this.aQ);
        cVar.af.i = System.currentTimeMillis();
        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
            com.xunmeng.pinduoduo.lego.v8.e.a.b().f("loadEventStart", SystemClock.elapsedRealtime() * 1000);
        }
        cVar.cv(17);
        cVar.af.j = System.currentTimeMillis();
        if (com.xunmeng.pinduoduo.lego.v8.e.a.b().e()) {
            com.xunmeng.pinduoduo.lego.v8.e.a.b().f("loadEventEnd", SystemClock.elapsedRealtime() * 1000);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ad(String str) {
        if (!TextUtils.isEmpty(str)) {
            Float f = (Float) l.h(this.f7505a, str);
            Map<String, Float> map = this.f7505a;
            float f2 = 1.0f;
            if (f != null) {
                f2 = 1.0f + p.d(f);
            }
            l.I(map, str, Float.valueOf(f2));
            D(str, l.h(this.f7505a, str) + com.pushsdk.a.d);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ae(String str) {
        if (!TextUtils.isEmpty(str) && !this.f7505a.containsKey(str)) {
            float elapsedRealtime = (float) (SystemClock.elapsedRealtime() - this.aF);
            l.I(this.f7505a, str, Float.valueOf(elapsedRealtime));
            D(str, elapsedRealtime + "ms");
        }
    }

    public void ah() {
        z("first_screen", SystemClock.elapsedRealtime());
    }

    public void ap(ak akVar) {
        Map<String, Long> b = akVar.b();
        Map<String, Long> c = akVar.c();
        for (Map.Entry<String, Long> entry : b.entrySet()) {
            A(entry.getKey(), (float) p.c(entry.getValue()));
        }
        for (Map.Entry<String, Long> entry2 : c.entrySet()) {
            A(entry2.getKey(), (float) p.c(entry2.getValue()));
        }
        if (!c.isEmpty()) {
            A("le_v8_deprecated_count", l.M(c));
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ay(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int[] dn = cVar.dn();
        if (dn == null) {
            return;
        }
        final float b = l.b(dn, 0);
        final float b2 = l.b(dn, 2);
        final float b3 = l.b(dn, 1);
        ThreadPool.getInstance().ioTask(ThreadBiz.Lego, "LegoNewPageTracker#trackSuccessive", new Runnable() { // from class: com.xunmeng.pinduoduo.app_lego.a.4
            @Override // java.lang.Runnable
            public void run() {
                Map<String, String> map = a.this.b;
                HashMap hashMap = new HashMap(a.this.c);
                HashMap hashMap2 = new HashMap();
                l.I(hashMap, "lego_ssr_api", a.this.i);
                l.I(hashMap2, "le_v8_c_obj_count", Float.valueOf(b));
                l.I(hashMap2, "le_v8_java_obj_count", Float.valueOf(b2));
                l.I(hashMap2, "le_v8_c_memory", Float.valueOf(b3));
                com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.PTracker", "trackSuccessive groupId: 91502, tagMap: " + hashMap.toString() + ", stringMap: " + map.toString() + ", floatMap: " + hashMap2.toString());
                com.xunmeng.pinduoduo.lego.dependency.a.g().ab(91502L, hashMap, map, null, hashMap2, null, null);
            }
        });
    }

    public void q(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.e = str;
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void aA(Map map) {
        ad.a(this, map);
    }

    public void at(String str) {
        this.aG = str;
    }

    public void n(boolean z) {
        this.aD = z;
    }

    public void aB() {
        ad.b(this);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public int aj() {
        return this.aP;
    }

    public String r() {
        return this.e;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public long w() {
        return this.aF;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public long x() {
        return this.aE;
    }
}
