package com.xunmeng.pinduoduo.app_search_common.hot;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ShadeQueryEntity implements Serializable {
    private static final long serialVersionUID = -6488858751891462664L;
    @SerializedName("cate1id")
    private long cate1id;
    @SerializedName("icon_mask")
    private int iconMaskType;
    @SerializedName("op_type")
    private int opType;
    @SerializedName("q_search")
    private JsonElement q_search;
    @SerializedName("query")
    private String query;
    @SerializedName("query_reason")
    private String queryReason;
    @SerializedName("type")
    private int type;
    @SerializedName(BaseFragment.EXTRA_KEY_PUSH_URL)
    private String url;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ShadeQueryEntity shadeQueryEntity = (ShadeQueryEntity) obj;
        if (this.type != shadeQueryEntity.type) {
            return false;
        }
        String str = this.query;
        if (str == null ? shadeQueryEntity.query != null : !l.R(str, shadeQueryEntity.query)) {
            return false;
        }
        String str2 = this.url;
        String str3 = shadeQueryEntity.url;
        if (str2 != null) {
            return l.R(str2, str3);
        }
        return str3 == null;
    }

    public int hashCode() {
        int i;
        String str = this.query;
        int i2 = 0;
        if (str != null) {
            i = l.i(str);
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.url;
        if (str2 != null) {
            i2 = l.i(str2);
        }
        return ((i3 + i2) * 31) + this.type;
    }

    public void setQuery(String str) {
        this.query = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public long getCate1id() {
        return this.cate1id;
    }

    public int getIconMaskType() {
        return this.iconMaskType;
    }

    public int getOpType() {
        return this.opType;
    }

    public JsonElement getQ_search() {
        return this.q_search;
    }

    public String getQuery() {
        return this.query;
    }

    public String getQueryReason() {
        return this.queryReason;
    }

    public int getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }
}
