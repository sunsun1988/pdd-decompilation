package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class PromotionSimplifyCell {
    @SerializedName("cell_detail_list")
    private List<CellList> cellLists;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class CellList {
        @SerializedName("background_color")
        private String backgroundColor;
        @SerializedName("cell_tag_type")
        private String cellType;
        @SerializedName("copy_writing")
        private String copyWriting;
        @SerializedName("copy_writing_color")
        private String copyWritingColor;
        @SerializedName("end_time")
        private long endTime;
        @SerializedName("expired_tips_copy_writing")
        private String expiredTipsCopyWriting;
        @SerializedName("frame_color")
        private String frameColor;
        @SerializedName("icon_url")
        private String iconUrl;
        @SerializedName("show_expired_tips")
        private boolean showExpiredTips;
        @SerializedName("show_tips")
        private boolean showTips;
        @SerializedName("style_type")
        private int styleType;
        @SerializedName("tips_copy_writing")
        private String tipsCopyWriting;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CellList)) {
                return false;
            }
            CellList cellList = (CellList) obj;
            if (this.endTime != cellList.endTime) {
                return false;
            }
            String str = this.copyWriting;
            if (str == null ? cellList.copyWriting != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, cellList.copyWriting)) {
                return false;
            }
            String str2 = this.cellType;
            String str3 = cellList.cellType;
            if (str2 != null) {
                return com.xunmeng.pinduoduo.aop_defensor.l.R(str2, str3);
            }
            return str3 == null;
        }

        public long getEndTimeMillis() {
            return this.endTime * 1000;
        }

        public int hashCode() {
            int i;
            String str = this.copyWriting;
            int i2 = 0;
            if (str != null) {
                i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            } else {
                i = 0;
            }
            int i3 = i * 31;
            String str2 = this.cellType;
            if (str2 != null) {
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
            }
            long j = this.endTime;
            return ((i3 + i2) * 31) + ((int) (j ^ (j >>> 32)));
        }

        public boolean isTwoPartStyleType() {
            if (this.styleType == 1) {
                return true;
            }
            return false;
        }

        public String toString() {
            return "CellList{copyWriting='" + this.copyWriting + "', cellType='" + this.cellType + "', endTime=" + this.endTime + '}';
        }

        public boolean enableShowExpiredTips() {
            return this.showExpiredTips;
        }

        public boolean enableShowTips() {
            return this.showTips;
        }

        public String getBackgroundColor() {
            return this.backgroundColor;
        }

        public String getCellType() {
            return this.cellType;
        }

        public String getCopyWriting() {
            return this.copyWriting;
        }

        public String getCopyWritingColor() {
            return this.copyWritingColor;
        }

        public long getEndTime() {
            return this.endTime;
        }

        public String getExpiredTipsCopyWriting() {
            return this.expiredTipsCopyWriting;
        }

        public String getFrameColor() {
            return this.frameColor;
        }

        public String getIconUrl() {
            return this.iconUrl;
        }

        public String getTipsCopyWriting() {
            return this.tipsCopyWriting;
        }
    }

    public void setCellLists(List<CellList> list) {
        this.cellLists = list;
    }

    public List<CellList> getCellLists() {
        return this.cellLists;
    }
}
