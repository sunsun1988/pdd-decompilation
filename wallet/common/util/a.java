package com.xunmeng.pinduoduo.wallet.common.util;

import android.net.Uri;
import android.text.TextUtils;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardEntity;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static com.xunmeng.pinduoduo.popup.highlayer.a.b d(CardEntity cardEntity, String str) {
        String str2;
        String str3 = null;
        if (cardEntity != null) {
            str3 = cardEntity.bankCode;
            str2 = cardEntity.cardType;
        } else {
            str2 = null;
        }
        Uri.Builder buildUpon = r.a(a("user_protocol")).buildUpon();
        if (!TextUtils.isEmpty(str3)) {
            buildUpon.appendQueryParameter("bank_code", str3);
        }
        if (!TextUtils.isEmpty(str2)) {
            buildUpon.appendQueryParameter("card_type", str2);
        }
        if (!TextUtils.isEmpty(str)) {
            buildUpon.appendQueryParameter("from_source", str);
        }
        return com.xunmeng.pinduoduo.popup.j.w().c("wallet_lego_user_protocol_popup").b(buildUpon.toString()).l();
    }

    public static com.xunmeng.pinduoduo.popup.highlayer.a.b f(int i) {
        return e(i, null);
    }

    public static String a(String str) {
        return g() + str + "&rp=0";
    }

    public static String c() {
        return "wallet_basic_business.html?lego_minversion=5.70.0&lego_type=v8&lego_ssr_api=%2Fapi%2Fwallet_basic_business%2Fget_config%2F".concat("bank_card_detail").concat("&rp=0");
    }

    public static com.xunmeng.pinduoduo.popup.highlayer.a.b e(int i, String str) {
        Uri.Builder buildUpon = r.a(a("card_desp_pop")).buildUpon();
        buildUpon.appendQueryParameter("type", String.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            buildUpon.appendQueryParameter("lang", str);
        }
        return com.xunmeng.pinduoduo.popup.j.w().c("wallet_lego_card_popup").b(buildUpon.toString());
    }

    private static String g() {
        return Configuration.getInstance().getConfiguration("wallet.lego_url_prefix", "wallet_basic_business.html?lego_minversion=5.60.0&lego_type=v8&lego_ssr_api=%2Fapi%2Fwallet_basic_business%2Fget_config%2F");
    }

    public static String b() {
        return "wallet_basic_business.html?lego_minversion=5.79.0&lego_type=v8&lego_ssr_api=%2Fapi%2Fwallet_basic_business%2Fget_config%2Fidentity_verify&rp=0";
    }
}
