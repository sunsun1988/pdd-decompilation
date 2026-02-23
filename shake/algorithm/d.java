package com.xunmeng.pinduoduo.shake.algorithm;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.util.Log;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.shake.algorithm.h;
import com.xunmeng.pinduoduo.util.ac;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends h {
    private static int o = 5;
    protected boolean d;
    private final double[] l;
    private float m;
    private float n;
    private long p;
    private double[] q;
    private double r;
    private int s;

    private float t(float f) {
        int i = o;
        if (i < 9) {
            if (f >= 14.0f) {
                o = 9;
            } else {
                int i2 = ((int) f) - 4;
                if (i < i2) {
                    o = i2;
                }
            }
        }
        return f;
    }

    public d(h.a aVar) {
        super(aVar);
        List list;
        this.l = new double[]{2.0d, 2.5d, 0.5d};
        this.p = -1L;
        this.q = new double[3];
        this.d = com.xunmeng.pinduoduo.apollo.a.l().s("ab_operation_timestamp_filter_5510", true);
        this.s = 2;
        this.m = 0.45f;
        this.n = 0.15f;
        Map map = (Map) JSONFormatUtils.c(com.xunmeng.pinduoduo.apollo.a.l().y("operation.algorithm_sensitivity", com.pushsdk.a.d), new TypeToken<Map<String, List<AlgorithmSensitivityConfig>>>() { // from class: com.xunmeng.pinduoduo.shake.algorithm.d_3$1
        });
        if (map != null) {
            list = (List) l.h(map, "PDD_SHAKE_ALGORITHM_V2");
        } else {
            list = null;
        }
        if (!ac.a(list)) {
            Iterator V = l.V(list);
            while (true) {
                if (!V.hasNext()) {
                    break;
                }
                AlgorithmSensitivityConfig algorithmSensitivityConfig = (AlgorithmSensitivityConfig) V.next();
                if (algorithmSensitivityConfig.isValid()) {
                    this.m = (float) algorithmSensitivityConfig.getSensitivityLight();
                    this.n = (float) algorithmSensitivityConfig.getSensitivityHard();
                    this.s = algorithmSensitivityConfig.getSensorDelayed();
                    break;
                }
            }
        }
        this.r = this.m;
    }

    @Override // com.xunmeng.pinduoduo.shake.algorithm.h
    public void a() {
        super.a();
        Log.d("PDDShakeAlgorithmV2", "reset threadHold");
        this.p = -1L;
    }

    @Override // com.xunmeng.pinduoduo.shake.algorithm.h
    public void c(int i) {
        super.c(i);
        float f = this.n;
        float f2 = this.m;
        double d = (f - f2) / 50.0f;
        double d2 = i - 25;
        Double.isNaN(d2);
        Double.isNaN(d);
        double d3 = f2;
        Double.isNaN(d3);
        this.r = (d2 * d) + d3;
    }

    @Override // com.xunmeng.pinduoduo.shake.algorithm.h
    protected boolean e() {
        long currentTimeMillis = System.currentTimeMillis();
        if (this.d) {
            long j = this.p;
            if (currentTimeMillis - j >= 1000) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00074Q4\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Long.valueOf(currentTimeMillis));
                return false;
            }
        }
        if (this.i + k() > currentTimeMillis) {
            return false;
        }
        this.i = currentTimeMillis;
        return true;
    }

    @Override // com.xunmeng.pinduoduo.shake.algorithm.h, android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        super.onSensorChanged(sensorEvent);
        float[] fArr = new float[3];
        float[] fArr2 = sensorEvent.values;
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            double e = l.e(this.l, i);
            double d = l.d(fArr2, i);
            double e2 = l.e(this.q, i);
            Double.isNaN(d);
            fArr[i] = (float) Math.round(e * (d - e2) * this.r);
            if (t(Math.abs(l.d(fArr, i))) > o) {
                z = true;
            }
            this.q[i] = l.d(fArr2, i);
        }
        if (z) {
            f();
        }
        this.p = System.currentTimeMillis();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // com.xunmeng.pinduoduo.shake.algorithm.f
    public int b() {
        return this.s;
    }
}
