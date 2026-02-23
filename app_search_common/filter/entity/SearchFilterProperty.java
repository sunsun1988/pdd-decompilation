package com.xunmeng.pinduoduo.app_search_common.filter.entity;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class SearchFilterProperty extends d {
    public static final int ITEMS_STYLE_FOLDER = 1;
    public static final int ITEMS_STYLE_NONE = 0;
    private int col_num;
    private String id;
    private List<PropertyItem> items;
    @SerializedName("items_style")
    private int itemsStyle;
    private String name;
    private int select_type;
    @SerializedName("type")
    private String type;
    private transient boolean isFolded = false;
    @SerializedName("click_to_pick")
    private boolean enableDirectClick = false;
    private transient boolean isVisible = true;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class PropertyItem extends d {
        @SerializedName(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA)
        private a data;
        private String filterParamPrefix = com.pushsdk.a.d;
        private com.xunmeng.pinduoduo.app_search_common.entity.b icon;
        private String id;
        private String name;
        private String pic_url;
        private String query;
        private int state;
        private int type;
        private String value;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            PropertyItem propertyItem = (PropertyItem) obj;
            return q.a(this.id, propertyItem.id) && q.a(this.name, propertyItem.name);
        }

        public int hashCode() {
            return q.c(this.id, this.name);
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
        public String getDisplayText() {
            String str = this.name;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public List<b> getDropDownDataList() {
            a aVar = this.data;
            if (aVar != null) {
                return aVar.a();
            }
            return Collections.EMPTY_LIST;
        }

        public String getId() {
            String str = this.id;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        public String getName() {
            String str = this.name;
            if (str == null) {
                return com.pushsdk.a.d;
            }
            return str;
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
        public String getSearchFilterParam() {
            if (TextUtils.isEmpty(this.value)) {
                return this.filterParamPrefix + "," + getId();
            }
            return this.value;
        }

        public void setFilterParamPrefix(String str) {
            this.filterParamPrefix = str;
        }

        public void setIconImage(com.xunmeng.pinduoduo.app_search_common.entity.b bVar) {
            this.icon = bVar;
        }

        public PropertyItem setId(String str) {
            this.id = str;
            return this;
        }

        public PropertyItem setName(String str) {
            this.name = str;
            return this;
        }

        public PropertyItem setQuery(String str) {
            this.query = str;
            return this;
        }

        public void setValue(String str) {
            this.value = str;
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
        public com.xunmeng.pinduoduo.app_search_common.entity.b getIconImage() {
            return this.icon;
        }

        public String getQuery() {
            return this.query;
        }

        public int getState() {
            return this.state;
        }

        public int getType() {
            return this.type;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        @SerializedName("drop_down_list")
        private List<b> b;

        public List<b> a() {
            List<b> list = this.b;
            if (list == null) {
                return Collections.EMPTY_LIST;
            }
            return list;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class b {
        @SerializedName("name")

        /* renamed from: a  reason: collision with root package name */
        public String f7794a;
        @SerializedName("id")
        public String b;
        @SerializedName("value")
        public String c;
        @SerializedName("property_id")
        public String d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SearchFilterProperty searchFilterProperty = (SearchFilterProperty) obj;
        if (l.R("favmall", searchFilterProperty.getType()) && TextUtils.equals(searchFilterProperty.getType(), getType())) {
            return true;
        }
        return q.a(this.id, searchFilterProperty.id) && q.a(this.name, searchFilterProperty.name);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getDisplayText() {
        String str = this.name;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public String getId() {
        String str = this.id;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public List<PropertyItem> getItems() {
        if (this.items == null) {
            this.items = new ArrayList(0);
        }
        return this.items;
    }

    public String getName() {
        String str = this.name;
        if (str == null) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getSearchFilterParam() {
        return "property_tag," + this.id;
    }

    public boolean isSupportMultiSelect() {
        if (this.select_type == 1) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        if (l.R("favmall", getType())) {
            return l.i("favmall");
        }
        String str = this.id;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.name;
        if (str2 != null) {
            i2 = l.i(str2);
        }
        return i3 + i2;
    }

    public void setFolded(boolean z) {
        this.isFolded = z;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setItems(List<PropertyItem> list) {
        this.items = list;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setVisible(boolean z) {
        this.isVisible = z;
    }

    public int getCol_num() {
        return this.col_num;
    }

    public int getItemsStyle() {
        return this.itemsStyle;
    }

    public String getType() {
        return this.type;
    }

    public boolean isFolded() {
        return this.isFolded;
    }

    public boolean isVisible() {
        return this.isVisible;
    }
}
