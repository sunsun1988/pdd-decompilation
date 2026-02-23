package com.xunmeng.pinduoduo.goods.j.a;

import android.content.Context;
import android.content.DialogInterface;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.GoodsDetailTransitionExt;
import com.xunmeng.pinduoduo.goods.entity.LegoSection;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.j.a.d;
import com.xunmeng.pinduoduo.goods.model.ag;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends com.xunmeng.pinduoduo.goods.j.a.a<a> {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("title")

        /* renamed from: a  reason: collision with root package name */
        public String f15972a;
        @SerializedName("message")
        public String b;
        @SerializedName("cancelTitle")
        public String c;
        @SerializedName("cancelAction")
        public JsonElement d;

        public String toString() {
            return "Data{title='" + this.f15972a + "', message='" + this.b + "', cancelTitle='" + this.c + "', cancelAction='" + this.d + "'}";
        }
    }

    private void q(final Context context, final a aVar) {
        DialogHelper.showContentWithBottomBtn((FragmentActivity) context, true, aVar.f15972a, aVar.c, new IDialog.OnClickListener(this, context, aVar) { // from class: com.xunmeng.pinduoduo.goods.j.a.h

            /* renamed from: a  reason: collision with root package name */
            private final d f15976a;
            private final Context b;
            private final d.a c;

            @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
            public void onClick(IDialog iDialog, View view) {
                this.f15976a.k(this.b, this.c, iDialog, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15976a = this;
                this.b = context;
                this.c = aVar;
            }
        }, i.f15977a, j.f15978a);
    }

    private void o(Context context, LegoSection legoSection) {
        try {
            JsonObject data = legoSection.getData();
            if (data != null && data.has("multi_group_goods_guide_data")) {
                JsonElement jsonElement = data.get("multi_group_goods_guide_data");
                if ((jsonElement instanceof JsonObject) && ((JsonObject) jsonElement).has(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)) {
                    JsonElement jsonElement2 = ((JsonObject) jsonElement).get(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION);
                    if ((jsonElement2 instanceof JsonObject) && ((JsonObject) jsonElement2).has("click_data")) {
                        JsonElement jsonElement3 = ((JsonObject) jsonElement2).get("click_data");
                        if ((jsonElement3 instanceof JsonObject) && ((JsonObject) jsonElement3).has("page_el_sn")) {
                            com.xunmeng.pinduoduo.goods.utils.track.b.b(context).n().b(com.xunmeng.pinduoduo.basekit.commonutil.b.e(((JsonObject) jsonElement3).get("page_el_sn").getAsString(), 0)).p();
                        }
                    }
                }
            }
        } catch (Exception e) {
            Logger.e("DynamicActionAlert", "#trackClickMultiGroupSection e = ", e);
        }
    }

    private void r(Context context, a aVar) {
        try {
            JsonElement jsonElement = aVar.d;
            if ((jsonElement instanceof JsonObject) && jsonElement.getAsJsonObject().has("track_data")) {
                JsonElement jsonElement2 = jsonElement.getAsJsonObject().get("track_data");
                if ((jsonElement2 instanceof JsonObject) && jsonElement2.getAsJsonObject().has("page_el_sn")) {
                    com.xunmeng.pinduoduo.goods.utils.track.b.b(context).n().b(com.xunmeng.pinduoduo.basekit.commonutil.b.e(jsonElement2.getAsJsonObject().get("page_el_sn").getAsString(), 0)).p();
                }
            }
        } catch (Exception e) {
            Logger.logE("DynamicActionAlert", "#trackClickButton e = " + e, "0");
        }
    }

    private void s(Context context, a aVar) {
        String str;
        try {
            JsonElement jsonElement = aVar.d;
            if ((jsonElement instanceof JsonObject) && jsonElement.getAsJsonObject().has(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION)) {
                String asString = jsonElement.getAsJsonObject().get(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION).getAsString();
                if (t(asString)) {
                    int i = 2;
                    if (TextUtils.equals(asString, "joinGroup")) {
                        i = 3;
                        str = ((JsonObject) jsonElement).get("action_data").getAsJsonObject().get("group_order_id").getAsString();
                    } else {
                        str = null;
                    }
                    ProductDetailFragment d = com.xunmeng.pinduoduo.goods.util.n.d(context);
                    if (d == null) {
                        return;
                    }
                    com.xunmeng.pinduoduo.goods.model.m z = d.z();
                    ag agVar = (ag) com.xunmeng.pinduoduo.arch.foundation.b.f.c(z).h(k.f15979a).j(null);
                    PostcardExt postcardExt = (PostcardExt) com.xunmeng.pinduoduo.arch.foundation.b.f.c(z).h(l.f15980a).j(null);
                    if (agVar != null && postcardExt != null) {
                        agVar.j(ag.b.k(i).l(str).o(new GoodsDetailTransitionExt(false, false)).m(postcardExt));
                    }
                }
            }
        } catch (Exception e) {
            Logger.logE("DynamicActionAlert", "#showSku e = " + e, "0");
        }
    }

    private boolean t(String str) {
        if (!TextUtils.equals(str, "openGroup") && !TextUtils.equals(str, "joinGroup")) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.goods.j.a.a
    /* renamed from: g */
    public a b(JsonElement jsonElement) {
        return (a) JSONFormatUtils.fromJson(jsonElement, a.class);
    }

    @Override // com.xunmeng.pinduoduo.goods.j.a.a
    /* renamed from: h */
    public void c(Context context, a aVar, LegoSection legoSection) {
        Logger.logD("DynamicActionAlert", "doAction(), actionData = " + aVar, "0");
        if ((context instanceof FragmentActivity) && !TextUtils.isEmpty(aVar.f15972a) && !TextUtils.isEmpty(aVar.c)) {
            if (legoSection != null && p(legoSection)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073CH", "0");
                o(context, legoSection);
                q(context, aVar);
                return;
            } else if (TextUtils.isEmpty(aVar.b)) {
                Logger.logE("DynamicActionAlert", "doAction(), actionData = " + aVar, "0");
                return;
            } else {
                DialogHelper.showTitleContentWithBottomBtn((FragmentActivity) context, true, aVar.f15972a, aVar.b, aVar.c, e.f15973a, f.f15974a, g.f15975a);
                return;
            }
        }
        Logger.logE("DynamicActionAlert", "doAction(), actionData = " + aVar, "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(Context context, a aVar, IDialog iDialog, View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Da", "0");
        iDialog.dismiss();
        if (d()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Db", "0");
            return;
        }
        r(context, aVar);
        s(context, aVar);
    }

    private boolean p(LegoSection legoSection) {
        if (com.xunmeng.pinduoduo.goods.util.j.aX() && TextUtils.equals(legoSection.getSectionId(), "multi_group_goods_guide_section")) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void i(DialogInterface dialogInterface) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(DialogInterface dialogInterface) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(IDialog iDialog, View view) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(IDialog iDialog, View view) {
    }
}
