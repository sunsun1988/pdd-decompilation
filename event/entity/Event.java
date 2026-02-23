package com.xunmeng.pinduoduo.event.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Event implements Parcelable {
    public static final Parcelable.Creator<Event> CREATOR = new Parcelable.Creator<Event>() { // from class: com.xunmeng.pinduoduo.event.entity.Event.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public Event createFromParcel(Parcel parcel) {
            return new Event(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public Event[] newArray(int i) {
            return new Event[i];
        }
    };
    private boolean e;
    private boolean f;
    private Map<String, String> g;
    private Map<String, String> h;

    private String i(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        sb.append("op=" + ((String) l.h(map, "op")) + ", log_id=" + ((String) l.h(map, "log_id")) + ", page_sn=" + ((String) l.h(map, "page_sn")) + ", page_el_sn=" + ((String) l.h(map, "page_el_sn")) + ", sub_op=" + ((String) l.h(map, "sub_op")));
        sb.append("}");
        return sb.toString();
    }

    public String toString() {
        return "Event{secure=" + this.e + ", fromNative=" + this.f + ", eventData=" + i(this.g) + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.g);
        parcel.writeMap(this.h);
    }

    protected Event(Parcel parcel) {
        boolean z;
        this.g = new HashMap(32);
        this.h = new HashMap();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.e = z;
        this.f = parcel.readByte() != 0;
        parcel.readMap(this.g, String.class.getClassLoader());
        parcel.readMap(this.h, String.class.getClassLoader());
    }

    public Event(Map<String, String> map, boolean z, boolean z2, Map<String, String> map2) {
        this.g = new HashMap(32);
        this.h = new HashMap();
        this.g = map;
        this.e = z;
        this.f = z2;
        this.h = map2;
    }

    public Map<String, String> a() {
        return this.g;
    }

    public Map<String, String> b() {
        return this.h;
    }

    public boolean c() {
        return this.e;
    }

    public boolean d() {
        return this.f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }
}
