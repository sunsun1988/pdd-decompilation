package com.xunmeng.pinduoduo.app_search_common.filter.entity;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends a {
    public String d;
    public boolean e;
    private PromotionTextEntity j;
    private String k;

    public e(String str, PromotionTextEntity promotionTextEntity) {
        this(str, promotionTextEntity, true);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.a
    public String a() {
        String selected;
        PromotionTextEntity promotionTextEntity = this.j;
        if (promotionTextEntity != null && (selected = promotionTextEntity.getSelected()) != null && !selected.isEmpty()) {
            return selected;
        }
        return ImString.get(R.string.search_promotion_sort_text_highlight);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.a
    public String b() {
        String bold;
        PromotionTextEntity promotionTextEntity = this.j;
        if (promotionTextEntity != null && (bold = promotionTextEntity.getBold()) != null && !bold.isEmpty()) {
            return bold;
        }
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.a
    public String c() {
        String unselected;
        PromotionTextEntity promotionTextEntity = this.j;
        if (promotionTextEntity != null && (unselected = promotionTextEntity.getUnselected()) != null && !unselected.isEmpty()) {
            return unselected;
        }
        return ImString.get(R.string.search_promotion_sort_text);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getDisplayText() {
        PromotionTextEntity promotionTextEntity = this.j;
        if (promotionTextEntity == null) {
            return com.pushsdk.a.d;
        }
        return promotionTextEntity.getUnselected();
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.filter.entity.d
    public String getSearchFilterParam() {
        if (!TextUtils.isEmpty(this.k)) {
            return this.k;
        }
        return "promotion," + this.d;
    }

    public e(String str, PromotionTextEntity promotionTextEntity, boolean z) {
        this.d = str;
        this.j = promotionTextEntity;
        this.e = z;
    }

    public e f(PromotionTextEntity promotionTextEntity) {
        this.j = promotionTextEntity;
        return this;
    }

    public e g(String str) {
        this.d = str;
        return this;
    }

    public e h(boolean z) {
        this.e = z;
        return this;
    }

    public e i(String str) {
        this.k = str;
        return this;
    }
}
