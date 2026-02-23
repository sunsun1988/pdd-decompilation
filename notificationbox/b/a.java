package com.xunmeng.pinduoduo.notificationbox.b;

import android.content.Context;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.chat.base.legoBuiltIn.LegoBuiltInM2TemplateEnum;
import com.xunmeng.pinduoduo.chat.base.legoBuiltIn.e;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.n;
import com.xunmeng.pinduoduo.lego.v8.view.LegoView;
import com.xunmeng.pinduoduo.lego.v8.view.c;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    public static String b(int i) {
        if (i == 17) {
            return e.c(LegoBuiltInM2TemplateEnum.LegoBuiltInTemplate_msgbox_wallet_notice_card);
        }
        if (i != 0 && i != 1) {
            if (i == 3) {
                return e.c(LegoBuiltInM2TemplateEnum.LegoBuiltInTemplate_msgbox_coupon_holder);
            }
            if (i == 6) {
                return e.c(LegoBuiltInM2TemplateEnum.LegoBuiltInTemplate_msgbox_coupon_revision);
            }
            if (i == 19) {
                return e.c(LegoBuiltInM2TemplateEnum.LegoBuiltInTemplate_msgbox_coupon_revision_new);
            }
            return com.pushsdk.a.d;
        }
        return e.c(LegoBuiltInM2TemplateEnum.LegoBuiltInTemplate_msgbox_normal_card);
    }

    public static LegoView a(Context context, ViewGroup viewGroup, int i, final Runnable runnable) {
        viewGroup.removeAllViews();
        c b = c.b();
        ILegoModuleService.Biz biz = ILegoModuleService.Biz.CHAT;
        LegoView c = b.c(context, biz, "LegoViewMaker_" + i);
        c.k(3101, new com.xunmeng.pinduoduo.lego.service.a() { // from class: com.xunmeng.pinduoduo.notificationbox.b.a.1
            @Override // com.xunmeng.pinduoduo.lego.service.a
            public Object a(List<Object> list, Context context2) throws Exception {
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                    return null;
                }
                return null;
            }
        });
        viewGroup.addView(c);
        n nVar = new n();
        nVar.i(false);
        if (com.xunmeng.pinduoduo.chat.base.c.a.p()) {
            c.setConfig(nVar);
        } else {
            c.getLegoContext().bt(nVar);
        }
        return c;
    }
}
