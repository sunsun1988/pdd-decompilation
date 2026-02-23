package com.xunmeng.pinduoduo.lego.v8.a;

import android.util.SparseArray;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.el.v8.function.d;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.m2.core.ah;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private static final SparseArray<Float> f;

    public static int a(float f2, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < 32; i4 += 8) {
            int i5 = 255 << i4;
            i3 |= ((int) (((1.0f - f2) * ((i & i5) >>> i4)) + (((i5 & i2) >>> i4) * f2))) << i4;
        }
        return i3;
    }

    static {
        SparseArray<Float> sparseArray = new SparseArray<>();
        f = sparseArray;
        Float valueOf = Float.valueOf(1.0f);
        sparseArray.put(186, valueOf);
        sparseArray.put(187, valueOf);
        sparseArray.put(15, valueOf);
    }

    public static HashMap<Parser.Node, Parser.Node> b(float f2, Map<Parser.Node, Parser.Node> map, Map<Parser.Node, Parser.Node> map2) {
        double d;
        HashMap<Parser.Node, Parser.Node> hashMap = new HashMap<>();
        if (map != null && map2 != null) {
            if (l.M(map) == l.M(map2)) {
                for (Map.Entry<Parser.Node, Parser.Node> entry : map.entrySet()) {
                    Parser.Node key = entry.getKey();
                    Parser.Node value = entry.getValue();
                    Parser.Node node = (Parser.Node) l.h(map2, key);
                    if (key.toInt() == 84) {
                        l.K(hashMap, key, Parser.Node.newMapNode(b(f2, value.getHashMap(), node.getHashMap())));
                    } else {
                        double c = value.c();
                        double c2 = node.c();
                        if (com.xunmeng.pinduoduo.lego.v8.parser.a.gc(key.toInt())) {
                            d = a(f2, (int) c, (int) c2);
                        } else {
                            double d2 = f2;
                            Double.isNaN(d2);
                            double d3 = c2 * d2;
                            double d4 = 1.0f - f2;
                            Double.isNaN(d4);
                            d = d3 + (d4 * c);
                        }
                        l.K(hashMap, key, new Parser.Node(d));
                    }
                }
                return hashMap;
            }
            throw d.b("PropertyValuesHolderFactory", "startValue.size != endValue.size");
        }
        return hashMap;
    }

    public static HashMap<ah, ah> c(float f2, Map<ah, ah> map, Map<ah, ah> map2) {
        double d;
        HashMap<ah, ah> hashMap = new HashMap<>();
        if (map != null && map2 != null) {
            if (l.M(map) == l.M(map2)) {
                for (Map.Entry<ah, ah> entry : map.entrySet()) {
                    ah key = entry.getKey();
                    ah value = entry.getValue();
                    ah ahVar = (ah) l.h(map2, key);
                    if (key.bt() == 84) {
                        l.K(hashMap, key, ah.ba(c(f2, value.aP(), ahVar.aP())));
                    } else {
                        double br = value.br();
                        double br2 = ahVar.br();
                        if (com.xunmeng.pinduoduo.lego.v8.parser.a.gc(key.bt())) {
                            d = a(f2, (int) br, (int) br2);
                        } else {
                            double d2 = f2;
                            Double.isNaN(d2);
                            double d3 = br2 * d2;
                            double d4 = 1.0f - f2;
                            Double.isNaN(d4);
                            d = d3 + (d4 * br);
                        }
                        l.K(hashMap, key, new ah(d));
                    }
                }
                return hashMap;
            }
            throw d.b("PropertyValuesHolderFactory", "startValue.size != endValue.size");
        }
        return hashMap;
    }

    public static HashMap<ah, ah> d(float f2, Map<ah, ah> map, Map<ah, ah> map2) {
        double d;
        HashMap<ah, ah> hashMap = new HashMap<>();
        if (map != null && map2 != null) {
            if (l.M(map) == l.M(map2)) {
                for (Map.Entry<ah, ah> entry : map.entrySet()) {
                    ah key = entry.getKey();
                    ah value = entry.getValue();
                    ah ahVar = (ah) l.h(map2, key);
                    if (key.bt() == 84) {
                        HashMap<ah, ah> d2 = d(f2, ah.bG(value), ah.bG(ahVar));
                        ah be = ah.be(d2.entrySet().size() * 2);
                        for (Map.Entry<ah, ah> entry2 : d2.entrySet()) {
                            be.bN(entry2.getKey());
                            be.bN(entry2.getValue());
                        }
                        l.K(hashMap, key, be);
                    } else {
                        double br = value.br();
                        double br2 = ahVar.br();
                        if (com.xunmeng.pinduoduo.lego.v8.parser.a.gc(key.bt())) {
                            d = a(f2, (int) br, (int) br2);
                        } else {
                            double d3 = f2;
                            Double.isNaN(d3);
                            double d4 = br2 * d3;
                            double d5 = 1.0f - f2;
                            Double.isNaN(d5);
                            d = d4 + (d5 * br);
                        }
                        l.K(hashMap, key, new ah(d));
                    }
                }
                return hashMap;
            }
            throw d.b("PropertyValuesHolderFactory", "startValue.size != endValue.size");
        }
        return hashMap;
    }

    public static JSONArray e(float f2, JSONArray jSONArray, JSONArray jSONArray2) {
        double d;
        JSONArray jSONArray3 = new JSONArray();
        if (jSONArray != null && jSONArray2 != null) {
            if (jSONArray.length() == jSONArray2.length()) {
                for (int i = 0; i < jSONArray.length(); i += 2) {
                    try {
                        int optInt = jSONArray.optInt(i);
                        if (optInt == 84) {
                            int i2 = i + 1;
                            JSONArray e = e(f2, jSONArray.optJSONArray(i2), jSONArray2.optJSONArray(i2));
                            jSONArray3.put(optInt);
                            jSONArray3.put(e);
                        } else {
                            int i3 = i + 1;
                            double optDouble = jSONArray.optDouble(i3, 0.0d);
                            double optDouble2 = jSONArray2.optDouble(i3, 0.0d);
                            if (com.xunmeng.pinduoduo.lego.v8.parser.a.gc(optInt)) {
                                d = a(f2, (int) optDouble, (int) optDouble2);
                            } else {
                                double d2 = f2;
                                Double.isNaN(d2);
                                double d3 = optDouble2 * d2;
                                double d4 = 1.0f - f2;
                                Double.isNaN(d4);
                                d = d3 + (d4 * optDouble);
                            }
                            jSONArray3.put(optInt);
                            jSONArray3.put(d);
                        }
                    } catch (Exception unused) {
                        throw d.b("PropertyValuesHolderFactory", "evaluateAttributeArray exception");
                    }
                }
                return jSONArray3;
            }
            throw d.b("PropertyValuesHolderFactory", "startValue.size != endValue.size");
        }
        return jSONArray3;
    }
}
