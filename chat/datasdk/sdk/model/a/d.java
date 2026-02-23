package com.xunmeng.pinduoduo.chat.datasdk.sdk.model.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Group;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    public static Group a(GroupPO groupPO) {
        if (groupPO == null) {
            return null;
        }
        Group group = new Group();
        group.setId(groupPO.getId());
        group.setGroupId(groupPO.getGroupId());
        group.setGroupName(groupPO.getGroupName());
        group.setAvatar(groupPO.getAvatar());
        group.setGroupMembers(groupPO.getGroupMembers());
        group.setOwnerId(groupPO.getOwnerId());
        group.setModifyTime(groupPO.getModifyTime());
        group.setPingYin(groupPO.getPingYin());
        if (!TextUtils.isEmpty(groupPO.getGroupExt())) {
            group.setGroupExt((Group.GroupExt) com.xunmeng.pinduoduo.chat.api.foundation.f.a(groupPO.getGroupExt(), Group.GroupExt.class));
        }
        return group;
    }

    public static GroupPO b(Group group) {
        if (group == null) {
            return null;
        }
        GroupPO groupPO = new GroupPO();
        groupPO.setId(group.getId());
        groupPO.setGroupId(group.getGroupId());
        groupPO.setGroupName(group.getGroupName());
        groupPO.setAvatar(group.getAvatar());
        groupPO.setGroupMembers(group.getGroupMembers());
        groupPO.setOwnerId(group.getOwnerId());
        groupPO.setModifyTime(group.getModifyTime());
        groupPO.setPingYin(group.getPingYin());
        groupPO.setGroupExt(com.xunmeng.pinduoduo.chat.api.foundation.f.e(group.getGroupExt()));
        return groupPO;
    }

    public static List<Group> c(List<GroupPO> list) {
        return m.b.i(list).n(e.f10825a).k();
    }
}
