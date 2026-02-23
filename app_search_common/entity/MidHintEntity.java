package com.xunmeng.pinduoduo.app_search_common.entity;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class MidHintEntity {
    public static final int TYPE_FILTER = 3;
    public static final int TYPE_IMAGE = 7;
    public static final int TYPE_NEW_SEARCH = 4;
    public static final int TYPE_NOTE_NORMAL_NEW = 10;
    public static final int TYPE_NO_TILE = 1;
    public static final int TYPE_TITLE = 2;
    @SerializedName("ad_idx_type")
    private int adIdxType;
    @SerializedName("item_list")
    private List<a> itemList;
    private transient JsonElement pSearch;
    @SerializedName("pos")
    private int pos;
    @SerializedName("q_search")
    private JsonElement q_search;
    @SerializedName("style")
    private int style;
    @SerializedName("title")
    private String title;
    @SerializedName(alternate = {"expansion_type"}, value = "type")
    private int type;
    @SerializedName("ui_style")
    private int uiStyle;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        @SerializedName("id")

        /* renamed from: a  reason: collision with root package name */
        public String f7784a;
        @SerializedName("name")
        public String b;
        @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
        public String c;
        @SerializedName("pdd_route")
        public String d;
        @SerializedName("filter")
        public String e;
        @SerializedName("q_search")
        public JsonElement f;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            String str = this.b;
            if (str == null ? aVar.b != null : !l.R(str, aVar.b)) {
                return false;
            }
            String str2 = this.f7784a;
            String str3 = aVar.f7784a;
            if (str2 != null) {
                return l.R(str2, str3);
            }
            return str3 == null;
        }

        public int hashCode() {
            int i;
            String str = this.b;
            int i2 = 0;
            if (str != null) {
                i = l.i(str);
            } else {
                i = 0;
            }
            int i3 = i * 31;
            String str2 = this.f7784a;
            if (str2 != null) {
                i2 = l.i(str2);
            }
            return i3 + i2;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        MidHintEntity midHintEntity = (MidHintEntity) obj;
        if (this.type != midHintEntity.type) {
            return false;
        }
        List<a> list = this.itemList;
        List<a> list2 = midHintEntity.itemList;
        if (list != null) {
            return list.equals(list2);
        }
        return list2 == null;
    }

    public static MidHintEntity create(List<String> list, String str, int i, int i2, int i3, int i4) {
        MidHintEntity midHintEntity = new MidHintEntity();
        update(midHintEntity, list, str, i, i2, i3, i4);
        return midHintEntity;
    }

    public List<a> getItemList() {
        if (this.itemList == null) {
            this.itemList = new ArrayList();
        }
        return this.itemList;
    }

    public boolean hasTitle() {
        return !TextUtils.isEmpty(this.title);
    }

    public int hashCode() {
        List<a> list = this.itemList;
        if (list != null) {
            return list.hashCode();
        }
        return 0;
    }

    public boolean needCalculateRemixPos() {
        if (this.adIdxType == 0) {
            return true;
        }
        return false;
    }

    public static void update(MidHintEntity midHintEntity, List<String> list, String str, int i, int i2, int i3, int i4) {
        midHintEntity.setPos(i);
        midHintEntity.setStyle(i3);
        midHintEntity.setTitle(str);
        midHintEntity.setType(i2);
        List<a> itemList = midHintEntity.getItemList();
        itemList.clear();
        int u = l.u(list);
        for (int i5 = 0; i5 < u; i5++) {
            if (i5 != i4) {
                a aVar = new a();
                aVar.b = (String) l.y(list, i5);
                itemList.add(aVar);
            }
        }
    }

    public String getQueryList() {
        List<a> itemList = getItemList();
        if (itemList.isEmpty()) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < l.u(itemList); i++) {
            a aVar = (a) l.y(itemList, i);
            if (aVar != null) {
                sb.append(aVar.b);
                if (i < l.u(itemList) - 1) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    public void setItemList(List<a> list) {
        this.itemList = list;
    }

    public void setPos(int i) {
        this.pos = i;
    }

    public void setStyle(int i) {
        this.style = i;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setpSearch(JsonElement jsonElement) {
        this.pSearch = jsonElement;
    }

    public int getPos() {
        return this.pos;
    }

    public JsonElement getQ_search() {
        return this.q_search;
    }

    public int getStyle() {
        return this.style;
    }

    public String getTitle() {
        return this.title;
    }

    public int getType() {
        return this.type;
    }

    public int getUiStyle() {
        return this.uiStyle;
    }

    public JsonElement getpSearch() {
        return this.pSearch;
    }
}
