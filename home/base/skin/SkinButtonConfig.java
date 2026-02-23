package com.xunmeng.pinduoduo.home.base.skin;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SkinButtonConfig implements Parcelable {
    public static final Parcelable.Creator<SkinButtonConfig> CREATOR = new Parcelable.Creator<SkinButtonConfig>() { // from class: com.xunmeng.pinduoduo.home.base.skin.SkinButtonConfig.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public SkinButtonConfig createFromParcel(Parcel parcel) {
            return new SkinButtonConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public SkinButtonConfig[] newArray(int i) {
            return new SkinButtonConfig[i];
        }
    };
    public String bg_color;
    public String font_color;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SkinButtonConfig skinButtonConfig = (SkinButtonConfig) obj;
        String str = this.font_color;
        if (str == null ? skinButtonConfig.font_color != null : !l.R(str, skinButtonConfig.font_color)) {
            return false;
        }
        String str2 = this.bg_color;
        String str3 = skinButtonConfig.bg_color;
        if (str2 != null) {
            return l.R(str2, str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        int i;
        String str = this.font_color;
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
        return "SkinButtonConfig{font_color='" + this.font_color + "', bg_color='" + this.bg_color + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.font_color);
        parcel.writeString(this.bg_color);
    }

    protected SkinButtonConfig(Parcel parcel) {
        this.font_color = parcel.readString();
        this.bg_color = parcel.readString();
    }

    public SkinButtonConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
