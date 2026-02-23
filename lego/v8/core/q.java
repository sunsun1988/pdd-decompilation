package com.xunmeng.pinduoduo.lego.v8.core;

import android.os.SystemClock;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class q implements ac {
    private int b = 0;
    private long c = SystemClock.elapsedRealtime();
    private Map<String, Float> d = new LinkedHashMap();

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void H(String str, float f) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.d, str, Float.valueOf(f));
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void aA(Map<String, Float> map) {
        this.d.putAll(map);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void aa(String str) {
        this.b++;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void W(c cVar) {
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void Y(int i) {
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ac(String str) {
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ad(String str) {
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ae(String str) {
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ai(ac acVar) {
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void an(JSONObject jSONObject) {
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ay(c cVar) {
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void J() {
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void X() {
    }

    public Map<String, Float> a() {
        return this.d;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public int aj() {
        return this.b;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public long w() {
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public long x() {
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public Map<String, Object> y() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ao(int i, String str, JSONObject jSONObject, JSONObject jSONObject2) {
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void I(String str, float f, boolean z) {
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.core.ac
    public void ab(String str, float f, c cVar) {
    }
}
