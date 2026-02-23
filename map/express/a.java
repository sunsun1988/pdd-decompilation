package com.xunmeng.pinduoduo.map.express;

import android.graphics.PointF;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.map.base.utils.ABMapUtils;
import com.xunmeng.pinduoduo.pddmap.LngLat;
import com.xunmeng.pinduoduo.pddmap.MapController;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static int n = 300;
    private static int o = 150;

    /* renamed from: a  reason: collision with root package name */
    public MapController f18025a = null;
    private ArrayList<Double> i = new ArrayList<>();
    private ArrayList<Double> j = new ArrayList<>();
    private ArrayList<Double> k = new ArrayList<>();
    private ArrayList<Double> l = new ArrayList<>();
    private ArrayList<Integer> m = new ArrayList<>();
    public double b = 0.0d;

    public String[] h() {
        return new String[]{"traceType", "ACTUAL"};
    }

    private JSONArray p() throws JSONException {
        int i;
        int i2;
        JSONArray jSONArray = new JSONArray();
        int i3 = 0;
        if (!this.m.isEmpty()) {
            i = p.b((Integer) l.z(this.m, 0));
        } else {
            i = 1;
        }
        while (i3 < l.v(this.l) / 2) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "Feature");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("traceType", "FORECAST");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("type", "LineString");
            JSONArray jSONArray2 = new JSONArray();
            jSONObject2.put("lineStyle", i);
            int i4 = i3;
            while (true) {
                i2 = i;
                while (i2 == i && i4 < l.v(this.l) / 2) {
                    JSONArray jSONArray3 = new JSONArray();
                    int i5 = i4 * 2;
                    jSONArray3.put(l.z(this.l, i5));
                    jSONArray3.put(l.z(this.l, i5 + 1));
                    jSONArray2.put(jSONArray3);
                    i4++;
                    if (i4 < l.v(this.m)) {
                        i2 = p.b((Integer) l.z(this.m, i4));
                    }
                }
            }
            jSONObject3.put("coordinates", jSONArray2);
            jSONObject.put("properties", jSONObject2);
            jSONObject.put("geometry", jSONObject3);
            jSONArray.put(jSONObject);
            i = i2;
            i3 = i4;
        }
        return jSONArray;
    }

    private PointF q(LngLat lngLat) {
        return this.f18025a.lngLatToScreenPosition(lngLat);
    }

    public JSONArray c(String str) throws JSONException {
        Object obj;
        String str2;
        String str3;
        String str4;
        String str5;
        int i;
        String str6;
        double d;
        int i2;
        JSONArray jSONArray;
        String str7;
        int i3;
        String str8;
        int i4;
        String str9;
        if (str != null && !str.isEmpty()) {
            JSONArray jSONArray2 = k.a(str).getJSONArray("features");
            String str10 = com.pushsdk.a.d;
            String str11 = com.pushsdk.a.d;
            int i5 = 0;
            int i6 = 0;
            int i7 = 1;
            boolean z = false;
            while (true) {
                obj = "LineString";
                str2 = "traceType";
                str3 = "type";
                str4 = "coordinates";
                if (i5 >= jSONArray2.length()) {
                    break;
                }
                JSONObject jSONObject = jSONArray2.getJSONObject(i5);
                if (jSONObject.has("geometry") && l.R(jSONObject.getJSONObject("geometry").getString("type"), "LineString")) {
                    int length = jSONObject.getJSONObject("geometry").getJSONArray("coordinates").length();
                    if (jSONObject.has("properties")) {
                        jSONArray = jSONArray2;
                        i3 = jSONObject.getJSONObject("properties").optInt("lineStyle", 1);
                    } else {
                        jSONArray = jSONArray2;
                        i3 = 1;
                    }
                    if (jSONObject.has("properties")) {
                        str8 = jSONObject.getJSONObject("properties").optString("traceType", str10);
                    } else {
                        str8 = str10;
                    }
                    if (i5 != 0) {
                        if (i7 == i3 && (TextUtils.isEmpty(str8) || TextUtils.equals(str11, str8))) {
                            z = false;
                        } else {
                            z = true;
                        }
                    }
                    if (!TextUtils.isEmpty(str8)) {
                        str11 = str8;
                    }
                    int i8 = 0;
                    while (i8 < length) {
                        double d2 = jSONObject.getJSONObject("geometry").getJSONArray("coordinates").getJSONArray(i8).getDouble(0);
                        double d3 = jSONObject.getJSONObject("geometry").getJSONArray("coordinates").getJSONArray(i8).getDouble(1);
                        int v = l.v(this.l);
                        if (ABMapUtils.enableWarehouse()) {
                            if (i8 == 0 && z) {
                                this.l.add(Double.valueOf(d2));
                                this.l.add(Double.valueOf(d3));
                                this.m.add(Integer.valueOf(i3));
                                str9 = str10;
                            } else if (v >= 2) {
                                str9 = str10;
                                if (Math.abs(d2 - p.e((Double) l.z(this.l, v - 2))) > 0.0d && Math.abs(d3 - p.e((Double) l.z(this.l, v - 1))) > 0.0d) {
                                    this.l.add(Double.valueOf(d2));
                                    this.l.add(Double.valueOf(d3));
                                    this.m.add(Integer.valueOf(i3));
                                }
                            } else {
                                str9 = str10;
                                this.l.add(Double.valueOf(d2));
                                this.l.add(Double.valueOf(d3));
                                this.m.add(Integer.valueOf(i3));
                            }
                        } else {
                            str9 = str10;
                            if (v >= 2) {
                                if (Math.abs(d2 - p.e((Double) l.z(this.l, v - 2))) > 0.0d && Math.abs(d3 - p.e((Double) l.z(this.l, v - 1))) > 0.0d) {
                                    this.l.add(Double.valueOf(d2));
                                    this.l.add(Double.valueOf(d3));
                                    this.m.add(Integer.valueOf(i3));
                                }
                            } else {
                                this.l.add(Double.valueOf(d2));
                                this.l.add(Double.valueOf(d3));
                                this.m.add(Integer.valueOf(i3));
                            }
                        }
                        i8++;
                        str10 = str9;
                    }
                    str7 = str10;
                    if (jSONObject.has("properties") && l.R(jSONObject.getJSONObject("properties").getString("traceType"), "ACTUAL")) {
                        try {
                            i4 = jSONObject.getJSONObject("properties").getInt("lineType");
                        } catch (JSONException unused) {
                            i4 = 0;
                        }
                        int length2 = jSONObject.getJSONObject("geometry").getJSONArray("coordinates").length();
                        for (int i9 = 0; i9 < length2; i9++) {
                            double d4 = jSONObject.getJSONObject("geometry").getJSONArray("coordinates").getJSONArray(i9).getDouble(0);
                            double d5 = jSONObject.getJSONObject("geometry").getJSONArray("coordinates").getJSONArray(i9).getDouble(1);
                            int v2 = l.v(this.k);
                            if (v2 >= 2) {
                                if (Math.abs(d4 - p.e((Double) l.z(this.k, v2 - 2))) > 0.0d && Math.abs(d5 - p.e((Double) l.z(this.k, v2 - 1))) > 0.0d) {
                                    this.k.add(Double.valueOf(d4));
                                    this.k.add(Double.valueOf(d5));
                                }
                            } else {
                                this.k.add(Double.valueOf(d4));
                                this.k.add(Double.valueOf(d5));
                            }
                        }
                        if (i4 == 2) {
                            i6 = l.v(this.k) / 2;
                        }
                    }
                    i7 = i3;
                } else {
                    jSONArray = jSONArray2;
                    str7 = str10;
                }
                i5++;
                jSONArray2 = jSONArray;
                str10 = str7;
            }
            if (l.v(this.k) <= 3) {
                return null;
            }
            String str12 = "CarGisUtils";
            String str13 = "0";
            PLog.logI("CarGisUtils", "getActualPoints," + l.v(this.k), "0");
            int v3 = (l.v(this.k) / 2) - 1;
            double d6 = 0.0d;
            while (v3 > i6) {
                int i10 = v3 * 2;
                PointF q = q(new LngLat(p.e((Double) l.z(this.k, i10)), p.e((Double) l.z(this.k, i10 + 1))));
                int i11 = (v3 - 1) * 2;
                PointF q2 = q(new LngLat(p.e((Double) l.z(this.k, i11)), p.e((Double) l.z(this.k, i11 + 1))));
                d6 += Math.sqrt(Math.pow(q.x - q2.x, 2.0d) + Math.pow(q.y - q2.y, 2.0d));
                v3--;
                str3 = str3;
                obj = obj;
                str2 = str2;
                str4 = str4;
            }
            Object obj2 = obj;
            String str14 = str2;
            String str15 = str3;
            String str16 = str4;
            PLog.logI("CarGisUtils", "getActualTrace pixel," + d6, "0");
            if (d6 < o) {
                return null;
            }
            int v4 = (l.v(this.k) / 2) - 1;
            while (v4 > i6) {
                int i12 = v4 * 2;
                int i13 = i12 + 1;
                str5 = str12;
                i = i6;
                PointF q3 = q(new LngLat(p.e((Double) l.z(this.k, i12)), p.e((Double) l.z(this.k, i13))));
                int i14 = (v4 - 1) * 2;
                PointF q4 = q(new LngLat(p.e((Double) l.z(this.k, i14)), p.e((Double) l.z(this.k, i14 + 1))));
                double sqrt = Math.sqrt(Math.pow(q3.x - q4.x, 2.0d) + Math.pow(q3.y - q4.y, 2.0d));
                this.j.add(Double.valueOf(sqrt));
                double d7 = this.b + sqrt;
                this.b = d7;
                str6 = str13;
                d = d6;
                if (d7 > n && (d7 > i2 + 50 || sqrt <= 100.0d)) {
                    this.i.add((Double) l.z(this.k, i13));
                    this.i.add((Double) l.z(this.k, i12));
                    this.b -= sqrt;
                    ArrayList<Double> arrayList = this.j;
                    arrayList.remove(l.v(arrayList) - 1);
                    break;
                }
                this.i.add((Double) l.z(this.k, i13));
                this.i.add((Double) l.z(this.k, i12));
                v4--;
                str13 = str6;
                i6 = i;
                str12 = str5;
                d6 = d;
            }
            str5 = str12;
            i = i6;
            str6 = str13;
            d = d6;
            if (n > d) {
                int i15 = i * 2;
                this.i.add((Double) l.z(this.k, i15 + 1));
                this.i.add((Double) l.z(this.k, i15));
            }
            PLog.logI(str5, "getCarTrace pixel," + this.b, str6);
            if (l.v(this.i) <= 3) {
                return null;
            }
            Collections.reverse(this.i);
            if (ABMapUtils.enableWarehouse()) {
                return p();
            }
            JSONArray jSONArray3 = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(str15, "Feature");
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(str14, "FORECAST");
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(str15, obj2);
            JSONArray jSONArray4 = new JSONArray();
            for (int i16 = 0; i16 < l.v(this.l) / 2; i16++) {
                JSONArray jSONArray5 = new JSONArray();
                int i17 = i16 * 2;
                jSONArray5.put(l.z(this.l, i17));
                jSONArray5.put(l.z(this.l, i17 + 1));
                jSONArray4.put(jSONArray5);
            }
            jSONObject4.put(str16, jSONArray4);
            jSONObject2.put("properties", jSONObject3);
            jSONObject2.put("geometry", jSONObject4);
            jSONArray3.put(jSONObject2);
            return jSONArray3;
        }
        return null;
    }

    public JSONObject d() throws JSONException {
        int v = (l.v(this.k) - l.v(this.i)) + 2;
        PLog.logI("CarGisUtils", "actualTraceLen size," + v, "0");
        double[] dArr = new double[v];
        for (int i = 0; i < v; i++) {
            dArr[i] = p.e((Double) l.z(this.k, i));
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "Feature");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("traceType", "ACTUAL");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("type", "LineString");
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < v / 2; i2++) {
            JSONArray jSONArray2 = new JSONArray();
            int i3 = i2 * 2;
            jSONArray2.put(l.e(dArr, i3));
            jSONArray2.put(l.e(dArr, i3 + 1));
            jSONArray.put(jSONArray2);
        }
        jSONObject3.put("coordinates", jSONArray);
        jSONObject.put("properties", jSONObject2);
        jSONObject.put("geometry", jSONObject3);
        return jSONObject;
    }

    public String e(JSONArray jSONArray, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "FeatureCollection");
        new JSONArray();
        jSONArray.put(jSONObject);
        jSONObject2.put("features", jSONArray);
        return jSONObject2.toString();
    }

    public double[] f() {
        int v = l.v(this.i);
        double[] dArr = new double[v];
        for (int i = 0; i < v; i++) {
            dArr[i] = p.e((Double) l.z(this.i, i));
        }
        return dArr;
    }

    public ArrayList<Double> g() {
        Collections.reverse(this.j);
        return this.j;
    }
}
