package com.xunmeng.pinduoduo.goods.request;

import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {
    public static void b(PDDFragment pDDFragment, com.xunmeng.pinduoduo.goods.entity.g gVar, BaseCallback baseCallback) {
        a(pDDFragment, gVar, baseCallback, 0L);
    }

    public static String d(String str) {
        if (str == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()));
        if (!str.startsWith("/")) {
            sb.append("/");
        }
        sb.append(str);
        return sb.toString();
    }

    public static String e(String str) {
        return StringUtil.opt(str, "POST");
    }

    public static String f(JsonElement jsonElement) {
        if (jsonElement == null) {
            return com.pushsdk.a.d;
        }
        if (jsonElement.isJsonPrimitive()) {
            return jsonElement.getAsString();
        }
        return jsonElement.toString();
    }

    public static void a(PDDFragment pDDFragment, com.xunmeng.pinduoduo.goods.entity.g gVar, BaseCallback baseCallback, long j) {
        HttpCall.Builder callback = HttpCall.get().header(com.xunmeng.pinduoduo.aj.c.b()).url(d(gVar.f15807a)).method(e(gVar.b)).params(f(gVar.c)).tag(pDDFragment.requestTag()).callback(baseCallback);
        if (j > 0) {
            callback.requestTimeout(j);
        }
        callback.build().execute();
    }

    public static void c(PDDFragment pDDFragment, com.xunmeng.pinduoduo.goods.entity.g gVar, BaseCallback baseCallback) {
        HttpCall.get().header(com.xunmeng.pinduoduo.aj.c.b()).url(d(gVar.f15807a)).method(e(gVar.b)).params(f(gVar.c)).tag(pDDFragment.requestTag()).callback(baseCallback).callbackOnMain(false).build().execute();
    }
}
