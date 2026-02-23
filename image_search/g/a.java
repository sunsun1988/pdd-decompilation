package com.xunmeng.pinduoduo.image_search.g;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.xunmeng.core.track.api.IEventTrack;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.GoodsSpecialText;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    public static void a(Context context, com.xunmeng.pinduoduo.app_search_common.f.b bVar) {
        Goods goods = (Goods) bVar.t;
        if (goods == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        String goodsId = goods.getGoodsId();
        String valueOf = String.valueOf(bVar.b);
        l.I(hashMap, "goods_id", goodsId);
        l.I(hashMap, "page_el_sn", "294146");
        l.I(hashMap, "idx", valueOf);
        if (!TextUtils.isEmpty(bVar.d)) {
            l.I(hashMap, "tag_track_info", bVar.d);
        }
        l(goods, hashMap);
        com.xunmeng.android_ui.util.l.a(goods, hashMap);
        NewEventTrackerUtils.appendTrans(hashMap, "ad", goods.ad);
        NewEventTrackerUtils.appendTrans(hashMap, "p_search", goods.p_search);
        if (com.xunmeng.pinduoduo.util.c.b(goods)) {
            EventTrackSafetyUtils.trackEvent(context, EventStat.Event.SEARCH_GOODS_IMPR_AD, hashMap);
        } else {
            EventTrackSafetyUtils.trackEvent(context, EventStat.Event.SEARCH_GOODS_IMPR, hashMap);
        }
    }

    public static Map<String, String> b(Context context, Goods goods, int i, String str) {
        String goodsId = goods.getGoodsId();
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_el_sn", "294146");
        l.I(hashMap, "goods_id", goodsId);
        l.I(hashMap, "idx", String.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            l.I(hashMap, "tag_track_info", str);
        }
        l(goods, hashMap);
        com.xunmeng.android_ui.util.l.a(goods, hashMap);
        NewEventTrackerUtils.appendTrans(hashMap, "ad", goods.ad);
        NewEventTrackerUtils.appendTrans(hashMap, "p_search", goods.p_search);
        if (com.xunmeng.pinduoduo.util.c.b(goods)) {
            EventTrackSafetyUtils.trackEvent(context, EventStat.Event.SEARCH_GOODS_CLICK_AD, hashMap);
        } else {
            EventTrackSafetyUtils.trackEvent(context, EventStat.Event.SEARCH_GOODS_CLICK, hashMap);
        }
        return hashMap;
    }

    public static void c(Fragment fragment, JSONObject jSONObject, JsonElement jsonElement) {
        EventTrackSafetyUtils.with(fragment).append("req_params", (Object) jSONObject).append("p_search", (Object) jsonElement).pddId().op(EventStat.Op.EVENT).subOp("search").track();
    }

    public static void d(Fragment fragment, String str) {
        EventTrackSafetyUtils.with(fragment).pageElSn(470319).append("type", str).click().track();
    }

    public static void e(Fragment fragment, String str) {
        char c;
        int i = l.i(str);
        int i2 = -1;
        if (i != -406040016) {
            if (i != 463403621) {
                if (i == 1365911975 && l.R(str, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (l.R(str, "android.permission.CAMERA")) {
                    c = 0;
                }
                c = 65535;
            }
        } else {
            if (l.R(str, "android.permission.READ_EXTERNAL_STORAGE")) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1 || c == 2) {
                i2 = 1034335;
            }
        } else {
            i2 = 1034332;
        }
        if (i2 > 0) {
            EventTrackSafetyUtils.with(fragment).pageElSn(i2).impr().track();
        }
    }

    public static void f(Fragment fragment, String str, boolean z) {
        char c;
        int i = l.i(str);
        int i2 = -1;
        if (i != -406040016) {
            if (i != 463403621) {
                if (i == 1365911975 && l.R(str, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    c = 2;
                }
                c = 65535;
            } else {
                if (l.R(str, "android.permission.CAMERA")) {
                    c = 0;
                }
                c = 65535;
            }
        } else {
            if (l.R(str, "android.permission.READ_EXTERNAL_STORAGE")) {
                c = 1;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c == 1 || c == 2) {
                if (z) {
                    i2 = 1034336;
                } else {
                    i2 = 1034337;
                }
            }
        } else if (z) {
            i2 = 1034333;
        } else {
            i2 = 1034334;
        }
        if (i2 > 0) {
            EventTrackSafetyUtils.with(fragment).pageElSn(i2).click().track();
        }
    }

    public static void g(Fragment fragment) {
        EventTrackSafetyUtils.with(fragment).pageElSn(8250914).impr().track();
    }

    public static void h(Fragment fragment, int i) {
        int i2;
        IEventTrack.Builder op = EventTrackSafetyUtils.with(fragment).pageElSn(8250914).op(IEventTrack.Op.PRESS);
        if (i == 32) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        op.append("press_type", i2).track();
    }

    public static void i(Fragment fragment, IEventTrack.Op op) {
        EventTrackSafetyUtils.with(fragment).pageElSn(8365816).op(op).track();
    }

    public static void j(Fragment fragment, IEventTrack.Op op) {
        EventTrackSafetyUtils.with(fragment).pageElSn(8365817).op(op).track();
    }

    public static void k(Context context, IEventTrack.Op op, String str, int i) {
        EventTrackSafetyUtils.with(context).pageElSn(8365818).appendSafely("url_multiobj", str).append("idx_multiobj", i).op(op).track();
    }

    private static void l(Goods goods, Map<String, String> map) {
        String tagTrackInfo;
        GoodsSpecialText goodsSpecialText = goods.getGoodsSpecialText();
        if (goodsSpecialText != null && (tagTrackInfo = goodsSpecialText.getTagTrackInfo()) != null && !tagTrackInfo.isEmpty()) {
            l.I(map, "image_tag_track_info", tagTrackInfo);
        }
    }
}
