package com.xunmeng.pinduoduo.app_base_photo_browser.transitions;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ViewAttrs implements Parcelable {
    public static final Parcelable.Creator<ViewAttrs> CREATOR = new Parcelable.Creator<ViewAttrs>() { // from class: com.xunmeng.pinduoduo.app_base_photo_browser.transitions.ViewAttrs.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public ViewAttrs createFromParcel(Parcel parcel) {
            return new ViewAttrs(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public ViewAttrs[] newArray(int i) {
            return new ViewAttrs[i];
        }
    };
    public final float height;
    public final int id;
    public final float startX;
    public final float startY;
    public final float width;

    public static int[] getPosition(View view) {
        int[] iArr = new int[2];
        if (view == null) {
            return iArr;
        }
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    public static List<ViewAttrs> getViewAttrs(List<View> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Iterator V = l.V(list);
        int i = 0;
        while (V.hasNext()) {
            View view = (View) V.next();
            if (view != null) {
                int[] position = getPosition(view);
                arrayList.add(new ViewAttrs(i, l.b(position, 0), l.b(position, 1), view.getWidth(), view.getHeight()));
                i++;
            }
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.id);
        parcel.writeFloat(this.startX);
        parcel.writeFloat(this.startY);
        parcel.writeFloat(this.width);
        parcel.writeFloat(this.height);
    }

    public ViewAttrs(int i, float f, float f2, float f3, float f4) {
        this.id = i;
        this.startX = f;
        this.startY = f2;
        this.width = f3;
        this.height = f4;
    }

    protected ViewAttrs(Parcel parcel) {
        this.id = parcel.readInt();
        this.startX = parcel.readFloat();
        this.startY = parcel.readFloat();
        this.width = parcel.readFloat();
        this.height = parcel.readFloat();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
