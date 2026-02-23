package com.xunmeng.pinduoduo.goods.j.a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.goods.entity.LegoSection;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t extends com.xunmeng.pinduoduo.goods.j.a.a<a> {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName(ErrorPayload.STYLE_TOAST)

        /* renamed from: a  reason: collision with root package name */
        public String f15988a;

        public String toString() {
            return "Data{toast='" + this.f15988a + "'}";
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.j.a.a
    /* renamed from: g */
    public a b(JsonElement jsonElement) {
        return (a) JSONFormatUtils.fromJson(jsonElement, a.class);
    }

    @Override // com.xunmeng.pinduoduo.goods.j.a.a
    /* renamed from: h */
    public void c(Context context, a aVar, LegoSection legoSection) {
        if (!TextUtils.isEmpty(aVar.f15988a) && (context instanceof Activity)) {
            ActivityToastUtil.showActivityToast((Activity) context, aVar.f15988a);
            return;
        }
        Logger.logE("DynamicActionToast", "doAction(), actionData = " + aVar, "0");
    }
}
