package com.xunmeng.pinduoduo.home.base.skin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class HomeBannerSkin implements Parcelable {
    public static final Parcelable.Creator<HomeBannerSkin> CREATOR = new Parcelable.Creator<HomeBannerSkin>() { // from class: com.xunmeng.pinduoduo.home.base.skin.HomeBannerSkin.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public HomeBannerSkin createFromParcel(Parcel parcel) {
            return new HomeBannerSkin(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public HomeBannerSkin[] newArray(int i) {
            return new HomeBannerSkin[i];
        }
    };
    @SerializedName("logo_height")
    public int logoHeight;
    @SerializedName("logo_image")
    public String logoImage;
    @SerializedName("logo_padding_left")
    public int logoPaddingLeft;
    @SerializedName("logo_padding_top")
    public int logoPaddingTop;
    @SerializedName("logo_width")
    public int logoWidth;
    @SerializedName("shade_height")
    public int shadeHeight;
    @SerializedName("shade_image")
    public String shadeImage;
    @SerializedName("shade_width")
    public int shadeWidth;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HomeBannerSkin homeBannerSkin = (HomeBannerSkin) obj;
        if (this.logoHeight != homeBannerSkin.logoHeight || this.logoWidth != homeBannerSkin.logoWidth || this.logoPaddingLeft != homeBannerSkin.logoPaddingLeft || this.logoPaddingTop != homeBannerSkin.logoPaddingTop || this.shadeHeight != homeBannerSkin.shadeHeight || this.shadeWidth != homeBannerSkin.shadeWidth) {
            return false;
        }
        String str = this.logoImage;
        if (str == null ? homeBannerSkin.logoImage != null : !l.R(str, homeBannerSkin.logoImage)) {
            return false;
        }
        String str2 = this.shadeImage;
        String str3 = homeBannerSkin.shadeImage;
        if (str2 != null) {
            return l.R(str2, str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        int i;
        String str = this.logoImage;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i3 = ((((((((i * 31) + this.logoHeight) * 31) + this.logoWidth) * 31) + this.logoPaddingLeft) * 31) + this.logoPaddingTop) * 31;
        String str2 = this.shadeImage;
        if (str2 != null) {
            i2 = l.i(str2);
        }
        return ((((i3 + i2) * 31) + this.shadeHeight) * 31) + this.shadeWidth;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.logoImage);
        parcel.writeInt(this.logoHeight);
        parcel.writeInt(this.logoWidth);
        parcel.writeInt(this.logoPaddingLeft);
        parcel.writeInt(this.logoPaddingTop);
        parcel.writeString(this.shadeImage);
        parcel.writeInt(this.shadeHeight);
        parcel.writeInt(this.shadeWidth);
    }

    protected HomeBannerSkin(Parcel parcel) {
        this.logoImage = parcel.readString();
        this.logoHeight = parcel.readInt();
        this.logoWidth = parcel.readInt();
        this.logoPaddingLeft = parcel.readInt();
        this.logoPaddingTop = parcel.readInt();
        this.shadeImage = parcel.readString();
        this.shadeHeight = parcel.readInt();
        this.shadeWidth = parcel.readInt();
    }

    public HomeBannerSkin() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
