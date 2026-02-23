package com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao;

import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberPO;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class IGroupMemberDao extends IBaseDao<GroupMemberPO> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract int deleteGroupMemberByGroupId(String str);

    abstract int deleteGroupMemberById(String str, String str2);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract List<GroupMemberPO> findGroupMemberByGroupIdUidList(String str, List<String> list);

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract List<GroupMemberPO> findGroupMemberByUidList(List<String> list);

    abstract GroupMemberPO findGroupMemberByid(String str, String str2);
}
