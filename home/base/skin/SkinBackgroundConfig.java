package com.xunmeng.pinduoduo.home.base.skin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SkinBackgroundConfig implements Parcelable {
    public static final String BOTTOM_ALIGN = "bottom_align";
    public static final Parcelable.Creator<SkinBackgroundConfig> CREATOR = new Parcelable.Creator<SkinBackgroundConfig>() { // from class: com.xunmeng.pinduoduo.home.base.skin.SkinBackgroundConfig.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public SkinBackgroundConfig createFromParcel(Parcel parcel) {
            return new SkinBackgroundConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public SkinBackgroundConfig[] newArray(int i) {
            return new SkinBackgroundConfig[i];
        }
    };
    public static final String MIDDLE_ALIGN = "middle_align";
    public static final String TOP_ALIGN = "top_align";
    public String align_location;
    @SerializedName("bg_home_image")
    private String bgHomeImage;
    @SerializedName("bg_other_image")
    private String bgOtherImage;
    public String bg_color;
    public String bg_image;
    public String border_color;
    public String opt_bg_color;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SkinBackgroundConfig skinBackgroundConfig = (SkinBackgroundConfig) obj;
        String str = this.bg_color;
        if (str == null ? skinBackgroundConfig.bg_color != null : !l.R(str, skinBackgroundConfig.bg_color)) {
            return false;
        }
        String str2 = this.bg_image;
        if (str2 == null ? skinBackgroundConfig.bg_image != null : !l.R(str2, skinBackgroundConfig.bg_image)) {
            return false;
        }
        String str3 = this.border_color;
        if (str3 == null ? skinBackgroundConfig.border_color != null : !l.R(str3, skinBackgroundConfig.border_color)) {
            return false;
        }
        String str4 = this.opt_bg_color;
        if (str4 == null ? skinBackgroundConfig.opt_bg_color != null : !l.R(str4, skinBackgroundConfig.opt_bg_color)) {
            return false;
        }
        String str5 = this.align_location;
        if (str5 == null ? skinBackgroundConfig.align_location != null : !l.R(str5, skinBackgroundConfig.align_location)) {
            return false;
        }
        String str6 = this.bgHomeImage;
        if (str6 == null ? skinBackgroundConfig.bgHomeImage != null : !l.R(str6, skinBackgroundConfig.opt_bg_color)) {
            return false;
        }
        String str7 = this.bgOtherImage;
        String str8 = skinBackgroundConfig.bgOtherImage;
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
        String str = this.bg_color;
        int i7 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i8 = i * 31;
        String str2 = this.bg_image;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i9 = (i8 + i2) * 31;
        String str3 = this.border_color;
        if (str3 != null) {
            i3 = l.i(str3);
        } else {
            i3 = 0;
        }
        int i10 = (i9 + i3) * 31;
        String str4 = this.align_location;
        if (str4 != null) {
            i4 = l.i(str4);
        } else {
            i4 = 0;
        }
        int i11 = (i10 + i4) * 31;
        String str5 = this.opt_bg_color;
        if (str5 != null) {
            i5 = l.i(str5);
        } else {
            i5 = 0;
        }
        int i12 = (i11 + i5) * 31;
        String str6 = this.bgHomeImage;
        if (str6 != null) {
            i6 = l.i(str6);
        } else {
            i6 = 0;
        }
        int i13 = (i12 + i6) * 31;
        String str7 = this.bgOtherImage;
        if (str7 != null) {
            i7 = l.i(str7);
        }
        return i13 + i7;
    }

    public String toString() {
        return "SkinBackgroundConfig{bg_color='" + this.bg_color + "', bg_image='" + this.bg_image + "', border_color='" + this.border_color + "', align_location='" + this.align_location + "', opt_bg_color='" + this.opt_bg_color + "', bgHomeImage='" + this.bgHomeImage + "', bgOtherImage='" + this.bgOtherImage + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.bg_color);
        parcel.writeString(this.bg_image);
        parcel.writeString(this.border_color);
        parcel.writeString(this.align_location);
        parcel.writeString(this.opt_bg_color);
        parcel.writeString(this.bgHomeImage);
        parcel.writeString(this.bgOtherImage);
    }

    public SkinBackgroundConfig() {
        this.align_location = TOP_ALIGN;
    }

    protected SkinBackgroundConfig(Parcel parcel) {
        this.align_location = TOP_ALIGN;
        this.bg_color = parcel.readString();
        this.bg_image = parcel.readString();
        this.border_color = parcel.readString();
        this.align_location = parcel.readString();
        this.opt_bg_color = parcel.readString();
        this.bgHomeImage = parcel.readString();
        this.bgOtherImage = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBgHomeImage() {
        return this.bgHomeImage;
    }

    public String getBgOtherImage() {
        return this.bgOtherImage;
    }
}
