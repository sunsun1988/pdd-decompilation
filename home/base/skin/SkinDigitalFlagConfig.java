package com.xunmeng.pinduoduo.home.base.skin;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SkinDigitalFlagConfig implements Parcelable {
    public static final Parcelable.Creator<SkinDigitalFlagConfig> CREATOR = new Parcelable.Creator<SkinDigitalFlagConfig>() { // from class: com.xunmeng.pinduoduo.home.base.skin.SkinDigitalFlagConfig.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public SkinDigitalFlagConfig createFromParcel(Parcel parcel) {
            return new SkinDigitalFlagConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public SkinDigitalFlagConfig[] newArray(int i) {
            return new SkinDigitalFlagConfig[i];
        }
    };
    public String bg_color;
    public String border_color;
    public String font_color;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SkinDigitalFlagConfig skinDigitalFlagConfig = (SkinDigitalFlagConfig) obj;
        String str = this.border_color;
        if (str == null ? skinDigitalFlagConfig.border_color != null : !l.R(str, skinDigitalFlagConfig.border_color)) {
            return false;
        }
        String str2 = this.bg_color;
        if (str2 == null ? skinDigitalFlagConfig.bg_color != null : !l.R(str2, skinDigitalFlagConfig.bg_color)) {
            return false;
        }
        String str3 = this.font_color;
        String str4 = skinDigitalFlagConfig.font_color;
        if (str3 != null) {
            return l.R(str3, str4);
        }
        return str4 == null;
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.border_color;
        int i3 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i4 = i * 31;
        String str2 = this.bg_color;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        String str3 = this.font_color;
        if (str3 != null) {
            i3 = l.i(str3);
        }
        return i5 + i3;
    }

    public String toString() {
        return "SkinDigitalFlagConfig{border_color='" + this.border_color + "', bg_color='" + this.bg_color + "', font_color='" + this.font_color + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.border_color);
        parcel.writeString(this.bg_color);
        parcel.writeString(this.font_color);
    }

    protected SkinDigitalFlagConfig(Parcel parcel) {
        this.border_color = parcel.readString();
        this.bg_color = parcel.readString();
        this.font_color = parcel.readString();
    }

    public SkinDigitalFlagConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
