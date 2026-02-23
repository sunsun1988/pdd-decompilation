package com.xunmeng.pinduoduo.threadpool;

import android.util.SparseArray;
import java.util.Queue;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class aa {
    private static final byte[] b;
    private final Object c = new Object();
    private final byte[] d = new byte[SubThreadBiz.valuesCustom().length];
    private final SparseArray<Queue<a>> e = new SparseArray<>(0);
    private final ax f;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        SubThreadBiz f22804a;
        String b;
        Runnable c;
        boolean d;
        long e;

        public String toString() {
            return "TaskRecord{threadBiz=" + this.f22804a + ", name='" + this.b + "', r=" + this.c + ", tart=" + this.e + '}';
        }
    }

    public void a(SubThreadBiz subThreadBiz) {
        a aVar;
        w.a("TP.NBM", "onBizEndExecute " + subThreadBiz.name());
        synchronized (this.c) {
            byte[] bArr = this.d;
            int ordinal = subThreadBiz.ordinal();
            bArr[ordinal] = (byte) (bArr[ordinal] - 1);
            if (this.d[subThreadBiz.ordinal()] < 0) {
                w.e("TP.NBM", subThreadBiz.getName() + " concurrency:" + ((int) this.d[subThreadBiz.ordinal()]));
            }
            Queue<a> queue = this.e.get(subThreadBiz.ordinal());
            if (queue != null) {
                aVar = queue.poll();
            } else {
                aVar = null;
            }
            if (aVar != null) {
                byte[] bArr2 = this.d;
                int ordinal2 = subThreadBiz.ordinal();
                bArr2[ordinal2] = (byte) (bArr2[ordinal2] + 1);
            }
        }
        if (aVar != null) {
            w.c("TP.NBM", "onBizEndExecute and runNonBlockTaskImmediately:" + aVar.b);
            this.f.a(aVar.f22804a, aVar.b, aVar.c, aVar.d);
        }
    }

    static {
        byte[] bArr = new byte[SubThreadBiz.valuesCustom().length];
        b = bArr;
        bArr[SubThreadBiz.StartUpSingle.ordinal()] = 1;
        bArr[SubThreadBiz.InitMeco.ordinal()] = 1;
        bArr[SubThreadBiz.ChatSyncTask.ordinal()] = 1;
        bArr[SubThreadBiz.ChatMSQueue.ordinal()] = 1;
        bArr[SubThreadBiz.Au.ordinal()] = 1;
        bArr[SubThreadBiz.LiveAPM.ordinal()] = 1;
        bArr[SubThreadBiz.MarketPush.ordinal()] = 1;
        bArr[SubThreadBiz.PxqCommon.ordinal()] = 1;
        bArr[SubThreadBiz.JsApiWorker.ordinal()] = 1;
        bArr[SubThreadBiz.EffectDownload.ordinal()] = 1;
        bArr[SubThreadBiz.IPCInvokerBindService.ordinal()] = 1;
        bArr[SubThreadBiz.EffectNativeMonitor.ordinal()] = 1;
        bArr[SubThreadBiz.PlayerSdk.ordinal()] = 3;
        bArr[SubThreadBiz.GaleriePartTask.ordinal()] = 6;
        bArr[SubThreadBiz.Test.ordinal()] = 8;
        bArr[SubThreadBiz.PlayerRelease.ordinal()] = 8;
        bArr[SubThreadBiz.PapmWorker.ordinal()] = 16;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public aa(ax axVar) {
        this.f = axVar;
    }
}
