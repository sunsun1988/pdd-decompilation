package com.xunmeng.pinduoduo.goods.share;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.goods.helper.IPicShareHelper;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.share.v;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class GoodsDetailPicShareHelper implements IPicShareHelper {
    private final boolean abShareSequence = com.xunmeng.pinduoduo.goods.util.j.bJ();

    private String getTitle(int i) {
        int i2;
        if (i == 2) {
            i2 = R.string.goods_detail_share_video_title;
        } else {
            i2 = R.string.goods_detail_share_pic_title;
        }
        return ImString.getString(i2);
    }

    private String createPddCircle(com.xunmeng.pinduoduo.goods.helper.g gVar, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("title", getTitle(gVar.h));
            jSONObject.put("type", 4);
            jSONObject.put("thumb_url", gVar.c);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sub_title", gVar.f15887a);
            jSONObject2.put("link_url", str);
            jSONObject.put("extra", jSONObject2);
            jSONObject.put("pxq_friends_info", initFriendData(gVar, str));
        } catch (Exception e) {
            Logger.logE("GoodsDetail.GoodsDetailPicShareHelper", "createPddCircle(), e = " + e, "0");
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsDetailPicShareHelper#createPCircle", e);
        }
        return jSONObject.toString();
    }

    private List<AppShareChannel> getShareChannels() {
        ArrayList arrayList = new ArrayList();
        if (!this.abShareSequence) {
            arrayList.add(AppShareChannel.T_WX);
            arrayList.add(AppShareChannel.T_PDD_CIRCLE);
            if (com.xunmeng.pinduoduo.goods.util.j.bm()) {
                arrayList.add(AppShareChannel.T_WX_CIRCLE);
            }
            arrayList.add(AppShareChannel.T_QQ);
            arrayList.add(AppShareChannel.T_QQ_ZONE);
            arrayList.add(AppShareChannel.T_COPY_URL);
        } else {
            arrayList.add(AppShareChannel.T_WX);
            arrayList.add(AppShareChannel.T_COPY_URL);
            arrayList.add(AppShareChannel.T_PDD_CIRCLE);
            arrayList.add(AppShareChannel.T_QQ);
            if (com.xunmeng.pinduoduo.goods.util.j.bm()) {
                arrayList.add(AppShareChannel.T_WX_CIRCLE);
            }
            arrayList.add(AppShareChannel.T_QQ_ZONE);
        }
        return arrayList;
    }

    private JSONObject initFriendData(com.xunmeng.pinduoduo.goods.helper.g gVar, String str) {
        String str2;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("type", 12);
            jSONObject2.put("goods_id", gVar.d);
            StringBuilder sb = new StringBuilder();
            sb.append(getTitle(gVar.h));
            if (TextUtils.isEmpty(gVar.e)) {
                str2 = com.pushsdk.a.d;
            } else {
                str2 = " " + gVar.e;
            }
            sb.append(str2);
            jSONObject2.put("title", sb.toString());
            jSONObject2.put("image_url", gVar.c);
            jSONObject2.put("image_height", gVar.g);
            jSONObject2.put("image_width", gVar.f);
            jSONObject2.put("type", gVar.h);
            jSONObject2.put("link_url", str);
            jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jSONObject2);
        } catch (Exception e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsDetailPicShareHelper#initFriendData", e);
        }
        return jSONObject;
    }

    @Override // com.xunmeng.pinduoduo.goods.helper.IPicShareHelper
    public void doShare(Context context, com.xunmeng.pinduoduo.goods.helper.g gVar) {
        if (x.a(context) && gVar != null) {
            if (!TextUtils.isEmpty(gVar.b) && !TextUtils.isEmpty(gVar.c) && gVar.h != -1) {
                String builder = com.xunmeng.pinduoduo.aop_defensor.r.a(gVar.b).buildUpon().appendQueryParameter("_oak_share_type", String.valueOf(gVar.h)).appendQueryParameter("_oak_share_url", gVar.c).toString();
                ShareService.getInstance().showSharePopup(context, new ai.b().i(builder).g(gVar.f15887a).h(gVar.c).r(createPddCircle(gVar, builder)).a("10014").f(getTitle(gVar.h)).y(gVar.i).A(), getShareChannels(), new com.xunmeng.pinduoduo.share.g() { // from class: com.xunmeng.pinduoduo.goods.share.GoodsDetailPicShareHelper.1
                    @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
                    public void d(AppShareChannel appShareChannel, ai aiVar, v vVar) {
                        if (vVar != null) {
                            vVar.f();
                        }
                    }
                }, null);
                return;
            }
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073EM", "0");
        }
    }
}
