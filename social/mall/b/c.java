package com.xunmeng.pinduoduo.social.mall.b;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.social.common.util.ac;
import com.xunmeng.pinduoduo.social.mall.entity.MallMomentData;
import com.xunmeng.pinduoduo.social.mall.entity.MallMomentListData;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements a {
    @Override // com.xunmeng.pinduoduo.social.mall.b.a
    public void a(Object obj, String str, final ModuleServiceCallback<MallMomentListData> moduleServiceCallback) {
        PLog.logI("Mall.MallMomentServiceImpl", "requestMallMomentList params = " + str, "0");
        HttpCall.get().method("post").params(str).tag(obj).url(b.a()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MallMomentListData>() { // from class: com.xunmeng.pinduoduo.social.mall.b.c.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, MallMomentListData mallMomentListData) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(mallMomentListData);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.mall.b.a
    public void b(Object obj, String str, final ModuleServiceCallback<MallMomentData> moduleServiceCallback) {
        PLog.logI("Mall.MallMomentServiceImpl", "requestMallMoment params = " + str, "0");
        HttpCall.get().method("post").params(str).tag(obj).url(b.b()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MallMomentData>() { // from class: com.xunmeng.pinduoduo.social.mall.b.c.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, MallMomentData mallMomentData) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(mallMomentData);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.mall.b.a
    public void c(Context context, String str, String str2, int i, int i2, final ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        PLog.logI("Mall.MallMomentServiceImpl", "triggerLike mallId = " + str + ", broadcastSn = " + str2 + ", source = " + i + ", scene = " + i2, "0");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("social_request_id", ac.a());
        if (TextUtils.isEmpty(str)) {
            str = com.pushsdk.a.d;
        }
        jsonObject.addProperty("mall_id", str);
        if (TextUtils.isEmpty(str2)) {
            str2 = com.pushsdk.a.d;
        }
        jsonObject.addProperty("broadcast_sn", str2);
        jsonObject.addProperty(Consts.PAGE_SOURCE, Integer.valueOf(i));
        jsonObject.addProperty(BaseFragment.EXTRA_KEY_SCENE, Integer.valueOf(i2));
        HttpCall.Builder params = HttpCall.get().method("post").params(jsonObject.toString());
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        params.tag(obj).url(b.c()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.social.mall.b.c.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i3, String str3) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(str3);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                super.onResponseError(i3, httpError);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.mall.b.a
    public void d(Context context, String str, String str2, final ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        PLog.logI("Mall.MallMomentServiceImpl", "cancelLike mallId = " + str + ", broadcastSn = " + str2, "0");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("social_request_id", ac.a());
        if (TextUtils.isEmpty(str)) {
            str = com.pushsdk.a.d;
        }
        jsonObject.addProperty("mall_id", str);
        if (TextUtils.isEmpty(str2)) {
            str2 = com.pushsdk.a.d;
        }
        jsonObject.addProperty("broadcast_sn", str2);
        HttpCall.Builder params = HttpCall.get().method("post").params(jsonObject.toString());
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        params.tag(obj).url(b.d()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.social.mall.b.c.4
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, String str3) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(str3);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.mall.b.a
    public void e(Context context, String str, int i, final ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        PLog.logI("Mall.MallMomentServiceImpl", "triggerPddVideoLike feedId = " + str + ", likeCount = " + i, "0");
        JsonObject jsonObject = new JsonObject();
        if (TextUtils.isEmpty(str)) {
            str = com.pushsdk.a.d;
        }
        jsonObject.addProperty("feed_id", str);
        jsonObject.addProperty("like_count", Integer.valueOf(i));
        jsonObject.addProperty("page_from", "602519");
        HttpCall.Builder params = HttpCall.get().method("post").params(jsonObject.toString());
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        params.tag(obj).url(b.e()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.social.mall.b.c.5
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, String str2) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(str2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                super.onResponseError(i2, httpError);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.mall.b.a
    public void f(Context context, String str, int i, final ModuleServiceCallback<String> moduleServiceCallback) {
        Object obj;
        PLog.logI("Mall.MallMomentServiceImpl", "cancelPddVideoLike feedId = " + str + ", likeCount = " + i, "0");
        JsonObject jsonObject = new JsonObject();
        if (TextUtils.isEmpty(str)) {
            str = com.pushsdk.a.d;
        }
        jsonObject.addProperty("feed_id", str);
        jsonObject.addProperty("like_count", Integer.valueOf(i));
        jsonObject.addProperty("page_from", "602519");
        HttpCall.Builder params = HttpCall.get().method("post").params(jsonObject.toString());
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        params.tag(obj).url(b.f()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.social.mall.b.c.6
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, String str2) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(str2);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                super.onResponseError(i2, httpError);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.social.mall.b.a
    public void g(Object obj, String str, final ModuleServiceCallback<MallMomentListData> moduleServiceCallback) {
        PLog.logI("Mall.MallMomentServiceImpl", "requestMallHomeMomentList params = " + str, "0");
        HttpCall.get().method("post").params(str).tag(obj).url(b.g()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<MallMomentListData>() { // from class: com.xunmeng.pinduoduo.social.mall.b.c.7
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, MallMomentListData mallMomentListData) {
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(mallMomentListData);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }
}
