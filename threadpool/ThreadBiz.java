package com.xunmeng.pinduoduo.threadpool;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public enum ThreadBiz implements Parcelable {
    AVSDK("AV"),
    Live("Live"),
    Moore("Moore"),
    Sagera("Sagera"),
    PXQ("PXQ"),
    CS("CS"),
    Chat("Chat"),
    Search("Search"),
    Network("NW"),
    Effect("Effect"),
    Goods("Goods"),
    PddUI("PddUI"),
    BS("BS"),
    Uno("Uno"),
    Lego("Lego"),
    SECURE("SECURE"),
    Mall("Mall"),
    Wallet("Wallet"),
    Home("Home"),
    Comment("Comment"),
    Checkout("Checkout"),
    Login("Login"),
    HX("HX"),
    BC("BC"),
    Almighty("Almighty"),
    ACT("ACT"),
    Popup("Popup"),
    Startup("Startup"),
    Subjects("Subjects"),
    Image("Image"),
    DNS("DNS"),
    Personal("Personal"),
    Upgrade("Upgrade"),
    Papm("Papm"),
    Album("Album"),
    Tool("Tool"),
    Order("Order"),
    Map("Map"),
    Elfin("Elfin"),
    Router("Router"),
    STG("STG"),
    Kenit("Kenit"),
    FAS("FAS"),
    HTJ("HTJ"),
    PDC("PDC"),
    PA("PA"),
    Meco("Meco"),
    SA("SA"),
    Bridge("Bridge"),
    Test("Test"),
    IME("IME"),
    Reserved("RV");
    
    public static final Parcelable.Creator<ThreadBiz> CREATOR = new Parcelable.Creator<ThreadBiz>() { // from class: com.xunmeng.pinduoduo.threadpool.ThreadBiz.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public ThreadBiz createFromParcel(Parcel parcel) {
            return ThreadBiz.values()[parcel.readInt()];
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public ThreadBiz[] newArray(int i) {
            return new ThreadBiz[i];
        }
    };
    private final String shortName;

    ThreadBiz(String str) {
        this.shortName = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(ordinal());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getShortName() {
        return this.shortName;
    }
}
