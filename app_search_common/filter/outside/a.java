package com.xunmeng.pinduoduo.app_search_common.filter.outside;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.google.gson.l;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.c;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.f;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends c<C0422a> {
    @SerializedName("grouped_items")
    private List<b> A;
    @SerializedName("col_num")

    /* renamed from: a  reason: collision with root package name */
    public int f7799a;
    public transient boolean b;
    public transient int c;
    public transient boolean t;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_search_common.filter.outside.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0422a extends c.a {
        @SerializedName("guide")

        /* renamed from: a  reason: collision with root package name */
        public String f7800a;
        public transient int b;
        public transient String i;
        public transient String j;
        public transient boolean k;
        public transient int l;
        public transient boolean m;
        public transient boolean n;

        @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.c.a
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C0422a c0422a = (C0422a) obj;
            return TextUtils.equals(this.c, c0422a.c) && TextUtils.equals(getDisplayText(), c0422a.getDisplayText()) && TextUtils.equals(this.f7800a, c0422a.f7800a);
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.c.a
        public int hashCode() {
            return q.c(this.c, getDisplayText(), this.f7800a);
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.c.a, com.xunmeng.pinduoduo.app_search_common.filter.e
        public f d() {
            int i;
            String displayText;
            if (this.h == null && ((i = this.b) == 2 || i == 4)) {
                f fVar = new f();
                f.a aVar = new f.a();
                aVar.f7798a = 470733;
                String str = this.c;
                if (str != null) {
                    HashMap hashMap = new HashMap();
                    l lVar = new l((Number) Integer.valueOf(this.b));
                    l lVar2 = new l(str);
                    if (getDisplayText() == null) {
                        displayText = com.pushsdk.a.d;
                    } else {
                        displayText = getDisplayText();
                    }
                    l lVar3 = new l(displayText);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "style", lVar);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "id", lVar2);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", lVar3);
                    if (this.j != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ref_id", new l(this.j));
                    }
                    if (this.i != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "val_id_list", new l(this.i));
                    }
                    aVar.c(hashMap);
                    fVar.f7797a = aVar;
                    this.h = fVar;
                }
            }
            return super.d();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.c
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return TextUtils.equals(this.e, aVar.e) && TextUtils.equals(getDisplayText(), aVar.getDisplayText()) && TextUtils.equals(getSearchFilterParam(), aVar.getSearchFilterParam()) && TextUtils.equals(this.f, aVar.f);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.c
    public int hashCode() {
        return q.c(this.e, getDisplayText(), getSearchFilterParam(), this.f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.c, com.xunmeng.pinduoduo.app_search_common.filter.e
    public f d() {
        String displayText;
        String str = this.e;
        if (this.l == null && str != null) {
            f fVar = new f();
            f.a aVar = new f.a();
            f.a aVar2 = new f.a();
            aVar.f7798a = 5322245;
            aVar2.f7798a = 470733;
            HashMap hashMap = new HashMap();
            l lVar = new l((Number) Integer.valueOf(o()));
            l lVar2 = new l(str);
            if (getDisplayText() == null) {
                displayText = com.pushsdk.a.d;
            } else {
                displayText = getDisplayText();
            }
            l lVar3 = new l(displayText);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "style", lVar);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "id", lVar2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "type", lVar3);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "ref_id", lVar2);
            if (this.k != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "val_id_list", new l(x(this.k)));
            }
            aVar.c(hashMap);
            aVar2.c(hashMap);
            fVar.f7797a = aVar;
            if ((this.k != null && o() == 2) || (this.A != null && o() == 4)) {
                fVar.b = aVar2;
            }
            this.l = fVar;
        }
        return super.d();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.c
    public List<C0422a> p() {
        String x = x(this.k);
        if (this.k != null) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.k); i++) {
                C0422a c0422a = (C0422a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.k, i);
                c0422a.b = o();
                c0422a.j = this.e;
                c0422a.i = x;
            }
        }
        return super.p();
    }

    public String x(List<C0422a> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                arrayList.add(((C0422a) V.next()).c);
            }
            return JSONFormatUtils.toJson(arrayList);
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.c
    public int o() {
        int o = super.o();
        if (o == 0) {
            return 1;
        }
        return o;
    }

    public boolean v() {
        if (o() != 3 && !com.xunmeng.pinduoduo.aop_defensor.l.R("merge_pay", this.g)) {
            return false;
        }
        return true;
    }

    public boolean w() {
        int o = o();
        if (o != 2 && o != 4) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.c
    /* renamed from: y */
    public C0422a s() {
        List<C0422a> d;
        if (z()) {
            List<b> u = u();
            C0422a c0422a = null;
            if (u != null && !u.isEmpty()) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(u);
                while (V.hasNext()) {
                    b bVar = (b) V.next();
                    if (bVar != null && (d = bVar.d()) != null && !d.isEmpty()) {
                        Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
                        while (true) {
                            if (!V2.hasNext()) {
                                break;
                            }
                            C0422a c0422a2 = (C0422a) V2.next();
                            if (c0422a2 != null && c0422a2.isTemporarySelected()) {
                                c0422a = c0422a2;
                                break;
                            }
                        }
                    }
                }
            }
            return c0422a;
        }
        return (C0422a) super.s();
    }

    public boolean z() {
        if (o() == 4) {
            return true;
        }
        return false;
    }

    public List<b> u() {
        return this.A;
    }
}
