package com.xunmeng.pinduoduo.search.dislikev2;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20118a;

    public static String b(SearchResultEntity searchResultEntity) {
        String str = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{searchResultEntity}, null, f20118a, true, 22693);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (searchResultEntity == null) {
            return null;
        }
        Goods.CreativeAdInfo creativeAdInfo = searchResultEntity.getCreativeAdInfo();
        if (creativeAdInfo != null) {
            str = creativeAdInfo.getImageUrl();
        }
        if (TextUtils.isEmpty(str)) {
            str = searchResultEntity.getLong_thumb_url();
        }
        if (TextUtils.isEmpty(str)) {
            str = searchResultEntity.getHd_url();
        }
        if (TextUtils.isEmpty(str)) {
            return searchResultEntity.getThumb_url();
        }
        return str;
    }
}
