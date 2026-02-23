package com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.subconv;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import com.xunmeng.pinduoduo.chat.unifylayer.config.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static Conversation a(String str) {
        int g = b.a().g(str);
        if (g != 0) {
            if (g != 1) {
                if (g != 6) {
                    if (g != 7) {
                        if (g != 9) {
                            return new DefaultConversation();
                        }
                        return new MaicaiConversation();
                    }
                    return new LogisticsConversation();
                }
                return new MomentsGroupConversation();
            }
            return new MomentsConversation();
        }
        return new DarenConversation();
    }
}
