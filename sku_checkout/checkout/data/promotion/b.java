package com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.sku_service.entity.DisplayItem;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    @SerializedName("tag_display_vo")

    /* renamed from: a  reason: collision with root package name */
    public C0873b f21495a;
    @SerializedName("tag_type")
    public int b;
    @SerializedName("extension_map")
    private a l;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("label_type")

        /* renamed from: a  reason: collision with root package name */
        public String f21497a;
        @SerializedName("end_time")
        public long b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String j(List list) {
        if (list != null && !list.isEmpty()) {
            return ((DisplayItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getUrl();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ String k(List list) {
        if (list != null && !list.isEmpty()) {
            return ((DisplayItem) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getText();
        }
        return null;
    }

    public String c() {
        a aVar = this.l;
        if (aVar == null) {
            return null;
        }
        return aVar.f21497a;
    }

    public long d() {
        a aVar = this.l;
        if (aVar == null) {
            return 0L;
        }
        return aVar.b;
    }

    public String e() {
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f21495a).h(c.f21499a).h(d.f21505a).j(null);
    }

    public String f() {
        return (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f21495a).h(e.f21510a).h(f.f21511a).j(null);
    }

    public int g() {
        C0873b c0873b = this.f21495a;
        if (c0873b != null && c0873b.b() != null && com.xunmeng.pinduoduo.aop_defensor.l.u(this.f21495a.b()) > 0) {
            return ((DisplayItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f21495a.b(), 0)).getDisplayType();
        }
        return -1;
    }

    public int h() {
        C0873b c0873b = this.f21495a;
        if (c0873b == null || c0873b.b() == null || com.xunmeng.pinduoduo.aop_defensor.l.u(this.f21495a.b()) <= 0) {
            return 0;
        }
        return ((DisplayItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f21495a.b(), 0)).getWidth();
    }

    public int i() {
        C0873b c0873b = this.f21495a;
        if (c0873b == null || c0873b.b() == null || com.xunmeng.pinduoduo.aop_defensor.l.u(this.f21495a.b()) <= 0) {
            return 0;
        }
        return ((DisplayItem) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f21495a.b(), 0)).getHeight();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku_checkout.checkout.data.promotion.b$b  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0873b {
        @SerializedName("link")

        /* renamed from: a  reason: collision with root package name */
        public String f21498a;
        @SerializedName("display_items")
        private List<DisplayItem> c;

        public List<DisplayItem> b() {
            return this.c;
        }
    }
}
