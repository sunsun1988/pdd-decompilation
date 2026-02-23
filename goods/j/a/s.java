package com.xunmeng.pinduoduo.goods.j.a;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.goods.entity.LegoSection;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class s extends com.xunmeng.pinduoduo.goods.j.a.a<a> {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)

        /* renamed from: a  reason: collision with root package name */
        public String f15987a;

        public String toString() {
            return "Data{url='" + this.f15987a + "'}";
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
        if (!TextUtils.isEmpty(aVar.f15987a)) {
            RouterService.getInstance().go(context, aVar.f15987a, null);
            return;
        }
        Logger.logE("DynamicActionOpenUrl", "doAction(), actionData = " + aVar, "0");
    }
}
