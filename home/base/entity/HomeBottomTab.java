package com.xunmeng.pinduoduo.home.base.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.util.j$$ExternalSynthetic0;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.r;
import com.xunmeng.pinduoduo.home.base.util.e;
import com.xunmeng.pinduoduo.home.base.util.k;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class HomeBottomTab implements Parcelable {
    public static final Parcelable.Creator<HomeBottomTab> CREATOR = new Parcelable.Creator<HomeBottomTab>() { // from class: com.xunmeng.pinduoduo.home.base.entity.HomeBottomTab.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public HomeBottomTab createFromParcel(Parcel parcel) {
            return new HomeBottomTab(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public HomeBottomTab[] newArray(int i) {
            return new HomeBottomTab[i];
        }
    };
    public static final int GROUP_CHAT = 3;
    public static final int GROUP_FAVORITE = 7;
    public static final int GROUP_HOME = 0;
    public static final int GROUP_LIVE = 9;
    public static final int GROUP_PERSOANL = 4;
    public static final int GROUP_RECOMMEND = 1;
    public static final int GROUP_SEARCH = 5;
    public static final int GROUP_TRANSAC = 10;
    private static final String PREF_KEY_PREFIX = "long_home_bottom_tab_";
    public static final int STYLE_ICON = 1;
    public static final int STYLE_NORMAL = 0;
    private Map<String, String> _extMap;
    private ForwardProps _forwardProps;
    private Map<String, String> _urlParams;
    private transient int badge_el_sn;
    private transient Boolean clickedToday;
    public long end_time;
    public JsonObject ext;
    public String gif_image;
    public String gif_image_selected;
    public int group;
    public String image;
    public String image_selected;
    public String link;
    public long start_time;
    public int style;
    public int switch_mode;
    public String title;
    @SerializedName("track_info")
    public JsonObject trackInfo;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HomeBottomTab homeBottomTab = (HomeBottomTab) obj;
        if (this.group != homeBottomTab.group || this.switch_mode != homeBottomTab.switch_mode || this.start_time != homeBottomTab.start_time || this.end_time != homeBottomTab.end_time || this.style != homeBottomTab.style) {
            return false;
        }
        String str = this.title;
        if (str == null ? homeBottomTab.title != null : !l.R(str, homeBottomTab.title)) {
            return false;
        }
        String str2 = this.image;
        if (str2 == null ? homeBottomTab.image != null : !l.R(str2, homeBottomTab.image)) {
            return false;
        }
        String str3 = this.image_selected;
        if (str3 == null ? homeBottomTab.image_selected != null : !l.R(str3, homeBottomTab.image_selected)) {
            return false;
        }
        String str4 = this.gif_image;
        if (str4 == null ? homeBottomTab.gif_image != null : !l.R(str4, homeBottomTab.gif_image)) {
            return false;
        }
        String str5 = this.gif_image_selected;
        if (str5 == null ? homeBottomTab.gif_image_selected != null : !l.R(str5, homeBottomTab.gif_image_selected)) {
            return false;
        }
        String str6 = this.link;
        if (str6 == null ? homeBottomTab.link != null : !l.R(str6, homeBottomTab.link)) {
            return false;
        }
        if (!j$$ExternalSynthetic0.m0(this.trackInfo, homeBottomTab.trackInfo)) {
            return false;
        }
        JsonObject jsonObject = this.ext;
        JsonObject jsonObject2 = homeBottomTab.ext;
        if (jsonObject != null) {
            return jsonObject.equals(jsonObject2);
        }
        return jsonObject2 == null;
    }

    private int getDefaultBadgeElSN() {
        int i = this.group;
        if (i != 0) {
            if (i != 7) {
                if (i != 9) {
                    if (i != 3) {
                        if (i != 4) {
                            return -1;
                        }
                        return 2163298;
                    }
                    return 2163188;
                }
                return 3660493;
            }
            return 2163299;
        }
        return 2163187;
    }

    private boolean isClickedToday() {
        if (this.clickedToday == null) {
            this.clickedToday = Boolean.valueOf(DateUtil.isSameDay(k.a().getLong(PREF_KEY_PREFIX + this.group, 0L) * 1000, System.currentTimeMillis()));
        }
        return p.g(this.clickedToday);
    }

    public int getBadgeElSN() {
        int i = this.badge_el_sn;
        if (i > 0) {
            return i;
        }
        JsonObject jsonObject = this.ext;
        if (jsonObject == null) {
            return -1;
        }
        int e = com.xunmeng.pinduoduo.basekit.util.l.e(jsonObject.get("badge_el_sn"));
        this.badge_el_sn = e;
        if (e <= 0) {
            this.badge_el_sn = getDefaultBadgeElSN();
        }
        return this.badge_el_sn;
    }

    public Map<String, String> getExtMap() {
        if (this._extMap == null && this.ext != null) {
            this._extMap = new HashMap();
            for (Map.Entry<String, JsonElement> entry : this.ext.entrySet()) {
                String key = entry.getKey();
                JsonElement value = entry.getValue();
                if (key != null && value != null && value.isJsonPrimitive()) {
                    try {
                        this._extMap.put(key, value.getAsString());
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return this._extMap;
    }

    public ForwardProps getForwardProps() {
        if (this._forwardProps == null) {
            this._forwardProps = RouterService.getInstance().url2ForwardProps(this.link);
        }
        return this._forwardProps;
    }

    public Map<String, String> getUrlParams() {
        if (this._urlParams == null) {
            this._urlParams = r.b(this.link);
        }
        return this._urlParams;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        String str = this.title;
        int i8 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i9 = ((i * 31) + this.group) * 31;
        String str2 = this.image;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i10 = (i9 + i2) * 31;
        String str3 = this.image_selected;
        if (str3 != null) {
            i3 = l.i(str3);
        } else {
            i3 = 0;
        }
        int i11 = (i10 + i3) * 31;
        String str4 = this.gif_image;
        if (str4 != null) {
            i4 = l.i(str4);
        } else {
            i4 = 0;
        }
        int i12 = (i11 + i4) * 31;
        String str5 = this.gif_image_selected;
        if (str5 != null) {
            i5 = l.i(str5);
        } else {
            i5 = 0;
        }
        int i13 = (((i12 + i5) * 31) + this.switch_mode) * 31;
        String str6 = this.link;
        if (str6 != null) {
            i6 = l.i(str6);
        } else {
            i6 = 0;
        }
        long j = this.start_time;
        long j2 = this.end_time;
        int i14 = (((((i13 + i6) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        JsonObject jsonObject = this.ext;
        if (jsonObject != null) {
            i7 = jsonObject.hashCode();
        } else {
            i7 = 0;
        }
        int i15 = (i14 + i7) * 31;
        JsonObject jsonObject2 = this.trackInfo;
        if (jsonObject2 != null) {
            i8 = jsonObject2.hashCode();
        }
        return ((i15 + i8) * 31) + this.style;
    }

    public void markClickTime() {
        k.a().putLong(PREF_KEY_PREFIX + this.group, System.currentTimeMillis() / 1000).apply();
        this.clickedToday = true;
    }

    public boolean shouldShowGifImage() {
        if (TextUtils.isEmpty(this.gif_image)) {
            return false;
        }
        if (isClickedToday() && this.switch_mode != 1) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeInt(this.group);
        parcel.writeString(this.image);
        parcel.writeString(this.image_selected);
        parcel.writeString(this.gif_image);
        parcel.writeString(this.gif_image_selected);
        parcel.writeString(this.link);
        parcel.writeLong(this.start_time);
        parcel.writeLong(this.end_time);
        JsonObject jsonObject = this.ext;
        if (jsonObject != null) {
            parcel.writeString(jsonObject.toString());
        } else {
            parcel.writeString(null);
        }
        JsonObject jsonObject2 = this.trackInfo;
        if (jsonObject2 != null) {
            parcel.writeString(jsonObject2.toString());
        } else {
            parcel.writeString(null);
        }
        parcel.writeInt(this.style);
        parcel.writeInt(this.switch_mode);
    }

    public HomeBottomTab() {
        this.switch_mode = 0;
        this.style = 0;
        this.badge_el_sn = -1;
    }

    protected HomeBottomTab(Parcel parcel) {
        this.switch_mode = 0;
        this.style = 0;
        this.badge_el_sn = -1;
        this.title = parcel.readString();
        this.group = parcel.readInt();
        this.image = parcel.readString();
        this.image_selected = parcel.readString();
        this.gif_image = parcel.readString();
        this.gif_image_selected = parcel.readString();
        this.link = parcel.readString();
        this.start_time = parcel.readLong();
        this.end_time = parcel.readLong();
        String readString = parcel.readString();
        if (!TextUtils.isEmpty(readString)) {
            try {
                this.ext = e.d().a(readString).getAsJsonObject();
            } catch (Exception unused) {
            }
        }
        String readString2 = parcel.readString();
        if (!TextUtils.isEmpty(readString2)) {
            try {
                this.trackInfo = e.d().a(readString2).getAsJsonObject();
            } catch (Exception unused2) {
            }
        }
        this.style = parcel.readInt();
        this.switch_mode = parcel.readInt();
    }

    public String getPageElSN() {
        Map<String, String> extMap = getExtMap();
        if (extMap != null && extMap.containsKey("page_el_sn")) {
            return (String) l.h(extMap, "page_el_sn");
        }
        return com.pushsdk.a.d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
