package com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po;

import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class GroupPO {
    private String avatar;
    private String groupExt;
    private String groupId;
    private List<String> groupMembers;
    private String groupName;
    private Long id;
    private long modifyTime;
    private String ownerId;
    private String pingYin;

    public String toString() {
        return "GroupPO{id=" + this.id + ", groupId='" + this.groupId + "', groupName='" + this.groupName + "', groupMembers=" + this.groupMembers + ", ownerId='" + this.ownerId + "', modifyTime=" + this.modifyTime + ", pingYin='" + this.pingYin + "', groupExt='" + this.groupExt + "'}";
    }

    public void setAvatar(String str) {
        this.avatar = str;
    }

    public void setGroupExt(String str) {
        this.groupExt = str;
    }

    public void setGroupId(String str) {
        this.groupId = str;
    }

    public void setGroupMembers(List<String> list) {
        this.groupMembers = list;
    }

    public void setGroupName(String str) {
        this.groupName = str;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public void setModifyTime(long j) {
        this.modifyTime = j;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setPingYin(String str) {
        this.pingYin = str;
    }

    public String getAvatar() {
        return this.avatar;
    }

    public String getGroupExt() {
        return this.groupExt;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public List<String> getGroupMembers() {
        return this.groupMembers;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public Long getId() {
        return this.id;
    }

    public long getModifyTime() {
        return this.modifyTime;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getPingYin() {
        return this.pingYin;
    }
}
