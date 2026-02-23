package com.xunmeng.pinduoduo.wallet.card;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import com.xunmeng.pinduoduo.wallet.common.card.j;
import com.xunmeng.pinduoduo.wallet.common.util.n;
import com.xunmeng.pinduoduo.wallet.s;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class f {
    public static void a(Fragment fragment, CardInfo cardInfo, boolean z) {
        String str = "0";
        Logger.logI("DDPay.CardListUtils", "[onUserSelectCard] " + cardInfo, "0");
        Uri.Builder buildUpon = r.a(com.xunmeng.pinduoduo.wallet.c.b.c()).buildUpon();
        try {
            JSONObject a2 = k.a(JSONFormatUtils.toJson(cardInfo));
            Iterator<String> keys = a2.keys();
            Logger.logI("DDPay.CardListUtils", "[onUserSelectCard] card jsonObject length is " + a2.length(), "0");
            while (keys.hasNext()) {
                String next = keys.next();
                Object obj = a2.get(next);
                if (!(obj instanceof Integer) && !(obj instanceof String)) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ah", "0");
                }
                buildUpon.appendQueryParameter(next, obj.toString());
            }
            if (z) {
                str = "1";
            }
            buildUpon.appendQueryParameter("only_foreign_card_bind", str);
            buildUpon.appendQueryParameter("_pdd_fs", "1");
            buildUpon.appendQueryParameter("_pdd_sbs", "1");
            RouterService.getInstance().builder(fragment.getContext(), buildUpon.toString()).x(1, fragment).r();
        } catch (JSONException e) {
            Logger.e("DDPay.CardListUtils", e);
        }
    }

    public static boolean c(WalletBaseFragment walletBaseFragment, s sVar) {
        if (!sVar.f25908a) {
            d(walletBaseFragment, sVar.c);
            return true;
        } else if (walletBaseFragment != null && !walletBaseFragment.hasSetPassword()) {
            Context context = walletBaseFragment.getContext();
            if (context != null && walletBaseFragment.isAdded()) {
                new j.a(context, "BIND_CARD_SET_PWD", 1001).d(walletBaseFragment, 2).g(sVar.b).o().e();
            }
            return true;
        } else {
            return false;
        }
    }

    private static void d(Fragment fragment, int i) {
        Context context;
        String string;
        if (fragment != null) {
            context = fragment.getContext();
        } else {
            context = null;
        }
        if (context != null && n.e("DDPay.CardListUtils", "[tipNotAllowAddCard]", fragment)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075AE", "0");
            if (i > 0) {
                string = ImString.format(R.string.app_wallet_bank_list_add_not_allowed, Integer.valueOf(i));
            } else {
                string = ImString.getString((int) R.string.app_wallet_bank_list_add_not_allowed_def);
            }
            com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.c(context, string);
        }
    }

    public static void b(WalletBaseFragment walletBaseFragment, boolean z, s sVar) {
        Context context;
        if (c(walletBaseFragment, sVar)) {
            return;
        }
        if (walletBaseFragment != null) {
            context = walletBaseFragment.getContext();
        } else {
            context = null;
        }
        if (context != null && walletBaseFragment.isAdded()) {
            Bundle bundle = new Bundle();
            bundle.putInt("is_auto_focus", z ? 1 : 0);
            new j.a(context, "BIND_CARD", 1001).d(walletBaseFragment, 2).g(sVar.b).m(bundle).o().e();
        }
    }
}
