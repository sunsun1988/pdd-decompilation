package com.xunmeng.pinduoduo.image_search.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.entity.Goods;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ImageSearchResultEntity extends Goods {
    @SerializedName("prop_tag_list")
    private List<SearchPropTag> e;
    private transient boolean f = false;
    private int g;

    public List<SearchPropTag> c() {
        if (this.e == null) {
            this.e = new ArrayList(0);
        }
        return this.e;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class SearchPropTag {
        private String text;

        public void setText(String str) {
            this.text = str;
        }

        public String getText() {
            return this.text;
        }
    }

    public void b(boolean z) {
        this.f = z;
    }

    public void d(int i) {
        this.g = i;
    }

    public boolean a() {
        return this.f;
    }
}
