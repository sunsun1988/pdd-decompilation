package com.xunmeng.pinduoduo.secure.b;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.sensitive_api.p;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    private static b s;
    public SensorManager b;
    public com.xunmeng.pinduoduo.secure.b.a e;
    private PddHandler u;

    /* renamed from: a  reason: collision with root package name */
    public a f20532a = new a();
    private int t = 10;
    public int c = 0;
    public int d = 0;
    public boolean f = false;
    public boolean g = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a implements SensorEventListener {
        private JSONArray t;
        private float[] d = {-999.0f, -999.0f, -999.0f};
        private long e = -1;
        private float[] f = {-999.0f, -999.0f, -999.0f};
        private long g = -1;
        private float[] h = {-999.0f, -999.0f, -999.0f};
        private float[] i = {-999.0f, -999.0f, -999.0f};
        private long j = -1;
        private float[] k = {-999.0f, -999.0f, -999.0f};
        private long l = -1;
        private float[] m = {-999.0f, -999.0f, -999.0f};
        private long n = -1;
        private float[] o = {-999.0f, -999.0f, -999.0f};
        private long p = -1;
        private boolean q = false;
        private boolean r = false;

        /* renamed from: a  reason: collision with root package name */
        long f20534a = 0;
        private long s = 0;

        private synchronized void u() {
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.s < 1000) {
                return;
            }
            this.s = currentTimeMillis;
            if (this.t == null) {
                this.t = new JSONArray();
            }
            Map<String, String> c = c();
            JSONObject jSONObject = new JSONObject();
            for (String str : c.keySet()) {
                try {
                    jSONObject.put(str, l.h(c, str));
                } catch (JSONException unused) {
                }
            }
            this.t.put(jSONObject);
        }

        synchronized Map<String, String> b() {
            Map<String, String> c;
            c = c();
            if (this.t != null) {
                l.I(c, "sensor_vesion", GalerieService.APPID_C);
                l.I(c, "sensor_info_list", this.t.toString());
            }
            this.t = null;
            return c;
        }

        private void v() {
            try {
                if (!this.q && !this.r) {
                    return;
                }
                float[] fArr = new float[3];
                float[] fArr2 = new float[9];
                SensorManager.getRotationMatrix(fArr2, null, this.d, this.f);
                SensorManager.getOrientation(fArr2, fArr);
                float degrees = (float) Math.toDegrees(l.d(fArr, 0));
                if (degrees < 0.0f) {
                    degrees += 360.0f;
                }
                float degrees2 = (float) Math.toDegrees(l.d(fArr, 2));
                float[] fArr3 = this.h;
                fArr3[0] = (degrees / 5.0f) * 5.0f;
                fArr3[1] = (float) Math.toDegrees(l.d(fArr, 1));
                fArr3[2] = degrees2;
            } catch (Exception unused) {
            }
        }

        Map<String, String> c() {
            HashMap hashMap = new HashMap();
            l.I(hashMap, "acc", h.h("%s,%s,%s,%s", Float.valueOf(l.d(this.d, 0)), Float.valueOf(l.d(this.d, 1)), Float.valueOf(l.d(this.d, 2)), Long.valueOf(this.e)));
            v();
            l.I(hashMap, "orient", h.h("%s,%s,%s,%s", Float.valueOf(l.d(this.h, 0)), Float.valueOf(l.d(this.h, 1)), Float.valueOf(l.d(this.h, 2)), Long.valueOf(this.g)));
            l.I(hashMap, "gravity", h.h("%s,%s,%s,%s", Float.valueOf(l.d(this.i, 0)), Float.valueOf(l.d(this.i, 1)), Float.valueOf(l.d(this.i, 2)), Long.valueOf(this.j)));
            l.I(hashMap, "tlp", h.h("%s,%s,%s,%s,%s,%s", Float.valueOf(l.d(this.k, 0)), Float.valueOf(l.d(this.m, 0)), Float.valueOf(l.d(this.o, 0)), Long.valueOf(this.l), Long.valueOf(this.n), Long.valueOf(this.p)));
            l.I(hashMap, "time", com.pushsdk.a.d + System.currentTimeMillis());
            return hashMap;
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(SensorEvent sensorEvent) {
            if (sensorEvent != null && sensorEvent.sensor != null && sensorEvent.values != null) {
                this.f20534a = System.currentTimeMillis();
                if (sensorEvent.sensor.getType() == 1 && sensorEvent.values.length == 3) {
                    this.q = true;
                    this.d = sensorEvent.values;
                    this.e = System.currentTimeMillis();
                }
                if (sensorEvent.sensor.getType() == 2 && sensorEvent.values.length == 3) {
                    this.r = true;
                    this.f = sensorEvent.values;
                    this.g = System.currentTimeMillis();
                }
                if (sensorEvent.sensor.getType() == 9 && sensorEvent.values.length == 3) {
                    this.i = sensorEvent.values;
                    this.j = System.currentTimeMillis();
                }
                if (sensorEvent.sensor.getType() == 13) {
                    this.k = sensorEvent.values;
                    this.l = System.currentTimeMillis();
                }
                if (sensorEvent.sensor.getType() == 5) {
                    this.m = sensorEvent.values;
                    this.n = System.currentTimeMillis();
                }
                if (sensorEvent.sensor.getType() == 6) {
                    this.o = sensorEvent.values;
                    this.p = System.currentTimeMillis();
                }
                u();
            }
        }

        a() {
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(Sensor sensor, int i) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v */
    public void r() {
        this.f = true;
        if (this.b == null) {
            return;
        }
        w();
        if (!this.g) {
            l();
        }
    }

    public static b h() {
        if (s == null) {
            s = new b();
        }
        return s;
    }

    static /* synthetic */ int p(b bVar) {
        int i = bVar.c;
        bVar.c = i + 1;
        return i;
    }

    private void w() {
        try {
            this.b.unregisterListener(this.f20532a);
        } catch (Exception unused) {
        }
        try {
            p.b(this.b, this.f20532a, p.a(this.b, 1, "com.xunmeng.pinduoduo.secure.b.b_1"), 3, "com.xunmeng.pinduoduo.secure.b.b_1");
        } catch (Exception unused2) {
        }
        try {
            p.b(this.b, this.f20532a, p.a(this.b, 2, "com.xunmeng.pinduoduo.secure.b.b_1"), 3, "com.xunmeng.pinduoduo.secure.b.b_1");
        } catch (Exception unused3) {
        }
        try {
            p.b(this.b, this.f20532a, p.a(this.b, 9, "com.xunmeng.pinduoduo.secure.b.b_1"), 3, "com.xunmeng.pinduoduo.secure.b.b_1");
        } catch (Exception unused4) {
        }
        try {
            p.b(this.b, this.f20532a, p.a(this.b, 13, "com.xunmeng.pinduoduo.secure.b.b_1"), 3, "com.xunmeng.pinduoduo.secure.b.b_1");
        } catch (Exception unused5) {
        }
        try {
            p.b(this.b, this.f20532a, p.a(this.b, 5, "com.xunmeng.pinduoduo.secure.b.b_1"), 3, "com.xunmeng.pinduoduo.secure.b.b_1");
        } catch (Exception unused6) {
        }
        try {
            p.b(this.b, this.f20532a, p.a(this.b, 6, "com.xunmeng.pinduoduo.secure.b.b_1"), 3, "com.xunmeng.pinduoduo.secure.b.b_1");
        } catch (Exception unused7) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x */
    public void q() {
        Map<String, String> b = this.f20532a.b();
        if (this.e != null && !b.isEmpty()) {
            this.e.a(2, b);
            this.c++;
        }
        this.f = false;
        o();
    }

    public void i(Context context, PddHandler pddHandler, com.xunmeng.pinduoduo.secure.b.a aVar) {
        this.b = (SensorManager) l.P(context, "sensor");
        this.u = pddHandler;
        this.e = aVar;
        if (this.f) {
            m();
        }
        l();
    }

    public void l() {
        PddHandler pddHandler = this.u;
        if (pddHandler == null) {
            return;
        }
        this.g = true;
        pddHandler.postDelayed("SEC#stm", new Runnable() { // from class: com.xunmeng.pinduoduo.secure.b.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.g = false;
                if (b.this.f && b.this.b != null) {
                    com.xunmeng.pinduoduo.secure.d.e.e("Pdd.SEC", "sensor timer tirck, lastSensorChange:%s", Long.valueOf(b.this.f20532a.f20534a));
                    Map<String, String> b = b.this.f20532a.b();
                    if (b.this.e != null && !b.isEmpty()) {
                        b.this.e.a(2, b);
                        b.p(b.this);
                    }
                }
                if (b.this.c < b.this.d) {
                    if (b.this.f) {
                        b.this.l();
                        return;
                    }
                    return;
                }
                b.this.o();
                b.this.b = null;
            }
        }, this.t * 1000);
    }

    public void m() {
        PddHandler pddHandler;
        if (this.c < this.d && (pddHandler = this.u) != null) {
            pddHandler.post("SEC#sts", new Runnable(this) { // from class: com.xunmeng.pinduoduo.secure.b.c

                /* renamed from: a  reason: collision with root package name */
                private final b f20535a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20535a.r();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20535a = this;
                }
            });
        }
    }

    public void n() {
        PddHandler pddHandler = this.u;
        if (pddHandler != null) {
            pddHandler.post("SEC#sps", new Runnable(this) { // from class: com.xunmeng.pinduoduo.secure.b.d

                /* renamed from: a  reason: collision with root package name */
                private final b f20536a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f20536a.q();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20536a = this;
                }
            });
        }
    }

    public void o() {
        SensorManager sensorManager = this.b;
        if (sensorManager == null) {
            return;
        }
        try {
            sensorManager.unregisterListener(this.f20532a);
        } catch (Throwable unused) {
        }
    }

    private b() {
    }

    public void j(int i) {
        this.t = i;
    }

    public void k(int i) {
        this.d = i;
    }
}
