package com.xunmeng.pinduoduo.chat.chatBiz.conversation.e;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Conversation;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final /* synthetic */ class q implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f10339a = new q();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return p.f((Conversation) obj, (Conversation) obj2);
    }

    private q() {
    }
}
