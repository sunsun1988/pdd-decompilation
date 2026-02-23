package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import com.xunmeng.pinduoduo.goods.entity.bubble.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {
    @SerializedName("video")

    /* renamed from: a  reason: collision with root package name */
    public GoodsEntity.GalleryEntity f15804a;
    @SerializedName("picture_list")
    private List<c> f;
    @SerializedName("sell_point_tag_list")
    private List<String> g;
    @SerializedName("head_picture_carousel")
    private List<a> h;
    @SerializedName("picture_content_carousel")
    private List<a> i;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        private List<a.C0663a> c;
        @SerializedName("item_code")
        private String d;
        @SerializedName("avatar_list")
        private List<String> e;
        @SerializedName("display_contents")
        private List<JsonElement> f;

        public List<a.C0663a> b() {
            List<a.C0663a> list = this.c;
            if (list != null) {
                return list;
            }
            List<JsonElement> list2 = this.f;
            if (list2 != null) {
                List<a.C0663a> e = e.e(list2);
                this.c = e;
                return e;
            }
            return null;
        }

        public List<String> a() {
            return this.e;
        }
    }

    public static List<a.C0663a> e(List<JsonElement> list) {
        a.C0663a.C0664a c0664a;
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            JsonElement jsonElement = (JsonElement) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (jsonElement instanceof JsonObject) {
                JsonElement jsonElement2 = ((JsonObject) jsonElement).get("type");
                int i2 = -1;
                if (jsonElement2 instanceof com.google.gson.l) {
                    i2 = ((com.google.gson.l) jsonElement2).getAsInt();
                }
                if (i2 == 3) {
                    a.C0663a.b bVar = (a.C0663a.b) JSONFormatUtils.fromJson(jsonElement, a.C0663a.b.class);
                    if (bVar != null && bVar.b > 0 && bVar.f15798a > 0) {
                        arrayList.add(new a.C0663a(bVar, null, null));
                    }
                } else if (i2 != 1 && i2 != 2) {
                    if (i2 == 4 && (c0664a = (a.C0663a.C0664a) JSONFormatUtils.fromJson(jsonElement, a.C0663a.C0664a.class)) != null) {
                        if (c0664a.f15797a * 1000 > System.currentTimeMillis()) {
                            arrayList.add(new a.C0663a(null, null, c0664a));
                        }
                    }
                } else {
                    l lVar = (l) JSONFormatUtils.fromJson(jsonElement, l.class);
                    if (lVar != null) {
                        arrayList.add(new a.C0663a(null, lVar, null));
                    }
                }
            }
        }
        return arrayList;
    }

    public List<String> b() {
        return this.g;
    }

    public List<a> c() {
        return this.i;
    }

    public List<c> d() {
        return this.f;
    }
}
