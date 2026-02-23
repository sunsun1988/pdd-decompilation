package com.xunmeng.pinduoduo.common.upload.task;

import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.common.upload.constants.UploadFileConstant;
import com.xunmeng.pinduoduo.common.upload.entity.k;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private final com.xunmeng.pinduoduo.common.upload.entity.d f13839a;
    private final com.xunmeng.pinduoduo.common.upload.a.c b;
    private final UploadFileConstant.UploadTaskType c;
    private Map<Integer, Long> d = new HashMap();

    @Override // java.lang.Runnable
    public void run() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073db\u0005\u0007%s", "0", Thread.currentThread().getName());
        if (this.c != UploadFileConstant.UploadTaskType.VIDEO_UPLOAD && this.c != UploadFileConstant.UploadTaskType.FILE_UPLOAD) {
            if (this.c == UploadFileConstant.UploadTaskType.VIDEO_PIPELINE_UPLOAD) {
                f();
            }
        } else {
            e();
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073dc\u0005\u0007%s", "0", Thread.currentThread().getName());
    }

    private void e() {
        long a2;
        do {
            Pair<Integer, k> h = this.b.h(this.d);
            if (p.b((Integer) h.first) == 0) {
                if (h.second != null && this.b.d(true, (k) h.second)) {
                    this.f13839a.al();
                    this.f13839a.bW().countDown();
                    return;
                }
                return;
            }
            a2 = this.b.a(p.b((Integer) h.first));
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073df\u0005\u0007%d", "0", Long.valueOf(a2));
        } while (a2 < this.f13839a.be());
        this.f13839a.bW().countDown();
    }

    private void f() {
        while (true) {
            Pair<Integer, k> g = this.b.g(this.d);
            if (p.b((Integer) g.first) == 0) {
                if (g.second != null && this.b.d(true, (k) g.second)) {
                    this.f13839a.al();
                    this.f13839a.bW().countDown();
                    return;
                }
                return;
            }
            long a2 = this.b.a(p.b((Integer) g.first));
            int decrementAndGet = this.f13839a.ck().decrementAndGet();
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073dg\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(decrementAndGet), Long.valueOf(a2));
            if (this.f13839a.ci() && decrementAndGet == 0) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073dh", "0");
                this.f13839a.bW().countDown();
                return;
            }
        }
    }

    public a(com.xunmeng.pinduoduo.common.upload.entity.d dVar, com.xunmeng.pinduoduo.common.upload.a.c cVar, UploadFileConstant.UploadTaskType uploadTaskType) {
        this.f13839a = dVar;
        this.b = cVar;
        this.c = uploadTaskType;
    }
}
