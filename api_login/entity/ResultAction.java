package com.xunmeng.pinduoduo.api_login.entity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.api_login.interfaces.ILoginAction;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ResultAction implements ILoginAction {
    public static final Parcelable.Creator<ResultAction> CREATOR = new Parcelable.Creator<ResultAction>() { // from class: com.xunmeng.pinduoduo.api_login.entity.ResultAction.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public ResultAction createFromParcel(Parcel parcel) {
            return new ResultAction(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public ResultAction[] newArray(int i) {
            return new ResultAction[i];
        }
    };

    /* renamed from: a  reason: collision with root package name */
    int f6449a;
    Bundle b;

    public ResultAction() {
        this(0, null);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f6449a);
        parcel.writeBundle(this.b);
    }

    public ResultAction(int i, Bundle bundle) {
        this.f6449a = i;
        this.b = bundle;
    }

    public ResultAction(Parcel parcel) {
        this.f6449a = parcel.readInt();
        this.b = parcel.readBundle(getClass().getClassLoader());
    }

    @Override // com.xunmeng.pinduoduo.api_login.interfaces.ILoginAction
    public void c(Activity activity, boolean z, String str) {
    }

    public int d() {
        return this.f6449a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Bundle e() {
        return this.b;
    }
}
