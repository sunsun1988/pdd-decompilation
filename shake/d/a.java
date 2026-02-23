package com.xunmeng.pinduoduo.shake.d;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import com.xunmeng.pinduoduo.sensitive_api.p;
import com.xunmeng.pinduoduo.shake.d.e;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.UUID;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends e implements SensorEventListener {
    private int h;
    private final c i;
    private SensorManager j;
    private Sensor k;
    private HandlerThread l;
    private Handler m;
    private final String n;
    private boolean o;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        private C0849a c;

        C0849a a() {
            C0849a c0849a = this.c;
            if (c0849a == null) {
                return new C0849a();
            }
            this.c = c0849a.c;
            return c0849a;
        }

        void b(C0849a c0849a) {
            c0849a.c = this.c;
            this.c = c0849a;
        }

        b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c {
        private final b e = new b();
        private C0849a f;
        private C0849a g;
        private int h;
        private int i;

        /* JADX INFO: Access modifiers changed from: package-private */
        public void b() {
            while (true) {
                C0849a c0849a = this.f;
                if (c0849a != null) {
                    this.f = c0849a.c;
                    this.e.b(c0849a);
                } else {
                    this.g = null;
                    this.h = 0;
                    this.i = 0;
                    return;
                }
            }
        }

        void c(long j) {
            C0849a c0849a;
            while (this.h >= 4 && (c0849a = this.f) != null && j - c0849a.f20680a > 0) {
                C0849a c0849a2 = this.f;
                if (c0849a2.b) {
                    this.i--;
                }
                this.h--;
                C0849a c0849a3 = c0849a2.c;
                this.f = c0849a3;
                if (c0849a3 == null) {
                    this.g = null;
                }
                this.e.b(c0849a2);
            }
        }

        boolean d() {
            C0849a c0849a = this.g;
            if (c0849a != null && this.f != null && c0849a.f20680a - this.f.f20680a >= 250000000) {
                int i = this.i;
                int i2 = this.h;
                if (i >= (i2 >> 1) + (i2 >> 2)) {
                    return true;
                }
            }
            return false;
        }

        c() {
        }

        void a(long j, boolean z) {
            c(j - 500000000);
            C0849a a2 = this.e.a();
            a2.f20680a = j;
            a2.b = z;
            a2.c = null;
            C0849a c0849a = this.g;
            if (c0849a != null) {
                c0849a.c = a2;
            }
            this.g = a2;
            if (this.f == null) {
                this.f = a2;
            }
            this.h++;
            if (z) {
                this.i++;
            }
        }
    }

    private synchronized Handler q() {
        Handler handler = this.m;
        if (handler != null) {
            return handler;
        }
        this.l = ThreadPool.getInstance().getSubBizHandlerThread(SubThreadBiz.PopupDetector, this.n);
        Handler newHandler2 = ThreadPool.getInstance().newHandler2(ThreadBiz.Popup, this.l.getLooper(), "DefaultShakeDetector");
        this.m = newHandler2;
        return newHandler2;
    }

    @Override // com.xunmeng.pinduoduo.shake.d.e
    public synchronized boolean a(SensorManager sensorManager) {
        if (this.k != null) {
            return true;
        }
        Sensor a2 = p.a(sensorManager, 1, "com.xunmeng.pinduoduo.shake.d.a_6");
        this.k = a2;
        if (a2 != null) {
            this.j = sensorManager;
            return p.c(sensorManager, this, a2, 0, q(), "com.xunmeng.pinduoduo.shake.d.a_6");
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.shake.d.e
    public synchronized void b() {
        SensorManager sensorManager = this.j;
        if (sensorManager != null && this.k != null) {
            Handler q = q();
            c cVar = this.i;
            cVar.getClass();
            q.post(com.xunmeng.pinduoduo.shake.d.b.a(cVar));
            sensorManager.unregisterListener(this, this.k);
            this.j = null;
            this.k = null;
        }
        Handler handler = this.m;
        if (handler != null) {
            handler.removeCallbacksAndMessages(this);
        }
        if (this.l != null) {
            ThreadPool.getInstance().destroyBizHandlerThread(ThreadBiz.Popup, this.n);
        }
        this.m = null;
        this.l = null;
        this.o = false;
    }

    @Override // com.xunmeng.pinduoduo.shake.d.e
    public synchronized void d() {
        this.o = true;
        SensorManager sensorManager = this.j;
        if (sensorManager != null) {
            Handler q = q();
            c cVar = this.i;
            cVar.getClass();
            q.post(d.a(cVar));
            sensorManager.unregisterListener(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.shake.d.e
    public synchronized void e() {
        Sensor sensor;
        this.o = false;
        SensorManager sensorManager = this.j;
        if (sensorManager != null && (sensor = this.k) != null) {
            p.c(sensorManager, this, sensor, 0, q(), "com.xunmeng.pinduoduo.shake.d.a_6");
        }
    }

    private boolean p(SensorEvent sensorEvent) {
        float f = sensorEvent.values[0];
        float f2 = sensorEvent.values[1];
        float f3 = sensorEvent.values[2];
        int i = this.h;
        if ((f * f) + (f2 * f2) + (f3 * f3) <= i * i) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.shake.d.e
    public void c(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    this.h = 13;
                    return;
                } else {
                    this.h = 15;
                    return;
                }
            }
            this.h = 13;
            return;
        }
        this.h = 11;
    }

    public a(e.a aVar) {
        super(aVar);
        this.h = 13;
        this.i = new c();
        this.l = null;
        this.n = UUID.randomUUID().toString();
        this.o = false;
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        boolean p = p(sensorEvent);
        this.i.a(sensorEvent.timestamp, p);
        if (this.i.d()) {
            this.i.b();
            e.a aVar = this.g;
            aVar.getClass();
            com.xunmeng.pinduoduo.operation.a.b.d("DefaultShakeDetector#hearShake", com.xunmeng.pinduoduo.shake.d.c.a(aVar));
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.shake.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0849a {

        /* renamed from: a  reason: collision with root package name */
        long f20680a;
        boolean b;
        C0849a c;

        C0849a() {
        }
    }

    @Override // com.xunmeng.pinduoduo.shake.d.e
    public boolean f() {
        return this.o;
    }
}
