package com.xunmeng.pinduoduo.wallet.common.a;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    public static String b(int i, int i2) {
        return a(i, i2, null);
    }

    public static String j(String str, String str2) {
        return ImString.format(R.string.wallet_common_card_desc, str, str2);
    }

    public static String k(String str, String str2) {
        return ImString.format(R.string.wallet_common_card_desc_no_blank, str, str2);
    }

    public static String c(CardInfo cardInfo) {
        return a(cardInfo.cardType, cardInfo.cardScene, cardInfo.getCardShort());
    }

    public static String d(String str, String str2, String str3) {
        return j(str, str2) + g(str3);
    }

    public static String f(String str, String str2, String str3) {
        return k(str, str2) + i(str3);
    }

    public static String l(CardInfo cardInfo, boolean z) {
        String str;
        if (cardInfo == null) {
            return null;
        }
        String str2 = cardInfo.bankShort;
        String str3 = com.pushsdk.a.d;
        if (str2 != null) {
            str = cardInfo.bankShort;
        } else {
            str = com.pushsdk.a.d;
        }
        String c = c(cardInfo);
        if (cardInfo.cardEnc != null) {
            str3 = cardInfo.cardEnc;
        }
        if (z) {
            return d(str, c, str3);
        }
        return j(str, c);
    }

    public static String a(int i, int i2, String str) {
        int i3;
        if (!TextUtils.isEmpty(str)) {
            if (l.R(str, " ")) {
                return com.pushsdk.a.d;
            }
            return str;
        } else if (i2 == 1) {
            return ImString.getString((int) R.string.wallet_common_card_type_desc_foreign);
        } else {
            if (i != 0) {
                if (i != 1 && i != 2) {
                    i3 = R.string.wallet_common_card_desc_type_def;
                } else {
                    i3 = R.string.wallet_common_card_type_desc_1;
                }
            } else {
                i3 = R.string.wallet_common_card_type_desc_0;
            }
            return ImString.getString(i3);
        }
    }

    public static String e(String str, int i, String str2, int i2) {
        return d(str, b(i, i2), str2);
    }

    public static String g(String str) {
        return ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_card_enc, str);
    }

    public static String h(String str) {
        return ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_card_enc_with_blank, str);
    }

    public static String i(String str) {
        return ImString.getStringForAop(NewBaseApplication.getContext(), R.string.wallet_common_card_enc_no_blank, str);
    }
}
