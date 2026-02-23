package com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions;

import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.deprecated.chat.entity.ConfirmCurrencyAccountMessage;
import com.xunmeng.pinduoduo.entity.CurrencyAccountEntity;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void b(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, Message message, int i, Intent intent) {
        if (i == 1) {
            String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "back_data");
            if (TextUtils.isEmpty(f)) {
                return;
            }
            com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.c.b(bVar.m(), message, null, ConfirmCurrencyAccountMessage.STATE_MODIFIED, (CurrencyAccountEntity) com.xunmeng.pinduoduo.chat.api.foundation.f.a(f, CurrencyAccountEntity.class), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.e
    public boolean a(final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b bVar, final Message message) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("activity_style_", 1);
            jSONObject.put("lego_template_name", "currency-account-fill");
            RouterService.getInstance().builder(bVar.e(), "message_box_menu_alert.html").s(jSONObject).y(new RouterService.a(bVar, message) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.actions.b
                private final com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.b b;
                private final Message c;

                @Override // com.xunmeng.pinduoduo.api_router.interfaces.RouterService.a
                public void a(int i, Intent intent) {
                    a.b(this.b, this.c, i, intent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = bVar;
                    this.c = message;
                }
            }).r();
        } catch (Exception e) {
            PLog.i("AccountFillClickAction", e);
        }
        return true;
    }
}
