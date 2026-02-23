package com.xunmeng.pinduoduo.classification.d;

import android.content.Context;
import android.text.TextUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.classification.fragment.SearchCategoryGoodsTabChildFragment;
import com.xunmeng.pinduoduo.classification.viewmodel.SearchCategoryViewModel;
import com.xunmeng.pinduoduo.fragment.PDDTabChildFragment;
import com.xunmeng.pinduoduo.share.AppShareChannel;
import com.xunmeng.pinduoduo.share.ShareService;
import com.xunmeng.pinduoduo.share.ai;
import com.xunmeng.pinduoduo.share.g;
import com.xunmeng.pinduoduo.share.v;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static List<AppShareChannel> b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(AppShareChannel.T_WX);
        arrayList.add(AppShareChannel.T_PDD_CIRCLE);
        arrayList.add(AppShareChannel.T_QQ);
        arrayList.add(AppShareChannel.T_QQ_ZONE);
        arrayList.add(AppShareChannel.T_COPY_URL);
        return arrayList;
    }

    private static ai d(SearchCategoryViewModel searchCategoryViewModel, PDDTabChildFragment pDDTabChildFragment) {
        String str;
        ai A = new ai.b().A();
        String g = searchCategoryViewModel.g();
        String h = h.h(ImString.get(R.string.app_base_category_share_title), g);
        if (pDDTabChildFragment instanceof SearchCategoryGoodsTabChildFragment) {
            str = ((SearchCategoryGoodsTabChildFragment) pDDTabChildFragment).l();
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = ImString.get(R.string.app_base_category_share_logo_url);
        }
        String uri = r.a(com.xunmeng.pinduoduo.classification.l.b.a()).buildUpon().appendQueryParameter("__rp_name", "search_catgoods_tab").appendQueryParameter("opt_id", searchCategoryViewModel.e()).appendQueryParameter("opt1_id", searchCategoryViewModel.c()).appendQueryParameter("opt2_id", searchCategoryViewModel.d()).appendQueryParameter("opt_name", g).appendQueryParameter("opt_g", "1").appendQueryParameter("_x_goods_id", searchCategoryViewModel.j()).appendQueryParameter("_x_link_id", searchCategoryViewModel.u()).appendQueryParameter("opt_type", searchCategoryViewModel.h()).build().toString();
        A.n = h;
        A.q = uri;
        A.o = ImString.get(R.string.app_base_category_share_desc);
        A.p = str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("title", h);
            jSONObject.put("type", 4);
            jSONObject.put("thumb_url", str);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sub_title", ImString.get(R.string.app_base_category_share_desc));
            jSONObject2.put("link_url", uri);
            jSONObject.put("extra", jSONObject2);
            if (com.xunmeng.pinduoduo.classification.j.a.l()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("show_create_group", true);
                jSONObject3.put("type", 8);
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("msg_type", "page_share");
                jSONObject4.put("path", com.xunmeng.pinduoduo.classification.l.b.a());
                jSONObject4.put("title", h);
                jSONObject4.put("description", ImString.get(R.string.app_base_category_share_desc));
                jSONObject4.put("thumb_url", str);
                jSONObject4.put("link_url", uri);
                jSONObject3.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, jSONObject4);
                jSONObject.put("pxq_friends_info", jSONObject3);
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        A.z = jSONObject.toString();
        return A;
    }

    public static String a(String str, AppShareChannel appShareChannel) {
        String str2;
        if (!TextUtils.isEmpty(str) && str.contains("img.yangkeduo.com")) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            if (appShareChannel == AppShareChannel.T_WX) {
                str2 = "!share_v3";
            } else {
                str2 = "!share_v2";
            }
            sb.append(str2);
            return sb.toString();
        }
        return str;
    }

    public static void c(Context context, SearchCategoryViewModel searchCategoryViewModel, PDDTabChildFragment pDDTabChildFragment) {
        ShareService.getInstance().showSharePopup(context, d(searchCategoryViewModel, pDDTabChildFragment), b(), new g() { // from class: com.xunmeng.pinduoduo.classification.d.b.1
            @Override // com.xunmeng.pinduoduo.share.g, com.xunmeng.pinduoduo.share.u
            public void d(AppShareChannel appShareChannel, ai aiVar, v vVar) {
                super.d(appShareChannel, aiVar, vVar);
                aiVar.p = b.a(aiVar.p, appShareChannel);
                vVar.f();
            }
        }, null);
    }
}
