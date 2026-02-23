package com.xunmeng.pinduoduo.image_search.b;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.aop_defensor.l;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private boolean i;
    private int j;
    private int k;
    private int l;
    private int m;
    private float n;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.image_search.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0683a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f16414a = new a();
    }

    public void b() {
        try {
            String y = com.xunmeng.pinduoduo.apollo.a.l().y("search.image_search_upload_process_img", com.pushsdk.a.d);
            if (!TextUtils.isEmpty(y)) {
                PLog.logI("ImageSearch.UploadImageProcessConfig", y, "0");
                JSONObject jSONObject = new JSONObject(y);
                this.j = jSONObject.optInt("min_edge", CommandConfig.VIDEO_DUMP);
                this.k = jSONObject.optInt("max_edge", 800);
                this.l = jSONObject.optInt("compress_quality", 90);
                this.m = jSONObject.optInt("max_data_size", 1048576);
                this.n = (float) jSONObject.optDouble("limit_edge_ratio", 8.0d);
            }
        } catch (Exception e) {
            PLog.logI("ImageSearch.UploadImageProcessConfig", l.s(e), "0");
        }
    }

    public int e() {
        if (!this.i) {
            return 100;
        }
        return this.l;
    }

    public int f() {
        if (!this.i) {
            return 307200;
        }
        return this.m;
    }

    private a() {
        this.i = true;
        this.j = CommandConfig.VIDEO_DUMP;
        this.k = 800;
        this.l = 90;
        this.m = 1048576;
        this.n = 8.0f;
        b();
    }

    public static a a() {
        return C0683a.f16414a;
    }

    public int c() {
        return this.j;
    }

    public int d() {
        return this.k;
    }

    public float g() {
        return this.n;
    }

    public boolean h() {
        return this.i;
    }
}
