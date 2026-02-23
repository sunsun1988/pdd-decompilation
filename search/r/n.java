package com.xunmeng.pinduoduo.search.r;

import android.content.Context;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.entity.header.SearchStarMallAds;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n extends com.xunmeng.pinduoduo.app_search_common.f.a<SearchStarMallAds.MallEntity> {
    @Override // com.xunmeng.pinduoduo.app_search_common.f.a
    public void a(Context context) {
        String str;
        SearchStarMallAds.MallEntity mallEntity = (SearchStarMallAds.MallEntity) this.t;
        if (mallEntity == null) {
            return;
        }
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap("ad_mall", null);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_el_sn", "99579");
        NewEventTrackerUtils.appendTrans(pageMap, "ad", mallEntity.getLogMap());
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "mall_id", mallEntity.getMallId());
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "mall_brand_site", mallEntity.getMallBrandSite());
        if (mallEntity.isLongTxt()) {
            str = "1";
        } else {
            str = "0";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "mallname_overlength", str);
        EventTrackSafetyUtils.trackEvent(context, EventStat.Event.SEARCH_MALL_ADS_IMPR, pageMap);
        List<com.xunmeng.pinduoduo.search.entity.q> goodsList = mallEntity.getGoodsList();
        if (goodsList != null && com.xunmeng.pinduoduo.aop_defensor.l.u(goodsList) >= 4) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(goodsList);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.search.entity.q qVar = (com.xunmeng.pinduoduo.search.entity.q) V.next();
                if (qVar != null) {
                    EventTrackSafetyUtils.with(context).pageElSn(97402).pageSection("ad_mall").appendSafely("ad", (Object) qVar.a()).append("mall_id", mallEntity.getMallId()).appendSafely("goods_id", qVar.getGoodsId()).appendSafely("mall_brand_site", mallEntity.getMallBrandSite()).impr().track();
                }
            }
        }
    }

    public n(SearchStarMallAds.MallEntity mallEntity, String str) {
        super(mallEntity, str);
    }
}
