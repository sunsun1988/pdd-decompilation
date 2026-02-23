package com.xunmeng.pinduoduo.secure;

import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class t {
    private static String c = "8bfe835deab0cd3cedd0bf04df1095abd6791250f6cf6ea809dfa7c32ac5ea27e8ead03548561df7b8aecfef6c944e7c9bf75d2a233e32e908adba71ebec7d507621ea01b28010dee4173f5e6a591edfa588558b24517942387cdd62c45f666df0bfea140dc76fdd13a6c8162ee1c6fb1bafa4f59c0b60326a9f9438dd5c90bdbb483844a89d921a02e09ee019706f77d892abd2b09e995f6a1c9d4020e97d1ae0acff8e3e40bc9dac6c49f746f08eefd1befae2752ec2a72b9fbcb22ce1d2f16a829a704b69a0afdfa388350ce5644174252f0964613139352c0a335d8f167d5900e347f790311f185ee3d3c655797444255dbe53fb09bfb9e45c2434adda324534cd4778ba1c6c8f9a73c77e25c9becfaec7770d2068fc0eb0daa65498c235d5ee100ed1ce8fb3c99d5dc331909e478c0aee56a59e26f783c290d41866c5bc74b9043912550bfaa9acb1c5bf5cf0837f7d553482b5965e3fc9014c73c583488407bf91ea3968bc92b3ac02e90249aaa856f9ea8251af16f6c00dafe55ebf1d0bb014de33a61d022a2c6dc38f74459108164353d2ef77f52c8fd40c481201cf67d1157e44a81e4c0403c7a8b272b26f7591b58b4b0c5c41bc9ab1b539bd3f98231051c08aa42f965c0f34364a7693a6c14a77f98979fd9fccdbaf1ed20d10be35ddc2913cf34e557c5c922c588e09f0800c60b069fb5b0393a57cdae61cd7571f33522bd0308f01db1e9bf374390dbf516d6540385b3c6e4172f7710368b8e1fbf09d02f4582e2b7792fac1c75368581b94bd28ef99bb90efad2c8ca09427cc417ec79743def252e32a18cbbe861e0f25698e9babbc43cd7d55cfe80ef12ff31c73ed611f0b921ca167f41f6a24bd5fd4ff064f491b";

    public static JSONObject b(JSONObject jSONObject) {
        String optString = jSONObject.optString("ver");
        JSONArray optJSONArray = jSONObject.optJSONArray("entry");
        JSONObject jSONObject2 = new JSONObject();
        if (optJSONArray == null) {
            jSONObject2.put("code", -1);
            jSONObject2.put("r", com.pushsdk.a.d);
            return jSONObject2;
        } else if (optJSONArray.length() <= 0) {
            jSONObject2.put("code", -2);
            jSONObject2.put("r", com.pushsdk.a.d);
            return jSONObject2;
        } else {
            if (Build.VERSION.SDK_INT >= 23 && Build.VERSION.SDK_INT <= 33) {
                jSONObject2.put("code", 0);
                jSONObject2.put("e", 1);
                jSONObject2.put("r", g(optJSONArray, optJSONArray.length()));
                jSONObject2.put("config_version", optString);
                return jSONObject2;
            }
            jSONObject2.put("code", -3);
            jSONObject2.put("r", com.pushsdk.a.d);
            return jSONObject2;
        }
    }

    private static String f(JSONArray jSONArray, int i, String str) {
        try {
            JSONObject optJSONObject = jSONArray.optJSONObject(i);
            return optJSONObject == null ? com.pushsdk.a.d : optJSONObject.getString(str);
        } catch (Throwable unused) {
            return com.pushsdk.a.d;
        }
    }

    private static String g(JSONArray jSONArray, int i) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i; i2++) {
            try {
                String f = f(jSONArray, i2, "cl");
                String f2 = f(jSONArray, i2, "mth");
                if (!TextUtils.isEmpty(f)) {
                    sb.append(h(f, f2, TextUtils.isEmpty(f2)));
                }
            } catch (Throwable unused) {
                return com.pushsdk.a.d;
            }
        }
        return sb.toString();
    }

    private static String h(String str, String str2, boolean z) {
        Method[] declaredMethods;
        StringBuilder sb = new StringBuilder();
        List arrayList = new ArrayList();
        if (!z) {
            try {
                arrayList = Arrays.asList(str2.split(","));
            } catch (Throwable unused) {
                return com.pushsdk.a.d;
            }
        }
        for (Method method : Class.forName(str).getDeclaredMethods()) {
            String name = method.getName();
            if (!TextUtils.isEmpty(name) && (z || arrayList.contains(name))) {
                String i = i(method, str, name);
                if (!TextUtils.isEmpty(i)) {
                    sb.append(i);
                    sb.append(";");
                }
            }
        }
        return sb.toString();
    }

    private static String i(Object obj, String str, String str2) {
        if (obj == null) {
            return com.pushsdk.a.d;
        }
        try {
            return SecureNative.mhk(obj, Build.VERSION.SDK_INT, str, str2);
        } catch (Throwable unused) {
            return com.pushsdk.a.d;
        }
    }

    public static JSONObject a(String str) {
        if (TextUtils.isEmpty(str)) {
            str = c;
        }
        try {
            return b(new JSONObject(e(str)));
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    private static byte[] d(String str) {
        int m = com.xunmeng.pinduoduo.aop_defensor.l.m(str) / 2;
        byte[] bArr = new byte[m];
        for (int i = 0; i < m; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) Integer.parseInt(com.xunmeng.pinduoduo.aop_defensor.i.b(str, i2, i2 + 2), 16);
        }
        return bArr;
    }

    private static String e(String str) {
        return new String(com.xunmeng.pinduoduo.secure.d.a.r(d(str), com.xunmeng.pinduoduo.secure_interface.d.a().y(18)));
    }
}
