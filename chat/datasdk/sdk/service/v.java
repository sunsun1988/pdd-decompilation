package com.xunmeng.pinduoduo.chat.datasdk.sdk.service;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.httpcall.group.GetGroupInfoHttpCall;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class v extends com.xunmeng.pinduoduo.chat.base.b.c<Group> {
    public abstract List<Group> k();

    public abstract void l(String str);

    public abstract void m(String str, com.xunmeng.pinduoduo.chat.api.foundation.g<GetGroupInfoHttpCall.GroupInfoResponse> gVar);

    public abstract void n(List<String> list);

    public abstract Group o(String str);

    public abstract List<Group> p(List<String> list);

    public abstract void q(List<String> list, String str, String str2, String str3, com.xunmeng.pinduoduo.chat.api.foundation.g<String> gVar);

    public abstract void r(Group group);

    public abstract void s(String str, List<String> list, com.xunmeng.pinduoduo.chat.api.foundation.g<Boolean> gVar);
}
