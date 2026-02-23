package com.xunmeng.pinduoduo.app_search_common.entity.sort;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.c;
import com.xunmeng.pinduoduo.basekit.util.q;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends c<C0421a> {

    /* renamed from: a  reason: collision with root package name */
    public transient boolean f7788a = false;
    @SerializedName("selected")
    public boolean b;
    @SerializedName("prompt")
    private int t;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_search_common.entity.sort.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0421a extends c.a {
        @SerializedName("selected")

        /* renamed from: a  reason: collision with root package name */
        public boolean f7789a;
        @SerializedName("detail")
        public String b;

        @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.c.a
        public int hashCode() {
            return q.c(getSearchFilterParam());
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.c.a
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
                return false;
            }
            return q.a(getSearchFilterParam(), ((C0421a) obj).getSearchFilterParam());
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.c
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        a aVar = (a) obj;
        return q.a(Integer.valueOf(o()), Integer.valueOf(aVar.o())) && q.a(getSearchFilterParam(), aVar.getSearchFilterParam()) && q.a(p(), aVar.p()) && q.a(this.f, aVar.f);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.c
    public int hashCode() {
        return q.c(Integer.valueOf(o()), p(), this.f, getSearchFilterParam());
    }

    public boolean c() {
        if (this.t == 1) {
            return true;
        }
        return false;
    }
}
