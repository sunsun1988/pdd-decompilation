package com.xunmeng.pinduoduo.login.helper;

import android.app.Activity;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    public WeakReference<Activity> f17116a;

    public void b() {
        if (this.f17116a.get() != null) {
            HttpCall.get().method("GET").url(com.xunmeng.pinduoduo.login.a.a.O()).header(com.xunmeng.pinduoduo.login.a.a.g()).requestTimeout(2000L).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.login.helper.f.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: b */
                public void onResponseSuccess(int i, JSONObject jSONObject) {
                    Logger.logI("Pdd.LoginHandleUrlJump", "response: " + jSONObject.toString(), "0");
                    String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
                    if (TextUtils.isEmpty(optString)) {
                        return;
                    }
                    Activity activity = f.this.f17116a.get();
                    if (!com.xunmeng.pinduoduo.util.a.d(activity)) {
                        RouterService.getInstance().go(activity, optString, null);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                    super.onErrorWithOriginResponse(i, httpError, str);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073Pq\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), httpError);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    super.onFailure(exc);
                    Logger.logI("Pdd.LoginHandleUrlJump", "handleNewUserLink OnFailure" + exc, "0");
                }
            }).build().execute();
        }
    }

    public f(Activity activity) {
        this.f17116a = new WeakReference<>(activity);
    }
}
