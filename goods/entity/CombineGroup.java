package com.xunmeng.pinduoduo.goods.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class CombineGroup {
    public static com.android.efix.a efixTag;
    @SerializedName("button_desc")
    private String buttonDesc;
    @SerializedName("button_dynamic_url")
    private String buttonDynamicUrl;
    @SerializedName("click_track")
    private h clickTrack;
    @SerializedName("enhance_button_tag_icon")
    private l enhanceButtonTagIcon;
    @SerializedName("expire_time")
    private String expireTime;
    @SerializedName("gender")
    private String gender;
    @SerializedName("group_desc")
    private List<l> groupDesc;
    @SerializedName("group_order_id")
    private String groupOrderId;
    @SerializedName("group_type")
    private int groupType;
    private boolean hasImpr;
    @SerializedName("history_group_expire_time")
    private String historyGroupExpireTime;
    @SerializedName("track_list")
    private List<h> imprTrackList;
    @SerializedName("is_self_group")
    private boolean isSelfGroup;
    @SerializedName("link_url")
    private String linkUrl;
    @SerializedName("member_info_list")
    private List<MemberInfo> memberInfoList;
    @SerializedName("tag_list")
    private List<GroupTag> tagList;
    @SerializedName("require_num")
    private int requireNum = 1;
    @SerializedName("is_shared")
    private boolean isShared = true;

    public boolean checkValid(long j) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j)}, this, efixTag, false, 7377);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return this.groupType != 0 || getMills(com.xunmeng.pinduoduo.basekit.commonutil.b.b(getExpireTime())) > j;
    }

    public boolean enableShowTag() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7360);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (NewAppConfig.e() || com.xunmeng.pinduoduo.goods.service.a.a.f16158a || isSelfGroup()) ? false : true;
    }

    public boolean equals(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, efixTag, false, 7363);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CombineGroup combineGroup = (CombineGroup) obj;
        if (this.groupType != combineGroup.groupType) {
            return false;
        }
        String str = this.groupOrderId;
        if (str == null ? combineGroup.groupOrderId != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, combineGroup.groupOrderId)) {
            return false;
        }
        List<MemberInfo> list = this.memberInfoList;
        if (list == null ? combineGroup.memberInfoList != null : !list.equals(combineGroup.memberInfoList)) {
            return false;
        }
        String str2 = this.buttonDesc;
        if (str2 == null ? combineGroup.buttonDesc != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, combineGroup.buttonDesc)) {
            return false;
        }
        String str3 = this.linkUrl;
        String str4 = combineGroup.linkUrl;
        if (str3 != null) {
            return com.xunmeng.pinduoduo.aop_defensor.l.R(str3, str4);
        }
        return str4 == null;
    }

    public String getAvatar(int i) {
        MemberInfo memberInfo;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, efixTag, false, 7382);
        if (c.f1422a) {
            return (String) c.b;
        }
        List<MemberInfo> list = this.memberInfoList;
        if (list == null || i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(list) || (memberInfo = (MemberInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.memberInfoList, i)) == null) {
            return com.pushsdk.a.d;
        }
        String avatar = memberInfo.getAvatar();
        if (TextUtils.isEmpty(avatar)) {
            return com.pushsdk.a.d;
        }
        return avatar;
    }

    public String getButtonDesc() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7354);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (TextUtils.isEmpty(this.buttonDesc)) {
            return ImString.getString((int) R.string.app_goods_bridge_group_btn_text);
        }
        return this.buttonDesc;
    }

    public MemberInfo getFirstPxqMemberInfo() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7399);
        if (c.f1422a) {
            return (MemberInfo) c.b;
        }
        if (!isSelfGroup() && this.memberInfoList != null && !NewAppConfig.e()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.memberInfoList);
            while (V.hasNext()) {
                MemberInfo memberInfo = (MemberInfo) V.next();
                if (memberInfo != null && memberInfo.isFriend()) {
                    return memberInfo;
                }
            }
        }
        return null;
    }

    public List<MemberInfo> getMemberInfoList() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7349);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this.memberInfoList == null) {
            this.memberInfoList = Collections.emptyList();
        }
        return this.memberInfoList;
    }

    public String getNickname(int i) {
        MemberInfo memberInfo;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, efixTag, false, 7389);
        if (c.f1422a) {
            return (String) c.b;
        }
        List<MemberInfo> list = this.memberInfoList;
        if (list != null && i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(list) && (memberInfo = (MemberInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.memberInfoList, i)) != null) {
            return memberInfo.getNickname();
        }
        return com.pushsdk.a.d;
    }

    public List<GroupTag> getTagList() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7358);
        if (c.f1422a) {
            return (List) c.b;
        }
        List<GroupTag> list = this.tagList;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public boolean hasPxqFriend() {
        List<MemberInfo> list;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7405);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (isSelfGroup() || (list = this.memberInfoList) == null) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            MemberInfo memberInfo = (MemberInfo) V.next();
            if (memberInfo != null && memberInfo.isFriend()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7368);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        String str = this.groupOrderId;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i4 = i * 31;
        List<MemberInfo> list = this.memberInfoList;
        if (list != null) {
            i2 = list.hashCode();
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        String str2 = this.buttonDesc;
        if (str2 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i3 = 0;
        }
        int i6 = (i5 + i3) * 31;
        String str3 = this.linkUrl;
        return ((i6 + (str3 != null ? com.xunmeng.pinduoduo.aop_defensor.l.i(str3) : 0)) * 31) + this.groupType;
    }

    public boolean isPxqFriendAtMemberInfoIndex(int i) {
        List<MemberInfo> list;
        MemberInfo memberInfo;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, efixTag, false, 7394);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (isSelfGroup() || (list = this.memberInfoList) == null || i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(list) || (memberInfo = (MemberInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.memberInfoList, i)) == null) {
            return false;
        }
        return memberInfo.isFriend();
    }

    public String toString() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7373);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "CombineGroup{groupOrderId='" + this.groupOrderId + "', memberInfoList=" + this.memberInfoList + ", buttonDesc='" + this.buttonDesc + "', linkUrl='" + this.linkUrl + "', isSelfGroup" + this.isSelfGroup + "'}";
    }

    private long getMills(long j) {
        if (j <= 31536000000L) {
            return j * 1000;
        }
        return j;
    }

    public void setHasImpr(boolean z) {
        this.hasImpr = z;
    }

    public String getButtonDynamicUrl() {
        return this.buttonDynamicUrl;
    }

    public h getClickTrack() {
        return this.clickTrack;
    }

    public l getEnhanceButtonTagIcon() {
        return this.enhanceButtonTagIcon;
    }

    public String getExpireTime() {
        return this.expireTime;
    }

    public List<l> getGroupDesc() {
        return this.groupDesc;
    }

    public String getGroupOrderId() {
        return this.groupOrderId;
    }

    public int getGroupType() {
        return this.groupType;
    }

    public boolean getHasImpr() {
        return this.hasImpr;
    }

    public String getHistoryGroupExpireTime() {
        return this.historyGroupExpireTime;
    }

    public List<h> getImprTrackList() {
        return this.imprTrackList;
    }

    public String getLinkUrl() {
        return this.linkUrl;
    }

    public int getRequireNum() {
        return this.requireNum;
    }

    public boolean isSelfGroup() {
        return this.isSelfGroup;
    }

    public boolean isShared() {
        return this.isShared;
    }
}
