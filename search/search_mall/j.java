package com.xunmeng.pinduoduo.search.search_mall;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.q;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.search.entity.SearchDynamicViewEntity;
import com.xunmeng.pinduoduo.search.entity.v;
import com.xunmeng.pinduoduo.search.s.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j implements com.xunmeng.pinduoduo.search.k.b {
    @SerializedName("query_mode")
    private String h;
    @SerializedName("flip")
    private String i;
    @SerializedName("items")
    private List<JsonElement> j;
    private transient List<com.xunmeng.pinduoduo.search.search_mall.a> k;
    @SerializedName("p_search")
    private JsonElement l;
    @SerializedName("rn")
    private String m;
    @SerializedName("filter")
    private v n;
    @SerializedName("dynamic_filter_bars")
    private com.xunmeng.pinduoduo.search.entity.d o;
    @SerializedName("hide_sort_bar")
    private boolean p;
    @SerializedName("search_ext")
    private com.xunmeng.pinduoduo.search.entity.a q;
    @SerializedName("landing_page")
    private String r;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("bg_default")
        private boolean A;
        @SerializedName("list_type")
        private String B;
        @SerializedName("goods_list")
        private List<Goods> C;
        @SerializedName("display_items_1")
        private List<com.xunmeng.pinduoduo.search.common_mall.ui_tag.g> D;
        @SerializedName("display_items_2")
        private List<com.xunmeng.pinduoduo.search.common_mall.ui_tag.g> E;
        @SerializedName("display_items_2_v2")
        private List<com.xunmeng.pinduoduo.search.common_mall.ui_tag.g> F;
        @SerializedName("points")
        private k G;
        @SerializedName("has_same_name")
        private boolean H;
        @SerializedName("pdd_route_name")
        private String I;
        @SerializedName("mall_board")
        private c J;
        @SerializedName("same_name_flip")
        private String K;
        @SerializedName("p_search")
        private JsonElement L;
        private boolean M = true;
        private transient boolean N;
        @SerializedName("mall_id")
        private String v;
        @SerializedName("mall_type")
        private String w;
        @SerializedName("mall_logo")
        private String x;
        @SerializedName("pdd_route")
        private String y;
        @SerializedName("bg_image")
        private String z;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return q.a(this.v, aVar.v) && q.a(this.w, aVar.w);
        }

        public int hashCode() {
            return q.c(this.v, this.w);
        }

        public List<com.xunmeng.pinduoduo.search.common_mall.ui_tag.g> p() {
            if (this.D == null) {
                this.D = new ArrayList();
            }
            if (!this.D.isEmpty()) {
                Iterator V = l.V(this.D);
                while (true) {
                    if (!V.hasNext()) {
                        break;
                    }
                    com.xunmeng.pinduoduo.search.common_mall.ui_tag.g gVar = (com.xunmeng.pinduoduo.search.common_mall.ui_tag.g) V.next();
                    if (gVar != null && gVar.s()) {
                        gVar.p(true);
                        break;
                    }
                }
            }
            return this.D;
        }

        public boolean u() {
            com.xunmeng.pinduoduo.search.common_mall.ui_tag.g gVar;
            if (this.N) {
                return true;
            }
            List<com.xunmeng.pinduoduo.search.common_mall.ui_tag.g> list = this.D;
            boolean z = false;
            if (list != null && l.u(list) != 0) {
                Iterator V = l.V(this.D);
                while (V.hasNext() && ((gVar = (com.xunmeng.pinduoduo.search.common_mall.ui_tag.g) V.next()) == null || !gVar.s() || !(z = gVar.t()))) {
                }
                this.N = z;
            }
            return z;
        }

        public List<com.xunmeng.pinduoduo.search.common_mall.ui_tag.g> q() {
            List<com.xunmeng.pinduoduo.search.common_mall.ui_tag.g> list;
            if (u.q() && (list = this.F) != null && !list.isEmpty()) {
                return this.F;
            }
            if (this.E == null) {
                this.E = Collections.emptyList();
            }
            return this.E;
        }

        public void c(boolean z) {
            this.M = z;
        }

        public void m(boolean z) {
            this.H = z;
        }

        public void t(boolean z) {
            this.N = z;
        }

        public boolean a() {
            return this.A;
        }

        public boolean b() {
            return this.M;
        }

        public String d() {
            return this.z;
        }

        public String e() {
            return this.v;
        }

        public String f() {
            return this.x;
        }

        public String g() {
            return this.y;
        }

        public String h() {
            return this.B;
        }

        public List<Goods> i() {
            return this.C;
        }

        public String j() {
            return this.w;
        }

        public c k() {
            return this.J;
        }

        public boolean l() {
            return this.H;
        }

        public String n() {
            return this.K;
        }

        public JsonElement o() {
            return this.L;
        }

        public k r() {
            return this.G;
        }

        public String s() {
            return this.I;
        }
    }

    private void t(String str, SearchDynamicViewEntity searchDynamicViewEntity) {
        if (searchDynamicViewEntity == null) {
            return;
        }
        if (l.R(SearchDynamicViewEntity.DOMINO_MALL_TOP_LIST_LEGO, str)) {
            searchDynamicViewEntity.setDominoLego(true);
        }
        com.xunmeng.pinduoduo.search.lego.i.e(searchDynamicViewEntity, 1);
    }

    public List<com.xunmeng.pinduoduo.search.search_mall.a> d() {
        if (this.j == null) {
            return new ArrayList();
        }
        if (this.k == null) {
            this.k = new ArrayList();
        }
        Iterator V = l.V(this.j);
        while (V.hasNext()) {
            JsonElement jsonElement = (JsonElement) V.next();
            if (jsonElement != null) {
                String s = s(jsonElement);
                com.xunmeng.pinduoduo.search.search_mall.a aVar = new com.xunmeng.pinduoduo.search.search_mall.a();
                if (s != null) {
                    SearchDynamicViewEntity searchDynamicViewEntity = (SearchDynamicViewEntity) JSONFormatUtils.fromJson(jsonElement, SearchDynamicViewEntity.class);
                    t(s, searchDynamicViewEntity);
                    if (com.xunmeng.pinduoduo.app_dynamic_view.e.e.b(searchDynamicViewEntity)) {
                        aVar.g(searchDynamicViewEntity);
                        this.k.add(aVar);
                    }
                } else {
                    aVar.i((a) JSONFormatUtils.fromJson(jsonElement, a.class));
                    this.k.add(aVar);
                }
            }
        }
        return this.k;
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public String getBrandSearchTips() {
        com.xunmeng.pinduoduo.search.entity.a aVar = this.q;
        if (aVar != null) {
            return aVar.c();
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public String getSearchTips() {
        com.xunmeng.pinduoduo.search.entity.a aVar = this.q;
        if (aVar != null) {
            return aVar.d();
        }
        return null;
    }

    private String s(JsonElement jsonElement) {
        if (jsonElement.isJsonObject()) {
            JsonElement jsonElement2 = ((JsonObject) jsonElement).get("dy_template");
            if (jsonElement2 instanceof JsonObject) {
                JsonElement jsonElement3 = ((JsonObject) jsonElement2).get("template_sn");
                if (jsonElement3.isJsonPrimitive()) {
                    try {
                        return jsonElement3.getAsString();
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public com.xunmeng.pinduoduo.search.entity.a.a getFilterTips() {
        return com.xunmeng.pinduoduo.search.k.c.b(this);
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public List getRichSortTips() {
        return com.xunmeng.pinduoduo.search.k.c.a(this);
    }

    public String a() {
        return this.h;
    }

    public String b() {
        return this.i;
    }

    public String c() {
        return this.m;
    }

    public List<com.xunmeng.pinduoduo.search.search_mall.a> e() {
        return this.k;
    }

    public JsonElement f() {
        return this.l;
    }

    public String g() {
        return this.r;
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public com.xunmeng.pinduoduo.search.entity.d getDynamicFilterBars() {
        return this.o;
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public v getFilter() {
        return this.n;
    }

    @Override // com.xunmeng.pinduoduo.search.k.b
    public boolean isHideSortBar() {
        return this.p;
    }
}
