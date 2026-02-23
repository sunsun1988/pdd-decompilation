package com.xunmeng.pinduoduo.chat.datasdk.sdk.service;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.GroupMember;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.UserInfo;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.GroupMemberServiceImpl;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class u extends com.xunmeng.pinduoduo.chat.base.b.c<GroupMember> {
    public abstract List<GroupMember> a(String str, List<String> list);

    public abstract List<GroupMember> k(String str, List<String> list);

    public abstract void l(String str, List<GroupMember> list);

    public abstract void m(List<UserInfo> list);

    public abstract void n(String str, com.xunmeng.pinduoduo.chat.api.foundation.c<List<GroupMemberServiceImpl.SearchResult>> cVar);
}
