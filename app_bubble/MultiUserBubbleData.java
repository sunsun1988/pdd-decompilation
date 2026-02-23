package com.xunmeng.pinduoduo.app_bubble;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class MultiUserBubbleData implements r, u {
    private boolean click;
    private String content;
    @SerializedName("end_time")
    private long endTime = Long.MAX_VALUE;
    private boolean expo;
    private boolean fixed;
    @SerializedName("goods_id")
    private String goodsId;
    @SerializedName("img_url")
    private List<String> imgUrlList;
    private JsonElement log;
    private int type;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MultiUserBubbleData multiUserBubbleData = (MultiUserBubbleData) obj;
        if (this.type != multiUserBubbleData.type || this.fixed != multiUserBubbleData.fixed || this.goodsId != multiUserBubbleData.goodsId || this.expo != multiUserBubbleData.expo || this.click != multiUserBubbleData.click || this.endTime != multiUserBubbleData.endTime) {
            return false;
        }
        String str = this.content;
        if (str == null ? multiUserBubbleData.content != null : !com.xunmeng.pinduoduo.aop_defensor.l.R(str, multiUserBubbleData.content)) {
            return false;
        }
        List<String> list = this.imgUrlList;
        if (list == null ? multiUserBubbleData.imgUrlList != null : !list.equals(multiUserBubbleData.imgUrlList)) {
            return false;
        }
        JsonElement jsonElement = this.log;
        JsonElement jsonElement2 = multiUserBubbleData.log;
        if (jsonElement != null) {
            return jsonElement.equals(jsonElement2);
        }
        return jsonElement2 == null;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = this.type * 31;
        String str = this.content;
        int i5 = 0;
        if (str != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
        } else {
            i = 0;
        }
        int i6 = (i4 + i) * 31;
        List<String> list = this.imgUrlList;
        if (list != null) {
            i2 = list.hashCode();
        } else {
            i2 = 0;
        }
        int i7 = (((i6 + i2) * 31) + (this.fixed ? 1 : 0)) * 31;
        String str2 = this.goodsId;
        if (str2 != null) {
            i3 = com.xunmeng.pinduoduo.aop_defensor.l.i(str2);
        } else {
            i3 = 0;
        }
        int i8 = (((((i7 + i3) * 31) + (this.expo ? 1 : 0)) * 31) + (this.click ? 1 : 0)) * 31;
        JsonElement jsonElement = this.log;
        if (jsonElement != null) {
            i5 = com.xunmeng.pinduoduo.aop_defensor.l.q(jsonElement);
        }
        long j = this.endTime;
        return ((i8 + i5) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        return "MultiUserBubbleData{type=" + this.type + ", content='" + this.content + "', imgUrlList=" + this.imgUrlList + ", fixed=" + this.fixed + ", goodsId=" + this.goodsId + ", expo=" + this.expo + ", click=" + this.click + ", log=" + this.log + ", end_time=" + this.endTime + '}';
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public int getBubbleType() {
        return this.type;
    }

    public String getContent() {
        return this.content;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public long getEndTime() {
        return this.endTime;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.r, com.xunmeng.pinduoduo.app_bubble.u
    public String getGoodsId() {
        return this.goodsId;
    }

    public String getImageUrl() {
        return null;
    }

    public List<String> getImgUrlList() {
        return this.imgUrlList;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public String getLinkUrl() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public JsonElement getStatData() {
        return this.log;
    }

    public int getType() {
        return this.type;
    }

    public boolean isFixed() {
        return this.fixed;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public boolean shouldStatClick() {
        return this.click;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.u
    public boolean shouldStatExposure() {
        return this.expo;
    }
}
