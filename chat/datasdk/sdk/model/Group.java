package com.xunmeng.pinduoduo.chat.datasdk.sdk.model;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class Group {
    private static final String AES_IV = new String(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    private String avatar;
    private String groupId;
    private List<String> groupMembers;
    private String groupName;
    private Long id;
    private long modifyTime;
    private String ownerId;
    private String pingYin;
    private GroupExt groupExt = new GroupExt();
    private GroupTempExt groupTempExt = new GroupTempExt();

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class GroupExt {
        public boolean grayType;
        public int groupMemberSize;
        public String groupNotification;
        public String inputHint;
        public List<String> permissions;
        public int sizeLimit;
        public int tag;
        public List<UserLabelInfo> userLabelInfoList;
        public JsonObject userLabels;
        public long version;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class GroupTempExt {
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class UserLabelInfo {
        public String labelText;
        public String linkUrl;
        public String scid;

        public UserLabelInfo(String str, String str2, String str3) {
            this.scid = str;
            this.labelText = str2;
            this.linkUrl = str3;
        }
    }

    public List<String> getGroupMembers() {
        List<String> list = this.groupMembers;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    public void setGroupExt(GroupExt groupExt) {
        if (groupExt == null) {
            return;
        }
        this.groupExt = groupExt;
    }

    public void setGroupTempExt(GroupTempExt groupTempExt) {
        if (groupTempExt == null) {
            return;
        }
        this.groupTempExt = groupTempExt;
    }

    public String toString() {
        return "Group{id=" + this.id + ", groupId='" + this.groupId + "', groupName='" + this.groupName + "', avatar='" + this.avatar + "', groupMembers=" + this.groupMembers + ", ownerId='" + this.ownerId + "', modifyTime=" + this.modifyTime + ", pingYin='" + this.pingYin + "', groupExt=" + this.groupExt + ", groupTempExt=" + this.groupTempExt + '}';
    }

    public static String decryptId(String str) {
        if (!com.aimi.android.common.auth.b.K()) {
            return str;
        }
        return com.xunmeng.pinduoduo.chat.api.utils.a.d(str, com.xunmeng.pinduoduo.timeline.extension.b.b.b(), AES_IV);
    }

    public static String encryptId(String str) {
        if (!com.aimi.android.common.auth.b.K()) {
            return str;
        }
        return com.xunmeng.pinduoduo.chat.api.utils.a.e(str, com.xunmeng.pinduoduo.timeline.extension.b.b.b(), AES_IV);
    }

    public void setAvatar(String str) {
        this.avatar = str;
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

    public GroupExt getGroupExt() {
        return this.groupExt;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public String getGroupName() {
        return this.groupName;
    }

    public GroupTempExt getGroupTempExt() {
        return this.groupTempExt;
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
