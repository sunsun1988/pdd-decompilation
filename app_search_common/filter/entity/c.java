package com.xunmeng.pinduoduo.app_search_common.filter.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.d;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c<T extends d> extends d implements com.xunmeng.pinduoduo.app_search_common.filter.e {
    @SerializedName("style")

    /* renamed from: a  reason: collision with root package name */
    private int f7796a;
    @SerializedName("select_type")
    private int b;
    @SerializedName("state")
    private int c;
    @SerializedName("id")
    public String e;
    @SerializedName("type")
    public String f;
    @SerializedName("filter_type")
    public String g;
    @SerializedName("name")
    public String h;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    public String i;
    @SerializedName("value")
    public String j;
    @SerializedName("items")
    protected List<T> k;
    @SerializedName("dataReport")
    public f l;
    @SerializedName("tag")
    public String m;
    @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
    public com.xunmeng.pinduoduo.app_search_common.entity.b n;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        return q.a(this.e, cVar.e) && q.a(this.f, cVar.f) && q.a(this.h, cVar.h) && q.a(this.g, cVar.g);
    }

    public int hashCode() {
        return q.c(this.e, this.f, this.h, this.g);
    }

    public List<T> p() {
        List<T> list = this.k;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public boolean r() {
        if (this.c == 1) {
            return true;
        }
        return false;
    }

    public boolean q() {
        if (s() != null) {
            return true;
        }
        return false;
    }

    public T s() {
        Iterator V = l.V(p());
        while (V.hasNext()) {
            T t = (T) V.next();
            if (t.isTemporarySelected()) {
                return t;
            }
        }
        return null;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a extends d implements com.xunmeng.pinduoduo.app_search_common.filter.e {
        @SerializedName("id")
        public String c;
        @SerializedName("name")
        public String e;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        public String f;
        @SerializedName("value")
        public String g;
        @SerializedName("dataReport")
        public f h;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return q.a(this.c, aVar.c) && q.a(this.e, aVar.e) && q.a(this.g, aVar.g);
        }

        public int hashCode() {
            return q.c(this.c, this.e, this.g);
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.filter.e
        public f d() {
            return this.h;
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
        public String getDisplayText() {
            return this.e;
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
        public String getSearchFilterParam() {
            return this.g;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.e
    public f d() {
        return this.l;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getDisplayText() {
        return this.h;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getSearchFilterParam() {
        return this.j;
    }

    public int o() {
        return this.f7796a;
    }
}
