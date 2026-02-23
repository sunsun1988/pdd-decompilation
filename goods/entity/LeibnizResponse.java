package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.goods.entity.group.YellowBarGroup;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LeibnizResponse implements ISelfParser {
    @SerializedName("combine_group")
    private CombineGroupResponse combineGroup;
    @SerializedName("goods_id")
    private String goodsId;
    @SerializedName("history_group")
    private HistoryGroupResponse historyGroup;
    @SerializedName("history_visitor")
    private HistoryVisitorResponse historyVisitor;
    @SerializedName("local_group")
    private LocalGroupResponse localGroup;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class CombineGroupResponse implements DescProvider {
        @SerializedName("activity_group_module")
        private com.xunmeng.pinduoduo.goods.entity.a activityGroupModule;
        @SerializedName("combine_group_button_desc")
        private String combineGroupButtonDesc;
        @SerializedName("combine_group_desc")
        private String combineGroupDesc;
        @SerializedName("combine_group_list")
        private List<CombineGroup> combineGroupList;
        @SerializedName("combine_group_popup_footer")
        private String combineGroupPopupFooter;
        @SerializedName("new_combine_group_popup_desc")
        private List<l> combineGroupPopupRichTitle;
        @SerializedName("combine_group_popup_title")
        private String combineGroupPopupTitle;
        @SerializedName("new_combine_group_desc")
        private List<l> combineGroupRichDesc;
        @SerializedName("first_screen_group")
        private YellowBarGroup firstScreenGroup;
        @SerializedName("group_total")
        private long groupTotal;
        @SerializedName("is_expire_time_red")
        private boolean isExpireTimeRed;
        @SerializedName("move_up_group_module_style")
        private int moveUpGroupModuleStyle;
        @SerializedName("pulldown_group")
        private YellowBarGroup pulldownGroup;
        @SerializedName("rotation_combine_group_desc")
        private b rotationCombineGroupDesc;
        @SerializedName("rotation_mill_second")
        private int rotationMillSecond;
        @SerializedName("show_group")
        private CombineGroup showGroup;
        @SerializedName("recommend_group")
        private CombineGroup skuRecGroup;
        @SerializedName("up_group_module_combine_group_desc")
        private List<l> upGroupModuleCombineGroupDesc;
        @SerializedName("user_combine_group_button_desc")
        private String userCombineGroupButtonDesc;
        @SerializedName("user_group")
        private CombineGroup userGroup;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            CombineGroupResponse combineGroupResponse = (CombineGroupResponse) obj;
            if (this.groupTotal != combineGroupResponse.groupTotal) {
                return false;
            }
            String str = this.combineGroupDesc;
            if (str == null ? combineGroupResponse.combineGroupDesc != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, combineGroupResponse.combineGroupDesc)) {
                return false;
            }
            String str2 = this.combineGroupPopupTitle;
            if (str2 == null ? combineGroupResponse.combineGroupPopupTitle != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, combineGroupResponse.combineGroupPopupTitle)) {
                return false;
            }
            String str3 = this.combineGroupPopupFooter;
            if (str3 == null ? combineGroupResponse.combineGroupPopupFooter != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, combineGroupResponse.combineGroupPopupFooter)) {
                return false;
            }
            String str4 = this.combineGroupButtonDesc;
            if (str4 == null ? combineGroupResponse.combineGroupButtonDesc != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str4, combineGroupResponse.combineGroupButtonDesc)) {
                return false;
            }
            String str5 = this.userCombineGroupButtonDesc;
            if (str5 == null ? combineGroupResponse.userCombineGroupButtonDesc != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str5, combineGroupResponse.userCombineGroupButtonDesc)) {
                return false;
            }
            CombineGroup combineGroup = this.showGroup;
            if (combineGroup == null ? combineGroupResponse.showGroup != null : !combineGroup.equals(combineGroupResponse.showGroup)) {
                return false;
            }
            CombineGroup combineGroup2 = this.userGroup;
            if (combineGroup2 == null ? combineGroupResponse.userGroup != null : !combineGroup2.equals(combineGroupResponse.userGroup)) {
                return false;
            }
            List<CombineGroup> list = this.combineGroupList;
            List<CombineGroup> list2 = combineGroupResponse.combineGroupList;
            if (list != null) {
                return list.equals(list2);
            }
            return list2 == null;
        }

        public int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            long j = this.groupTotal;
            int i8 = ((int) (j ^ (j >>> 32))) * 31;
            String str = this.combineGroupDesc;
            int i9 = 0;
            if (str != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            } else {
                i = 0;
            }
            int i10 = (i8 + i) * 31;
            String str2 = this.combineGroupPopupTitle;
            if (str2 != null) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
            } else {
                i2 = 0;
            }
            int i11 = (i10 + i2) * 31;
            String str3 = this.combineGroupPopupFooter;
            if (str3 != null) {
                i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
            } else {
                i3 = 0;
            }
            int i12 = (i11 + i3) * 31;
            String str4 = this.combineGroupButtonDesc;
            if (str4 != null) {
                i4 = com.xunmeng.pinduoduo.aop_defensor.l.i(str4);
            } else {
                i4 = 0;
            }
            int i13 = (i12 + i4) * 31;
            String str5 = this.userCombineGroupButtonDesc;
            if (str5 != null) {
                i5 = com.xunmeng.pinduoduo.aop_defensor.l.i(str5);
            } else {
                i5 = 0;
            }
            int i14 = (i13 + i5) * 31;
            CombineGroup combineGroup = this.showGroup;
            if (combineGroup != null) {
                i6 = combineGroup.hashCode();
            } else {
                i6 = 0;
            }
            int i15 = (i14 + i6) * 31;
            CombineGroup combineGroup2 = this.userGroup;
            if (combineGroup2 != null) {
                i7 = combineGroup2.hashCode();
            } else {
                i7 = 0;
            }
            int i16 = (i15 + i7) * 31;
            List<CombineGroup> list = this.combineGroupList;
            if (list != null) {
                i9 = list.hashCode();
            }
            return i16 + i9;
        }

        public void filter() {
            long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
            List<CombineGroup> list = this.combineGroupList;
            if (list != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    CombineGroup combineGroup = (CombineGroup) V.next();
                    if (combineGroup == null) {
                        V.remove();
                    } else if (!combineGroup.checkValid(c)) {
                        V.remove();
                    }
                }
            }
            CombineGroup combineGroup2 = this.showGroup;
            if (combineGroup2 != null && !combineGroup2.checkValid(c)) {
                this.showGroup = null;
            }
            CombineGroup combineGroup3 = this.userGroup;
            if (combineGroup3 != null && !combineGroup3.checkValid(c)) {
                this.userGroup = null;
            }
        }

        public int getMoveUpGroupModuleStyle() {
            if (!com.xunmeng.pinduoduo.goods.a.b.e()) {
                return 0;
            }
            return this.moveUpGroupModuleStyle;
        }

        public void setCombineGroupButtonDesc(String str) {
            this.combineGroupButtonDesc = str;
        }

        public void setCombineGroupDesc(String str) {
            this.combineGroupDesc = str;
        }

        public void setCombineGroupList(List<CombineGroup> list) {
            this.combineGroupList = list;
        }

        public void setCombineGroupPopupFooter(String str) {
            this.combineGroupPopupFooter = str;
        }

        public void setCombineGroupPopupTitle(String str) {
            this.combineGroupPopupTitle = str;
        }

        public void setGroupTotal(long j) {
            this.groupTotal = j;
        }

        public void setShowGroup(CombineGroup combineGroup) {
            this.showGroup = combineGroup;
        }

        public void setUserCombineGroupButtonDesc(String str) {
            this.userCombineGroupButtonDesc = str;
        }

        public void setUserGroup(CombineGroup combineGroup) {
            this.userGroup = combineGroup;
        }

        public com.xunmeng.pinduoduo.goods.entity.a getActivityGroupModule() {
            return this.activityGroupModule;
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getButtonDesc() {
            return this.combineGroupButtonDesc;
        }

        public String getCombineGroupButtonDesc() {
            return this.combineGroupButtonDesc;
        }

        public String getCombineGroupDesc() {
            return this.combineGroupDesc;
        }

        public List<CombineGroup> getCombineGroupList() {
            return this.combineGroupList;
        }

        public String getCombineGroupPopupFooter() {
            return this.combineGroupPopupFooter;
        }

        public String getCombineGroupPopupTitle() {
            return this.combineGroupPopupTitle;
        }

        public List<l> getCombineGroupRichDesc() {
            return this.combineGroupRichDesc;
        }

        public YellowBarGroup getFirstScreenGroup() {
            return this.firstScreenGroup;
        }

        public long getGroupTotal() {
            return this.groupTotal;
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getPopupFooter() {
            return this.combineGroupPopupFooter;
        }

        public List<l> getPopupRichTitle() {
            return this.combineGroupPopupRichTitle;
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getPopupTitle() {
            return this.combineGroupPopupTitle;
        }

        public YellowBarGroup getPulldownGroup() {
            return this.pulldownGroup;
        }

        public b getRotationCombineGroupDesc() {
            return this.rotationCombineGroupDesc;
        }

        public int getRotationMillSecond() {
            return this.rotationMillSecond;
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getSectionTitle() {
            return this.combineGroupDesc;
        }

        public CombineGroup getShowGroup() {
            return this.showGroup;
        }

        public CombineGroup getSkuRecGroup() {
            return this.skuRecGroup;
        }

        public List<l> getUpGroupModuleCombineGroupDesc() {
            return this.upGroupModuleCombineGroupDesc;
        }

        public String getUserCombineGroupButtonDesc() {
            return this.userCombineGroupButtonDesc;
        }

        public CombineGroup getUserGroup() {
            return this.userGroup;
        }

        public boolean isExpireTimeRed() {
            return this.isExpireTimeRed;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private interface DescProvider {
        String getButtonDesc();

        String getPopupFooter();

        String getPopupTitle();

        String getSectionTitle();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class HistoryGroupResponse implements DescProvider {
        @SerializedName("history_group_button_desc")
        private String historyGroupButtonDesc;
        @SerializedName("history_group_desc")
        private String historyGroupDesc;
        @SerializedName("history_group_list")
        private List<HistoryGroup> historyGroupList;
        @SerializedName("history_group_popup_footer")
        private String historyGroupPopupFooter;
        @SerializedName("history_group_popup_title")
        private String historyGroupPopupTitle;
        @SerializedName("history_member_count")
        private int historyMemberCount;
        @SerializedName("user_history_group")
        private HistoryGroup userHistoryGroup;
        @SerializedName("user_history_group_button_desc")
        private String userHistoryGroupButtonDesc;

        public boolean hasGroup() {
            List<HistoryGroup> list = this.historyGroupList;
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                return true;
            }
            return false;
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getButtonDesc() {
            return getHistoryGroupButtonDesc();
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getPopupFooter() {
            return getHistoryGroupPopupFooter();
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getPopupTitle() {
            return getHistoryGroupPopupTitle();
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getSectionTitle() {
            return getHistoryGroupDesc();
        }

        public void setHistoryGroupButtonDesc(String str) {
            this.historyGroupButtonDesc = str;
        }

        public void setHistoryGroupDesc(String str) {
            this.historyGroupDesc = str;
        }

        public void setHistoryGroupList(List<HistoryGroup> list) {
            this.historyGroupList = list;
        }

        public void setHistoryGroupPopupFooter(String str) {
            this.historyGroupPopupFooter = str;
        }

        public void setHistoryGroupPopupTitle(String str) {
            this.historyGroupPopupTitle = str;
        }

        public void setHistoryMemberCount(int i) {
            this.historyMemberCount = i;
        }

        public void setUserHistoryGroup(HistoryGroup historyGroup) {
            this.userHistoryGroup = historyGroup;
        }

        public void setUserHistoryGroupButtonDesc(String str) {
            this.userHistoryGroupButtonDesc = str;
        }

        public String getHistoryGroupButtonDesc() {
            return this.historyGroupButtonDesc;
        }

        public String getHistoryGroupDesc() {
            return this.historyGroupDesc;
        }

        public List<HistoryGroup> getHistoryGroupList() {
            return this.historyGroupList;
        }

        public String getHistoryGroupPopupFooter() {
            return this.historyGroupPopupFooter;
        }

        public String getHistoryGroupPopupTitle() {
            return this.historyGroupPopupTitle;
        }

        public int getHistoryMemberCount() {
            return this.historyMemberCount;
        }

        public HistoryGroup getUserHistoryGroup() {
            return this.userHistoryGroup;
        }

        public String getUserHistoryGroupButtonDesc() {
            return this.userHistoryGroupButtonDesc;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class HistoryVisitorResponse implements DescProvider {
        @SerializedName("history_visitor_button_desc")
        private String historyVisitorButtonDesc;
        @SerializedName("history_visitor_desc")
        private String historyVisitorDesc;
        @SerializedName("history_visitor_list")
        private List<MemberInfo> historyVisitorList;
        @SerializedName("history_visitor_popup_footer")
        private String historyVisitorPopupFooter;
        @SerializedName("history_visitor_popup_title")
        private String historyVisitorPopupTitle;
        @SerializedName("history_visitor_total")
        private int historyVisitorTotal;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HistoryVisitorResponse)) {
                return false;
            }
            HistoryVisitorResponse historyVisitorResponse = (HistoryVisitorResponse) obj;
            if (this.historyVisitorTotal != historyVisitorResponse.historyVisitorTotal) {
                return false;
            }
            List<MemberInfo> list = this.historyVisitorList;
            if (list == null ? historyVisitorResponse.historyVisitorList != null : !list.equals(historyVisitorResponse.historyVisitorList)) {
                return false;
            }
            String str = this.historyVisitorButtonDesc;
            if (str == null ? historyVisitorResponse.historyVisitorButtonDesc != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, historyVisitorResponse.historyVisitorButtonDesc)) {
                return false;
            }
            String str2 = this.historyVisitorPopupFooter;
            if (str2 == null ? historyVisitorResponse.historyVisitorPopupFooter != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, historyVisitorResponse.historyVisitorPopupFooter)) {
                return false;
            }
            String str3 = this.historyVisitorPopupTitle;
            if (str3 == null ? historyVisitorResponse.historyVisitorPopupTitle != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, historyVisitorResponse.historyVisitorPopupTitle)) {
                return false;
            }
            String str4 = this.historyVisitorDesc;
            String str5 = historyVisitorResponse.historyVisitorDesc;
            if (str4 != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.R(str4, str5);
            }
            return str5 == null;
        }

        public boolean hasMembers() {
            List<MemberInfo> list = this.historyVisitorList;
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            List<MemberInfo> list = this.historyVisitorList;
            int i5 = 0;
            if (list != null) {
                i = list.hashCode();
            } else {
                i = 0;
            }
            int i6 = ((i * 31) + this.historyVisitorTotal) * 31;
            String str = this.historyVisitorButtonDesc;
            if (str != null) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            } else {
                i2 = 0;
            }
            int i7 = (i6 + i2) * 31;
            String str2 = this.historyVisitorPopupFooter;
            if (str2 != null) {
                i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
            } else {
                i3 = 0;
            }
            int i8 = (i7 + i3) * 31;
            String str3 = this.historyVisitorPopupTitle;
            if (str3 != null) {
                i4 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
            } else {
                i4 = 0;
            }
            int i9 = (i8 + i4) * 31;
            String str4 = this.historyVisitorDesc;
            if (str4 != null) {
                i5 = com.xunmeng.pinduoduo.aop_defensor.l.i(str4);
            }
            return i9 + i5;
        }

        public String toString() {
            return "HistoryVisitorResponse{historyVisitorList=" + this.historyVisitorList + ", historyVisitorTotal=" + this.historyVisitorTotal + ", historyVisitorButtonDesc='" + this.historyVisitorButtonDesc + "', historyVisitorPopupFooter='" + this.historyVisitorPopupFooter + "', historyVisitorPopupTitle='" + this.historyVisitorPopupTitle + "', historyVisitorDesc='" + this.historyVisitorDesc + "'}";
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getButtonDesc() {
            return getHistoryVisitorButtonDesc();
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getPopupFooter() {
            return getHistoryVisitorPopupFooter();
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getPopupTitle() {
            return getHistoryVisitorPopupTitle();
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getSectionTitle() {
            return getHistoryVisitorDesc();
        }

        public void setHistoryVisitorButtonDesc(String str) {
            this.historyVisitorButtonDesc = str;
        }

        public void setHistoryVisitorDesc(String str) {
            this.historyVisitorDesc = str;
        }

        public void setHistoryVisitorList(List<MemberInfo> list) {
            this.historyVisitorList = list;
        }

        public void setHistoryVisitorPopupFooter(String str) {
            this.historyVisitorPopupFooter = str;
        }

        public void setHistoryVisitorPopupTitle(String str) {
            this.historyVisitorPopupTitle = str;
        }

        public void setHistoryVisitorTotal(int i) {
            this.historyVisitorTotal = i;
        }

        public String getHistoryVisitorButtonDesc() {
            return this.historyVisitorButtonDesc;
        }

        public String getHistoryVisitorDesc() {
            return this.historyVisitorDesc;
        }

        public List<MemberInfo> getHistoryVisitorList() {
            return this.historyVisitorList;
        }

        public String getHistoryVisitorPopupFooter() {
            return this.historyVisitorPopupFooter;
        }

        public String getHistoryVisitorPopupTitle() {
            return this.historyVisitorPopupTitle;
        }

        public int getHistoryVisitorTotal() {
            return this.historyVisitorTotal;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class LocalGroupResponse implements ISelfParser, DescProvider {
        @SerializedName("local_group_button_desc")
        private String localGroupButtonDesc;
        @SerializedName("local_group_desc")
        private String localGroupDesc;
        @SerializedName("local_group_list")
        private List<LocalGroup> localGroupList;
        @SerializedName("local_group_popup_footer")
        private String localGroupPopupFooter;
        @SerializedName("local_group_popup_title")
        private String localGroupPopupTitle;
        @SerializedName("local_group_total")
        private int localGroupTotal;
        @SerializedName("show_group")
        private LocalGroup showGroup;
        @SerializedName("user_group")
        private LocalGroup userGroup;
        @SerializedName("user_local_group_button_desc")
        private String userLocalGroupButtonDesc;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LocalGroupResponse)) {
                return false;
            }
            LocalGroupResponse localGroupResponse = (LocalGroupResponse) obj;
            if (this.localGroupTotal != localGroupResponse.localGroupTotal) {
                return false;
            }
            List<LocalGroup> list = this.localGroupList;
            if (list == null ? localGroupResponse.localGroupList != null : !list.equals(localGroupResponse.localGroupList)) {
                return false;
            }
            LocalGroup localGroup = this.userGroup;
            if (localGroup == null ? localGroupResponse.userGroup != null : !localGroup.equals(localGroupResponse.userGroup)) {
                return false;
            }
            LocalGroup localGroup2 = this.showGroup;
            if (localGroup2 == null ? localGroupResponse.showGroup != null : !localGroup2.equals(localGroupResponse.showGroup)) {
                return false;
            }
            String str = this.localGroupButtonDesc;
            if (str == null ? localGroupResponse.localGroupButtonDesc != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, localGroupResponse.localGroupButtonDesc)) {
                return false;
            }
            String str2 = this.localGroupPopupFooter;
            if (str2 == null ? localGroupResponse.localGroupPopupFooter != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str2, localGroupResponse.localGroupPopupFooter)) {
                return false;
            }
            String str3 = this.localGroupPopupTitle;
            if (str3 == null ? localGroupResponse.localGroupPopupTitle != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str3, localGroupResponse.localGroupPopupTitle)) {
                return false;
            }
            String str4 = this.localGroupDesc;
            if (str4 == null ? localGroupResponse.localGroupDesc != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str4, localGroupResponse.localGroupDesc)) {
                return false;
            }
            String str5 = this.userLocalGroupButtonDesc;
            String str6 = localGroupResponse.userLocalGroupButtonDesc;
            if (str5 != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.R(str5, str6);
            }
            return str6 == null;
        }

        public int hashCode() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8 = this.localGroupTotal * 31;
            List<LocalGroup> list = this.localGroupList;
            int i9 = 0;
            if (list != null) {
                i = list.hashCode();
            } else {
                i = 0;
            }
            int i10 = (i8 + i) * 31;
            LocalGroup localGroup = this.userGroup;
            if (localGroup != null) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.q(localGroup);
            } else {
                i2 = 0;
            }
            int i11 = (i10 + i2) * 31;
            LocalGroup localGroup2 = this.showGroup;
            if (localGroup2 != null) {
                i3 = com.xunmeng.pinduoduo.aop_defensor.l.q(localGroup2);
            } else {
                i3 = 0;
            }
            int i12 = (i11 + i3) * 31;
            String str = this.localGroupButtonDesc;
            if (str != null) {
                i4 = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            } else {
                i4 = 0;
            }
            int i13 = (i12 + i4) * 31;
            String str2 = this.localGroupPopupFooter;
            if (str2 != null) {
                i5 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
            } else {
                i5 = 0;
            }
            int i14 = (i13 + i5) * 31;
            String str3 = this.localGroupPopupTitle;
            if (str3 != null) {
                i6 = com.xunmeng.pinduoduo.aop_defensor.l.i(str3);
            } else {
                i6 = 0;
            }
            int i15 = (i14 + i6) * 31;
            String str4 = this.localGroupDesc;
            if (str4 != null) {
                i7 = com.xunmeng.pinduoduo.aop_defensor.l.i(str4);
            } else {
                i7 = 0;
            }
            int i16 = (i15 + i7) * 31;
            String str5 = this.userLocalGroupButtonDesc;
            if (str5 != null) {
                i9 = com.xunmeng.pinduoduo.aop_defensor.l.i(str5);
            }
            return i16 + i9;
        }

        public String toString() {
            return "LocalGroupResponse{localGroupTotal=" + this.localGroupTotal + ", localGroupList=" + this.localGroupList + ", userGroup=" + this.userGroup + ", showGroup=" + this.showGroup + ", localGroupButtonDesc='" + this.localGroupButtonDesc + "', localGroupPopupFooter='" + this.localGroupPopupFooter + "', localGroupPopupTitle='" + this.localGroupPopupTitle + "', localGroupDesc='" + this.localGroupDesc + "', userLocalGroupButtonDesc='" + this.userLocalGroupButtonDesc + "'}";
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getButtonDesc() {
            return getLocalGroupButtonDesc();
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getPopupFooter() {
            return getLocalGroupPopupFooter();
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getPopupTitle() {
            return getLocalGroupPopupTitle();
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.LeibnizResponse.DescProvider
        public String getSectionTitle() {
            return getLocalGroupDesc();
        }

        @Override // com.xunmeng.pinduoduo.goods.entity.ISelfParser
        public void onParse() {
            long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
            List<LocalGroup> list = this.localGroupList;
            if (list != null) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V.hasNext()) {
                    LocalGroup localGroup = (LocalGroup) V.next();
                    if (localGroup == null) {
                        V.remove();
                    } else if (!localGroup.checkValid(c)) {
                        V.remove();
                    }
                }
            }
            LocalGroup localGroup2 = this.showGroup;
            if (localGroup2 != null && !localGroup2.checkValid(c)) {
                this.showGroup = null;
            }
            LocalGroup localGroup3 = this.userGroup;
            if (localGroup3 != null && !localGroup3.checkValid(c)) {
                this.userGroup = null;
            }
        }

        public void setLocalGroupButtonDesc(String str) {
            this.localGroupButtonDesc = str;
        }

        public void setLocalGroupDesc(String str) {
            this.localGroupDesc = str;
        }

        public void setLocalGroupList(List<LocalGroup> list) {
            this.localGroupList = list;
        }

        public void setLocalGroupPopupFooter(String str) {
            this.localGroupPopupFooter = str;
        }

        public void setLocalGroupPopupTitle(String str) {
            this.localGroupPopupTitle = str;
        }

        public void setLocalGroupTotal(int i) {
            this.localGroupTotal = i;
        }

        public void setShowGroup(LocalGroup localGroup) {
            this.showGroup = localGroup;
        }

        public void setUserGroup(LocalGroup localGroup) {
            this.userGroup = localGroup;
        }

        public void setUserLocalGroupButtonDesc(String str) {
            this.userLocalGroupButtonDesc = str;
        }

        public String getLocalGroupButtonDesc() {
            return this.localGroupButtonDesc;
        }

        public String getLocalGroupDesc() {
            return this.localGroupDesc;
        }

        public List<LocalGroup> getLocalGroupList() {
            return this.localGroupList;
        }

        public String getLocalGroupPopupFooter() {
            return this.localGroupPopupFooter;
        }

        public String getLocalGroupPopupTitle() {
            return this.localGroupPopupTitle;
        }

        public int getLocalGroupTotal() {
            return this.localGroupTotal;
        }

        public LocalGroup getShowGroup() {
            return this.showGroup;
        }

        public LocalGroup getUserGroup() {
            return this.userGroup;
        }

        public String getUserLocalGroupButtonDesc() {
            return this.userLocalGroupButtonDesc;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LeibnizResponse)) {
            return false;
        }
        LeibnizResponse leibnizResponse = (LeibnizResponse) obj;
        String str = this.goodsId;
        if (str == null ? leibnizResponse.goodsId != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, leibnizResponse.goodsId)) {
            return false;
        }
        LocalGroupResponse localGroupResponse = this.localGroup;
        if (localGroupResponse == null ? leibnizResponse.localGroup != null : !localGroupResponse.equals(leibnizResponse.localGroup)) {
            return false;
        }
        HistoryGroupResponse historyGroupResponse = this.historyGroup;
        HistoryGroupResponse historyGroupResponse2 = leibnizResponse.historyGroup;
        if (historyGroupResponse != null) {
            return historyGroupResponse.equals(historyGroupResponse2);
        }
        return historyGroupResponse2 == null;
    }

    public String getDesc(int i, byte b2) {
        DescProvider descProvider;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    descProvider = null;
                } else {
                    descProvider = this.historyVisitor;
                }
            } else {
                descProvider = this.historyGroup;
            }
        } else {
            descProvider = this.localGroup;
        }
        if (descProvider == null) {
            return null;
        }
        if (b2 != 1) {
            if (b2 != 2) {
                if (b2 != 3) {
                    if (b2 != 4) {
                        return null;
                    }
                    return descProvider.getButtonDesc();
                }
                return descProvider.getPopupFooter();
            }
            return descProvider.getPopupTitle();
        }
        return descProvider.getSectionTitle();
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.goodsId;
        int i3 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i4 = i * 31;
        LocalGroupResponse localGroupResponse = this.localGroup;
        if (localGroupResponse != null) {
            i2 = localGroupResponse.hashCode();
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        HistoryGroupResponse historyGroupResponse = this.historyGroup;
        if (historyGroupResponse != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.q(historyGroupResponse);
        }
        return i5 + i3;
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.ISelfParser
    public void onParse() {
        LocalGroupResponse localGroupResponse = this.localGroup;
        if (localGroupResponse != null) {
            localGroupResponse.onParse();
        }
    }

    public String toString() {
        return "LeibnizResponse{goodsId='" + this.goodsId + "', localGroup=" + this.localGroup + ", historyGroup=" + this.historyGroup + '}';
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("title")
        private List<l> e;
        @SerializedName("benefit_type")
        private int f;
        private boolean g = false;

        public void b(boolean z) {
            this.g = z;
        }

        public boolean a() {
            return this.g;
        }

        public int c() {
            return this.f;
        }

        public List<l> d() {
            return this.e;
        }
    }

    public void setCombineGroup(CombineGroupResponse combineGroupResponse) {
        this.combineGroup = combineGroupResponse;
    }

    public void setGoodsId(String str) {
        this.goodsId = str;
    }

    public void setHistoryGroup(HistoryGroupResponse historyGroupResponse) {
        this.historyGroup = historyGroupResponse;
    }

    public void setHistoryVisitor(HistoryVisitorResponse historyVisitorResponse) {
        this.historyVisitor = historyVisitorResponse;
    }

    public void setLocalGroup(LocalGroupResponse localGroupResponse) {
        this.localGroup = localGroupResponse;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName("rich_desc_vos")
        private List<a> c;
        @SerializedName("default_rich_desc_vos")
        private List<a> d;

        public List<a> a() {
            return this.c;
        }

        public List<a> b() {
            return this.d;
        }
    }

    public CombineGroupResponse getCombineGroup() {
        return this.combineGroup;
    }

    public String getGoodsId() {
        return this.goodsId;
    }

    public HistoryGroupResponse getHistoryGroup() {
        return this.historyGroup;
    }

    public HistoryVisitorResponse getHistoryVisitor() {
        return this.historyVisitor;
    }

    public LocalGroupResponse getLocalGroup() {
        return this.localGroup;
    }
}
