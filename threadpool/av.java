package com.xunmeng.pinduoduo.threadpool;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class av {

    /* renamed from: a  reason: collision with root package name */
    static byte[] f22814a = new byte[ThreadType.values().length];
    private final TrackScenerio f;
    private final int g;
    private boolean h = false;
    private volatile boolean i = false;
    private final Queue<at> j = new ConcurrentLinkedQueue();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.threadpool.av$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f22815a;

        static {
            int[] iArr = new int[TrackScenerio.values().length];
            f22815a = iArr;
            try {
                iArr[TrackScenerio.Scenerio_Startup.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f22815a[TrackScenerio.Scenerio_Power.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f22815a[TrackScenerio.Scenerio_Global.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f22815a[TrackScenerio.Scenerio_Concurrency.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void k() {
        synchronized (av.class) {
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f22815a, this.f.ordinal());
            int i = 0;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        if (b == 4) {
                            byte[] bArr = f22814a;
                            int ordinal = ThreadType.IoThread.ordinal();
                            bArr[ordinal] = (byte) (bArr[ordinal] + 1);
                            byte[] bArr2 = f22814a;
                            int ordinal2 = ThreadType.ComputeThread.ordinal();
                            bArr2[ordinal2] = (byte) (bArr2[ordinal2] + 1);
                            byte[] bArr3 = f22814a;
                            int ordinal3 = ThreadType.ScheduledThread.ordinal();
                            bArr3[ordinal3] = (byte) (bArr3[ordinal3] + 1);
                        }
                    } else {
                        while (i < ThreadType.values().length) {
                            byte[] bArr4 = f22814a;
                            bArr4[i] = (byte) (bArr4[i] + 1);
                            i++;
                        }
                    }
                } else {
                    byte[] bArr5 = f22814a;
                    int ordinal4 = ThreadType.MainThread.ordinal();
                    bArr5[ordinal4] = (byte) (bArr5[ordinal4] + 1);
                    byte[] bArr6 = f22814a;
                    int ordinal5 = ThreadType.IoThread.ordinal();
                    bArr6[ordinal5] = (byte) (bArr6[ordinal5] + 1);
                    byte[] bArr7 = f22814a;
                    int ordinal6 = ThreadType.ComputeThread.ordinal();
                    bArr7[ordinal6] = (byte) (bArr7[ordinal6] + 1);
                    byte[] bArr8 = f22814a;
                    int ordinal7 = ThreadType.ScheduledThread.ordinal();
                    bArr8[ordinal7] = (byte) (bArr8[ordinal7] + 1);
                    byte[] bArr9 = f22814a;
                    int ordinal8 = ThreadType.SingleThread.ordinal();
                    bArr9[ordinal8] = (byte) (bArr9[ordinal8] + 1);
                    byte[] bArr10 = f22814a;
                    int ordinal9 = ThreadType.WorkerHandlerThread.ordinal();
                    bArr10[ordinal9] = (byte) (bArr10[ordinal9] + 1);
                }
            } else {
                while (i < ThreadType.values().length) {
                    if (i != ThreadType.MainThread.ordinal()) {
                        byte[] bArr11 = f22814a;
                        bArr11[i] = (byte) (bArr11[i] + 1);
                    }
                    i++;
                }
            }
        }
    }

    private void l() {
        synchronized (av.class) {
            int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f22815a, this.f.ordinal());
            int i = 0;
            if (b != 1) {
                if (b != 2) {
                    if (b != 3) {
                        if (b == 4) {
                            byte[] bArr = f22814a;
                            int ordinal = ThreadType.IoThread.ordinal();
                            bArr[ordinal] = (byte) (bArr[ordinal] - 1);
                            byte[] bArr2 = f22814a;
                            int ordinal2 = ThreadType.ComputeThread.ordinal();
                            bArr2[ordinal2] = (byte) (bArr2[ordinal2] - 1);
                            byte[] bArr3 = f22814a;
                            int ordinal3 = ThreadType.ScheduledThread.ordinal();
                            bArr3[ordinal3] = (byte) (bArr3[ordinal3] - 1);
                        }
                    } else {
                        while (i < ThreadType.values().length) {
                            byte[] bArr4 = f22814a;
                            bArr4[i] = (byte) (bArr4[i] - 1);
                            i++;
                        }
                    }
                } else {
                    byte[] bArr5 = f22814a;
                    int ordinal4 = ThreadType.MainThread.ordinal();
                    bArr5[ordinal4] = (byte) (bArr5[ordinal4] - 1);
                    byte[] bArr6 = f22814a;
                    int ordinal5 = ThreadType.IoThread.ordinal();
                    bArr6[ordinal5] = (byte) (bArr6[ordinal5] - 1);
                    byte[] bArr7 = f22814a;
                    int ordinal6 = ThreadType.ComputeThread.ordinal();
                    bArr7[ordinal6] = (byte) (bArr7[ordinal6] - 1);
                    byte[] bArr8 = f22814a;
                    int ordinal7 = ThreadType.ScheduledThread.ordinal();
                    bArr8[ordinal7] = (byte) (bArr8[ordinal7] - 1);
                    byte[] bArr9 = f22814a;
                    int ordinal8 = ThreadType.SingleThread.ordinal();
                    bArr9[ordinal8] = (byte) (bArr9[ordinal8] - 1);
                    byte[] bArr10 = f22814a;
                    int ordinal9 = ThreadType.WorkerHandlerThread.ordinal();
                    bArr10[ordinal9] = (byte) (bArr10[ordinal9] - 1);
                }
            } else {
                while (i < ThreadType.values().length) {
                    if (i != ThreadType.MainThread.ordinal()) {
                        byte[] bArr11 = f22814a;
                        bArr11[i] = (byte) (bArr11[i] - 1);
                    }
                    i++;
                }
            }
        }
    }

    private boolean m(at atVar) {
        if (f22814a[atVar.d.ordinal()] > 0) {
            return true;
        }
        return false;
    }

    public void b() {
        if (!this.i && !Utils.IS_MARKET) {
            w.b("TP.Tracker", "beginTrackTasks " + this.f);
            this.j.clear();
            this.i = true;
            k();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Deprecated
    public bc c() {
        if (!this.i) {
            return new bc(new HashMap(), false);
        }
        w.b("TP.Tracker", "endTrackTasks " + this.f);
        this.i = false;
        l();
        HashMap hashMap = new HashMap();
        while (!this.j.isEmpty()) {
            at poll = this.j.poll();
            if (poll != null) {
                List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, poll.f22811a);
                if (list == null) {
                    list = new ArrayList();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, poll.f22811a, list);
                }
                list.add(poll);
            }
        }
        bc bcVar = new bc(hashMap, this.h);
        this.h = false;
        return bcVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Queue<at> d() {
        w.b("TP.Tracker", "endTrackTasks " + this.f);
        if (this.i) {
            this.i = false;
            l();
        }
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public av(TrackScenerio trackScenerio, int i) {
        this.f = trackScenerio;
        this.g = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void e(at atVar) {
        if (m(atVar)) {
            if (this.j.size() >= this.g) {
                this.h = true;
            } else {
                this.j.offer(atVar);
            }
        }
    }
}
