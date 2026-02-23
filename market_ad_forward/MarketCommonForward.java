package com.xunmeng.pinduoduo.market_ad_forward;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.q;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.router.ModuleService;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MarketCommonForward implements com.xunmeng.pinduoduo.ax.b, ModuleService {
    private static String TAG = "MRF.MarketCommonForward";
    private static boolean hasAddView;
    private String DEFAULT_URI = "pinduoduo://com.xunmeng.pinduoduo/";
    private String XPARAM = "_x_ipr_id";

    private Pair<String, String> getPassThroughParam(Uri uri) {
        Pair<String, String> pair = new Pair<>(this.XPARAM, "empty_id");
        if (uri == null) {
            Logger.logI(TAG, "\u0005\u00073Yy", "0");
            return pair;
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames == null) {
            return pair;
        }
        for (String str : queryParameterNames) {
            if (TextUtils.equals(str, this.XPARAM)) {
                String str2 = this.XPARAM;
                return new Pair<>(str2, q.a(uri, str2));
            }
        }
        return pair;
    }

    @Override // com.xunmeng.pinduoduo.ax.b
    public boolean forwardWorking() {
        String a2 = com.xunmeng.pinduoduo.market_ad_common.util.b.a("market_ad_use_common_transfer_key_6530", "false");
        Logger.logI(TAG, "\u0005\u00073XC\u0005\u0007%s", "0", a2);
        if (com.aimi.android.common.build.a.f883a || TextUtils.equals(a2, "true")) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.ax.b
    public PendingIntent pageForward(Intent intent, boolean z, String str, String str2) {
        Logger.logI(TAG, "\u0005\u00073XD\u0005\u0007%s\u0005\u0007%s", "0", str2, str);
        return d.c(intent, z, str, str2);
    }

    public void pageForwardD(Intent intent, boolean z, String str, String str2) {
        Logger.logI(TAG, "\u0005\u00073Y1\u0005\u0007%s\u0005\u0007%s", "0", str2, str);
        Context context = NewBaseApplication.getContext();
        try {
            getPassThroughParam(getUriFromIntent(intent));
            System.currentTimeMillis();
            intent.setFlags(268435456);
            intent.putExtra(TransferActivity.f18077a, str2);
            intent.putExtra("click_time", SystemClock.elapsedRealtime());
            sendBundle(intent);
            g.e(context, intent);
        } catch (Throwable th) {
            Logger.e(TAG, th);
        }
    }

    private Uri getUriFromIntent(Intent intent) {
        Uri data = intent.getData();
        if (data == null) {
            Logger.logW(TAG, "\u0005\u00073Ya", "0");
            String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, BaseFragment.EXTRA_KEY_PUSH_URL);
            if (!TextUtils.isEmpty(f)) {
                Uri a2 = r.a(f);
                g.c(f);
                return a2;
            }
            return data;
        }
        return data;
    }

    private void sendBundle(Intent intent) {
        if (c.d() && com.xunmeng.pinduoduo.aop_defensor.j.n((Intent) intent.clone()) == null) {
            new Bundle();
        }
    }

    @Override // com.xunmeng.pinduoduo.ax.b
    public void pageForwardD(Context context, Intent intent, String str, String str2, String str3) {
        Context context2 = NewBaseApplication.getContext();
        if (context == null || !c.i()) {
            context = context2;
        }
        Logger.logI(TAG, "pageForwardD ctx: " + context, "0");
        try {
            Pair<String, String> passThroughParam = getPassThroughParam(getUriFromIntent(intent));
            String str4 = str + "_" + System.currentTimeMillis();
            intent.setFlags(268435456);
            intent.putExtra("click_time", SystemClock.elapsedRealtime());
            intent.putExtra(TransferActivity.f18077a, str2);
            sendBundle(intent);
            if (TextUtils.isEmpty(str3)) {
                str3 = "1";
            }
            e.a(passThroughParam, str4, str2, str3);
            g.e(context, intent);
            Logger.logI(TAG, "\u0005\u00073Y9\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str2, str3);
        } catch (Throwable th) {
            Logger.e(TAG, th);
        }
    }

    public void preloadComponent(String str) {
    }

    public void preloadProcess(String str) {
    }

    public void hardWareAccelerate() {
    }
}
