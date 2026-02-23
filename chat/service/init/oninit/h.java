package com.xunmeng.pinduoduo.chat.service.init.oninit;

import com.xunmeng.pinduoduo.chat.api.service.message.ConversationEntity;
import java.util.Comparator;

/* loaded from: classes4.dex */
public final /* synthetic */ class h implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f12843a = new h();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return g.c((ConversationEntity) obj, (ConversationEntity) obj2);
    }

    private h() {
    }
}
