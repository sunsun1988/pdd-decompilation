package com.xunmeng.pinduoduo.category.entity;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_category.entity.IndexDynamicViewEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.e.e;
import com.xunmeng.pinduoduo.app_search_common.entity.c;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.OperationInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    @SerializedName("flip")

    /* renamed from: a  reason: collision with root package name */
    public String f8938a;
    @SerializedName(Consts.ERRPR_CODE)
    public int b;
    @SerializedName("scene_id")
    public String c;
    @SerializedName("pre_load")
    public c d;
    @SerializedName("org")
    public String e;
    @SerializedName("preload_strategy")
    public b f;
    @SerializedName("opt_infos")
    private List<OperationInfo> k;
    @SerializedName("goods_list")
    private List<JsonElement> l;
    @SerializedName("has_more")
    private boolean m = true;
    private transient List<Object> n = new ArrayList();
    private transient List<Goods> o = new ArrayList();

    private List<Goods> p(List<Object> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Object next = V.next();
                if (next instanceof Goods) {
                    arrayList.add((Goods) next);
                }
            }
        }
        return arrayList;
    }

    private int q(JsonObject jsonObject) {
        if (jsonObject != null) {
            if (jsonObject.has("type")) {
                return jsonObject.get("type").getAsInt();
            }
            return 0;
        }
        return -1;
    }

    private void r(List<Object> list, JsonObject jsonObject, int i) {
        CategoryGoods categoryGoods;
        if (jsonObject.has("dy_template")) {
            IndexDynamicViewEntity indexDynamicViewEntity = (IndexDynamicViewEntity) JSONFormatUtils.fromJson(jsonObject, IndexDynamicViewEntity.class);
            if (e.b(indexDynamicViewEntity)) {
                if (com.xunmeng.pinduoduo.app_dynamic_view.a.a.b(indexDynamicViewEntity.getDynamicTemplateEntity())) {
                    list.add(indexDynamicViewEntity);
                    return;
                }
                return;
            }
        }
        if (i == 0 && (categoryGoods = (CategoryGoods) JSONFormatUtils.fromJson(jsonObject, CategoryGoods.class)) != null) {
            if (jsonObject.has("ranking_list_tag")) {
                categoryGoods.rankingListTagTrackInfo = jsonObject.get("ranking_list_tag").toString();
            }
            list.add(categoryGoods);
        }
    }

    public void j() {
        List<JsonElement> list = this.l;
        CollectionUtils.removeNull(list);
        if (list != null && l.u(list) != 0) {
            ArrayList arrayList = new ArrayList(l.u(list));
            Iterator V = l.V(list);
            while (V.hasNext()) {
                JsonElement jsonElement = (JsonElement) V.next();
                if (jsonElement instanceof JsonObject) {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    r(arrayList, asJsonObject, q(asJsonObject));
                }
            }
            this.n.clear();
            this.n.addAll(arrayList);
            this.o.clear();
            this.o.addAll(p(arrayList));
        }
    }

    public List<Object> g() {
        return this.n;
    }

    public List<OperationInfo> h() {
        return this.k;
    }

    public boolean i() {
        return this.m;
    }
}
