package com.xunmeng.pinduoduo.web.error_reload;

import android.text.TextUtils;
import com.aimi.android.common.http.downgrade.NetworkDowngradeManager;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.apollo.g.f;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static volatile a e;
    private static List<Integer> f = new ArrayList();
    private static List<String> g = new ArrayList();

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (e == null) {
                synchronized (a.class) {
                    if (e == null) {
                        e = new a();
                    }
                }
            }
            aVar = e;
        }
        return aVar;
    }

    public boolean b(Page page, int i) {
        if (page != null && !TextUtils.isEmpty(page.o())) {
            if (!f.contains(Integer.valueOf(i))) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075RN\u0005\u0007%s", "0", Integer.valueOf(i));
                return false;
            }
            return i(page);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075RM", "0");
        return false;
    }

    public boolean c(Page page, String str) {
        if (page != null && !TextUtils.isEmpty(page.o())) {
            if (!g.contains(str)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075RP\u0005\u0007%s", "0", str);
                return false;
            }
            return i(page);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075RM", "0");
        return false;
    }

    private a() {
        h();
        com.xunmeng.pinduoduo.apollo.a.l().w("uno.main_frame_error_reload_config", new f(this) { // from class: com.xunmeng.pinduoduo.web.error_reload.b

            /* renamed from: a  reason: collision with root package name */
            private final a f25967a;

            @Override // com.xunmeng.pinduoduo.apollo.g.f
            public void onConfigChanged(String str, String str2, String str3) {
                this.f25967a.d(str, str2, str3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25967a = this;
            }
        });
    }

    private void h() {
        String y = com.xunmeng.pinduoduo.apollo.a.l().y("uno.main_frame_error_reload_config", com.pushsdk.a.d);
        if (TextUtils.isEmpty(y)) {
            f.clear();
            g.clear();
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(y);
            JSONArray optJSONArray = jSONObject.optJSONArray("http_error_code");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    f.add(Integer.valueOf(optJSONArray.optInt(i)));
                }
            }
            JSONArray optJSONArray2 = jSONObject.optJSONArray("webview_error_msg");
            if (optJSONArray2 != null && optJSONArray2.length() > 0) {
                for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                    g.add(optJSONArray2.optString(i2));
                }
            }
        } catch (Throwable th) {
            Logger.i("Uno.UnoErrorReloadController", "updateConfig exception: ", th);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075RL\u0005\u0007%s\u0005\u0007%s", "0", f, g);
    }

    private boolean i(Page page) {
        if (page.w().k("IS_MAIN_FRAME_ERROR_RELOAD", false)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075RQ", "0");
            return false;
        }
        String p = NetworkDowngradeManager.e().p(page.o());
        if (!TextUtils.isEmpty(p) && !TextUtils.equals(page.o(), p)) {
            page.w().a("IS_MAIN_FRAME_ERROR_RELOAD", true);
            page.f(p);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Sq\u0005\u0007%s\u0005\u0007%s", "0", page, p);
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Sp\u0005\u0007%s\u0005\u0007%s", "0", page.o(), p);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(String str, String str2, String str3) {
        h();
    }
}
