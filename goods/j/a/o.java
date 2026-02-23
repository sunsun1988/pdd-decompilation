package com.xunmeng.pinduoduo.goods.j.a;

import android.content.Context;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.CommentStatus;
import com.xunmeng.pinduoduo.goods.entity.LegoSection;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o extends com.xunmeng.pinduoduo.goods.j.a.a<a> {
    public static com.android.efix.a g;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("top_review_id")

        /* renamed from: a  reason: collision with root package name */
        public JsonElement f15983a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.goods.j.a.a
    /* renamed from: h */
    public a b(JsonElement jsonElement) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{jsonElement}, this, g, false, 7762);
        if (c.f1422a) {
            return (a) c.b;
        }
        return (a) JSONFormatUtils.fromJson(jsonElement, a.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.goods.j.a.a
    /* renamed from: i */
    public void c(Context context, a aVar, LegoSection legoSection) {
        if (com.android.efix.d.c(new Object[]{context, aVar, legoSection}, this, g, false, 7763).f1422a) {
            return;
        }
        String str = com.pushsdk.a.d;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073D5", "0");
        if (!com.xunmeng.pinduoduo.goods.util.n.a(context)) {
            return;
        }
        if (d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073D6", "0");
            return;
        }
        ProductDetailFragment d = com.xunmeng.pinduoduo.goods.util.n.d(context);
        if (d == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073D7", "0");
            return;
        }
        JsonElement jsonElement = aVar.f15983a;
        GoodsViewModel ac = d.ac();
        if (ac != null) {
            if (jsonElement instanceof com.google.gson.l) {
                str = jsonElement.getAsString();
            }
            ac.getCommentStatusData().c(new CommentStatus((String) null, str));
        }
    }
}
