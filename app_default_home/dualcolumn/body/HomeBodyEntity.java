package com.xunmeng.pinduoduo.app_default_home.dualcolumn.body;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_default_home.entity.HomeGoods;
import com.xunmeng.pinduoduo.app_default_home.util.m;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicTemplateEntity;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.q;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HomeBodyEntity implements Serializable {
    public static final int CARD_TYPE_FILTER = 0;
    public static final int CARD_TYPE_INSERT = 1;
    public static final int CARD_TYPE_IN_SCREEN = 5;
    public static final int TYPE_DYNAMIC = 1;
    public static final int TYPE_GOODS = 0;
    public static final int TYPE_LOADING = -1;
    public static com.android.efix.a efixTag;
    private JsonElement data;
    @SerializedName("card_type")
    public int dyCardType;
    private JsonElement dy_template;
    public transient DynamicViewEntity dynamicViewEntity;
    @SerializedName("feeds_id")
    private String feedsId;
    public transient boolean fromCache;
    public transient boolean fullSpan;
    public transient HomeGoods goods;
    public transient String loadingText;
    @SerializedName("not_take_offset")
    public boolean notTakeOffset;
    public transient int selectRefreshTimes;
    public int type;

    private boolean equals(HomeBodyEntity homeBodyEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homeBodyEntity}, this, efixTag, false, 3542);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (homeBodyEntity == null) {
            return false;
        }
        return isSameFeedsId(homeBodyEntity);
    }

    public static HomeBodyEntity generateLoadingViewData() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, efixTag, true, 3579);
        if (c.f1422a) {
            return (HomeBodyEntity) c.b;
        }
        HomeBodyEntity homeBodyEntity = new HomeBodyEntity();
        homeBodyEntity.type = -1;
        homeBodyEntity.fullSpan = true;
        homeBodyEntity.notTakeOffset = true;
        return homeBodyEntity;
    }

    private boolean isSameFeedsId(HomeBodyEntity homeBodyEntity) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{homeBodyEntity}, this, efixTag, false, 3572);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (homeBodyEntity == null || TextUtils.isEmpty(getFeedsId()) || TextUtils.isEmpty(homeBodyEntity.getFeedsId())) {
            return false;
        }
        return TextUtils.equals(getFeedsId(), homeBodyEntity.getFeedsId());
    }

    public boolean equals(Object obj) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{obj}, this, efixTag, false, 3538);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return equals((HomeBodyEntity) obj);
    }

    public String getFeedsId() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 3567);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(this.feedsId)) {
            return this.feedsId;
        }
        HomeGoods homeGoods = this.goods;
        if (homeGoods != null) {
            return homeGoods.getGoodsId();
        }
        DynamicViewEntity dynamicViewEntity = this.dynamicViewEntity;
        if (dynamicViewEntity != null) {
            return String.valueOf(q.c(dynamicViewEntity.getData(), this.dynamicViewEntity.getDyTemplate()));
        }
        return null;
    }

    public String getGoodsId() {
        HomeGoods homeGoods;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 3565);
        if (c.f1422a) {
            return (String) c.b;
        }
        int i = this.type;
        if (i == 0 && (homeGoods = this.goods) != null) {
            return homeGoods.getGoodsId();
        }
        if (i == 1) {
            return this.feedsId;
        }
        return null;
    }

    public String getModuleSn() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 3575);
        if (c.f1422a) {
            return (String) c.b;
        }
        DynamicViewEntity dynamicViewEntity = this.dynamicViewEntity;
        if (dynamicViewEntity != null) {
            return dynamicViewEntity.getModuleSn();
        }
        return null;
    }

    public String getTemplateSn() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 3573);
        if (c.f1422a) {
            return (String) c.b;
        }
        DynamicViewEntity dynamicViewEntity = this.dynamicViewEntity;
        if (dynamicViewEntity != null) {
            return dynamicViewEntity.getTemplateSn();
        }
        return null;
    }

    public boolean hasCell() {
        HomeGoods homeGoods;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 3562);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (this.type != 0 || (homeGoods = this.goods) == null) {
            return false;
        }
        return homeGoods.hasCell();
    }

    public int hashCode() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 3531);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (com.xunmeng.pinduoduo.app_default_home.util.b.t() && !TextUtils.isEmpty(this.feedsId)) {
            return l.i(this.feedsId);
        }
        DynamicViewEntity dynamicViewEntity = this.dynamicViewEntity;
        if (dynamicViewEntity != null) {
            return dynamicViewEntity.hashCode();
        }
        HomeGoods homeGoods = this.goods;
        if (homeGoods == null) {
            return super.hashCode();
        }
        return homeGoods.hashCode();
    }

    public void parseData() {
        boolean z;
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 3525).f1422a) {
            return;
        }
        int i = this.type;
        if (i == 0) {
            this.goods = (HomeGoods) JSONFormatUtils.fromJson(this.data, HomeGoods.class);
        } else if (i == 1) {
            DynamicViewEntity dynamicViewEntity = new DynamicViewEntity();
            dynamicViewEntity.setData(this.data);
            dynamicViewEntity.setDyTemplate(this.dy_template);
            DynamicTemplateEntity dynamicTemplateEntity = dynamicViewEntity.getDynamicTemplateEntity();
            if (dynamicTemplateEntity != null) {
                z = com.xunmeng.pinduoduo.basekit.util.l.s(dynamicViewEntity.getDynamicTemplateEntity().getFileInfo(), "is_native", false);
            } else {
                z = false;
            }
            if (z || (com.xunmeng.pinduoduo.app_dynamic_view.e.e.b(dynamicViewEntity) && com.xunmeng.pinduoduo.app_dynamic_view.a.a.b(dynamicTemplateEntity))) {
                this.dynamicViewEntity = dynamicViewEntity;
                this.fullSpan = com.xunmeng.pinduoduo.basekit.util.l.s(dynamicTemplateEntity.getFileInfo(), "full_span", false);
                if (!com.xunmeng.pinduoduo.app_default_home.util.b.o()) {
                    m.a(this.dynamicViewEntity);
                }
                if (this.fullSpan && com.xunmeng.pinduoduo.app_default_home.util.c.j()) {
                    this.dynamicViewEntity = null;
                }
            }
        }
    }

    public void setFeedsId(String str) {
        if (!com.android.efix.d.c(new Object[]{str}, this, efixTag, false, 3571).f1422a && !TextUtils.isEmpty(str)) {
            this.feedsId = str;
        }
    }

    public String toSimpleString() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 3585);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "HomeBodyEntity{type=" + this.type + ", card_type=" + this.dyCardType + ", feeds_id=" + this.feedsId + ", goods_id=" + getGoodsId() + ", template_sn=" + getTemplateSn() + '}';
    }

    public String toString() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 3582);
        if (c.f1422a) {
            return (String) c.b;
        }
        return "HomeBodyEntity{type=" + this.type + "card_type=" + this.dyCardType + ", feeds_id=" + this.feedsId + ", data=" + this.data + ", dy_template=" + this.dy_template + ", goods=" + this.goods + ", dynamicViewEntity=" + this.dynamicViewEntity + '}';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isValid() {
        int i = this.type;
        if (i == 0) {
            if (this.goods == null) {
                return false;
            }
            return true;
        } else if (i != 1 || this.dynamicViewEntity == null) {
            return false;
        } else {
            return true;
        }
    }
}
