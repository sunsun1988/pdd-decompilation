package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DynamicLegoCardMessage extends DefaultMessage {
    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.DefaultMessage, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message
    public boolean showNameOnConversation() {
        LstMessage lstMessage;
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("dynamic_lego_card_58500", false) && (lstMessage = getLstMessage()) != null) {
            String templateName = lstMessage.getTemplateName();
            List g = com.xunmeng.pinduoduo.chat.api.foundation.f.g(com.xunmeng.pinduoduo.apollo.a.l().y("chat.template_nickname_whitelist", "[\"circle_group_follow_to_buy_card_new\"]"), String.class);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(g) > 0) {
                for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(g); i++) {
                    if (TextUtils.equals((CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(g, i), templateName)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
