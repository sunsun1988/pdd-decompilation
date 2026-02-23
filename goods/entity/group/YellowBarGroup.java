package com.xunmeng.pinduoduo.goods.entity.group;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.bubble.a;
import com.xunmeng.pinduoduo.goods.entity.l;
import com.xunmeng.pinduoduo.goods.entity.q;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class YellowBarGroup {
    @SerializedName("bubble_carousel_element_list")
    private List<a> carouselElementList;
    @SerializedName("group_info")
    private CombineGroup groupInfo;
    @SerializedName("group_info_list")
    private List<CombineGroup> groupInfoList;
    @SerializedName("group_title_info")
    private GroupTitleInfo groupTitleInfo;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class GroupTitleInfo {
        @SerializedName("small_screen_rich_title_list")
        private List<l> groupRichShortTitleInfo;
        @SerializedName("rich_title_list")
        private List<l> groupRichTitleInfo;
        @SerializedName("group_title_desc")
        private String groupTitleDesc;
        @SerializedName("icon_vo")
        private q iconVo;
        @SerializedName("need_join_countdown")
        private boolean needJoinCountdown;
        @SerializedName("pull_down_group_type")
        private int pullDownGroupType;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof GroupTitleInfo)) {
                return false;
            }
            GroupTitleInfo groupTitleInfo = (GroupTitleInfo) obj;
            if (this.needJoinCountdown != groupTitleInfo.needJoinCountdown) {
                return false;
            }
            String str = this.groupTitleDesc;
            String str2 = groupTitleInfo.groupTitleDesc;
            if (str != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.R(str, str2);
            }
            return str2 == null;
        }

        public int hashCode() {
            int i;
            String str = this.groupTitleDesc;
            if (str != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            } else {
                i = 0;
            }
            return (i * 31) + (this.needJoinCountdown ? 1 : 0);
        }

        public boolean isBillionSubsidies() {
            if (this.pullDownGroupType == 1) {
                return true;
            }
            return false;
        }

        public String toString() {
            return "GroupTitleInfo{groupTitleDesc='" + this.groupTitleDesc + "', needJoinCountdown=" + this.needJoinCountdown + '}';
        }

        public List<l> getGroupRichShortTitleInfo() {
            return this.groupRichShortTitleInfo;
        }

        public List<l> getGroupRichTitleInfo() {
            return this.groupRichTitleInfo;
        }

        public String getGroupTitleDesc() {
            return this.groupTitleDesc;
        }

        public q getIconVo() {
            return this.iconVo;
        }

        public boolean needJoinCountdown() {
            return this.needJoinCountdown;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof YellowBarGroup)) {
            return false;
        }
        YellowBarGroup yellowBarGroup = (YellowBarGroup) obj;
        CombineGroup combineGroup = this.groupInfo;
        if (combineGroup == null ? yellowBarGroup.groupInfo != null : !combineGroup.equals(yellowBarGroup.groupInfo)) {
            return false;
        }
        GroupTitleInfo groupTitleInfo = this.groupTitleInfo;
        GroupTitleInfo groupTitleInfo2 = yellowBarGroup.groupTitleInfo;
        if (groupTitleInfo != null) {
            return groupTitleInfo.equals(groupTitleInfo2);
        }
        return groupTitleInfo2 == null;
    }

    public int hashCode() {
        int i;
        CombineGroup combineGroup = this.groupInfo;
        int i2 = 0;
        if (combineGroup != null) {
            i = combineGroup.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        GroupTitleInfo groupTitleInfo = this.groupTitleInfo;
        if (groupTitleInfo != null) {
            i2 = groupTitleInfo.hashCode();
        }
        return i3 + i2;
    }

    public void setGroupInfo(CombineGroup combineGroup) {
        this.groupInfo = combineGroup;
    }

    public List<a> getCarouselElementList() {
        return this.carouselElementList;
    }

    public CombineGroup getGroupInfo() {
        return this.groupInfo;
    }

    public List<CombineGroup> getGroupInfoList() {
        return this.groupInfoList;
    }

    public GroupTitleInfo getGroupTitleInfo() {
        return this.groupTitleInfo;
    }
}
