package com.xunmeng.pinduoduo.chat.chatBiz.conversation.c;

import com.xunmeng.pinduoduo.chat.chatBiz.conversation.c.b;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final /* synthetic */ class e implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f10245a = new e();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return b.AnonymousClass1.d((Conversation) obj, (Conversation) obj2);
    }

    private e() {
    }
}
