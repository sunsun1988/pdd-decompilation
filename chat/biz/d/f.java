package com.xunmeng.pinduoduo.chat.biz.d;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.util.l;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;

/* loaded from: classes3.dex */
public final /* synthetic */ class f implements com.xunmeng.pinduoduo.arch.foundation.a.c {

    /* renamed from: a  reason: collision with root package name */
    static final com.xunmeng.pinduoduo.arch.foundation.a.c f9101a = new f();

    @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
    public Object apply(Object obj) {
        String j;
        j = l.j((JsonObject) obj, GroupMemberFTSPO.UID);
        return j;
    }

    private f() {
    }
}
