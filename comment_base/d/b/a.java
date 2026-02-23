package com.xunmeng.pinduoduo.comment_base.d.b;

import com.android.efix.d;
import com.android.efix.e;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    @SerializedName("result")

    /* renamed from: a  reason: collision with root package name */
    private List<C0594a> f13766a;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.comment_base.d.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0594a {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f13767a;
        @SerializedName("tab_id")
        public String b;
        @SerializedName("title")
        public String c;
        @SerializedName("materials")
        public List<b> d;

        public boolean equals(Object obj) {
            e c = d.c(new Object[]{obj}, this, f13767a, false, 5823);
            if (c.f1422a) {
                return ((Boolean) c.b).booleanValue();
            }
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0594a c0594a = (C0594a) obj;
            return q.a(this.b, c0594a.b) && q.a(this.c, c0594a.c);
        }

        public List<b> g() {
            e c = d.c(new Object[0], this, f13767a, false, 5819);
            if (c.f1422a) {
                return (List) c.b;
            }
            if (this.d == null) {
                this.d = new ArrayList();
            }
            return this.d;
        }

        public int hashCode() {
            e c = d.c(new Object[0], this, f13767a, false, 5827);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            return q.c(this.b, this.c);
        }

        public String toString() {
            e c = d.c(new Object[0], this, f13767a, false, 5831);
            if (c.f1422a) {
                return (String) c.b;
            }
            return "TabData{tabID='" + this.b + "', title='" + this.c + "'}";
        }

        public String e() {
            return this.b;
        }

        public String f() {
            return this.c;
        }
    }
}
