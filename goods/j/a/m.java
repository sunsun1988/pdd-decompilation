package com.xunmeng.pinduoduo.goods.j.a;

import android.content.Context;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.goods.entity.LegoSection;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class m extends com.xunmeng.pinduoduo.goods.j.a.a<a> {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public String f15981a;
        @SerializedName("params")
        public JsonElement b;

        public String toString() {
            return "Data{type='" + this.f15981a + "', params=" + this.b + '}';
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.goods.j.a.a
    /* renamed from: g */
    public a b(JsonElement jsonElement) {
        return (a) JSONFormatUtils.fromJson(jsonElement, a.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.goods.j.a.a
    /* renamed from: h */
    public void c(Context context, a aVar, LegoSection legoSection) {
        Logger.logI("DynamicActionClickReservation", "doAction(), actionData = " + aVar, "0");
        if (d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073D9", "0");
        } else {
            new com.xunmeng.pinduoduo.goods.t.a().a(context, aVar.f15981a, String.valueOf(aVar.b));
        }
    }
}
