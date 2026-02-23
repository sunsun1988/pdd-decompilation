package com.xunmeng.pinduoduo.goods.model;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.xunmeng.pdd_av_foundation.live_base_interface.ILiveModuleService;
import com.xunmeng.pinduoduo.goods.entity.GoodsUIResponse;
import com.xunmeng.pinduoduo.goods.entity.LiveSection;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g {
    public static int a(m mVar, Context context, com.xunmeng.pinduoduo.goods.m.b bVar, boolean z) {
        GoodsUIResponse c;
        LiveSection liveSection;
        if (mVar == null || !com.xunmeng.pinduoduo.util.x.a(context) || (c = com.xunmeng.pinduoduo.goods.util.ab.c(mVar)) == null || (liveSection = c.getLiveSection()) == null) {
            return 0;
        }
        return b(mVar, context, liveSection, bVar, z);
    }

    private static int b(m mVar, Context context, LiveSection liveSection, com.xunmeng.pinduoduo.goods.m.b bVar, boolean z) {
        boolean z2;
        boolean z3;
        bVar.z("live_begin");
        ILiveModuleService iLiveModuleService = (ILiveModuleService) Router.build("ILiveModuleService").getModuleService(ILiveModuleService.class);
        int i = 0;
        if (z && !iLiveModuleService.isEnableFloatInFullGoodsDialog() && com.xunmeng.pinduoduo.goods.util.j.bZ()) {
            return 0;
        }
        if (liveSection.getFloatFromType() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (com.xunmeng.pinduoduo.goods.util.j.bZ() && (liveSection.getFloatInfo() instanceof JsonObject)) {
                ((JsonObject) liveSection.getFloatInfo()).add("is_card_style", new com.google.gson.l(Boolean.valueOf(z)));
            }
            iLiveModuleService.showLiveWindowWithData(context, liveSection.getFloatInfo());
            if (liveSection.getFloatInfo() != null) {
                i = 1;
            }
            if (com.xunmeng.pinduoduo.goods.util.j.Z()) {
                com.xunmeng.pinduoduo.goods.m.a.b.c("live_data_new", i);
            }
            bVar.z("live_new_end");
            return i;
        }
        if (liveSection.getOnLive() == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        int[] liveMarkList = liveSection.getLiveMarkList();
        if (!z3 && liveMarkList == null) {
            iLiveModuleService.hideLiveWindow(null);
            bVar.z("live_no_end");
            return 0;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("enter_from_int", 1);
        if (liveMarkList != null) {
            bundle.putIntArray("goods_live_float_tag", liveMarkList);
        }
        bundle.putString("goods_id_string", mVar.u());
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar).h(h.f16064a).h(i.f16065a).j(com.pushsdk.a.d);
        String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(mVar).h(j.f16066a).h(k.f16067a).j(com.pushsdk.a.d);
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("mall_id_string", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            bundle.putString("mall_sn_string", str2);
        }
        iLiveModuleService.showLiveWindow(context, bundle);
        bVar.z("live_old_end");
        return 2;
    }
}
