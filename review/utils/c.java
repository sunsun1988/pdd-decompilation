package com.xunmeng.pinduoduo.review.utils;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.review.entity.PgcGoods;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.share.v;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    public static void a(Context context, com.xunmeng.pinduoduo.review.entity.h hVar, PgcGoods.PgcGoodsData pgcGoodsData, boolean z, boolean z2) {
        String hdUrl;
        String str;
        if (hVar == null || pgcGoodsData == null || (hdUrl = pgcGoodsData.getHdUrl()) == null) {
            return;
        }
        String c = o.c(pgcGoodsData.getGoodsId(), hVar.f19782a, z, z2);
        String str2 = hVar.o;
        if (z) {
            str = ImString.get(R.string.app_review_pgc_single_share_title);
        } else {
            str = ImString.get(R.string.app_review_pgc_share_title);
        }
        String d = p.d(str2, str);
        String d2 = p.d(hVar.h, ImString.get(R.string.app_review_pgc_single_share_title));
        ShareService.getInstance().showSharePopup(context, new ai.b().i(c).g(d2).h(hdUrl).f(d).e(com.xunmeng.pinduoduo.api_review.a.h.a(pgcGoodsData.getGoodsId(), hVar.j)).r(o.d(d, d2, hdUrl, c, false)).A(), c(), new com.xunmeng.pinduoduo.share.g() { // from class: com.xunmeng.pinduoduo.review.utils.c.1
            @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
            public void d(AppShareChannel appShareChannel, ai aiVar, v vVar) {
                vVar.f();
            }
        }, null);
    }

    public static void b(com.xunmeng.pinduoduo.review.entity.h hVar, PgcGoods.PgcGoodsData pgcGoodsData, boolean z, boolean z2) {
        String hdUrl;
        int i;
        if (hVar == null || pgcGoodsData == null || (hdUrl = pgcGoodsData.getHdUrl()) == null) {
            return;
        }
        Message0 message0 = new Message0();
        message0.name = "comm_goods_reviews_change_share_params";
        String c = o.c(pgcGoodsData.getGoodsId(), hVar.f19782a, z, z2);
        String str = hVar.o;
        if (z) {
            i = R.string.app_review_pgc_single_share_title;
        } else {
            i = R.string.app_review_pgc_share_title;
        }
        String d = p.d(str, ImString.get(i));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("title", d);
            jSONObject.put("thumbnailURL", hdUrl);
            jSONObject.put("message", hVar.h);
            jSONObject.put("shareURL", c);
            jSONObject.put("goodsID", pgcGoodsData.getGoodsId());
        } catch (Exception e) {
            Logger.e("CommentPgcShareHelper", e);
        }
        message0.payload = jSONObject;
        MessageCenter.getInstance().send(message0);
    }

    private static List<AppShareChannel> c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AppShareChannel.T_WX);
        arrayList.add(AppShareChannel.T_PDD_CIRCLE);
        arrayList.add(AppShareChannel.T_QQ);
        arrayList.add(AppShareChannel.T_QQ_ZONE);
        arrayList.add(AppShareChannel.T_COPY_URL);
        return arrayList;
    }
}
