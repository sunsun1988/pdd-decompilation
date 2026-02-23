package com.xunmeng.pinduoduo.home.base.skin;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SkinHomeBaseListConfig implements Parcelable {
    public static final Parcelable.Creator<SkinHomeBaseListConfig> CREATOR = new Parcelable.Creator<SkinHomeBaseListConfig>() { // from class: com.xunmeng.pinduoduo.home.base.skin.SkinHomeBaseListConfig.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public SkinHomeBaseListConfig createFromParcel(Parcel parcel) {
            return new SkinHomeBaseListConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public SkinHomeBaseListConfig[] newArray(int i) {
            return new SkinHomeBaseListConfig[i];
        }
    };
    public SkinBackgroundConfig background;
    public SkinButtonConfig button;
    @SerializedName("home_banner")
    public HomeBannerSkin homeBannerSkin;
    public SkinSearchBarConfig search_bar;
    @SerializedName("timeline")
    public SmallCircleSkin smallCircleSkin;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SkinHomeBaseListConfig skinHomeBaseListConfig = (SkinHomeBaseListConfig) obj;
        SkinBackgroundConfig skinBackgroundConfig = this.background;
        if (skinBackgroundConfig == null ? skinHomeBaseListConfig.background != null : !skinBackgroundConfig.equals(skinHomeBaseListConfig.background)) {
            return false;
        }
        SkinButtonConfig skinButtonConfig = this.button;
        if (skinButtonConfig == null ? skinHomeBaseListConfig.button != null : !skinButtonConfig.equals(skinHomeBaseListConfig.button)) {
            return false;
        }
        SmallCircleSkin smallCircleSkin = this.smallCircleSkin;
        if (smallCircleSkin == null ? skinHomeBaseListConfig.smallCircleSkin != null : !smallCircleSkin.equals(skinHomeBaseListConfig.smallCircleSkin)) {
            return false;
        }
        HomeBannerSkin homeBannerSkin = this.homeBannerSkin;
        if (homeBannerSkin == null ? skinHomeBaseListConfig.homeBannerSkin != null : !homeBannerSkin.equals(skinHomeBaseListConfig.homeBannerSkin)) {
            return false;
        }
        SkinSearchBarConfig skinSearchBarConfig = this.search_bar;
        SkinSearchBarConfig skinSearchBarConfig2 = skinHomeBaseListConfig.search_bar;
        if (skinSearchBarConfig != null) {
            return skinSearchBarConfig.equals(skinSearchBarConfig2);
        }
        return skinSearchBarConfig2 == null;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        SkinBackgroundConfig skinBackgroundConfig = this.background;
        int i5 = 0;
        if (skinBackgroundConfig != null) {
            i = skinBackgroundConfig.hashCode();
        } else {
            i = 0;
        }
        int i6 = i * 31;
        SkinButtonConfig skinButtonConfig = this.button;
        if (skinButtonConfig != null) {
            i2 = skinButtonConfig.hashCode();
        } else {
            i2 = 0;
        }
        int i7 = (i6 + i2) * 31;
        SkinSearchBarConfig skinSearchBarConfig = this.search_bar;
        if (skinSearchBarConfig != null) {
            i3 = skinSearchBarConfig.hashCode();
        } else {
            i3 = 0;
        }
        int i8 = (i7 + i3) * 31;
        SmallCircleSkin smallCircleSkin = this.smallCircleSkin;
        if (smallCircleSkin != null) {
            i4 = smallCircleSkin.hashCode();
        } else {
            i4 = 0;
        }
        int i9 = (i8 + i4) * 31;
        HomeBannerSkin homeBannerSkin = this.homeBannerSkin;
        if (homeBannerSkin != null) {
            i5 = homeBannerSkin.hashCode();
        }
        return i9 + i5;
    }

    public String toString() {
        return "SkinHomeBaseListConfig{background=" + this.background + ", button=" + this.button + ", search_bar=" + this.search_bar + ", smallCircleSkin=" + this.smallCircleSkin + ", homeBannerSkin=" + this.homeBannerSkin + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.background, i);
        parcel.writeParcelable(this.button, i);
        parcel.writeParcelable(this.search_bar, i);
        parcel.writeParcelable(this.smallCircleSkin, i);
        parcel.writeParcelable(this.homeBannerSkin, i);
    }

    protected SkinHomeBaseListConfig(Parcel parcel) {
        this.background = (SkinBackgroundConfig) parcel.readParcelable(SkinBackgroundConfig.class.getClassLoader());
        this.button = (SkinButtonConfig) parcel.readParcelable(SkinButtonConfig.class.getClassLoader());
        this.search_bar = (SkinSearchBarConfig) parcel.readParcelable(SkinSearchBarConfig.class.getClassLoader());
        this.smallCircleSkin = (SmallCircleSkin) parcel.readParcelable(SmallCircleSkin.class.getClassLoader());
        this.homeBannerSkin = (HomeBannerSkin) parcel.readParcelable(HomeBannerSkin.class.getClassLoader());
    }

    public SkinHomeBaseListConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
