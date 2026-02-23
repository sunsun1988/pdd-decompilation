package com.xunmeng.pinduoduo.chat.biz.live.a;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.live.g;
import com.xunmeng.pinduoduo.chat.biz.live.j;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private LegoView d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ JsonObject c(String str) {
        return (JsonObject) f.a(str, JsonObject.class);
    }

    public void a(ViewGroup viewGroup, String str, j.a aVar) {
        if (viewGroup != null && aVar != null && aVar.c()) {
            if (!TextUtils.equals(g.c().h(l.q(viewGroup.getContext())), str)) {
                viewGroup.removeAllViews();
                return;
            }
            View view = this.d;
            if (view == null || viewGroup.indexOfChild(view) == -1) {
                LegoView c = com.xunmeng.pinduoduo.lego.v8.view.c.b().c(viewGroup.getContext(), ILegoModuleService.Biz.CHAT, "LiveCardLego");
                this.d = c;
                viewGroup.addView(c, new FrameLayout.LayoutParams(-1, -2));
            }
            try {
                JsonObject jsonObject = new JsonObject();
                int px2dip = ScreenUtil.px2dip(viewGroup.getLayoutParams().width);
                PLog.logI("LiveCardLego", "width: %s", "0", Integer.valueOf(px2dip));
                jsonObject.addProperty("width", Integer.valueOf(px2dip));
                jsonObject.add("info", aVar.b);
                com.xunmeng.pinduoduo.basekit.util.l.j(aVar.f9547a, "template");
                String str2 = (String) m.b.a(com.xunmeng.pinduoduo.basekit.util.l.j(aVar.f9547a, "m2")).g(b.f9536a).g(c.f9537a).g(d.f9538a).b();
                if (!TextUtils.isEmpty(str2)) {
                    this.d.j(str2);
                    n nVar = new n();
                    nVar.g("live-stream-subview");
                    nVar.i(false);
                    if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
                        this.d.setConfig(nVar);
                    } else {
                        this.d.getLegoContext().bt(nVar);
                    }
                    this.d.l(jsonObject);
                }
            } catch (Exception e) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072S0\u0005\u0007%s", "0", l.s(e));
                com.xunmeng.pinduoduo.apm.crash.core.a.l().x(e);
            }
        }
    }
}
