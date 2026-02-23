package com.xunmeng.pinduoduo.home.base.skin;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SkinSearchBarConfig implements Parcelable {
    public static final Parcelable.Creator<SkinSearchBarConfig> CREATOR = new Parcelable.Creator<SkinSearchBarConfig>() { // from class: com.xunmeng.pinduoduo.home.base.skin.SkinSearchBarConfig.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public SkinSearchBarConfig createFromParcel(Parcel parcel) {
            return new SkinSearchBarConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public SkinSearchBarConfig[] newArray(int i) {
            return new SkinSearchBarConfig[i];
        }
    };
    public String border_color;
    public float border_width;
    public String camera_icon_color;
    public String camera_icon_color_selected;
    public String font_color;
    public String inside_bg_color;
    public String outside_bg_color;
    public String search_icon_color;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SkinSearchBarConfig skinSearchBarConfig = (SkinSearchBarConfig) obj;
        String str = this.outside_bg_color;
        if (str == null ? skinSearchBarConfig.outside_bg_color != null : !l.R(str, skinSearchBarConfig.outside_bg_color)) {
            return false;
        }
        String str2 = this.inside_bg_color;
        if (str2 == null ? skinSearchBarConfig.inside_bg_color != null : !l.R(str2, skinSearchBarConfig.inside_bg_color)) {
            return false;
        }
        String str3 = this.font_color;
        if (str3 == null ? skinSearchBarConfig.font_color != null : !l.R(str3, skinSearchBarConfig.font_color)) {
            return false;
        }
        String str4 = this.search_icon_color;
        if (str4 == null ? skinSearchBarConfig.search_icon_color != null : !l.R(str4, skinSearchBarConfig.search_icon_color)) {
            return false;
        }
        String str5 = this.border_color;
        if (str5 == null ? skinSearchBarConfig.border_color != null : !l.R(str5, skinSearchBarConfig.border_color)) {
            return false;
        }
        if (this.border_width != skinSearchBarConfig.border_width) {
            return false;
        }
        String str6 = this.camera_icon_color_selected;
        if (str6 == null ? skinSearchBarConfig.camera_icon_color_selected != null : !l.R(str6, skinSearchBarConfig.camera_icon_color_selected)) {
            return false;
        }
        String str7 = this.camera_icon_color;
        String str8 = skinSearchBarConfig.camera_icon_color;
        if (str7 != null) {
            return l.R(str7, str8);
        }
        return str8 == null;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        String str = this.outside_bg_color;
        int i7 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i8 = i * 31;
        String str2 = this.inside_bg_color;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i9 = (i8 + i2) * 31;
        String str3 = this.font_color;
        if (str3 != null) {
            i3 = l.i(str3);
        } else {
            i3 = 0;
        }
        int i10 = (i9 + i3) * 31;
        String str4 = this.search_icon_color;
        if (str4 != null) {
            i4 = l.i(str4);
        } else {
            i4 = 0;
        }
        int i11 = (i10 + i4) * 31;
        String str5 = this.camera_icon_color;
        if (str5 != null) {
            i5 = l.i(str5);
        } else {
            i5 = 0;
        }
        int i12 = (i11 + i5) * 31;
        String str6 = this.camera_icon_color_selected;
        if (str6 != null) {
            i6 = l.i(str6);
        } else {
            i6 = 0;
        }
        int i13 = (i12 + i6) * 31;
        String str7 = this.border_color;
        if (str7 != null) {
            i7 = l.i(str7);
        }
        return (int) (((i13 + i7) * 31) + this.border_width);
    }

    public String toString() {
        return "SkinSearchBarConfig{outside_bg_color='" + this.outside_bg_color + "', inside_bg_color='" + this.inside_bg_color + "', font_color='" + this.font_color + "', search_icon_color='" + this.search_icon_color + "', camera_icon_color='" + this.camera_icon_color + "', camera_icon_color_selected='" + this.camera_icon_color_selected + "', border_color='" + this.border_color + "', border_width='" + this.border_width + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.outside_bg_color);
        parcel.writeString(this.inside_bg_color);
        parcel.writeString(this.font_color);
        parcel.writeString(this.search_icon_color);
        parcel.writeString(this.camera_icon_color);
        parcel.writeString(this.camera_icon_color_selected);
        parcel.writeString(this.border_color);
        parcel.writeFloat(this.border_width);
    }

    protected SkinSearchBarConfig(Parcel parcel) {
        this.outside_bg_color = parcel.readString();
        this.inside_bg_color = parcel.readString();
        this.font_color = parcel.readString();
        this.search_icon_color = parcel.readString();
        this.camera_icon_color = parcel.readString();
        this.camera_icon_color_selected = parcel.readString();
        this.border_color = parcel.readString();
        this.border_width = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
