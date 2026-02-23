package com.xunmeng.pinduoduo.face_anti_spoofing_ui.c;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.h$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass1 extends CMTCallback<String> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ f f14837a;

        AnonymousClass1(f fVar) {
            this.f14837a = fVar;
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onFailure(Exception exc) {
            Logger.w("FaceAntiSpoofing.NetworkService", exc);
            if (exc != null) {
                String s = l.s(exc);
                if (!TextUtils.isEmpty(s) && s.contains("closed")) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073lq", "0");
                    return;
                }
            }
            final f fVar = this.f14837a;
            com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.g.a("FaceAntiSpoofing.NetworkService#onFailure", new Runnable(fVar) { // from class: com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.i

                /* renamed from: a  reason: collision with root package name */
                private final f f14838a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14838a.d.d(0, null);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14838a = fVar;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
        public void onResponseError(final int i, HttpError httpError) {
            final HttpError httpError2;
            if (httpError != null) {
                httpError2 = new HttpError();
                httpError2.setError_code(httpError.getError_code());
                httpError2.setError_msg(httpError.getError_msg());
            } else {
                httpError2 = null;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073lr\u0005\u0007%s", "0", httpError);
            final f fVar = this.f14837a;
            com.xunmeng.pinduoduo.face_anti_spoofing_ui.util.g.a("FaceAntiSpoofing.NetworkService#onResponseError", new Runnable(fVar, i, httpError2) { // from class: com.xunmeng.pinduoduo.face_anti_spoofing_ui.c.j

                /* renamed from: a  reason: collision with root package name */
                private final f f14839a;
                private final int b;
                private final HttpError c;

                @Override // java.lang.Runnable
                public void run() {
                    this.f14839a.d.d(this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14839a = fVar;
                    this.b = i;
                    this.c = httpError2;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
        /* renamed from: b */
        public void onResponseSuccess(int i, String str) {
            if (NewAppConfig.debuggable()) {
                Logger.logI("FaceAntiSpoofing.NetworkService", str, "0");
            }
            if (this.f14837a.d != null) {
                try {
                    this.f14837a.d.h(str, i);
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }
    }

    public static void a(f fVar) {
        e eVar = fVar.e;
        String str = fVar.f;
        if (eVar != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073ls\u0005\u0007%s\u0005\u0007%s", "0", eVar.c(), eVar.d());
        } else if (!TextUtils.isEmpty(str)) {
            Logger.logI("FaceAntiSpoofing.NetworkService", "execute request,req is :" + str, "0");
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073lH", "0");
        }
        if (fVar.h() != null && NewAppConfig.debuggable()) {
            for (Map.Entry<String, String> entry : fVar.h().entrySet()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073lW\u0005\u0007%s\u0005\u0007%s", "0", entry.getKey(), entry.getValue());
            }
        }
        HttpCall.get().method(fVar.f14836a).params(fVar.f).params(fVar.h()).header(com.xunmeng.pinduoduo.aj.c.b()).callbackOnMain(false).tag(fVar.b).url(fVar.c).callback(new AnonymousClass1(fVar)).build().execute();
    }
}
