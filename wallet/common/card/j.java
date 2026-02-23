package com.xunmeng.pinduoduo.wallet.common.card;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.activity.ForgetPwdActivityV2;
import com.xunmeng.pinduoduo.wallet.common.card.auth.BioAuthInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public Fragment f25492a;
    public int b;
    public String c;
    public Class<?> d;
    private final Context k;
    private final b l;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {
        private final b p;
        private final Context q;
        private Fragment r;
        private int s = -1;
        private String t;
        private Class<? extends Activity> u;

        public a d(Fragment fragment, int i) {
            this.r = fragment;
            this.s = i;
            return this;
        }

        public a e(String str) {
            this.p.c = str;
            return this;
        }

        public a f(String str) {
            this.p.d = str;
            return this;
        }

        public a g(String str) {
            this.p.j = str;
            return this;
        }

        public a h(String str) {
            this.p.k = str;
            return this;
        }

        public a i(String str) {
            this.p.h = str;
            return this;
        }

        public a j(Intent intent) {
            this.p.e = intent;
            return this;
        }

        public a k(Intent intent) {
            this.p.f = intent;
            return this;
        }

        public a l(Intent intent) {
            this.p.g = intent;
            return this;
        }

        public a m(Bundle bundle) {
            if (this.p.i != null) {
                this.p.i.putAll(bundle);
            } else {
                this.p.i = bundle;
            }
            return this;
        }

        public a n(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            if (this.p.i == null) {
                this.p.i = new Bundle();
            }
            Bundle bundle = new Bundle();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                Object opt = jSONObject.opt(next);
                if (opt instanceof JSONObject) {
                    bundle.putString(next, opt.toString());
                } else if (opt != null) {
                    String valueOf = String.valueOf(opt);
                    String lowerCase = valueOf.toLowerCase();
                    if (com.xunmeng.pinduoduo.aop_defensor.l.R("true", lowerCase)) {
                        bundle.putString(next, "1");
                    } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("false", lowerCase)) {
                        bundle.putString(next, "0");
                    } else {
                        bundle.putString(next, valueOf);
                    }
                } else {
                    bundle.putString(next, null);
                }
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075DQ\u0005\u0007%s", "0", bundle);
            this.p.i.putBundle("EXTRA_JSON_BUNDLE_KEY", bundle);
            return this;
        }

        public j o() {
            j jVar = new j(this.q, this.p);
            jVar.f25492a = this.r;
            jVar.b = this.s;
            jVar.c = this.t;
            jVar.d = this.u;
            return jVar;
        }

        public a(Context context, String str, int i) {
            this.q = context;
            this.p = new b(str, i);
        }

        public <T extends Activity> a a(Class<T> cls) {
            this.u = cls;
            return this;
        }

        public a b(String str) {
            this.t = str;
            return this;
        }

        public a c(int i) {
            this.s = i;
            return this;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final String f25493a;
        public final int b;
        public String c;
        public String d;
        public Intent e;
        public Intent f;
        public Intent g;
        public String h;
        public Bundle i;
        public String j;
        public String k;
        public BioAuthInfo l;
        private transient JSONObject q;

        public static b n(Bundle bundle) {
            b bVar = new b(bundle.getString("BIZ_NAME_KEY", EBizType.UNKNOWN_BIZCODE), bundle.getInt("SOURCE_BIZ_TYPE_KEY", 1001));
            bVar.c = bundle.getString("account_result");
            bVar.d = bundle.getString("url_params");
            bVar.h = bundle.getString("TRADE_ID_KEY");
            bVar.e = (Intent) bundle.getParcelable("BACK_INTENT_KEY");
            bVar.f = (Intent) bundle.getParcelable("COMPLETE_INTENT_KEY");
            bVar.g = (Intent) bundle.getParcelable("CB_ACTIVITY_KEY");
            bVar.j = bundle.getString("extend_map");
            bVar.k = bundle.getString("wormhole_extend_map_info");
            bVar.l = (BioAuthInfo) bundle.getSerializable("bio_auth_info");
            bVar.i = bundle;
            return bVar;
        }

        public void m(Bundle bundle) {
            Bundle bundle2 = this.i;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
            }
            bundle.putString("BIZ_NAME_KEY", this.f25493a);
            bundle.putInt("SOURCE_BIZ_TYPE_KEY", this.b);
            bundle.putString("account_result", this.c);
            bundle.putString("url_params", this.d);
            bundle.putString("TRADE_ID_KEY", this.h);
            bundle.putString("extend_map", this.j);
            bundle.putString("wormhole_extend_map_info", this.k);
            BioAuthInfo bioAuthInfo = this.l;
            if (bioAuthInfo != null) {
                bundle.putSerializable("bio_auth_info", bioAuthInfo);
            }
            Intent intent = this.g;
            if (intent != null) {
                bundle.putParcelable("CB_ACTIVITY_KEY", intent);
            }
            Intent intent2 = this.e;
            if (intent2 != null) {
                bundle.putParcelable("BACK_INTENT_KEY", intent2);
            }
            Intent intent3 = this.f;
            if (intent3 != null) {
                bundle.putParcelable("COMPLETE_INTENT_KEY", intent3);
            }
        }

        public boolean o() {
            boolean z;
            Bundle bundle = this.i;
            if (bundle != null && bundle.getBoolean("extra_key_skip_verify_pwd", false)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return true;
            }
            String str = this.d;
            if (this.q == null && !TextUtils.isEmpty(str)) {
                try {
                    this.q = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
                } catch (JSONException e) {
                    Logger.e("DDPay.CardUIRouter", e);
                }
            }
            JSONObject jSONObject = this.q;
            if (jSONObject != null && jSONObject.optBoolean("skip_authorize", false)) {
                return true;
            }
            return false;
        }

        public void p(aa aaVar) {
            int i;
            boolean z;
            int i2;
            aaVar.f25482a = this.f25493a;
            aaVar.b = this.b;
            aaVar.g = this.h;
            aaVar.h = this.e;
            Intent intent = this.g;
            aaVar.i = this.f;
            if (intent == null) {
                intent = new Intent();
            }
            aaVar.j = intent;
            Bundle bundle = this.i;
            aaVar.w = bundle;
            if (bundle != null) {
                i = bundle.getInt("card_bind_source", 0);
            } else {
                i = 0;
            }
            aaVar.F(i);
            int i3 = -1;
            if (bundle != null) {
                i3 = bundle.getInt("show_biz_type", -1);
            }
            aaVar.G(i3);
            boolean z2 = true;
            if (bundle != null && bundle.getBoolean("USE_BALANCE", false)) {
                z = true;
            } else {
                z = false;
            }
            aaVar.m = z;
            if (bundle != null) {
                i2 = bundle.getInt("is_auto_focus", 0);
            } else {
                i2 = 0;
            }
            aaVar.t = i2;
            aaVar.x = this.l;
            String str = this.c;
            String str2 = this.d;
            JSONObject jSONObject = null;
            try {
                if (!TextUtils.isEmpty(str)) {
                    jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
                }
                if (this.q == null && !TextUtils.isEmpty(str2)) {
                    this.q = com.xunmeng.pinduoduo.aop_defensor.k.a(str2);
                }
            } catch (JSONException e) {
                Logger.e("DDPay.CardUIRouter", e);
            }
            aaVar.d = jSONObject;
            aaVar.e = this.q;
            if (jSONObject != null) {
                aaVar.f = jSONObject.optString("balance");
            }
            JSONObject jSONObject2 = this.q;
            if (jSONObject2 != null) {
                aaVar.c = jSONObject2.optString(Consts.PAGE_SOURCE);
                aaVar.B(this.q.optString("wormhole_ext_map"));
                aaVar.D(this.q.optString("wormhole_extend_map_info"));
                aaVar.y = (com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.a.a) JSONFormatUtils.fromJson(this.q.optJSONObject("top_promotion_data"), com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.a.a.class);
                if (this.q.optInt("from_search") != 1) {
                    z2 = false;
                }
                aaVar.r = z2;
                if (this.q.has("is_auto_focus")) {
                    aaVar.t = this.q.optInt("is_auto_focus", 0);
                }
            }
            aaVar.q = o();
            if (!TextUtils.isEmpty(this.j)) {
                aaVar.B(this.j);
            }
            if (!TextUtils.isEmpty(this.k)) {
                aaVar.D(this.k);
            }
        }

        public String toString() {
            return "RouterInfo{bizName='" + this.f25493a + "', bizType=" + this.b + ", pageResponse='" + this.c + "', pageUrlParams='" + this.d + "', backIntent=" + this.e + ", completeIntent=" + this.f + ", resultIntent=" + this.g + ", tradeId='" + this.h + "', extras=" + this.i + ", extendMap='" + this.j + "', extendMapInfo='" + this.k + "'}";
        }

        public b(String str, int i) {
            Logger.logI("DDPay.CardUIRouter", "[RouterInfo] constructor with bizType: " + i, "0");
            this.f25493a = str;
            this.b = i;
        }
    }

    public static a f(Context context, String str, int i) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075E9", "0");
        Bundle bundle = new Bundle();
        bundle.putInt("card_bind_source", i);
        return new a(context, "BIND_CARD_SET_PWD", 1007).m(bundle).i(str);
    }

    public static a g(Context context, String str, boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ea", "0");
        Bundle bundle = new Bundle();
        bundle.putInt("card_bind_source", 1);
        bundle.putBoolean("USE_BALANCE", z);
        return new a(context, "BIND_CARD", BotMessageConstants.LOGIN_CODE_COUPON).m(bundle).i(str);
    }

    public static a h(Context context) {
        return i(context, "transac_wallet_reset_pwd_choose.html");
    }

    public static a i(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("card_bind_source", 6);
        return new a(context, "RESET_PWD", 1008).a(ForgetPwdActivityV2.class).b(str).m(bundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void j() {
        if (this.d == null) {
            this.d = BankCardActivity.class;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075DX\u0005\u0007%s", "0", this.d);
        Intent intent = new Intent(this.k, this.d);
        if (intent.resolveActivity(this.k.getPackageManager()) == null) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075E8", "0");
            intent = new Intent(this.k, BankCardActivity.class);
        }
        if (!(this.k instanceof Activity)) {
            intent.addFlags(268435456);
        }
        Bundle bundle = new Bundle();
        this.l.m(bundle);
        Fragment fragment = this.f25492a;
        if (fragment != null && fragment.isAdded()) {
            Fragment fragment2 = this.f25492a;
            if (fragment2 instanceof com.aimi.android.common.interfaces.c) {
                Map<String, String> pageContext = ((com.aimi.android.common.interfaces.c) fragment2).getPageContext();
                if (!pageContext.isEmpty()) {
                    bundle.putSerializable(BaseFragment.EXTRA_KEY_REFERER, new HashMap(pageContext));
                }
            }
            intent.putExtras(bundle);
            this.f25492a.startActivityForResult(intent, this.b);
            return;
        }
        Activity activity = null;
        Context context = this.k;
        if (context instanceof Activity) {
            activity = (Activity) context;
        }
        if (context instanceof com.aimi.android.common.interfaces.c) {
            Map<String, String> pageContext2 = ((com.aimi.android.common.interfaces.c) context).getPageContext();
            if (!pageContext2.isEmpty()) {
                bundle.putSerializable(BaseFragment.EXTRA_KEY_REFERER, new HashMap(pageContext2));
            }
        }
        intent.putExtras(bundle);
        if (activity != null && !activity.isFinishing()) {
            com.xunmeng.pinduoduo.sa.aop.b.c(activity, intent, this.b, "com.xunmeng.pinduoduo.wallet.common.card.CardUIRouter#b");
        } else {
            com.xunmeng.pinduoduo.sa.aop.b.a(this.k, intent, "com.xunmeng.pinduoduo.wallet.common.card.CardUIRouter#b");
        }
    }

    private void n() {
        Bundle bundle = new Bundle();
        this.l.m(bundle);
        Fragment fragment = this.f25492a;
        if (fragment != null && fragment.isAdded()) {
            RouterService.getInstance().builder(this.k, this.c).A(bundle).x(this.b, this.f25492a).r();
        } else {
            RouterService.getInstance().builder(this.k, this.c).A(bundle).r();
        }
    }

    public void e() {
        if (!TextUtils.isEmpty(this.c)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075DW", "0");
            n();
            return;
        }
        new com.xunmeng.pinduoduo.wallet.common.card.auth.a(this.f25492a, this.k, this.l, new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.card.k

            /* renamed from: a  reason: collision with root package name */
            private final j f25494a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25494a.j();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25494a = this;
            }
        }).c();
    }

    private j(Context context, b bVar) {
        this.k = context;
        this.l = bVar;
    }
}
