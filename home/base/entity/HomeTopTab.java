package com.xunmeng.pinduoduo.home.base.entity;

import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.e.i;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class HomeTopTab implements Parcelable {
    public static final Parcelable.Creator<HomeTopTab> CREATOR = new Parcelable.Creator<HomeTopTab>() { // from class: com.xunmeng.pinduoduo.home.base.entity.HomeTopTab.1

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f16348a;

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public HomeTopTab createFromParcel(Parcel parcel) {
            e c = d.c(new Object[]{parcel}, this, f16348a, false, 22052);
            if (c.f1422a) {
                return (HomeTopTab) c.b;
            }
            return new HomeTopTab(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: c */
        public HomeTopTab[] newArray(int i) {
            return new HomeTopTab[i];
        }
    };
    public static final String OPT_ID_HOME = "0";
    public static final String TAB_ID_HOME = "1";
    public static final String TAB_ID_INDEX = "2";
    public static final String TAG_ID_DACU = "4";
    public static com.android.efix.a efixTag;
    @SerializedName("end_time")
    public long endTime;
    public String id;
    @SerializedName("image")
    private String image;
    private transient Drawable imageDrawable;
    private String imageFilePath;
    public String image_url;
    public String opt_name;
    private JsonElement p_rec;
    @SerializedName("selected_image")
    private String selectedImage;
    private transient Drawable selectedImageDrawable;
    private String selectedImageFilePath;
    private transient String strPRec;
    @SerializedName("tab_id")
    private String tabId;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String url;

    public boolean equals(Object obj) {
        e c = d.c(new Object[]{obj}, this, efixTag, false, 22056);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        HomeTopTab homeTopTab = (HomeTopTab) obj;
        String str = this.id;
        if (str == null ? homeTopTab.id != null : !l.R(str, homeTopTab.id)) {
            return false;
        }
        String str2 = this.tabId;
        if (str2 == null ? homeTopTab.tabId != null : !l.R(str2, homeTopTab.tabId)) {
            return false;
        }
        String str3 = this.url;
        if (str3 == null ? homeTopTab.url != null : !l.R(str3, homeTopTab.url)) {
            return false;
        }
        String str4 = this.image;
        if (str4 == null ? homeTopTab.image != null : !l.R(str4, homeTopTab.image)) {
            return false;
        }
        String str5 = this.selectedImage;
        if (str5 == null ? homeTopTab.selectedImage != null : !l.R(str5, homeTopTab.selectedImage)) {
            return false;
        }
        String str6 = this.opt_name;
        String str7 = homeTopTab.opt_name;
        if (str6 != null) {
            return l.R(str6, str7);
        }
        return str7 == null;
    }

    public String getPRec() {
        e c = d.c(new Object[0], this, efixTag, false, 22054);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (this.p_rec != null && TextUtils.isEmpty(this.strPRec)) {
            this.strPRec = com.xunmeng.pinduoduo.basekit.util.l.b(this.p_rec);
        }
        return this.strPRec;
    }

    public Drawable getTitleDrawable() {
        e c = d.c(new Object[0], this, efixTag, false, 22055);
        if (c.f1422a) {
            return (Drawable) c.b;
        }
        if (this.imageDrawable != null && this.selectedImageDrawable != null) {
            a aVar = new a();
            aVar.addState(new int[]{16842913}, this.selectedImageDrawable);
            aVar.addState(new int[]{-16842913}, this.imageDrawable);
            aVar.b(this.imageDrawable);
            return aVar;
        }
        return null;
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        e c = d.c(new Object[0], this, efixTag, false, 22057);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        String str = this.id;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i6 = i * 31;
        String str2 = this.tabId;
        if (str2 != null) {
            i2 = l.i(str2);
        } else {
            i2 = 0;
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.opt_name;
        if (str3 != null) {
            i3 = l.i(str3);
        } else {
            i3 = 0;
        }
        int i8 = (i7 + i3) * 31;
        if (!TextUtils.isEmpty(this.url)) {
            i4 = l.i(this.url);
        } else {
            i4 = 0;
        }
        int i9 = (i8 + i4) * 31;
        if (!TextUtils.isEmpty(this.image)) {
            i5 = l.i(this.image);
        } else {
            i5 = 0;
        }
        return ((i9 + i5) * 31) + (TextUtils.isEmpty(this.selectedImage) ? 0 : l.i(this.selectedImage));
    }

    public boolean isExpired() {
        e c = d.c(new Object[0], this, efixTag, false, 22060);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return TextUtils.equals(this.tabId, "4") && i.a("ab_home_top_tab_expired_7010", true) && this.endTime <= TimeStamp.getRealLocalTimeV2();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (d.c(new Object[]{parcel, new Integer(i)}, this, efixTag, false, 22053).f1422a) {
            return;
        }
        parcel.writeString(this.id);
        parcel.writeString(this.tabId);
        parcel.writeString(this.opt_name);
        parcel.writeString(this.image_url);
        parcel.writeString(getPRec());
        parcel.writeString(this.url);
        parcel.writeString(this.image);
        parcel.writeString(this.selectedImage);
        parcel.writeString(this.imageFilePath);
        parcel.writeString(this.selectedImageFilePath);
    }

    public boolean hasTabDrawable() {
        if (this.imageDrawable != null && this.selectedImageDrawable != null) {
            return true;
        }
        return false;
    }

    public HomeTopTab(Parcel parcel) {
        this.id = parcel.readString();
        this.tabId = parcel.readString();
        this.opt_name = parcel.readString();
        this.image_url = parcel.readString();
        String readString = parcel.readString();
        this.strPRec = readString;
        if (!TextUtils.isEmpty(readString)) {
            this.p_rec = (JsonElement) JSONFormatUtils.fromJson(this.strPRec, JsonElement.class);
        }
        this.url = parcel.readString();
        this.image = parcel.readString();
        this.selectedImage = parcel.readString();
        this.imageFilePath = parcel.readString();
        this.selectedImageFilePath = parcel.readString();
    }

    public void setImage(String str) {
        this.image = str;
    }

    public void setImageDrawable(Drawable drawable) {
        this.imageDrawable = drawable;
    }

    public void setImageFilePath(String str) {
        this.imageFilePath = str;
    }

    public void setPrec(JsonElement jsonElement) {
        this.p_rec = jsonElement;
    }

    public void setSelectedImage(String str) {
        this.selectedImage = str;
    }

    public void setSelectedImageDrawable(Drawable drawable) {
        this.selectedImageDrawable = drawable;
    }

    public void setSelectedImageFilePath(String str) {
        this.selectedImageFilePath = str;
    }

    public void setTabId(String str) {
        this.tabId = str;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public HomeTopTab() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getImage() {
        return this.image;
    }

    public String getImageFilePath() {
        return this.imageFilePath;
    }

    public JsonElement getPrec() {
        return this.p_rec;
    }

    public String getSelectedImage() {
        return this.selectedImage;
    }

    public String getSelectedImageFilePath() {
        return this.selectedImageFilePath;
    }

    public String getTabId() {
        return this.tabId;
    }

    public String getUrl() {
        return this.url;
    }
}
