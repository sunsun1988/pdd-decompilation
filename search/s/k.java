package com.xunmeng.pinduoduo.search.s;

import android.app.Activity;
import android.os.Build;
import android.text.TextUtils;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {
    public static void a(Activity activity, JSONObject jSONObject) {
        b(activity, jSONObject, null);
    }

    public static void b(Activity activity, JSONObject jSONObject, com.xunmeng.pinduoduo.popup.highlayer.e eVar) {
        boolean z;
        if (jSONObject != null && activity != null && !activity.isFinishing()) {
            if (Build.VERSION.SDK_INT < 17 || !activity.isDestroyed()) {
                String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
                if (TextUtils.isEmpty(optString)) {
                    return;
                }
                String optString2 = jSONObject.optString("name");
                if (TextUtils.isEmpty(optString2)) {
                    return;
                }
                String optString3 = jSONObject.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                if (TextUtils.isEmpty(optString3)) {
                    return;
                }
                int optInt = jSONObject.optInt("display_type");
                int optInt2 = jSONObject.optInt("new_window");
                int optInt3 = jSONObject.optInt("block_loading", 1);
                com.xunmeng.pinduoduo.popup.highlayer.a.b d = com.xunmeng.pinduoduo.popup.j.w().b(optString).c(optString2).d(optString3);
                if (1 == optInt3) {
                    z = true;
                } else {
                    z = false;
                }
                com.xunmeng.pinduoduo.popup.highlayer.a.b k = d.k(z);
                if (eVar != null) {
                    k.s(eVar);
                }
                if (optInt == 0) {
                    if (optInt2 == 0) {
                        k.i();
                    } else if (optInt2 == 1) {
                        k.m();
                    } else if (optInt2 == 2) {
                        k.n();
                    } else {
                        k.i();
                    }
                } else if (optInt == 1) {
                    k.j();
                }
                k.A(activity);
            }
        }
    }
}
