package com.xunmeng.pinduoduo.goods.w.b;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.goods.entity.l;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.model.n;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    public static String j(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return com.pushsdk.a.d;
                }
                return ImString.get(R.string.goods_detail_text_comment_pgc);
            }
            return ImString.get(R.string.goods_detail_picked_image_desc);
        }
        return ImString.get(R.string.goods_detail_comment_title_new);
    }

    public static ForwardProps a(m mVar, String str, boolean z, String str2, JSONArray jSONArray) {
        if (mVar == null) {
            return null;
        }
        String u = mVar.u();
        String str3 = mVar.ak().d;
        int q = mVar.q();
        List<l> ad = mVar.ad();
        int i = 0;
        com.xunmeng.pinduoduo.goods.share.a d = n.d(mVar, false);
        String d2 = d(u, str3, str, z);
        ForwardProps forwardProps = new ForwardProps(d2);
        forwardProps.setType("pdd_comment_list");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity_style_", 3);
            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, d2);
            jSONObject.put("goods_id", u);
            jSONObject.put("tag_id", str);
            jSONObject.put("top_review_id", str2);
            jSONObject.put("app_fragment_index", "1");
            if (z) {
                i = 1;
            }
            jSONObject.put("only_outer_review", i);
            jSONObject.put("sku_data_key", q);
            jSONObject.put("browser_price_info", JSONFormatUtils.toJson(d));
            if (ad != null && com.xunmeng.pinduoduo.aop_defensor.l.u(ad) > 0) {
                jSONObject.put("goods_sell_points", JSONFormatUtils.toJson(ad));
            }
            if (jSONArray != null) {
                jSONObject.put("review_ids", jSONArray);
            }
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.PagePropsHelper#createCommentListProps", e);
        }
        forwardProps.setProps(jSONObject.toString());
        return forwardProps;
    }

    public static ForwardProps b(m mVar) {
        if (mVar == null) {
            return null;
        }
        String u = mVar.u();
        int q = mVar.q();
        com.xunmeng.pinduoduo.goods.share.a d = n.d(mVar, false);
        ForwardProps forwardProps = new ForwardProps(e(u));
        forwardProps.setType("pdd_goods_chosen_pics");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("activity_style_", 3);
            jSONObject.put("goods_id", u);
            jSONObject.put("sku_data_key", q);
            jSONObject.put("browser_price_info", JSONFormatUtils.toJson(d));
            forwardProps.setProps(jSONObject.toString());
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.PagePropsHelper#createChosenPicProps", e);
        }
        return forwardProps;
    }

    public static ForwardProps c(m mVar, String str, String str2, String str3, boolean z) {
        if (mVar != null && !TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.goods.share.a d = n.d(mVar, true);
            ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps(f(str, str2, str3, z));
            if (url2ForwardProps != null) {
                try {
                    JSONObject a2 = k.a(l(url2ForwardProps.getProps(), "{}"));
                    a2.put("activity_style_", 3);
                    a2.put("browser_price_info", JSONFormatUtils.toJson(d));
                    url2ForwardProps.setProps(a2.toString());
                } catch (JSONException e) {
                    com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.PagePropsHelper#createCommentPgcProps", e);
                }
            }
            return url2ForwardProps;
        }
        return null;
    }

    public static String d(String str, String str2, String str3, boolean z) {
        String str4;
        Uri.Builder appendQueryParameter = r.a("goods_comments.html").buildUpon().appendQueryParameter("goods_id", k(str)).appendQueryParameter("tag_id", k(str3)).appendQueryParameter("mall_id", k(str2));
        if (z) {
            str4 = "1";
        } else {
            str4 = "0";
        }
        return appendQueryParameter.appendQueryParameter("only_outer_review", str4).toString();
    }

    public static String e(String str) {
        return r.a("comm_pictures.html").buildUpon().appendQueryParameter("goods_id", k(str)).toString();
    }

    public static com.xunmeng.pinduoduo.goods.w.a.a g(aa aaVar) {
        com.xunmeng.pinduoduo.goods.w.a.a aVar = new com.xunmeng.pinduoduo.goods.w.a.a();
        if (aaVar != null) {
            aVar.c = aaVar.u();
        }
        return aVar;
    }

    public static com.xunmeng.pinduoduo.goods.w.a.a h(Bundle bundle) {
        com.xunmeng.pinduoduo.goods.w.a.a aVar = new com.xunmeng.pinduoduo.goods.w.a.a();
        int i = bundle.getInt("detail_key_page_type");
        aVar.b = i;
        aVar.f16229a = bundle.getBoolean("detail_key_enable_special_title");
        aVar.e = bundle.getString("detail_key_title_image");
        aVar.d = i(i, bundle.getString("detail_key_title_text"));
        aVar.f = (ForwardProps) bundle.getParcelable("detail_key_forward_props");
        return aVar;
    }

    private static String k(String str) {
        return l(str, com.pushsdk.a.d);
    }

    public static String f(String str, String str2, String str3, boolean z) {
        return r.a(str).buildUpon().appendQueryParameter("show_title_bar", "false").appendQueryParameter("thumb_url", k(str2)).appendQueryParameter("click_url", k(str3)).appendQueryParameter("show_coupon_direct", String.valueOf(z)).toString();
    }

    public static String i(int i, String str) {
        return l(str, j(i));
    }

    private static String l(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        return str;
    }
}
