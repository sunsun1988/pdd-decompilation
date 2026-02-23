package com.xunmeng.pinduoduo.timeline.extension.badge.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class SmallCircleInfo {
    @SerializedName("font_color")
    public String actionFontColor;
    @SerializedName("avatars")
    public List<SmallUser> avatars;
    @SerializedName("cache_render")
    public boolean cacheRender;
    @SerializedName("desc")
    public String desc;
    @SerializedName("desc_left_extra_icon_height")
    public int descLeftExtraIconHeight;
    @SerializedName("desc_left_extra_icon_width")
    public int descLeftExtraIconWidth;
    @SerializedName("desc_right_extra_icon_height")
    public int descRightExtraIconHeight;
    @SerializedName("desc_right_extra_icon_width")
    public int descRightExtraIconWidth;
    @SerializedName("dot_visible")
    public boolean dotVisible;
    @SerializedName("entrance")
    public Entrance entrance;
    @SerializedName("force_hide_entrance")
    public boolean forceHideEntrance;
    @SerializedName("desc_left_extra_icon")
    public String leftExtraIcon;
    @SerializedName("desc_right_extra_icon")
    public String rightExtraIcon;
    @SerializedName("route_url")
    public String routeUrl;
    @SerializedName("type")
    public int smallType;
    @SerializedName("title")
    public String title;
    @SerializedName("track_info")
    public Map<String, JsonElement> trackInfo;
    @SerializedName("track_map")
    public Map<String, JsonElement> trackMap;
    @SerializedName("transfer_data_impl_disable")
    public boolean transferDataImplDisable;
    @SerializedName("unread_interaction_count")
    public String unReadCount;
    @SerializedName("unread_friend_application_count")
    public String unreadApplicationCount;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmallCircleInfo smallCircleInfo = (SmallCircleInfo) obj;
        String str = this.title;
        if (str == null ? smallCircleInfo.title != null : !l.R(str, smallCircleInfo.title)) {
            return false;
        }
        if (this.smallType != smallCircleInfo.smallType) {
            return false;
        }
        String str2 = this.unReadCount;
        if (str2 == null ? smallCircleInfo.unReadCount != null : !l.R(str2, smallCircleInfo.unReadCount)) {
            return false;
        }
        String str3 = this.unreadApplicationCount;
        if (str3 == null ? smallCircleInfo.unreadApplicationCount != null : !l.R(str3, smallCircleInfo.unreadApplicationCount)) {
            return false;
        }
        String str4 = this.desc;
        if (str4 == null ? smallCircleInfo.desc != null : !l.R(str4, smallCircleInfo.desc)) {
            return false;
        }
        String str5 = this.actionFontColor;
        if (str5 == null ? smallCircleInfo.actionFontColor != null : !l.R(str5, smallCircleInfo.actionFontColor)) {
            return false;
        }
        String str6 = this.routeUrl;
        if (str6 == null ? smallCircleInfo.routeUrl != null : !l.R(str6, smallCircleInfo.routeUrl)) {
            return false;
        }
        if (this.dotVisible != smallCircleInfo.dotVisible) {
            return false;
        }
        String str7 = this.leftExtraIcon;
        if (str7 == null ? smallCircleInfo.leftExtraIcon != null : !l.R(str7, smallCircleInfo.leftExtraIcon)) {
            return false;
        }
        String str8 = this.rightExtraIcon;
        if (str8 == null ? smallCircleInfo.rightExtraIcon != null : !l.R(str8, smallCircleInfo.rightExtraIcon)) {
            return false;
        }
        List<SmallUser> list = this.avatars;
        if (list == null ? smallCircleInfo.avatars != null : !list.equals(smallCircleInfo.avatars)) {
            return false;
        }
        Map<String, JsonElement> map = this.trackMap;
        Map<String, JsonElement> map2 = smallCircleInfo.trackMap;
        if (map != null) {
            return map.equals(map2);
        }
        return map2 == null;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        String str = this.title;
        int i11 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i12 = ((i * 31) + this.smallType) * 31;
        String str2 = this.unReadCount;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i13 = (i12 + i2) * 31;
        String str3 = this.unreadApplicationCount;
        if (str3 != null) {
            i3 = l.i(str3);
        } else {
            i3 = 0;
        }
        int i14 = (i13 + i3) * 31;
        String str4 = this.desc;
        if (str4 != null) {
            i4 = l.i(str4);
        } else {
            i4 = 0;
        }
        int i15 = (i14 + i4) * 31;
        String str5 = this.actionFontColor;
        if (str5 != null) {
            i5 = l.i(str5);
        } else {
            i5 = 0;
        }
        int i16 = (i15 + i5) * 31;
        String str6 = this.routeUrl;
        if (str6 != null) {
            i6 = l.i(str6);
        } else {
            i6 = 0;
        }
        int i17 = (i16 + i6) * 31;
        String str7 = this.leftExtraIcon;
        if (str7 != null) {
            i7 = l.i(str7);
        } else {
            i7 = 0;
        }
        int i18 = (i17 + i7) * 31;
        String str8 = this.rightExtraIcon;
        if (str8 != null) {
            i8 = l.i(str8);
        } else {
            i8 = 0;
        }
        int i19 = (i18 + i8) * 31;
        List<SmallUser> list = this.avatars;
        if (list != null) {
            i9 = list.hashCode();
        } else {
            i9 = 0;
        }
        int i20 = (i19 + i9) * 31;
        Entrance entrance = this.entrance;
        if (entrance != null) {
            i10 = entrance.hashCode();
        } else {
            i10 = 0;
        }
        int i21 = (i20 + i10) * 31;
        Map<String, JsonElement> map = this.trackMap;
        if (map != null) {
            i11 = map.hashCode();
        }
        return i21 + i11;
    }

    public String toString() {
        return "SmallCircleInfo{smallType=" + this.smallType + ", title='" + this.title + "', unReadCount='" + this.unReadCount + "', unreadApplicationCount='" + this.unreadApplicationCount + "', actionFontColor='" + this.actionFontColor + "', desc='" + this.desc + "', routeUrl='" + this.routeUrl + "', dotVisible=" + this.dotVisible + ", leftExtraIcon='" + this.leftExtraIcon + "', rightExtraIcon='" + this.rightExtraIcon + "', avatars='" + this.avatars + "'}";
    }
}
