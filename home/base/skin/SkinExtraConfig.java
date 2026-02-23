package com.xunmeng.pinduoduo.home.base.skin;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SkinExtraConfig implements Parcelable {
    public static final Parcelable.Creator<SkinExtraConfig> CREATOR = new Parcelable.Creator<SkinExtraConfig>() { // from class: com.xunmeng.pinduoduo.home.base.skin.SkinExtraConfig.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public SkinExtraConfig createFromParcel(Parcel parcel) {
            return new SkinExtraConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public SkinExtraConfig[] newArray(int i) {
            return new SkinExtraConfig[i];
        }
    };
    public String apple_login_icon;
    public String login_icon_color;
    public String medal_wall_color;
    public String mobile_login_icon;
    public String qq_login_icon;
    public String share_icon_color;
    public String title_color;
    public String user_name_color;
    public String weibo_login_icon;
    public String weixin_login_icon;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SkinExtraConfig skinExtraConfig = (SkinExtraConfig) obj;
        String str = this.title_color;
        if (str == null ? skinExtraConfig.title_color != null : !l.R(str, skinExtraConfig.title_color)) {
            return false;
        }
        String str2 = this.share_icon_color;
        if (str2 == null ? skinExtraConfig.share_icon_color != null : !l.R(str2, skinExtraConfig.share_icon_color)) {
            return false;
        }
        String str3 = this.user_name_color;
        if (str3 == null ? skinExtraConfig.user_name_color != null : !l.R(str3, skinExtraConfig.user_name_color)) {
            return false;
        }
        String str4 = this.medal_wall_color;
        if (str4 == null ? skinExtraConfig.medal_wall_color != null : !l.R(str4, skinExtraConfig.medal_wall_color)) {
            return false;
        }
        String str5 = this.mobile_login_icon;
        if (str5 == null ? skinExtraConfig.mobile_login_icon != null : !l.R(str5, skinExtraConfig.mobile_login_icon)) {
            return false;
        }
        String str6 = this.apple_login_icon;
        if (str6 == null ? skinExtraConfig.apple_login_icon != null : !l.R(str6, skinExtraConfig.apple_login_icon)) {
            return false;
        }
        String str7 = this.weibo_login_icon;
        if (str7 == null ? skinExtraConfig.weibo_login_icon != null : !l.R(str7, skinExtraConfig.weibo_login_icon)) {
            return false;
        }
        String str8 = this.weixin_login_icon;
        if (str8 == null ? skinExtraConfig.weixin_login_icon != null : !l.R(str8, skinExtraConfig.weixin_login_icon)) {
            return false;
        }
        String str9 = this.qq_login_icon;
        if (str9 == null ? skinExtraConfig.qq_login_icon != null : !l.R(str9, skinExtraConfig.qq_login_icon)) {
            return false;
        }
        String str10 = this.login_icon_color;
        String str11 = skinExtraConfig.login_icon_color;
        if (str10 != null) {
            return l.R(str10, str11);
        }
        return str11 == null;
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
        String str = this.title_color;
        int i10 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i11 = i * 31;
        String str2 = this.share_icon_color;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i12 = (i11 + i2) * 31;
        String str3 = this.user_name_color;
        if (str3 != null) {
            i3 = l.i(str3);
        } else {
            i3 = 0;
        }
        int i13 = (i12 + i3) * 31;
        String str4 = this.medal_wall_color;
        if (str4 != null) {
            i4 = l.i(str4);
        } else {
            i4 = 0;
        }
        int i14 = (i13 + i4) * 31;
        String str5 = this.mobile_login_icon;
        if (str5 != null) {
            i5 = l.i(str5);
        } else {
            i5 = 0;
        }
        int i15 = (i14 + i5) * 31;
        String str6 = this.apple_login_icon;
        if (str6 != null) {
            i6 = l.i(str6);
        } else {
            i6 = 0;
        }
        int i16 = (i15 + i6) * 31;
        String str7 = this.weibo_login_icon;
        if (str7 != null) {
            i7 = l.i(str7);
        } else {
            i7 = 0;
        }
        int i17 = (i16 + i7) * 31;
        String str8 = this.weixin_login_icon;
        if (str8 != null) {
            i8 = l.i(str8);
        } else {
            i8 = 0;
        }
        int i18 = (i17 + i8) * 31;
        String str9 = this.qq_login_icon;
        if (str9 != null) {
            i9 = l.i(str9);
        } else {
            i9 = 0;
        }
        int i19 = (i18 + i9) * 31;
        String str10 = this.login_icon_color;
        if (str10 != null) {
            i10 = l.i(str10);
        }
        return i19 + i10;
    }

    public String toString() {
        return "SkinExtraConfig{title_color='" + this.title_color + "', share_icon_color='" + this.share_icon_color + "', user_name_color='" + this.user_name_color + "', medal_wall_color='" + this.medal_wall_color + "', mobile_login_icon='" + this.mobile_login_icon + "', apple_login_icon='" + this.apple_login_icon + "', weibo_login_icon='" + this.weibo_login_icon + "', weixin_login_icon='" + this.weixin_login_icon + "', qq_login_icon='" + this.qq_login_icon + "', login_icon_color='" + this.login_icon_color + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title_color);
        parcel.writeString(this.share_icon_color);
        parcel.writeString(this.user_name_color);
        parcel.writeString(this.medal_wall_color);
        parcel.writeString(this.mobile_login_icon);
        parcel.writeString(this.apple_login_icon);
        parcel.writeString(this.weibo_login_icon);
        parcel.writeString(this.weixin_login_icon);
        parcel.writeString(this.qq_login_icon);
        parcel.writeString(this.login_icon_color);
    }

    protected SkinExtraConfig(Parcel parcel) {
        this.title_color = parcel.readString();
        this.share_icon_color = parcel.readString();
        this.user_name_color = parcel.readString();
        this.medal_wall_color = parcel.readString();
        this.mobile_login_icon = parcel.readString();
        this.apple_login_icon = parcel.readString();
        this.weibo_login_icon = parcel.readString();
        this.weixin_login_icon = parcel.readString();
        this.qq_login_icon = parcel.readString();
        this.login_icon_color = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
