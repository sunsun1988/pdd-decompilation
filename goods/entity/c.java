package com.xunmeng.pinduoduo.goods.entity;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.goods.entity.GoodsEntity;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends GoodsEntity.GalleryEntity {
    @SerializedName("hide_small_banner")

    /* renamed from: a  reason: collision with root package name */
    public int f15799a;
    @SerializedName("carousel_info")
    public a b;
    @SerializedName("gallery_pic")
    private int d;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName("scale_mode")

        /* renamed from: a  reason: collision with root package name */
        public int f15801a;
        @SerializedName("blank_carousel")
        public int b;
    }

    public boolean c() {
        if (this.d == 1) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.goods.entity.GoodsEntity.GalleryEntity
    public int getWatermark_preview_height() {
        return super.getWatermark_preview_height();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName("section_id")

        /* renamed from: a  reason: collision with root package name */
        public String f15800a;
        @SerializedName("template")
        public com.xunmeng.pinduoduo.goods.helper.b b;
        @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
        public JsonElement c;
        @SerializedName("control")
        public b d;
        @SerializedName("track_list")
        private List<h> g;

        public void f(List<h> list) {
            this.g = list;
        }

        public List<h> e() {
            return this.g;
        }
    }
}
