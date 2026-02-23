package com.xunmeng.pinduoduo.timeline.momentchat.c;

import com.xunmeng.pinduoduo.chat.api.service.message.ConversationEntity;
import java.util.Comparator;

/* loaded from: classes6.dex */
public final /* synthetic */ class e implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f23781a = new e();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return c.l((ConversationEntity) obj, (ConversationEntity) obj2);
    }

    private e() {
    }
}
