package com.xunmeng.pinduoduo.review.h;

import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k extends a {
    public final Map<String, Integer> k = new HashMap();

    public void l(boolean z, Object obj, final String str, final String str2, final String str3, String str4, final CMTCallback<List<Comment>> cMTCallback) {
        int i;
        final int i2;
        String str5;
        if (cMTCallback == null) {
            return;
        }
        if (this.k.containsKey(str2)) {
            i = p.b((Integer) l.h(this.k, str2)) + 1;
        } else {
            i = 1;
        }
        if (z) {
            i2 = 1;
        } else {
            i2 = i;
        }
        final HashMap hashMap = new HashMap();
        l.I(hashMap, "page", String.valueOf(i2));
        l.I(hashMap, "size", String.valueOf(10));
        if (com.xunmeng.pinduoduo.review.video.a.c()) {
            str5 = "1";
        } else {
            str5 = "0";
        }
        l.I(hashMap, "enable_video", str5);
        l.I(hashMap, "enable_group_review", String.valueOf(1));
        HttpCall.get().method("GET").tag(obj).url(com.xunmeng.pinduoduo.review.constants.a.q(com.xunmeng.pinduoduo.review.constants.a.b(String.valueOf(i2), String.valueOf(10), str3, str4, str), this.e)).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<com.xunmeng.pinduoduo.review.entity.c>() { // from class: com.xunmeng.pinduoduo.review.h.k.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: h */
            public com.xunmeng.pinduoduo.review.entity.c parseResponseString(String str6) throws Throwable {
                List<Comment> i3;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074EG\u0005\u0007%s", "0", str6);
                com.xunmeng.pinduoduo.review.entity.c cVar = (com.xunmeng.pinduoduo.review.entity.c) super.parseResponseString(str6);
                if (cVar != null && (i3 = cVar.i()) != null) {
                    a.f(i3, str, hashMap);
                }
                return cVar;
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                String s;
                Object[] objArr = new Object[1];
                if (exc == null) {
                    s = com.pushsdk.a.d;
                } else {
                    s = l.s(exc);
                }
                objArr[0] = s;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074Fl\u0005\u0007%s", "0", objArr);
                super.onFailure(exc);
                cMTCallback.onFailure(exc);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                String httpError2;
                Object[] objArr = new Object[1];
                if (httpError == null) {
                    httpError2 = com.pushsdk.a.d;
                } else {
                    httpError2 = httpError.toString();
                }
                objArr[0] = httpError2;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074F7\u0005\u0007%s", "0", objArr);
                super.onResponseError(i3, httpError);
                cMTCallback.onResponseError(i3, httpError);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: i */
            public void onResponseSuccess(int i3, com.xunmeng.pinduoduo.review.entity.c cVar) {
                List<Comment> i4;
                if (cVar != null && TextUtils.isEmpty(a.f19865a)) {
                    a.f19865a = cVar.f19775a;
                }
                if (cVar != null && k.this.b != null) {
                    k.this.b.parseExtraParams(cVar.c);
                }
                l.I(k.this.k, str2, Integer.valueOf(i2));
                if (cVar == null) {
                    i4 = null;
                } else {
                    i4 = cVar.i();
                }
                cMTCallback.onResponseSuccess(i3, i4);
                e x = e.x();
                x.v(str2 + str3, i4);
                e.x().v(str2, i4);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                super.onEndCall();
                cMTCallback.onEndCall();
            }
        }).build().execute();
    }
}
