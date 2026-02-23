package com.xunmeng.pinduoduo.arch.config.internal.ab;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddimagekit_android.utils.k;
import com.xunmeng.pdd_av_foundation.pddlivescene.view.manager.h;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a {
    @SerializedName(k.f4219a)

    /* renamed from: a  reason: collision with root package name */
    public String f8173a;
    @SerializedName("v")
    public boolean b;
    @SerializedName("t")
    public int c;
    @SerializedName(h.f5246a)
    public String d;
    @SerializedName("p")
    public int e = -1;

    public void f(String str, boolean z) {
        this.f8173a = str;
        this.b = z;
    }

    public String toString() {
        return "ABItem{key='" + this.f8173a + "', value=" + this.b + ", type=" + this.c + ", reason='" + this.d + "', updateFlag=" + this.e + '}';
    }

    public static a g(String str) {
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            a aVar = new a();
            aVar.f8173a = a2.optString(k.f4219a);
            aVar.b = a2.optBoolean("v");
            aVar.c = a2.optInt("t");
            aVar.d = a2.optString(h.f5246a);
            aVar.e = a2.optInt("p");
            return aVar;
        } catch (JSONException e) {
            Logger.e("PinRC.ABItem", "fromJsonToString", e);
            return null;
        }
    }
}
