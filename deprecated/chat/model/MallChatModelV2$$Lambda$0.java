package com.xunmeng.pinduoduo.deprecated.chat.model;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import java.util.Comparator;

/* loaded from: classes4.dex */
public final /* synthetic */ class MallChatModelV2$$Lambda$0 implements Comparator {
    static final Comparator $instance = new MallChatModelV2$$Lambda$0();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return MallChatModelV2.lambda$sortList$0$MallChatModelV2((Message) obj, (Message) obj2);
    }

    private MallChatModelV2$$Lambda$0() {
    }
}
