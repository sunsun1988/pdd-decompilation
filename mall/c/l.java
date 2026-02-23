package com.xunmeng.pinduoduo.mall.c;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.entity.MallInfo;
import com.xunmeng.pinduoduo.mall.entity.MallDecorationResponse;
import com.xunmeng.pinduoduo.mall.entity.MallPosterInfo;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public am f17446a;
    private Context f;
    private Activity g;

    public static String c(String str, int i, boolean z) {
        return k(str, i, z, null);
    }

    private String h(MallInfo mallInfo, String str, com.xunmeng.pinduoduo.share.ai aiVar, MallDecorationResponse.FavoriteInfo favoriteInfo, boolean z) {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("title", mallInfo.mall_name);
            jSONObject.put("thumb_url", mallInfo.logo);
            jSONObject.put("type", 2);
            jSONObject.put("id", mallInfo.mall_id);
            jSONObject.put("pxq_friends_info", i(aiVar, mallInfo, favoriteInfo));
            JSONObject jSONObject2 = new JSONObject();
            d.a(jSONObject2, "mall_pin_circle_params", str);
            jSONObject.put("pass_through", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            StringBuilder sb = new StringBuilder();
            sb.append("has_decoration=");
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            sb.append(String.valueOf(i));
            jSONObject3.put("url_params", sb.toString());
            jSONObject.put("extra", jSONObject3);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jSONObject.toString();
    }

    private JSONObject i(com.xunmeng.pinduoduo.share.ai aiVar, MallInfo mallInfo, MallDecorationResponse.FavoriteInfo favoriteInfo) {
        String c;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("mall_id", mallInfo.mall_id);
            jSONObject2.put("mall_name", mallInfo.mall_name);
            jSONObject2.put("mall_logo", mallInfo.logo);
            jSONObject2.put("mall_sales", mallInfo.salesTip);
            if (favoriteInfo != null) {
                if (favoriteInfo.isBlur() && !TextUtils.isEmpty(favoriteInfo.getFavCount())) {
                    c = favoriteInfo.getFavCount();
                } else {
                    c = n.c(String.valueOf(favoriteInfo.getUserNumber()));
                }
                jSONObject2.put("mall_fav_info", ImString.format(R.string.app_mall_already_attention, c));
            }
            jSONObject2.put("route_url", aiVar.q);
            jSONObject.put("type", 2);
            jSONObject.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jSONObject2);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jSONObject;
    }

    private com.xunmeng.pinduoduo.share.ai j(Map<String, String> map) {
        String str = "mall_page.html?mall_id=" + ((String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "mall_id")) + "&ts=" + Calendar.getInstance().getTimeInMillis();
        String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "grant_card");
        String str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "share_uin");
        String str4 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "invite_favor_generate_id");
        String str5 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "refer_page_sign");
        String str6 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "msn");
        String str7 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "has_decoration");
        if (!TextUtils.isEmpty(str2)) {
            str = str + "&grant_card=" + str2;
        }
        if (!TextUtils.isEmpty(str3)) {
            str = str + "&share_uin=" + str3;
        }
        if (!TextUtils.isEmpty(str4)) {
            str = str + "&invite_favor_generate_id=" + str4;
        }
        if (!TextUtils.isEmpty(str5)) {
            str = str + "&refer_page_sign=" + str5;
        }
        if (!TextUtils.isEmpty(str7)) {
            str = str + "&has_decoration=" + str7;
        }
        if (!TextUtils.isEmpty(str6)) {
            str = str + "&msn=" + str6;
        }
        String str8 = l() + "/" + str;
        String str9 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "title");
        if (TextUtils.isEmpty(str9)) {
            str9 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "mall_name");
        }
        String str10 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, "description");
        if (TextUtils.isEmpty(str10)) {
            str10 = ImString.get(R.string.app_base_mall_share_desc);
        }
        return new ai.b().f(str9).g(str10).i(str8).A();
    }

    public void b(final MallInfo mallInfo, String str, String str2, String str3, final com.xunmeng.pinduoduo.mall.a.f fVar, MallDecorationResponse.FavoriteInfo favoriteInfo, boolean z, boolean z2, HashMap<String, String> hashMap) {
        final HashMap hashMap2 = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "mall_id", mallInfo.mall_id);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "mall_name", mallInfo.mall_name);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "mall_logo", mallInfo.logo);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "has_decoration", String.valueOf(z ? 1 : 0));
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "refer_page_sign", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "msn", str2);
        }
        if (mallInfo.discount != 0 && !TextUtils.isEmpty(mallInfo.cardName) && !TextUtils.isEmpty(mallInfo.image)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "mall_name", ImString.format(R.string.app_mall_pincard_share_title, n.b(mallInfo.discount)) + mallInfo.mall_name);
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "grant_card", "1");
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "description", ImString.get(R.string.app_mall_pincard_desc));
            if (!TextUtils.isEmpty(com.aimi.android.common.auth.b.N())) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap2, "share_uin", com.aimi.android.common.auth.b.N());
            }
        }
        com.xunmeng.pinduoduo.share.ai j = j(hashMap2);
        j.z = h(mallInfo, str3, j, favoriteInfo, z);
        j.H = hashMap;
        ArrayList arrayList = new ArrayList();
        arrayList.add(AppShareChannel.T_WX);
        arrayList.add(AppShareChannel.T_PDD_CIRCLE);
        arrayList.add(AppShareChannel.T_WX_CIRCLE);
        arrayList.add(AppShareChannel.T_QQ);
        arrayList.add(AppShareChannel.T_QQ_ZONE);
        arrayList.add(AppShareChannel.T_COPY_URL);
        if (!z2 && s.ar()) {
            arrayList.add(AppShareChannel.T_IMAGE);
        }
        ShareService.getInstance().showSharePopup(this.f, j, arrayList, new com.xunmeng.pinduoduo.share.g() { // from class: com.xunmeng.pinduoduo.mall.c.l.1
            @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
            public void d(AppShareChannel appShareChannel, com.xunmeng.pinduoduo.share.ai aiVar, com.xunmeng.pinduoduo.share.v vVar) {
                if (appShareChannel == null) {
                    return;
                }
                if (appShareChannel == AppShareChannel.T_IMAGE) {
                    l.this.f17446a.a(aiVar, vVar, mallInfo.mall_id, fVar);
                } else if (appShareChannel == AppShareChannel.T_IMAGE_WITH_PREVIEW) {
                    l.this.f17446a.a(aiVar, vVar, mallInfo.mall_id, fVar);
                } else {
                    aiVar.p = l.c((String) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap2, "mall_logo"), appShareChannel.tid, true);
                    vVar.f();
                }
            }
        }, null);
    }

    public void d(MallPosterInfo mallPosterInfo) {
        this.f17446a.c(mallPosterInfo);
    }

    public void e(final String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2)) {
            Logger.logE("NewMallShareHelper", "shareCommentPage name is " + str2, "0");
            return;
        }
        String format = ImString.format(R.string.app_mall_comment_share_title, str2);
        String format2 = ImString.format(R.string.app_mall_comment_share_sub_title, new Object[0]);
        com.xunmeng.pinduoduo.share.ai A = new ai.b().f(format).g(format2).i(str3).h(str).A();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", 4);
            jSONObject.put("title", format);
            jSONObject.put("thumb_url", str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", 8);
            jSONObject2.put("show_create_group", true);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("msg_type", "page_share");
            if (!TextUtils.isEmpty(str3)) {
                int indexOf = str3.indexOf(63);
                if (indexOf > 0 && indexOf < com.xunmeng.pinduoduo.aop_defensor.l.m(str3)) {
                    jSONObject3.put("path", com.xunmeng.pinduoduo.aop_defensor.i.b(str3, 0, indexOf));
                } else {
                    jSONObject3.put("path", str3);
                }
            }
            jSONObject3.put("title", format);
            jSONObject3.put("description", format2);
            jSONObject3.put("thumb_url", str);
            jSONObject3.put("link_url", str3);
            jSONObject2.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jSONObject3);
            jSONObject.put("pxq_friends_info", jSONObject2);
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("sub_title", format2);
            jSONObject4.put("link_url", str3);
            jSONObject.put("extra", jSONObject4);
            A.z = jSONObject.toString();
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(AppShareChannel.T_WX);
        arrayList.add(AppShareChannel.T_PDD_CIRCLE);
        arrayList.add(AppShareChannel.T_WX_CIRCLE);
        arrayList.add(AppShareChannel.T_QQ);
        arrayList.add(AppShareChannel.T_QQ_ZONE);
        arrayList.add(AppShareChannel.T_COPY_URL);
        ShareService.getInstance().showSharePopup(this.f, A, arrayList, new com.xunmeng.pinduoduo.share.g() { // from class: com.xunmeng.pinduoduo.mall.c.l.2
            @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
            public void d(AppShareChannel appShareChannel, com.xunmeng.pinduoduo.share.ai aiVar, com.xunmeng.pinduoduo.share.v vVar) {
                aiVar.p = l.c(str, appShareChannel.tid, true);
                vVar.f();
            }
        }, null);
    }

    public l(Context context) {
        this.f = context;
        this.f17446a = new am(context);
    }

    public l(Context context, Activity activity) {
        this.f = context;
        this.g = activity;
        this.f17446a = new am(context, activity);
    }

    private static String k(String str, int i, boolean z, String str2) {
        StringBuilder sb;
        if (!TextUtils.isEmpty(str) && str.contains("img.yangkeduo.com")) {
            if (!TextUtils.isEmpty(str2)) {
                return str + str2;
            }
            String str3 = "!share_v2";
            if (z) {
                sb = new StringBuilder();
                sb.append(str);
                if (i == 1) {
                    str3 = "!share_v3";
                }
            } else {
                sb = new StringBuilder();
                sb.append(str);
                if (i != 5) {
                    str3 = com.pushsdk.a.d;
                }
            }
            sb.append(str3);
            return sb.toString();
        }
        return str;
    }

    private static String l() {
        return ShareService.getInstance().getShareDomain();
    }
}
