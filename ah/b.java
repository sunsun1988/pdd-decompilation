package com.xunmeng.pinduoduo.ah;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    @SerializedName("moduleId")

    /* renamed from: a  reason: collision with root package name */
    public String f6171a;
    @SerializedName("multiProcess")
    public boolean b;
    @SerializedName("preloadProcess")
    public List<String> c;

    public static List<b> d(String str) {
        try {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            if (length <= 0) {
                return arrayList;
            }
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = new JSONObject(jSONArray.getString(i));
                b bVar = new b();
                bVar.f6171a = jSONObject.optString("moduleId");
                bVar.b = jSONObject.optBoolean("multiProcess");
                JSONArray optJSONArray = jSONObject.optJSONArray("preloadProcess");
                if (optJSONArray != null && optJSONArray.length() > 0) {
                    int length2 = optJSONArray.length();
                    bVar.c = new ArrayList();
                    for (int i2 = 0; i2 < length2; i2++) {
                        bVar.c.add(optJSONArray.getString(i2));
                    }
                }
                arrayList.add(bVar);
            }
            return arrayList;
        } catch (Exception e) {
            Logger.e("MMKVPreLoadInfo", "from json exception", e);
            return null;
        }
    }

    private static String f() {
        if (com.aimi.android.common.build.b.i()) {
            return "main";
        }
        String str = com.aimi.android.common.build.b.c;
        if (TextUtils.isEmpty(str)) {
            return "unknown";
        }
        String[] k = l.k(str, ":");
        if (str == null || k.length < 2) {
            return "unknown";
        }
        return k[1];
    }

    public boolean e() {
        String f = f();
        List<String> list = this.c;
        if (list != null && list.contains(f)) {
            return true;
        }
        return false;
    }
}
