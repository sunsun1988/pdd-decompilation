package com.xunmeng.pinduoduo.social.common.media_browser.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class BrowserParams implements Parcelable {
    public static final Parcelable.Creator<BrowserParams> CREATOR = new Parcelable.Creator<BrowserParams>() { // from class: com.xunmeng.pinduoduo.social.common.media_browser.entity.BrowserParams.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public BrowserParams createFromParcel(Parcel parcel) {
            return new BrowserParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public BrowserParams[] newArray(int i) {
            return new BrowserParams[i];
        }
    };
    @SerializedName("button_click_icon")
    private String e;
    @SerializedName("button_pop_text")
    private String f;
    @SerializedName("button_message")
    private String g;
    @SerializedName("button_icon")
    private String h;
    @SerializedName("button_pop_icon")
    private String i;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String j;

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.e);
        parcel.writeString(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeString(this.i);
        parcel.writeString(this.j);
    }

    protected BrowserParams(Parcel parcel) {
        this.e = parcel.readString();
        this.f = parcel.readString();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.i = parcel.readString();
        this.j = parcel.readString();
    }

    public String a() {
        return this.e;
    }

    public String b() {
        return this.g;
    }

    public String c() {
        return this.h;
    }

    public String d() {
        return this.j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
