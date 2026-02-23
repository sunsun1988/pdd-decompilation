package com.xunmeng.pinduoduo.home.base.skin;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SkinRedDotConfig implements Parcelable {
    public static final Parcelable.Creator<SkinRedDotConfig> CREATOR = new Parcelable.Creator<SkinRedDotConfig>() { // from class: com.xunmeng.pinduoduo.home.base.skin.SkinRedDotConfig.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public SkinRedDotConfig createFromParcel(Parcel parcel) {
            return new SkinRedDotConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public SkinRedDotConfig[] newArray(int i) {
            return new SkinRedDotConfig[i];
        }
    };
    public String bg_color;
    public String border_color;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SkinRedDotConfig skinRedDotConfig = (SkinRedDotConfig) obj;
        String str = this.border_color;
        if (str == null ? skinRedDotConfig.border_color != null : !l.R(str, skinRedDotConfig.border_color)) {
            return false;
        }
        String str2 = this.bg_color;
        String str3 = skinRedDotConfig.bg_color;
        if (str2 != null) {
            return l.R(str2, str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        int i;
        String str = this.border_color;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.bg_color;
        if (str2 != null) {
            i2 = l.i(str2);
        }
        return i3 + i2;
    }

    public String toString() {
        return "SkinRedDotConfig{border_color='" + this.border_color + "', bg_color='" + this.bg_color + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.border_color);
        parcel.writeString(this.bg_color);
    }

    protected SkinRedDotConfig(Parcel parcel) {
        this.border_color = parcel.readString();
        this.bg_color = parcel.readString();
    }

    public SkinRedDotConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
