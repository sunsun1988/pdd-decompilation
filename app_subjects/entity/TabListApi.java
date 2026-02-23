package com.xunmeng.pinduoduo.app_subjects.entity;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class TabListApi {
    private static final int NO_DANMU = 0;
    private transient List<TabEntity> _real_tab_list;
    public BrandActivityTheme activity_scene;
    private int allow_show_danmu = 0;
    public long end_time;
    public JsonObject ext;
    public String id;
    public String name;
    public NavigationInfo navigation_item_info;
    public long start_time;
    public List<JsonElement> tab_list;
    public TabTopInfo top_info;

    private String getFiveTabString() {
        if (this._real_tab_list == null) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < Math.min(l.u(this._real_tab_list), 5); i++) {
            sb.append(l.y(this._real_tab_list, i));
            sb.append(",");
        }
        return sb.toString();
    }

    public void parseTabList() {
        List<JsonElement> list = this.tab_list;
        if (list != null) {
            int u = l.u(list);
            ArrayList arrayList = new ArrayList(u);
            for (int i = 0; i < u; i++) {
                arrayList.add((TabEntity) JSONFormatUtils.fromJson((JsonElement) l.y(this.tab_list, i), TabEntity.class));
            }
            setTabList(arrayList);
        }
    }

    public boolean showDanmu() {
        if (this.allow_show_danmu != 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        return "TabListApi{name='" + this.name + "', _real_tab_list={" + getFiveTabString() + "}}";
    }

    public void setTabList(List<TabEntity> list) {
        this._real_tab_list = list;
    }

    public List<TabEntity> getTabList() {
        return this._real_tab_list;
    }
}
