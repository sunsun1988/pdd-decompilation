package com.xunmeng.pinduoduo.goods.dynamic.b;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.goods.entity.f;
import com.xunmeng.pinduoduo.goods.entity.m;
import com.xunmeng.pinduoduo.goods.entity.section.data.DeliveryCell;
import com.xunmeng.pinduoduo.goods.entity.section.data.DiscountSectionData;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15726a;
    private static final Map<String, Integer> d;

    public static Integer b(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f15726a, true, 7235);
        if (c.f1422a) {
            return (Integer) c.b;
        }
        return (Integer) l.h(d, str);
    }

    public static Class<?> c(String str) {
        Integer b;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f15726a, true, 7237);
        if (c.f1422a) {
            return (Class) c.b;
        }
        if (TextUtils.isEmpty(str) || (b = b(str)) == null) {
            return null;
        }
        switch (p.b(b)) {
            case 16450064:
                return f.class;
            case 16450305:
                return DiscountSectionData.class;
            case 16450309:
                return m.class;
            case 16450311:
                return com.xunmeng.pinduoduo.goods.entity.section.data.d.class;
            case 16450318:
                return DeliveryCell.class;
            default:
                return null;
        }
    }

    static {
        HashMap hashMap = new HashMap(48);
        d = hashMap;
        l.I(hashMap, "template_section", 16514816);
        l.I(hashMap, "space_section", 16515071);
        l.I(hashMap, "price_section", 16449792);
        l.I(hashMap, "sku_preview_section", 16450048);
        l.I(hashMap, "clothes_cross_section", 16450064);
        l.I(hashMap, "info_section", 16450304);
        l.I(hashMap, "discount_section", 16450305);
        l.I(hashMap, "pay_tip_section", 16450306);
        l.I(hashMap, "title_section", 16450307);
        l.I(hashMap, "goods_tip_section", 16450308);
        l.I(hashMap, "cost_tip_section", 16450309);
        l.I(hashMap, "up_property_section", 16450311);
        l.I(hashMap, "brand_section", 16450312);
        l.I(hashMap, "drug_explain_section", 16450313);
        l.I(hashMap, "vip_service_section", 16450314);
        l.I(hashMap, "delivery_time_v2_section", 16450318);
        l.I(hashMap, "service_section", 16450315);
        l.I(hashMap, "insurance_section", 16450316);
        l.I(hashMap, "certificate_3c_section", 16450321);
        l.I(hashMap, "endorse_section", 16450317);
        l.I(hashMap, "rank_section", 16450319);
        l.I(hashMap, "pane_section", 16450320);
        l.I(hashMap, "one_line_text", 16450322);
        l.I(hashMap, "global_logistic_section", 16450560);
        l.I(hashMap, "paid_fav_selected_section", 16450896);
        l.I(hashMap, "group_section", 16451072);
        l.I(hashMap, "wine_section", 16451328);
        l.I(hashMap, "authentic_section", 16451840);
        l.I(hashMap, "comment_section", 16452096);
        l.I(hashMap, "featured_image_section", 16452352);
        l.I(hashMap, "pgc_section", 16452864);
        l.I(hashMap, "bottom_endorse_review_section", 16457728);
        l.I(hashMap, "mall_comment_section", 16453120);
        l.I(hashMap, "mall_qa_section", 16453376);
        l.I(hashMap, "mall_info_section", 16453632);
        l.I(hashMap, "mall_goods_rec_section", 16453888);
        l.I(hashMap, "goods_rec_list_section", 16454144);
        l.I(hashMap, "goods_property_section", 16454400);
        l.I(hashMap, "book_content_section", 16454657);
        l.I(hashMap, "video_section", 16454912);
        l.I(hashMap, "illustration_section", 16455168);
        l.I(hashMap, "decoration_section", 16455424);
        l.I(hashMap, "usage_price_desc_section", 16455680);
    }
}
