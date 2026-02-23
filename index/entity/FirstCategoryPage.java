package com.xunmeng.pinduoduo.index.entity;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.google.gson.annotations.SerializedName;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_category.entity.IndexDynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.OperationInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FirstCategoryPage {
    private static final String TAG = "PddHome.FirstCategoryPage";
    public static com.android.efix.a efixTag;
    private transient List<Object> _items;
    private int error_code;
    private String flip;
    @SerializedName("has_more")
    private boolean hasMore = true;
    @SerializedName("intel_req_rules")
    public JsonObject intelReqRule;
    private List<JsonElement> list;
    private List<OperationInfo> opt_infos;
    @SerializedName("org")

    /* renamed from: org  reason: collision with root package name */
    private String f16674org;
    @SerializedName("preload_strategy")
    private b preloadStrategy;
    private String scene_id;
    private String server_time;

    private void realParseItems() throws IllegalArgumentException, JsonSyntaxException, IllegalStateException, ClassCastException, JSONException {
        Gson gson;
        Object fromJson;
        int i;
        Object fromJson2;
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 22162).f1422a) {
            return;
        }
        List<JsonElement> list = this.list;
        if (list != null && l.u(list) > 0) {
            if (com.xunmeng.pinduoduo.net_base.hera.c.c()) {
                gson = JSONFormatUtils.getGson();
            } else {
                gson = new Gson();
            }
            List<Object> arrayList = new ArrayList<>(l.u(this.list));
            Iterator V = l.V(this.list);
            while (V.hasNext()) {
                JsonElement jsonElement = (JsonElement) V.next();
                if (jsonElement instanceof JsonObject) {
                    JsonObject asJsonObject = jsonElement.getAsJsonObject();
                    if (asJsonObject.has("dy_template")) {
                        if (com.xunmeng.pinduoduo.net_base.hera.c.c()) {
                            fromJson = JSONFormatUtils.fromJson(jsonElement, IndexDynamicViewEntity.class);
                        } else {
                            fromJson = gson.fromJson(jsonElement, (Class<Object>) IndexDynamicViewEntity.class);
                        }
                        IndexDynamicViewEntity indexDynamicViewEntity = (IndexDynamicViewEntity) fromJson;
                        if (com.xunmeng.pinduoduo.app_dynamic_view.e.e.b(indexDynamicViewEntity) && com.xunmeng.pinduoduo.app_dynamic_view.a.a.b(indexDynamicViewEntity.getDynamicTemplateEntity())) {
                            arrayList.add(indexDynamicViewEntity);
                        }
                    } else {
                        if (asJsonObject.has("type")) {
                            i = asJsonObject.get("type").getAsInt();
                        } else {
                            i = 0;
                        }
                        if (i == 0) {
                            if (com.xunmeng.pinduoduo.net_base.hera.c.c()) {
                                fromJson2 = JSONFormatUtils.fromJson(jsonElement, com.xunmeng.pinduoduo.app_base_category.entity.a.class);
                            } else {
                                fromJson2 = gson.fromJson(jsonElement, (Class<Object>) com.xunmeng.pinduoduo.app_base_category.entity.a.class);
                            }
                            com.xunmeng.pinduoduo.app_base_category.entity.a aVar = (com.xunmeng.pinduoduo.app_base_category.entity.a) fromJson2;
                            if (asJsonObject.has("ranking_list_tag")) {
                                aVar.rankingListTagTrackInfo = asJsonObject.get("ranking_list_tag").toString();
                            }
                            arrayList.add(aVar);
                        }
                    }
                }
            }
            setItems(arrayList);
            return;
        }
        setItems(new ArrayList<>());
    }

    public List<Goods> getGoodsList() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 22163);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (this._items != null) {
            ArrayList arrayList = new ArrayList(l.u(this._items));
            Iterator V = l.V(this._items);
            while (V.hasNext()) {
                Object next = V.next();
                if (next instanceof Goods) {
                    arrayList.add((Goods) next);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public void parseItems() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 22161).f1422a) {
            return;
        }
        try {
            realParseItems();
        } catch (Exception e) {
            PLog.e(TAG, e);
        }
    }

    public void setError_code(int i) {
        this.error_code = i;
    }

    public void setFlip(String str) {
        this.flip = str;
    }

    public void setItems(List<Object> list) {
        this._items = list;
    }

    public void setOpt_infos(List<OperationInfo> list) {
        this.opt_infos = list;
    }

    public void setScene_id(String str) {
        this.scene_id = str;
    }

    public void setServer_time(String str) {
        this.server_time = str;
    }

    public int getError_code() {
        return this.error_code;
    }

    public String getFlip() {
        return this.flip;
    }

    public List<Object> getItems() {
        return this._items;
    }

    public List<OperationInfo> getOpt_infos() {
        return this.opt_infos;
    }

    public String getOrg() {
        return this.f16674org;
    }

    public List<JsonElement> getOriginalList() {
        return this.list;
    }

    public b getPreloadStrategy() {
        return this.preloadStrategy;
    }

    public String getScene_id() {
        return this.scene_id;
    }

    public String getServer_time() {
        return this.server_time;
    }

    public boolean isHasMore() {
        return this.hasMore;
    }
}
