package com.xunmeng.pinduoduo.image_search.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.app_search_common.filter.entity.PromotionTextEntity;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends com.xunmeng.pinduoduo.app_search_common.filter.entity.a {
    @SerializedName("is_selected")
    private boolean k;
    @SerializedName("id")
    private String l;
    @SerializedName("value")
    private String m;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    private PromotionTextEntity n;
    @SerializedName(PayChannel.IconContentVO.TYPE_ICON)
    private a o;
    @SerializedName("type")
    private int p;
    @SerializedName("priority")
    private int q;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("not_selected")

        /* renamed from: a  reason: collision with root package name */
        public String f16428a;
        @SerializedName("selected")
        public String b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return this.k == gVar.k && q.a(this.l, gVar.l) && q.a(this.m, gVar.m);
    }

    public int hashCode() {
        return q.c(Boolean.valueOf(this.k), this.l, this.m);
    }

    public static boolean i(g gVar) {
        if (gVar != null && !TextUtils.isEmpty(gVar.f()) && !TextUtils.isEmpty(gVar.g())) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.a
    public String a() {
        String selected;
        PromotionTextEntity promotionTextEntity = this.n;
        if (promotionTextEntity == null || (selected = promotionTextEntity.getSelected()) == null) {
            return com.pushsdk.a.d;
        }
        return selected;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.a
    public String b() {
        String bold;
        PromotionTextEntity promotionTextEntity = this.n;
        if (promotionTextEntity == null || (bold = promotionTextEntity.getBold()) == null) {
            return com.pushsdk.a.d;
        }
        return bold;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.a
    public String c() {
        String unselected;
        PromotionTextEntity promotionTextEntity = this.n;
        if (promotionTextEntity == null || (unselected = promotionTextEntity.getUnselected()) == null) {
            return com.pushsdk.a.d;
        }
        return unselected;
    }

    public void d(boolean z) {
        this.k = z;
        setTemporarySelected(z);
    }

    public boolean e() {
        if (this.p == 3) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getDisplayText() {
        if (this.k) {
            return a();
        }
        return c();
    }

    public void h(g gVar) {
        boolean z = gVar.k;
        this.k = z;
        this.n = gVar.n;
        this.l = gVar.l;
        this.m = gVar.m;
        this.o = gVar.o;
        this.p = gVar.p;
        this.q = gVar.q;
        setTemporarySelected(z);
    }

    public String toString() {
        return "PromotionEntity{isPromotionSelected=" + this.k + ", id='" + this.l + "', value='" + this.m + "', textData=" + this.n + '}';
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public boolean commitSelected(boolean z) {
        boolean commitSelected = super.commitSelected(z);
        this.k = commitSelected;
        return commitSelected;
    }

    public String f() {
        return this.l;
    }

    public String g() {
        return this.m;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getSearchFilterParam() {
        return this.m;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public boolean isSelected() {
        return this.k;
    }

    public a j() {
        return this.o;
    }
}
