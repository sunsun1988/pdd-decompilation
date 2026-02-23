package com.xunmeng.pinduoduo.goods.q.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.util.ab;
import com.xunmeng.pinduoduo.goods.util.k;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public List<Goods> f16126a;
    private final String g;
    private String h;
    private final String i;
    private HashMap<String, String> j;
    private boolean k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c(String str, List<Goods> list) {
        this.h = str;
        this.f16126a = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Map<String, String> e() {
        String str;
        if (this.j == null) {
            HashMap<String, String> hashMap = new HashMap<>(8);
            this.j = hashMap;
            l.K(hashMap, "goods_id", this.g);
            l.K(this.j, "list_id", this.h);
            if (!TextUtils.isEmpty(this.i)) {
                l.K(this.j, "province_id", this.i);
            }
            if (!this.k) {
                l.K(this.j, "rec_page", "goods_detail_delivery");
            } else {
                l.K(this.j, "rec_page", "goods_detail_sold_out");
            }
            HashMap<String, String> hashMap2 = this.j;
            if (this.k) {
                str = "no_filter";
            } else {
                str = "can_not_delivery_filter";
            }
            l.K(hashMap2, "filter_name", str);
            l.K(this.j, "app_name", "tips_rec");
        }
        return this.j;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f(Goods goods) {
        List<Goods> list = this.f16126a;
        if (list == null) {
            return -2;
        }
        return list.indexOf(goods);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(m mVar, String str, String str2) {
        boolean z;
        this.g = str;
        this.i = str2;
        if (mVar != null && mVar.X()) {
            z = true;
        } else {
            z = false;
        }
        this.k = z;
        ab.a(mVar);
        if (k.b(mVar)) {
            this.k = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Goods> b() {
        return this.f16126a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String d() {
        return this.h;
    }
}
