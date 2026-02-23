package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.unifylayer.config.b;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.daren.UserInfo;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class DarenConversation extends DefaultConversation {
    public static final String TAG = "DarenConversation";

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.DefaultConversation
    public String getConversationTAG() {
        Object h = l.h(getExt(), "conversation_tag");
        if (h instanceof String) {
            String str = (String) h;
            if (l.R(UserInfo.TAGConstant.TYPE_DAREN, str)) {
                return "达人";
            }
            if (l.R(UserInfo.TAGConstant.TYPE_FANS, str)) {
                return "粉丝";
            }
            return com.pushsdk.a.d;
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv.DefaultConversation, com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation
    public String getIdentifier() {
        return b.a().h(0);
    }
}
