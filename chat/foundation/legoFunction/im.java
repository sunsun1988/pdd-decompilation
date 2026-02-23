package com.xunmeng.pinduoduo.chat.foundation.legoFunction;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import java.util.Map;

/* loaded from: classes4.dex */
public final /* synthetic */ class im implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f11217a = new im();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        Object h;
        h = com.xunmeng.pinduoduo.aop_defensor.l.h((Map) obj, GroupMemberFTSPO.UID);
        return h;
    }

    private im() {
    }
}
