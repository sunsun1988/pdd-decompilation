package com.xunmeng.pinduoduo.goods.share;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.goods.entity.PgcShareInfo;
import com.xunmeng.pinduoduo.goods.util.ae;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.share.v;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static List<AppShareChannel> c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AppShareChannel.T_WX);
        arrayList.add(AppShareChannel.T_PDD_CIRCLE);
        arrayList.add(AppShareChannel.T_QQ);
        arrayList.add(AppShareChannel.T_QQ_ZONE);
        arrayList.add(AppShareChannel.T_COPY_URL);
        return arrayList;
    }

    public static boolean a(Context context, PgcShareInfo pgcShareInfo) {
        String shareUrl = pgcShareInfo.getShareUrl();
        if (TextUtils.isEmpty(shareUrl)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073ER", "0");
            return false;
        }
        String l = ae.l(pgcShareInfo.getTitle(), ImString.getString((int) R.string.goods_detail_pgc_share_pdd_circle_title));
        String l2 = ae.l(pgcShareInfo.getMessage(), ImString.getString((int) R.string.goods_detail_pgc_share_pdd_circle_sub_title));
        String k = ae.k(pgcShareInfo.getThumbUrl());
        ShareService.getInstance().showSharePopup(context, new ai.b().i(shareUrl).g(l2).h(k).r(p.a(l, l2, k, shareUrl)).f(l).A(), c(), new com.xunmeng.pinduoduo.share.g() { // from class: com.xunmeng.pinduoduo.goods.share.b.1
            @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
            public void d(AppShareChannel appShareChannel, ai aiVar, v vVar) {
                b.b(appShareChannel, aiVar, vVar);
            }
        }, null);
        com.xunmeng.pinduoduo.goods.utils.track.b.b(context).b(3020148).n().p();
        return true;
    }

    public static void b(AppShareChannel appShareChannel, ai aiVar, v vVar) {
        vVar.f();
    }
}
