package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a;

import android.text.TextUtils;
import android.util.Log;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private boolean g;
    private boolean h;
    private final d i;
    private final AtomicInteger j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        static b f9805a = new b();
    }

    public static void e(Exception exc) {
        HashMap hashMap = new HashMap(2);
        l.I(hashMap, "errorStack", Log.getStackTraceString(exc));
        com.xunmeng.pinduoduo.common.track.a.a().c(NewBaseApplication.getContext()).e(com.xunmeng.pinduoduo.basekit.commonutil.b.a("30007")).d(25).g(hashMap).l();
    }

    /* JADX WARN: Code restructure failed: missing block: B:132:0x0290, code lost:
        if (r4 != null) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02a7 A[Catch: all -> 0x02b8, TryCatch #5 {, blocks: (B:4:0x0005, B:8:0x0017, B:10:0x0028, B:26:0x0065, B:28:0x0076, B:29:0x0079, B:34:0x008c, B:36:0x009d, B:37:0x00a0, B:43:0x00e2, B:45:0x00f3, B:47:0x00f8, B:48:0x00fe, B:54:0x0112, B:56:0x0123, B:58:0x0128, B:59:0x012e, B:137:0x0296, B:139:0x02a7, B:141:0x02ac, B:143:0x02b4, B:144:0x02b7, B:127:0x0274, B:129:0x0285, B:131:0x028a, B:106:0x0247, B:101:0x022b, B:103:0x023c, B:105:0x0241), top: B:152:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02ac A[Catch: all -> 0x02b8, TryCatch #5 {, blocks: (B:4:0x0005, B:8:0x0017, B:10:0x0028, B:26:0x0065, B:28:0x0076, B:29:0x0079, B:34:0x008c, B:36:0x009d, B:37:0x00a0, B:43:0x00e2, B:45:0x00f3, B:47:0x00f8, B:48:0x00fe, B:54:0x0112, B:56:0x0123, B:58:0x0128, B:59:0x012e, B:137:0x0296, B:139:0x02a7, B:141:0x02ac, B:143:0x02b4, B:144:0x02b7, B:127:0x0274, B:129:0x0285, B:131:0x028a, B:106:0x0247, B:101:0x022b, B:103:0x023c, B:105:0x0241), top: B:152:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b4 A[Catch: all -> 0x02b8, TryCatch #5 {, blocks: (B:4:0x0005, B:8:0x0017, B:10:0x0028, B:26:0x0065, B:28:0x0076, B:29:0x0079, B:34:0x008c, B:36:0x009d, B:37:0x00a0, B:43:0x00e2, B:45:0x00f3, B:47:0x00f8, B:48:0x00fe, B:54:0x0112, B:56:0x0123, B:58:0x0128, B:59:0x012e, B:137:0x0296, B:139:0x02a7, B:141:0x02ac, B:143:0x02b4, B:144:0x02b7, B:127:0x0274, B:129:0x0285, B:131:0x028a, B:106:0x0247, B:101:0x022b, B:103:0x023c, B:105:0x0241), top: B:152:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01e3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0191 A[Catch: all -> 0x021a, Exception -> 0x021e, TryCatch #11 {Exception -> 0x021e, all -> 0x021a, blocks: (B:68:0x0155, B:70:0x015b, B:72:0x0163, B:75:0x018b, B:77:0x0191, B:79:0x0197, B:80:0x01a8, B:82:0x01ac, B:73:0x017b), top: B:155:0x0155 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void k(int r22, boolean r23, java.io.File r24, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a.a r25) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a.b.k(int, boolean, java.io.File, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a.a):void");
    }

    private void l(boolean z, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a.a aVar) {
        if (this.h == z) {
            if (!this.g) {
                this.i.a(z);
                return;
            }
            return;
        }
        this.h = z;
        this.i.a(z);
        aVar.a(z);
        this.g = true;
    }

    public void b() {
        this.j.incrementAndGet();
    }

    public void c() {
        if (this.g) {
            this.j.set(0);
            this.i.c();
            this.g = false;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072U1", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(boolean z, File file, com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a.a aVar) {
        k(this.j.incrementAndGet(), z, file, aVar);
    }

    private b() {
        this.i = new d(16000, 4, 2);
        this.j = new AtomicInteger(0);
    }

    public void d(final boolean z, String str, final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a.a aVar) {
        if (!TextUtils.isEmpty(str)) {
            final File file = new File(str);
            if (l.G(file)) {
                ThreadPool.getInstance().computeTask(ThreadBiz.Chat, "AudioPlayHelper#playAudioFile", new Runnable(this, z, file, aVar) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.Component.inputPanelComponent.a.c

                    /* renamed from: a  reason: collision with root package name */
                    private final b f9806a;
                    private final boolean b;
                    private final File c;
                    private final a d;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f9806a.f(this.b, this.c, this.d);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9806a = this;
                        this.b = z;
                        this.c = file;
                        this.d = aVar;
                    }
                });
            }
        }
    }

    public static b a() {
        return a.f9805a;
    }
}
