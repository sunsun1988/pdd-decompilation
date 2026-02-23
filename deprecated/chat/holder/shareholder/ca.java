package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ca extends BaseShareViewHolder {
    private View g;
    private FrameLayout h;
    private LegoView i;

    @Override // com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.BaseShareViewHolder
    public void u(View view, int i) {
        this.g = view;
        this.h = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906b9);
        x((ViewGroup) view);
    }

    public void a(Message message, int i) {
        JsonObject jsonObject = (JsonObject) m.b.a(message).g(cb.f14121a).g(cc.f14122a).b();
        String str = (String) m.b.a(jsonObject).g(ce.f14123a).g(cf.f14124a).b();
        String str2 = (String) m.b.a(jsonObject).g(cg.f14125a).g(ch.f14126a).b();
        String str3 = (String) m.b.a(jsonObject).g(ci.f14127a).g(cj.f14128a).b();
        String str4 = (String) m.b.a(jsonObject).g(ck.f14129a).g(cl.f14130a).b();
        if (this.i == null) {
            this.i = com.xunmeng.pinduoduo.lego.v8.view.c.b().c(this.g.getContext(), ILegoModuleService.Biz.CHAT, "QAShareViewHolder");
            this.h.removeAllViews();
            this.h.addView(this.i, new FrameLayout.LayoutParams(-1, -2));
            this.i.y(com.pushsdk.a.e, cd.b);
            com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
            nVar.i(false);
            if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
                this.i.setConfig(nVar);
            } else {
                this.i.getLegoContext().bt(nVar);
            }
        }
        try {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.addProperty("question_id", str);
            jsonObject2.addProperty("question_title", str2);
            jsonObject2.addProperty("question_content", str3);
            jsonObject2.addProperty("answer", str4);
            JsonObject jsonObject3 = new JsonObject();
            jsonObject3.add(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jsonObject2);
            jsonObject3.addProperty("maxWidth", Integer.valueOf(this.g.getContext().getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080160)));
            this.i.j("bTIBAgABAAIABAAAAQAACgASAMwBGhAWAR8ABA8BAE0AcxAAcBEFIwYKMK8UFnBCBVIBYQYVcAYIgAYXkAYIoAYWsAYIwAYY0AYI4Mw8BUIGKFAJBhYVFf8GJ3AGEYAGJpAOo8xWwgJCwgIjHwIKZGV2aWNlSW5mbwhtYXhXaWR0aBBNQVhfU0FGRV9JTlRFR0VSM+WPl+eJiOacrOmZkOWItu+8jOW9k+WJjeeJiOacrOaXoOazleafpeeci+atpOa2iOaBrw==");
            this.i.l(jsonObject3);
        } catch (Exception e) {
            PLog.e("QAShareViewHolder", "bindData render lego error: ", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object b(List list, Context context) throws Exception {
        return null;
    }
}
