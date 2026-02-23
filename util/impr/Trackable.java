package com.xunmeng.pinduoduo.util.impr;

import android.os.SystemClock;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class Trackable<T> {
    public long elaspedTime;
    public String listId;
    public T t;
    public long time;

    public Trackable(T t) {
        this(t, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        Trackable trackable = (Trackable) obj;
        T t = this.t;
        if (t == null ? trackable.t == null : t.equals(trackable.t)) {
            String str = this.listId;
            String str2 = trackable.listId;
            if (str != null) {
                if (l.R(str, str2)) {
                    return true;
                }
            } else if (str2 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i;
        T t = this.t;
        int i2 = 0;
        if (t != null) {
            i = l.q(t);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str = this.listId;
        if (str != null) {
            i2 = l.i(str);
        }
        return i3 + i2;
    }

    public String toString() {
        T t = this.t;
        if (t == null) {
            return "null";
        }
        return t.toString();
    }

    public Trackable(T t, String str) {
        this.elaspedTime = 0L;
        this.t = t;
        this.listId = str;
        this.time = SystemClock.uptimeMillis();
    }

    public void track() {
    }
}
