package com.xunmeng.pinduoduo.shake.algorithm;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.shake.algorithm.h;
import com.xunmeng.pinduoduo.util.ac;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends h {
    private float l;
    private float m;
    private float n;
    private float o;
    private float p;
    private float q;
    private long r;
    private double s;
    private int t;
    private int u;

    public a(h.a aVar) {
        super(aVar);
        List list;
        this.r = -1L;
        this.t = 2;
        this.u = 2200;
        Map map = (Map) JSONFormatUtils.c(com.xunmeng.pinduoduo.apollo.a.l().y("operation.algorithm_sensitivity", com.pushsdk.a.d), new TypeToken<Map<String, List<AlgorithmSensitivityConfig>>>() { // from class: com.xunmeng.pinduoduo.shake.algorithm.a_3$1
        });
        if (map != null) {
            list = (List) l.h(map, "ACCELERATION_SHAKE_ALGORITHM");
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
                    this.u = (int) algorithmSensitivityConfig.getSensitivityLight();
                    this.t = algorithmSensitivityConfig.getSensorDelayed();
                    break;
                }
            }
        }
        this.s = this.u;
    }

    @Override // com.xunmeng.pinduoduo.shake.algorithm.h
    public void a() {
        super.a();
        this.r = -1L;
        this.o = 0.0f;
        this.p = 0.0f;
        this.q = 0.0f;
    }

    @Override // com.xunmeng.pinduoduo.shake.algorithm.h
    public void c(int i) {
        super.c(i);
        this.s = this.u;
    }

    @Override // com.xunmeng.pinduoduo.shake.algorithm.h, android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        super.onSensorChanged(sensorEvent);
        float[] fArr = sensorEvent.values;
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.r;
        if (currentTimeMillis - j > 100) {
            this.l = l.d(fArr, 0);
            this.m = l.d(fArr, 1);
            float d = l.d(fArr, 2);
            this.n = d;
            if ((Math.abs(((((this.l + this.m) + d) - this.o) - this.p) - this.q) / ((float) (currentTimeMillis - j))) * 10000.0f > this.s && this.r != -1) {
                f();
            }
            this.r = currentTimeMillis;
            this.o = this.l;
            this.p = this.m;
            this.q = this.n;
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // com.xunmeng.pinduoduo.shake.algorithm.f
    public int b() {
        return this.t;
    }
}
