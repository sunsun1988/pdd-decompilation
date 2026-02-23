package com.xunmeng.pinduoduo.wallet.common.network;

import android.text.TextUtils;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.util.q;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class a<T> extends i<T> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onFailure$4$a_0() {
        safeOnResponseErrorWithAction(0, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onResponse$0$a_0(int i) {
        safeOnResponseErrorWithAction(i, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onResponse$3$a_0(int i, HttpError httpError) {
        safeOnResponseErrorWithAction(i, httpError, null, null);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.network.i
    public void onFailure(Exception exc) {
        q.a("DDPay.BizCallback#onFailure", new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.network.f

            /* renamed from: a  reason: collision with root package name */
            private final a f25578a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25578a.lambda$onFailure$4$a_0();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25578a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.network.i
    public void onResponse(String str, final int i) {
        String optString;
        m mVar;
        final HttpError httpError;
        String str2;
        final T t;
        JsonElement jsonElement = null;
        if (str == null) {
            optString = null;
        } else {
            try {
                optString = new JSONObject(str).optString("biz_content");
            } catch (Throwable th) {
                Logger.e("DDPay.BizCallback", th);
                q.a("DDPay.BizCallback#onResponse1", new Runnable(this, i) { // from class: com.xunmeng.pinduoduo.wallet.common.network.b

                    /* renamed from: a  reason: collision with root package name */
                    private final a f25574a;
                    private final int b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f25574a.lambda$onResponse$0$a_0(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25574a = this;
                        this.b = i;
                    }
                });
                mVar = null;
            }
        }
        mVar = (m) JSONFormatUtils.getGson().fromJson(optString, (Class<Object>) m.class);
        if (mVar != null) {
            httpError = new HttpError();
            httpError.setError_code(mVar.b);
            httpError.setError_msg(mVar.c);
        } else {
            httpError = null;
        }
        if (mVar != null) {
            try {
                str2 = mVar.d;
            } catch (Throwable th2) {
                Logger.e("DDPay.BizCallback", th2);
                q.a("DDPay.BizCallback#onResponse4", new Runnable(this, i, httpError) { // from class: com.xunmeng.pinduoduo.wallet.common.network.e

                    /* renamed from: a  reason: collision with root package name */
                    private final a f25577a;
                    private final int b;
                    private final HttpError c;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f25577a.lambda$onResponse$3$a_0(this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25577a = this;
                        this.b = i;
                        this.c = httpError;
                    }
                });
                return;
            }
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            t = parseResponseString(str2);
        } else {
            t = null;
        }
        if (mVar != null) {
            jsonElement = mVar.e;
        }
        final Action action = (Action) JSONFormatUtils.fromJson(jsonElement, Action.class);
        if (action != null) {
            action.actionJson = jsonElement;
        }
        if (mVar != null && mVar.f25583a) {
            q.a("DDPay.BizCallback#onResponse3", new Runnable(this, i, t) { // from class: com.xunmeng.pinduoduo.wallet.common.network.d

                /* renamed from: a  reason: collision with root package name */
                private final a f25576a;
                private final int b;
                private final Object c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25576a.lambda$onResponse$2$a_0(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25576a = this;
                    this.b = i;
                    this.c = t;
                }
            });
            return;
        }
        final HttpError httpError2 = httpError;
        q.a("DDPay.BizCallback#onResponse2", new Runnable(this, i, httpError2, t, action) { // from class: com.xunmeng.pinduoduo.wallet.common.network.c

            /* renamed from: a  reason: collision with root package name */
            private final a f25575a;
            private final int b;
            private final HttpError c;
            private final Object d;
            private final Action e;

            @Override // java.lang.Runnable
            public void run() {
                this.f25575a.lambda$onResponse$1$a_0(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25575a = this;
                this.b = i;
                this.c = httpError2;
                this.d = t;
                this.e = action;
            }
        });
        HashMap hashMap = new HashMap();
        hashMap.put("wallet_error_code", String.valueOf(WalletMarmot.MarmotError.WORMHOLE_RESPONSE_ERROR.getErrorCode()));
        hashMap.put("wallet_error_msg", WalletMarmot.MarmotError.WORMHOLE_RESPONSE_ERROR.getErrorMsg());
        if (httpError != null) {
            String error_msg = httpError.getError_msg();
            int error_code = httpError.getError_code();
            if (error_msg == null) {
                error_msg = com.pushsdk.a.d;
            }
            WalletMarmot.e(error_code, error_msg).g(hashMap).l();
            return;
        }
        WalletMarmot.d(WalletMarmot.MarmotError.WORMHOLE_RESPONSE_ERROR).g(hashMap).l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void lambda$onResponse$1$a_0(int i, HttpError httpError, Object obj, Action action) {
        safeOnResponseErrorWithAction(i, httpError, obj, action);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ void lambda$onResponse$2$a_0(int i, Object obj) {
        safeOnResponseSuccess(i, obj);
    }
}
