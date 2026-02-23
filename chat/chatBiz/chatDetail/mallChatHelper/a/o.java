package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a;

import android.content.Context;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class o {
    public static void a(ViewGroup viewGroup, JsonObject jsonObject, String str, int i, boolean z) {
        LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        viewGroup.removeAllViews();
        viewGroup.addView(linearLayout);
        if (jsonObject != null && str != null) {
            LegoView c = com.xunmeng.pinduoduo.lego.v8.view.c.b().c(linearLayout.getContext(), ILegoModuleService.Biz.CHAT, "SimpleLegoCardView");
            linearLayout.addView(c, new FrameLayout.LayoutParams(-1, -2));
            c.y(com.pushsdk.a.e, p.b);
            com.xunmeng.pinduoduo.lego.service.n nVar = new com.xunmeng.pinduoduo.lego.service.n();
            nVar.i(false);
            if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
                c.setConfig(nVar);
            } else {
                c.getLegoContext().bt(nVar);
            }
            try {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.add("info", jsonObject);
                jsonObject2.addProperty("width", Integer.valueOf(ScreenUtil.px2dip(i)));
                jsonObject2.addProperty("sendByMe", Boolean.valueOf(z));
                c.j(str);
                c.l(jsonObject2);
            } catch (Exception e) {
                PLog.logE("SimpleLegoCardView", Log.getStackTraceString(e), "0");
                com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object b(List list, Context context) throws Exception {
        return null;
    }
}
