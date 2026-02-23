package com.xunmeng.pinduoduo.goods.j.a;

import android.content.Context;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.goods.entity.LegoSection;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class p extends com.xunmeng.pinduoduo.goods.j.a.a<a> {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)

        /* renamed from: a  reason: collision with root package name */
        public String f15984a;
        @SerializedName("template")
        public String b;
        @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
        public JsonElement c;
        @SerializedName("name")
        public String d;
        @SerializedName("displayType")
        public int e = 1;
        @SerializedName("blockLoading")
        public int f = 0;

        public String toString() {
            return "Data{url='" + this.f15984a + "', template='" + this.b + "', data=" + this.c + ", name='" + this.d + "', displayType=" + this.e + ", blockLoading=" + this.f + '}';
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
        Logger.logI("DynamicActionHighLayer", "doAction(), actionData = " + aVar, "0");
        if (d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073D4", "0");
        } else {
            com.xunmeng.pinduoduo.goods.util.q.o(aVar.b, aVar.f15984a, com.xunmeng.pinduoduo.basekit.util.l.b(aVar.c), com.xunmeng.pinduoduo.goods.util.n.c(context), aVar.d, aVar.f, aVar.e);
        }
    }
}
