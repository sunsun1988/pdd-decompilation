package com.xunmeng.pinduoduo.image_search.new_version;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_search_common.g.n;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class bl extends com.xunmeng.pinduoduo.av.a {
    private final String e;
    private final com.xunmeng.pinduoduo.image_search.entity.i f;
    private com.xunmeng.pinduoduo.image_search.entity.f h;
    private final com.xunmeng.pinduoduo.image_search.e.a i;
    private Map<String, com.xunmeng.pinduoduo.av.a> k;

    public bl(String str, com.xunmeng.pinduoduo.image_search.entity.i iVar, com.xunmeng.pinduoduo.image_search.entity.f fVar, com.xunmeng.pinduoduo.image_search.e.a aVar) {
        super("SendCaptureSnapshotTaskV2");
        this.e = str;
        this.f = iVar;
        this.i = aVar;
        this.h = fVar;
    }

    private void l() {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        PLog.logI("Pdd.SendCaptureSnapshotTaskV2", "processImageForMotionDetection:: Use ByteBuffer data to upload with: " + this.h.toString(), "0");
        Bitmap m = m(this.h, y.a().c());
        if (m == null) {
            o(this.f, 3);
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073KO", "0");
            return;
        }
        final long elapsedRealtime2 = SystemClock.elapsedRealtime();
        byte[] d = com.xunmeng.pinduoduo.image_search.h.h.d(m, y.a().d());
        if (d == null) {
            o(this.f, 4);
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073KV", "0");
            return;
        }
        PLog.logE("Pdd.SendCaptureSnapshotTaskV2", "imageData size " + d.length, "0");
        final long elapsedRealtime3 = SystemClock.elapsedRealtime();
        String e = this.i.e(this.f.m());
        n.a i = com.xunmeng.pinduoduo.app_search_common.g.n.b().f(com.xunmeng.pinduoduo.image_search.constants.b.e()).i("count", Long.toString(this.f.m()));
        if (e == null) {
            e = " ";
        }
        String f = i.i("first_img", e).j("second_img", d).n().f();
        PLog.logI("Pdd.SendCaptureSnapshotTaskV2", "processImageForMotionDetection:: UploadImageModel response " + f, "0");
        if (!TextUtils.isEmpty(f)) {
            x xVar = (x) JSONFormatUtils.fromJson(f, x.class);
            if (xVar != null) {
                final long elapsedRealtime4 = SystemClock.elapsedRealtime();
                this.f.l(xVar);
                o(this.f, 2);
                final int length = d.length;
                ThreadPool.getInstance().computeTask(ThreadBiz.Search, "SendCaptureSnapshotTask#process", new Runnable(this, elapsedRealtime, elapsedRealtime2, elapsedRealtime3, elapsedRealtime4, length) { // from class: com.xunmeng.pinduoduo.image_search.new_version.bm

                    /* renamed from: a  reason: collision with root package name */
                    private final bl f16547a;
                    private final long b;
                    private final long c;
                    private final long d;
                    private final long e;
                    private final int f;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f16547a.d(this.b, this.c, this.d, this.e, this.f);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16547a = this;
                        this.b = elapsedRealtime;
                        this.c = elapsedRealtime2;
                        this.d = elapsedRealtime3;
                        this.e = elapsedRealtime4;
                        this.f = length;
                    }
                });
                return;
            }
            o(this.f, 6);
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073Li", "0");
            return;
        }
        o(this.f, 7);
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073Lj", "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n */
    public void d(long j, long j2, long j3, long j4, long j5) {
        HashMap hashMap = new HashMap();
        if (j2 > j) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image_search_snapshot_upload_scale_cost_time", Float.valueOf((float) (j2 - j)));
        }
        if (j3 > j2) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image_search_snapshot_upload_compress_cost_time", Float.valueOf((float) (j3 - j2)));
        }
        if (j4 > j3) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image_search_snapshot_upload_file_cost_time", Float.valueOf((float) (j4 - j3)));
        }
        if (j4 > j) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image_search_snapshot_upload_all_processes_cost_time", Float.valueOf((float) (j4 - j)));
        }
        if (j5 > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "image_search_snapshot_upload_file_size", Float.valueOf((float) j5));
        }
        if (!hashMap.isEmpty()) {
            com.xunmeng.pinduoduo.app_apm_page.apm.page.d.a("image_search_snapshot_upload", hashMap);
            StringBuilder sb = new StringBuilder();
            for (Map.Entry entry : hashMap.entrySet()) {
                sb.append((String) entry.getKey());
                sb.append("=");
                sb.append(entry.getValue());
                sb.append("; ");
            }
            PLog.logI("Pdd.SendCaptureSnapshotTaskV2", sb.toString(), "0");
        }
    }

    private void o(com.xunmeng.pinduoduo.image_search.entity.i iVar, int i) {
        com.xunmeng.pinduoduo.image_search.e.a aVar = this.i;
        if (aVar != null) {
            aVar.b(iVar, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.av.a
    /* renamed from: a */
    public Object[] b(Object[] objArr) {
        if (com.xunmeng.pinduoduo.image_search.h.k.o() && z()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Kg", "0");
            return new Object[0];
        }
        try {
            l();
            if (this.k != null) {
                Logger.logI("Pdd.SendCaptureSnapshotTaskV2", "remove task id: " + this.e, "0");
                this.k.remove(this.e);
            }
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.crash.core.a.l().v(e);
            Logger.e("Pdd.SendCaptureSnapshotTaskV2", e);
        }
        return new Object[0];
    }

    private Bitmap m(com.xunmeng.pinduoduo.image_search.entity.f fVar, int i) {
        float f;
        if (fVar.q()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073Lk", "0");
            return null;
        }
        Bitmap v = fVar.v();
        if (v == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00073Lu", "0");
            return null;
        }
        int width = v.getWidth();
        int height = v.getHeight();
        PLog.logI("Pdd.SendCaptureSnapshotTaskV2", "getScaledCaptureSnapshot:: The original width = " + width + "; the original height = " + height, "0");
        boolean z = false;
        Matrix matrix = new Matrix();
        if (width > i || height > i) {
            float f2 = i;
            if (width >= height) {
                f = width;
            } else {
                f = height;
            }
            float f3 = f2 / f;
            PLog.logI("Pdd.SendCaptureSnapshotTaskV2", "getScaledCaptureSnapshot:: Need to scale the image, and the ratio of scaling the image is: " + f3, "0");
            matrix.postScale(f3, f3);
            z = true;
        }
        if (fVar.m()) {
            return com.xunmeng.pinduoduo.image_search.h.h.b(v, 180, true, false, true, matrix);
        }
        if (z) {
            return Bitmap.createBitmap(v, 0, 0, width, height, matrix, true);
        }
        return v;
    }

    public void c(Map<String, com.xunmeng.pinduoduo.av.a> map) {
        this.k = map;
    }
}
