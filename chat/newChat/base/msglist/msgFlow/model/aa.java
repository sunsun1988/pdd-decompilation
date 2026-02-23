package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.model;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import java.util.Comparator;

/* loaded from: classes4.dex */
public final /* synthetic */ class aa implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f12594a = new aa();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return h.i((Message) obj, (Message) obj2);
    }

    private aa() {
    }
}
