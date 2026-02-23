package com.xunmeng.pinduoduo.apm.memory;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class e {
    @SerializedName("topItemCount")

    /* renamed from: a  reason: collision with root package name */
    public int f6681a;
    @SerializedName("topSoItemCount")
    public int b;

    private boolean d() {
        if (this.f6681a == 0 && this.b == 0) {
            return true;
        }
        return false;
    }

    public static e c() {
        e eVar;
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("app_apm.memory_collect_config_5880", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(y) && !TextUtils.equals("{}", y)) {
            eVar = (e) JSONFormatUtils.fromJson(y, e.class);
        } else {
            eVar = null;
        }
        if (eVar == null || eVar.d()) {
            e eVar2 = new e();
            eVar2.f6681a = 20;
            eVar2.b = 15;
            return eVar2;
        }
        return eVar;
    }
}
