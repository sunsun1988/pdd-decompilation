package com.xunmeng.pinduoduo.home.base.skin;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SkinTextConfig implements Parcelable {
    public static final Parcelable.Creator<SkinTextConfig> CREATOR = new Parcelable.Creator<SkinTextConfig>() { // from class: com.xunmeng.pinduoduo.home.base.skin.SkinTextConfig.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public SkinTextConfig createFromParcel(Parcel parcel) {
            return new SkinTextConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public SkinTextConfig[] newArray(int i) {
            return new SkinTextConfig[i];
        }
    };
    public String color;
    public String color_selected;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SkinTextConfig skinTextConfig = (SkinTextConfig) obj;
        String str = this.color;
        if (str == null ? skinTextConfig.color != null : !l.R(str, skinTextConfig.color)) {
            return false;
        }
        String str2 = this.color_selected;
        String str3 = skinTextConfig.color_selected;
        if (str2 != null) {
            return l.R(str2, str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        int i;
        String str = this.color;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.color_selected;
        if (str2 != null) {
            i2 = l.i(str2);
        }
        return i3 + i2;
    }

    public String toString() {
        return "SkinTextConfig{color='" + this.color + "', color_selected='" + this.color_selected + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.color);
        parcel.writeString(this.color_selected);
    }

    protected SkinTextConfig(Parcel parcel) {
        this.color = parcel.readString();
        this.color_selected = parcel.readString();
    }

    public SkinTextConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
