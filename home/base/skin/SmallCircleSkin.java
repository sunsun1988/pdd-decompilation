package com.xunmeng.pinduoduo.home.base.skin;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.home.base.util.k;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SmallCircleSkin implements Parcelable {
    public static final Parcelable.Creator<SmallCircleSkin> CREATOR = new Parcelable.Creator<SmallCircleSkin>() { // from class: com.xunmeng.pinduoduo.home.base.skin.SmallCircleSkin.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public SmallCircleSkin createFromParcel(Parcel parcel) {
            return new SmallCircleSkin(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public SmallCircleSkin[] newArray(int i) {
            return new SmallCircleSkin[i];
        }
    };
    private static final String PREF_KEY_SMALL_CIRCLE_CLICK_TIME = "long_home_small_circle_clicked_time";
    @SerializedName("arrow_image")
    public String arrowImage;
    @SerializedName("avatar_outline_color")
    public String avatarOutlineColor;
    @SerializedName("bg_image")
    public String bgImage;
    @SerializedName("bottom_separator_color")
    private String bottomSeparatorColor;
    @SerializedName("bubble_bg_color")
    public String bubbleBgColor;
    @SerializedName("bubble_font_color")
    public String bubbleFontColor;
    @SerializedName("cell_height")
    private int cellHeight;
    @SerializedName("click_bg_image")
    private String clickBgImage;
    @SerializedName("highlight_bg_image")
    public String highlightBgImage;
    @SerializedName("icon_image")
    public String iconImage;
    @SerializedName("second_icon_image")
    public String iconImageClicked;
    private transient boolean isClicked;
    @SerializedName("margin_bottom")
    private int marginBottom;
    @SerializedName("margin_left")
    public int marginLeft;
    @SerializedName("margin_right")
    public int marginRight;
    @SerializedName("margin_top")
    public int marginTop;
    @SerializedName("normal_bg_image")
    private String normalBgImage;
    @SerializedName("separator_color")
    public String separatorColor;
    @SerializedName("separator_visible")
    public boolean separatorVisible;
    @SerializedName("tip_font_color")
    public String tipIconColor;
    @SerializedName("title_font_color")
    public String titleFontColor;
    @SerializedName("top_separator_color")
    public String topSeparatorColor;

    private boolean todayClicked() {
        if (this.isClicked) {
            return true;
        }
        boolean isSameDay = DateUtil.isSameDay(k.a().getLong(PREF_KEY_SMALL_CIRCLE_CLICK_TIME, 0L) * 1000, System.currentTimeMillis());
        this.isClicked = isSameDay;
        return isSameDay;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmallCircleSkin smallCircleSkin = (SmallCircleSkin) obj;
        if (!q.a(this.bgImage, smallCircleSkin.bgImage) || !q.a(this.iconImageClicked, smallCircleSkin.iconImageClicked) || !q.a(this.iconImage, smallCircleSkin.iconImage) || !q.a(this.arrowImage, smallCircleSkin.arrowImage) || !q.a(this.bubbleBgColor, smallCircleSkin.bubbleBgColor) || !q.a(this.bubbleFontColor, smallCircleSkin.bubbleFontColor) || !q.a(this.titleFontColor, smallCircleSkin.titleFontColor) || !q.a(this.tipIconColor, smallCircleSkin.tipIconColor) || !q.a(this.avatarOutlineColor, smallCircleSkin.avatarOutlineColor) || !q.a(this.topSeparatorColor, smallCircleSkin.topSeparatorColor) || this.marginTop != smallCircleSkin.marginTop || this.marginLeft != smallCircleSkin.marginLeft || this.marginRight != smallCircleSkin.marginRight || this.marginBottom != smallCircleSkin.marginBottom || !q.a(this.bottomSeparatorColor, smallCircleSkin.bottomSeparatorColor) || !q.a(this.normalBgImage, smallCircleSkin.normalBgImage) || !q.a(this.clickBgImage, smallCircleSkin.clickBgImage) || this.cellHeight != smallCircleSkin.cellHeight || !q.a(this.highlightBgImage, smallCircleSkin.highlightBgImage) || this.separatorVisible != smallCircleSkin.separatorVisible) {
            return false;
        }
        return q.a(this.separatorColor, smallCircleSkin.separatorColor);
    }

    public int hashCode() {
        int i;
        String str = this.bgImage;
        if (str != null) {
            l.i(str);
        }
        String str2 = this.iconImageClicked;
        if (str2 != null) {
            l.i(str2);
        }
        String str3 = this.iconImage;
        if (str3 != null) {
            l.i(str3);
        }
        String str4 = this.arrowImage;
        if (str4 != null) {
            l.i(str4);
        }
        String str5 = this.bubbleBgColor;
        if (str5 != null) {
            l.i(str5);
        }
        String str6 = this.bubbleFontColor;
        if (str6 != null) {
            l.i(str6);
        }
        String str7 = this.titleFontColor;
        if (str7 != null) {
            l.i(str7);
        }
        String str8 = this.tipIconColor;
        if (str8 != null) {
            l.i(str8);
        }
        String str9 = this.separatorColor;
        if (str9 != null) {
            l.i(str9);
        }
        String str10 = this.avatarOutlineColor;
        if (str10 != null) {
            l.i(str10);
        }
        String str11 = this.topSeparatorColor;
        if (str11 != null) {
            l.i(str11);
        }
        String str12 = this.bottomSeparatorColor;
        if (str12 != null) {
            l.i(str12);
        }
        String str13 = this.normalBgImage;
        if (str13 != null) {
            l.i(str13);
        }
        String str14 = this.clickBgImage;
        int i2 = 0;
        if (str14 != null) {
            i = l.i(str14);
        } else {
            i = 0;
        }
        int i3 = ((i * 31 * 31) + this.cellHeight) * 31;
        String str15 = this.highlightBgImage;
        if (str15 != null) {
            i2 = l.i(str15);
        }
        return ((i3 + i2) * 31) + (this.separatorVisible ? 1 : 0);
    }

    public String toString() {
        return "SmallCircleSkin{bgImage='" + this.bgImage + "', iconImageClicked='" + this.iconImageClicked + "', iconImage='" + this.iconImage + "', arrowImage='" + this.arrowImage + "', bubbleBgColor='" + this.bubbleBgColor + "', bubbleFontColor='" + this.bubbleFontColor + "', titleFontColor='" + this.titleFontColor + "', tipIconColor='" + this.tipIconColor + "', separatorColor='" + this.separatorColor + "', avatarOutlineColor='" + this.avatarOutlineColor + "', topSeparatorColor='" + this.topSeparatorColor + "', marginTop=" + this.marginTop + ", marginLeft=" + this.marginLeft + ", marginRight=" + this.marginRight + ", marginBottom=" + this.marginBottom + ", bottomSeparatorColor='" + this.bottomSeparatorColor + "', normalBgImage='" + this.normalBgImage + "', clickBgImage='" + this.clickBgImage + "', cellHeight='" + this.cellHeight + ", highlightBgImage='" + this.highlightBgImage + "', separatorVisible=" + this.separatorVisible + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.bgImage);
        parcel.writeString(this.iconImageClicked);
        parcel.writeString(this.iconImage);
        parcel.writeString(this.arrowImage);
        parcel.writeString(this.bubbleBgColor);
        parcel.writeString(this.bubbleFontColor);
        parcel.writeString(this.titleFontColor);
        parcel.writeString(this.tipIconColor);
        parcel.writeString(this.separatorColor);
        parcel.writeString(this.avatarOutlineColor);
        parcel.writeString(this.topSeparatorColor);
        parcel.writeInt(this.marginTop);
        parcel.writeInt(this.marginLeft);
        parcel.writeInt(this.marginRight);
        parcel.writeInt(this.marginBottom);
        parcel.writeString(this.bottomSeparatorColor);
        parcel.writeString(this.normalBgImage);
        parcel.writeString(this.clickBgImage);
        parcel.writeInt(this.cellHeight);
        parcel.writeString(this.highlightBgImage);
        parcel.writeInt(this.separatorVisible ? 1 : 0);
    }

    public SmallCircleSkin() {
        this.separatorVisible = true;
        this.isClicked = false;
    }

    protected SmallCircleSkin(Parcel parcel) {
        this.separatorVisible = true;
        this.isClicked = false;
        this.bgImage = parcel.readString();
        this.iconImageClicked = parcel.readString();
        this.iconImage = parcel.readString();
        this.arrowImage = parcel.readString();
        this.bubbleBgColor = parcel.readString();
        this.bubbleFontColor = parcel.readString();
        this.titleFontColor = parcel.readString();
        this.tipIconColor = parcel.readString();
        this.separatorColor = parcel.readString();
        this.avatarOutlineColor = parcel.readString();
        this.topSeparatorColor = parcel.readString();
        this.marginTop = parcel.readInt();
        this.marginLeft = parcel.readInt();
        this.marginRight = parcel.readInt();
        this.marginBottom = parcel.readInt();
        this.bottomSeparatorColor = parcel.readString();
        this.normalBgImage = parcel.readString();
        this.clickBgImage = parcel.readString();
        this.cellHeight = parcel.readInt();
        this.highlightBgImage = parcel.readString();
        this.separatorVisible = parcel.readInt() == 1;
    }

    public void clickSmallCircle() {
        if (!todayClicked()) {
            this.isClicked = true;
            k.a().putLong(PREF_KEY_SMALL_CIRCLE_CLICK_TIME, System.currentTimeMillis() / 1000).apply();
        }
    }

    public String getIconImage() {
        if (todayClicked() && !TextUtils.isEmpty(this.iconImageClicked)) {
            return this.iconImageClicked;
        }
        return this.iconImage;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBottomSeparatorColor() {
        return this.bottomSeparatorColor;
    }

    public int getCellHeight() {
        return this.cellHeight;
    }

    public String getClickBgImage() {
        return this.clickBgImage;
    }

    public int getMarginBottom() {
        return this.marginBottom;
    }

    public String getNormalBgImage() {
        return this.normalBgImage;
    }
}
