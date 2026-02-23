package com.xunmeng.pinduoduo.chat.mallsdk.impl;

import com.xunmeng.pinduoduo.chat.mallsdk.impl.node.InstructMessageSyncNode;
import com.xunmeng.pinduoduo.chat.mallsdk.model.MallUserInfo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class e extends com.xunmeng.pinduoduo.chat.base.b.c<MallUserInfo> {
    public abstract void a(String str, com.xunmeng.pinduoduo.chat.api.foundation.g<List<MallUserInfo>> gVar);

    public abstract void k(String str, String str2);

    public abstract MallUserInfo l(String str, String str2);

    public abstract boolean m(InstructMessageSyncNode.SyncUserInfoData syncUserInfoData);
}
