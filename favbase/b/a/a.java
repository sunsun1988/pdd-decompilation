package com.xunmeng.pinduoduo.favbase.b.a;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    @SerializedName("result")

    /* renamed from: a  reason: collision with root package name */
    public b f15002a;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.favbase.b.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0637a {

        /* renamed from: a  reason: collision with root package name */
        public transient String f15003a;
        @SerializedName("goods_id")
        public String b;
        @SerializedName("image_url")
        public String c;
        @SerializedName("price")
        public long d;
        @SerializedName("link_url")
        public String e;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public transient String f15004a;
        public transient String b;
        @SerializedName("cat_id")
        public String c;
        @SerializedName("cat_name")
        public String d;
        @SerializedName("goods_detail_list")
        private List<C0637a> g;

        public List<C0637a> e() {
            List<C0637a> list = this.g;
            if (list == null) {
                return Collections.EMPTY_LIST;
            }
            return list;
        }

        public void f(String str) {
            List<C0637a> list = this.g;
            if (list != null) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    C0637a c0637a = (C0637a) V.next();
                    if (c0637a != null) {
                        c0637a.f15003a = str;
                    }
                }
            }
            this.f15004a = str;
        }
    }
}
