package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.b.a;
import java.util.Comparator;

/* loaded from: classes4.dex */
public final /* synthetic */ class bj implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f12342a = new bj();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return a.C0548a.g((Message) obj, (Message) obj2);
    }

    private bj() {
    }
}
