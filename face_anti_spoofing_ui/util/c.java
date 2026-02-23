package com.xunmeng.pinduoduo.face_anti_spoofing_ui.util;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private float A;
    private final boolean C;

    /* renamed from: a  reason: collision with root package name */
    public int f14866a;
    private long p;
    private long r;
    private long u;
    private float v;
    private long w;
    private float x;
    private long y;
    private float z;
    private final Map<String, Float> q = new HashMap();
    private final Map<String, String> s = new HashMap();
    private final Map<String, Float> t = new HashMap();
    private final Map<String, Float> B = new HashMap();

    public String h() {
        return String.valueOf(this.v);
    }

    public String m() {
        return String.valueOf(this.x + this.z);
    }

    public void n(int i) {
        l.I(this.B, "action_total_time", Float.valueOf(this.v));
        l.I(this.B, "detect_times", Float.valueOf(i));
        l.I(this.B, "zip_upload_time", Float.valueOf(this.x));
        l.I(this.B, "server_time", Float.valueOf(this.z));
        l.I(this.B, "total_time", Float.valueOf(this.A));
        if (b.g()) {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "face_app_id", com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.c.a().c().d);
            String str = "2";
            l.I(hashMap, "model_version", "2");
            if (this.C) {
                str = GalerieService.APPID_C;
            }
            l.I(hashMap, "face_detection_model_version", str);
            l.I(hashMap, "report_type", "performance");
            com.aimi.android.common.cmt.a.a().A(10788L, hashMap, hashMap, this.B);
            return;
        }
        com.aimi.android.common.cmt.a.a().C(10788L, null, this.B);
    }

    public void o(int i) {
        String str;
        HashMap hashMap = new HashMap();
        if (this.C) {
            str = GalerieService.APPID_C;
        } else {
            str = "2";
        }
        l.I(hashMap, "face_detection_model_version", str);
        l.I(hashMap, "result_code", String.valueOf(i));
        l.I(hashMap, "report_type", "result");
        com.aimi.android.common.cmt.a.a().I(10788L, hashMap, hashMap);
    }

    public c(boolean z) {
        this.C = z;
    }

    public void b() {
        this.p = System.currentTimeMillis();
    }

    public void c() {
        l.I(this.q, "face_anti_spoofing_model_time", Float.valueOf(((float) (System.currentTimeMillis() - this.p)) / 1000.0f));
        HashMap hashMap = new HashMap();
        l.I(hashMap, "model_version", "2");
        com.aimi.android.common.cmt.a.a().C(10788L, hashMap, this.q);
    }

    public void d() {
        this.r = System.currentTimeMillis();
    }

    public void e() {
        l.I(this.t, "detect_time", Float.valueOf(((float) (System.currentTimeMillis() - this.r)) / 1000.0f));
        String str = "2";
        l.I(this.s, "model_version", "2");
        l.I(this.s, "action_type", String.valueOf(this.f14866a));
        l.I(this.s, "report_type", "performance_action");
        Map<String, String> map = this.s;
        if (this.C) {
            str = GalerieService.APPID_C;
        }
        l.I(map, "face_detection_model_version", str);
        com.aimi.android.common.cmt.a a2 = com.aimi.android.common.cmt.a.a();
        Map<String, String> map2 = this.s;
        a2.A(10788L, map2, map2, this.t);
    }

    public void f() {
        this.u = System.currentTimeMillis();
    }

    public void g() {
        this.v = ((float) (System.currentTimeMillis() - this.u)) / 1000.0f;
    }

    public void i() {
        this.w = System.currentTimeMillis();
    }

    public void j() {
        this.x = ((float) (System.currentTimeMillis() - this.w)) / 1000.0f;
    }

    public void k() {
        this.y = System.currentTimeMillis();
    }

    public void l() {
        long currentTimeMillis = System.currentTimeMillis();
        this.z = ((float) (currentTimeMillis - this.y)) / 1000.0f;
        this.A = ((float) (currentTimeMillis - this.u)) / 1000.0f;
    }
}
