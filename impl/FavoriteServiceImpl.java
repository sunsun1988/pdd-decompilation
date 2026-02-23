package com.xunmeng.pinduoduo.impl;

import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.e.d;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aj.b;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.favorite.a.c;
import com.xunmeng.pinduoduo.interfaces.FavoriteService;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.t.a;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class FavoriteServiceImpl implements FavoriteService {
    public static final Map<String, Boolean> sFavoriteStatusMap = new HashMap();

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void addFavorite(Object obj, final int i, final String str, String str2, boolean z, final ICommonCallBack iCommonCallBack, String str3, Map<String, String> map) {
        if (iCommonCallBack != null && obj != null && !TextUtils.isEmpty(str)) {
            final JSONObject jSONObject = new JSONObject();
            String i2 = b.i("/api/zenon/goods/fav", null);
            if (i == 0) {
                try {
                    jSONObject.put("coupon_status", String.valueOf(z ? 1 : 0));
                    jSONObject.put("goods_id", str);
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                    PLog.w("FavoriteServiceImpl", e);
                }
            } else if (i == 1) {
                try {
                    jSONObject.put("mall_id", str);
                } catch (JSONException e2) {
                    ThrowableExtension.printStackTrace(e2);
                }
            }
            if (map != null && l.M(map) > 0) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    try {
                        jSONObject.put(entry.getKey(), transValIfIsJson(entry.getValue()));
                    } catch (JSONException e3) {
                        ThrowableExtension.printStackTrace(e3);
                    }
                }
            }
            HttpCall.get().method("post").tag(obj).url(i2).header(a.c()).params(jSONObject.toString()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.impl.FavoriteServiceImpl.3
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: f */
                public void onResponseSuccess(int i3, String str4) {
                    int i4;
                    String a2 = c.a(i, com.pushsdk.a.d);
                    String c = c.c(i, com.pushsdk.a.d);
                    try {
                        JSONObject a3 = k.a(str4);
                        if (a3.optBoolean("success")) {
                            long optLong = a3.optLong("server_time");
                            d.a().l().putLong(a2, optLong).apply();
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, 1);
                            jSONObject2.put(c, str);
                            JSONArray jSONArray = new JSONArray();
                            jSONArray.put(jSONObject2);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("changes", jSONArray);
                            jSONObject3.put("favorite_type", i);
                            jSONObject3.put(a2, optLong);
                            if (AbTest.isTrue("ab_favorite_core_message_include_params_6870", true)) {
                                jSONObject3.put("params", jSONObject);
                            }
                            AMNotification.get().broadcast("PDDUpdateFavoriteNotification", jSONObject3);
                            int i5 = i;
                            if (i5 == 0) {
                                i4 = 3;
                            } else if (i5 == 1) {
                                i4 = 2;
                            } else {
                                i4 = -1;
                            }
                            l.I(FavoriteServiceImpl.sFavoriteStatusMap, FavoriteServiceImpl.getFavoriteKey(str, i4), true);
                            iCommonCallBack.invoke(0, a3);
                            Message0 message0 = new Message0(BotMessageConstants.FAVORITE_CHANED);
                            message0.put("type", Integer.valueOf(c.f(i, -1)));
                            message0.put(c, str);
                            if (AbTest.isTrue("ab_favorite_core_message_include_params_6870", true)) {
                                message0.put("params", jSONObject);
                            }
                            MessageCenter.getInstance().send(message0);
                            return;
                        }
                        iCommonCallBack.invoke(60000, null);
                    } catch (JSONException unused) {
                        iCommonCallBack.invoke(60000, null);
                    }
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    iCommonCallBack.invoke(60000, null);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i3, HttpError httpError) {
                    iCommonCallBack.invoke(60000, null);
                }
            }).build().execute();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073KK\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), str);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void cancel(Object obj, int i, String str, ICommonCallBack iCommonCallBack) {
        cancel(obj, i, str, iCommonCallBack, null);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void put(Object obj, int i, String str, ICommonCallBack iCommonCallBack, Map<String, String> map) {
        putWithFrom(obj, i, str, null, false, iCommonCallBack, "0", map);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void putWithFrom(Object obj, int i, String str, ICommonCallBack iCommonCallBack, String str2) {
        putWithFrom(obj, i, str, false, iCommonCallBack, str2);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void putWithFrom(Object obj, int i, String str, String str2, boolean z, ICommonCallBack iCommonCallBack, String str3) {
        putWithFrom(obj, i, str, str2, z, iCommonCallBack, str3, null);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void putWithFrom(Object obj, int i, String str, boolean z, ICommonCallBack iCommonCallBack, String str2) {
        putWithFrom(obj, i, str, null, z, iCommonCallBack, str2);
    }

    private static String getGoodsStatus(String str) {
        return b.a(NewBaseApplication.getContext()) + "/api/zenon/user/goods_status?goods_id=" + str;
    }

    private Object transValIfIsJson(String str) {
        if (!AbTest.isTrue("ab_favorite_core_message_include_params_6870", true)) {
            return str;
        }
        try {
            return new JSONObject(str);
        } catch (Exception unused) {
            return str;
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void cancel(Object obj, final int i, final String str, final ICommonCallBack iCommonCallBack, Map<String, String> map) {
        if (iCommonCallBack != null && obj != null) {
            String b = c.b(i, str, com.pushsdk.a.d, map);
            HashMap<String, String> hashMap = new HashMap<>();
            if (i == 0) {
                l.K(hashMap, "goods_id", str);
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        l.K(hashMap, entry.getKey(), entry.getValue());
                    }
                }
            }
            if (i == 1 && map != null) {
                for (Map.Entry<String, String> entry2 : map.entrySet()) {
                    l.K(hashMap, entry2.getKey(), entry2.getValue());
                }
            }
            if (NewAppConfig.debuggable() && !hashMap.containsKey("page_sn") && !hashMap.containsKey("like_from")) {
                throw new IllegalArgumentException("need page_sn or like_from");
            }
            HttpCall.get().method("post").url(b).params(hashMap).tag(obj).header(a.c()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.impl.FavoriteServiceImpl.6
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: e */
                public void onResponseSuccess(int i2, String str2) {
                    if (str2 == null) {
                        str2 = com.pushsdk.a.d;
                    }
                    FavoriteServiceImpl.this.cancelOnResponseSuccess(iCommonCallBack, i, str2, str);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    iCommonCallBack.invoke(60000, null);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i2, HttpError httpError) {
                    iCommonCallBack.invoke(60000, null);
                }
            }).build().execute();
        }
    }

    public void cancelOnResponseSuccess(ICommonCallBack iCommonCallBack, int i, String str, String str2) {
        JSONObject jSONObject;
        try {
            if (i == 0) {
                jSONObject = k.a(str).optJSONObject("result");
            } else if (i == 1) {
                jSONObject = k.a(str);
                if (jSONObject.optInt(Consts.ERRPR_CODE) == 54001) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073Le", "0");
                    iCommonCallBack.invoke(60000, jSONObject);
                    return;
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                long optLong = jSONObject.optLong("time");
                String a2 = c.a(i, com.pushsdk.a.d);
                d.a().l().putLong(a2, optLong).apply();
                JSONObject jSONObject2 = new JSONObject();
                int i2 = 2;
                jSONObject2.put(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, 2);
                jSONObject2.put(c.c(i, com.pushsdk.a.d), str2);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("changes", jSONArray);
                jSONObject3.put("favorite_type", i);
                jSONObject3.put(a2, optLong);
                AMNotification.get().broadcast("PDDUpdateFavoriteNotification", jSONObject3);
                iCommonCallBack.invoke(0, jSONObject);
                if (i == 0) {
                    i2 = 3;
                } else if (i != 1) {
                    i2 = -1;
                }
                l.I(sFavoriteStatusMap, getFavoriteKey(str2, i2), false);
            }
        } catch (JSONException unused) {
            iCommonCallBack.invoke(60000, null);
        }
        Message0 message0 = new Message0(BotMessageConstants.FAVORITE_CHANED);
        message0.put("type", Integer.valueOf(c.e(i, -1)));
        message0.put(c.c(i, com.pushsdk.a.d), str2);
        MessageCenter.getInstance().send(message0);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void get(Object obj, int i, long j, ICommonCallBack iCommonCallBack) {
        if (iCommonCallBack != null) {
            iCommonCallBack.invoke(60001, null);
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void getFollowStatus(Object obj, int i, String str, final ICommonCallBack<JSONObject> iCommonCallBack, Map<String, String> map) {
        if (iCommonCallBack == null) {
            return;
        }
        PLog.logI("FavoriteServiceImpl", "getFollowStatus(), publisherType = " + i + ", publisherId + " + str + ", extras + " + map, "0");
        StringBuilder sb = new StringBuilder();
        sb.append(b.a(NewBaseApplication.getContext()));
        sb.append("/api/hanfeizi/publisher/follow/status");
        String sb2 = sb.toString();
        HashMap<String, String> hashMap = new HashMap<>();
        if (!TextUtils.isEmpty(str)) {
            l.K(hashMap, "publisher_id", str);
        }
        l.K(hashMap, "publisher_type", com.pushsdk.a.d + i);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    l.K(hashMap, entry.getKey(), entry.getValue());
                }
            }
        }
        final String favoriteKey = getFavoriteKey(str, i);
        final Boolean bool = (Boolean) l.h(sFavoriteStatusMap, favoriteKey);
        if (TextUtils.isEmpty(favoriteKey)) {
            bool = Boolean.FALSE;
        }
        if (bool != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("status", bool);
                iCommonCallBack.invoke(0, jSONObject);
            } catch (Exception unused) {
                iCommonCallBack.invoke(60000, null);
            }
        }
        HttpCall.get().method("POST").tag(obj).url(sb2).header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.impl.FavoriteServiceImpl.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i2, String str2) {
                PLog.logI("FavoriteServiceImpl", "getFollowStatus() " + str2, "0");
                try {
                    boolean z = true;
                    if (new JSONObject(str2).optJSONObject("result").optInt("status") != 1) {
                        z = false;
                    }
                    FavoriteServiceImpl.sFavoriteStatusMap.put(favoriteKey, Boolean.valueOf(z));
                    if (bool == null) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("status", z);
                        iCommonCallBack.invoke(0, jSONObject2);
                    }
                } catch (Exception e) {
                    PLog.logE("FavoriteServiceImpl", "getFollowStatus(), e =" + e, "0");
                    if (bool == null) {
                        iCommonCallBack.invoke(60000, null);
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                PLog.logE("FavoriteServiceImpl", "getFollowStatus(): onFailure, " + exc, "0");
                if (bool == null) {
                    iCommonCallBack.invoke(60000, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                PLog.logE("FavoriteServiceImpl", "getFollowStatus(): onResponseError, " + httpError, "0");
                if (bool == null) {
                    iCommonCallBack.invoke(60000, null);
                }
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void getStatus(Object obj, int i, String str, ICommonCallBack<Boolean> iCommonCallBack) {
        if (iCommonCallBack == null) {
            return;
        }
        if (i != 0) {
            iCommonCallBack.invoke(60003, null);
        } else {
            loadGoodsStatus(obj, str, iCommonCallBack);
        }
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void mallCancelV2(Object obj, String str, final ICommonCallBack iCommonCallBack, String str2, Map<String, String> map) {
        String i = b.i("/api/mexico/mall/unlike", null);
        HashMap<String, String> hashMap = new HashMap<>();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                l.K(hashMap, entry.getKey(), entry.getValue());
            }
        }
        l.K(hashMap, "mall_sn", str);
        if (!TextUtils.isEmpty(str2)) {
            l.K(hashMap, "like_from", str2);
        }
        HttpCall.get().method("post").url(i).params(hashMap).tag(obj).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.impl.FavoriteServiceImpl.7
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, String str3) {
                String str4 = com.pushsdk.a.d;
                if (str3 == null) {
                    str3 = com.pushsdk.a.d;
                }
                try {
                    str4 = k.a(str3).optString("mall_id");
                } catch (JSONException e) {
                    Logger.i("FavoriteServiceImpl", e);
                }
                FavoriteServiceImpl.this.cancelOnResponseSuccess(iCommonCallBack, 1, str3, str4);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i2, HttpError httpError, String str3) {
                iCommonCallBack.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                iCommonCallBack.invoke(60000, null);
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void mallPutWithFromV2(Object obj, String str, final ICommonCallBack iCommonCallBack, String str2, Map<String, String> map) {
        String i = b.i("/api/mexico/mall/like", null);
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (JSONException e) {
                    Logger.i("FavoriteServiceImpl", e);
                }
            }
        }
        try {
            jSONObject.put("mall_sn", str);
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("like_from", str2);
            }
        } catch (JSONException e2) {
            Logger.i("FavoriteServiceImpl", e2);
        }
        HttpCall.get().method("POST").tag(obj).url(i).params(jSONObject.toString()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.impl.FavoriteServiceImpl.5
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i2, String str3) {
                String str4 = com.pushsdk.a.d;
                if (str3 == null) {
                    str3 = com.pushsdk.a.d;
                }
                try {
                    str4 = k.a(str3).optString("mall_id");
                } catch (JSONException e3) {
                    Logger.i("FavoriteServiceImpl", e3);
                }
                FavoriteServiceImpl.this.putWithFromOnResponseSuccess(iCommonCallBack, 1, str3, str4);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onErrorWithOriginResponse(int i2, HttpError httpError, String str3) {
                iCommonCallBack.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                iCommonCallBack.invoke(60000, null);
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void put(Object obj, int i, String str, ICommonCallBack iCommonCallBack) {
        putWithFrom(obj, i, str, iCommonCallBack, "0");
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void put(Object obj, int i, String str, boolean z, ICommonCallBack iCommonCallBack) {
        putWithFrom(obj, i, str, z, iCommonCallBack, "0");
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void putWithFrom(Object obj, final int i, final String str, String str2, boolean z, final ICommonCallBack iCommonCallBack, String str3, Map<String, String> map) {
        int i2;
        if (iCommonCallBack == null || obj == null || TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073KK\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), str);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        String g = c.g(i, str, com.pushsdk.a.d);
        if (i == 0) {
            g = g + "?like_from=" + str3;
            try {
                if (!TextUtils.isEmpty(str2)) {
                    jSONObject.put("extension", k.a(str2));
                }
                if (z) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                jSONObject.put("coupon_status", String.valueOf(i2));
                jSONObject.put("goods_id", str);
                jSONObject.put("like_from", str3);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073L0\u0005\u0007%d\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), str, str2, str3, g);
            } catch (JSONException e) {
                PLog.e("FavoriteServiceImpl", e);
            }
        } else if (i == 1) {
            try {
                jSONObject.put("mall_id", str);
                if (!TextUtils.isEmpty(str3)) {
                    jSONObject.put("like_from", str3);
                }
            } catch (JSONException e2) {
                ThrowableExtension.printStackTrace(e2);
            }
        }
        if (map != null && l.M(map) > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    jSONObject.put(entry.getKey(), entry.getValue());
                } catch (JSONException e3) {
                    ThrowableExtension.printStackTrace(e3);
                }
            }
        }
        HttpCall.get().method("POST").tag(obj).url(g).params(jSONObject.toString()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.impl.FavoriteServiceImpl.4
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i3, String str4) {
                if (str4 == null) {
                    str4 = com.pushsdk.a.d;
                }
                FavoriteServiceImpl.this.putWithFromOnResponseSuccess(iCommonCallBack, i, str4, str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                iCommonCallBack.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i3, HttpError httpError) {
                iCommonCallBack.invoke(60000, null);
            }
        }).build().execute();
    }

    public void putWithFromOnResponseSuccess(ICommonCallBack iCommonCallBack, int i, String str, String str2) {
        JSONObject jSONObject;
        int i2;
        String a2 = c.a(i, com.pushsdk.a.d);
        String c = c.c(i, com.pushsdk.a.d);
        try {
            if (i == 0) {
                jSONObject = k.a(str).optJSONObject("result");
            } else if (i == 1) {
                jSONObject = k.a(str);
                if (jSONObject.optInt(Consts.ERRPR_CODE) == 54001) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073Le", "0");
                    iCommonCallBack.invoke(60000, null);
                    return;
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                long optLong = jSONObject.optLong("time");
                d.a().l().putLong(a2, optLong).apply();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, 1);
                jSONObject2.put(c, str2);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("changes", jSONArray);
                jSONObject3.put("favorite_type", i);
                jSONObject3.put(a2, optLong);
                AMNotification.get().broadcast("PDDUpdateFavoriteNotification", jSONObject3);
                iCommonCallBack.invoke(0, jSONObject);
                if (i == 0) {
                    i2 = 3;
                } else if (i == 1) {
                    i2 = 2;
                } else {
                    i2 = -1;
                }
                l.I(sFavoriteStatusMap, getFavoriteKey(str2, i2), true);
            }
        } catch (JSONException unused) {
            iCommonCallBack.invoke(60000, null);
        }
        Message0 message0 = new Message0(BotMessageConstants.FAVORITE_CHANED);
        message0.put("type", Integer.valueOf(c.f(i, -1)));
        message0.put(c, str2);
        MessageCenter.getInstance().send(message0);
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void unifyCancel(Object obj, final int i, final String str, final ICommonCallBack iCommonCallBack, Map<String, String> map) {
        if (iCommonCallBack == null) {
            return;
        }
        PLog.logI("FavoriteServiceImpl", "unifyCancel(), publisherType = " + i + ", publisherId + " + str + ", extras + " + map, "0");
        StringBuilder sb = new StringBuilder();
        sb.append(b.a(NewBaseApplication.getContext()));
        sb.append("/api/hanfeizi/publisher/unfollow");
        String sb2 = sb.toString();
        HashMap<String, String> hashMap = new HashMap<>();
        if (!TextUtils.isEmpty(str)) {
            l.K(hashMap, "publisher_id", str);
        }
        l.K(hashMap, "publisher_type", com.pushsdk.a.d + i);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    l.K(hashMap, entry.getKey(), entry.getValue());
                }
            }
        }
        if (NewAppConfig.debuggable() && !hashMap.containsKey("page_sn") && !hashMap.containsKey("like_from")) {
            throw new IllegalArgumentException("need page_sn or like_from");
        }
        HttpCall.get().method("POST").tag(obj).url(sb2).header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.impl.FavoriteServiceImpl.11
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i2, String str2) {
                PLog.logI("FavoriteServiceImpl", "unifyCancel(), " + str2, "0");
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    if (jSONObject.optBoolean("success")) {
                        FavoriteServiceImpl.sFavoriteStatusMap.put(FavoriteServiceImpl.getFavoriteKey(str, i), false);
                        iCommonCallBack.invoke(0, jSONObject);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, 2);
                        jSONObject2.put("publisher_id", str);
                        jSONObject2.put("publisher_type", i);
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(jSONObject2);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("changes", jSONArray);
                        jSONObject3.put("favorite_type", i);
                        AMNotification.get().broadcast("PDDUpdateFavoriteNotification", jSONObject3);
                        Message0 message0 = new Message0(BotMessageConstants.FAVORITE_CHANED);
                        message0.put("type", Integer.valueOf(c.e(c.d(i, -1), -1)));
                        message0.put("publisher_id", str);
                        MessageCenter.getInstance().send(message0);
                    } else {
                        iCommonCallBack.invoke(60000, jSONObject);
                    }
                } catch (Exception e) {
                    PLog.logE("FavoriteServiceImpl", "unifyCancel(), e =" + e, "0");
                    iCommonCallBack.invoke(60000, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                PLog.logE("FavoriteServiceImpl", "unifyCancel(): onFailure, " + exc, "0");
                iCommonCallBack.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                PLog.logE("FavoriteServiceImpl", "unifyCancel(): onResponseError, " + httpError, "0");
                iCommonCallBack.invoke(60000, null);
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void unifyPut(Object obj, final int i, final String str, final ICommonCallBack iCommonCallBack, Map<String, String> map) {
        if (iCommonCallBack == null) {
            return;
        }
        PLog.logI("FavoriteServiceImpl", "unifyPut(), publisherType = " + i + ", publisherId + " + str + ", extras + " + map, "0");
        StringBuilder sb = new StringBuilder();
        sb.append(b.a(NewBaseApplication.getContext()));
        sb.append("/api/hanfeizi/publisher/follow");
        String sb2 = sb.toString();
        final HashMap<String, String> hashMap = new HashMap<>();
        if (!TextUtils.isEmpty(str)) {
            l.K(hashMap, "publisher_id", str);
        }
        l.K(hashMap, "publisher_type", com.pushsdk.a.d + i);
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                    l.K(hashMap, entry.getKey(), entry.getValue());
                }
            }
        }
        if (NewAppConfig.debuggable() && !hashMap.containsKey("page_sn") && !hashMap.containsKey("like_from")) {
            throw new IllegalArgumentException("need page_sn or like_from");
        }
        HttpCall.get().method("POST").tag(obj).url(sb2).header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.impl.FavoriteServiceImpl.10
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: f */
            public void onResponseSuccess(int i2, String str2) {
                PLog.logI("FavoriteServiceImpl", "unifyPut, " + str2, "0");
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    if (jSONObject.optBoolean("success")) {
                        FavoriteServiceImpl.sFavoriteStatusMap.put(FavoriteServiceImpl.getFavoriteKey(str, i), true);
                        iCommonCallBack.invoke(0, jSONObject);
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(EditAndPublishJsService.LEGO_REQUEST_NAME_ACTION, 1);
                        jSONObject2.put("publisher_id", str);
                        jSONObject2.put("publisher_type", i);
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(jSONObject2);
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("changes", jSONArray);
                        jSONObject3.put("favorite_type", i);
                        AMNotification.get().broadcast("PDDUpdateFavoriteNotification", jSONObject3);
                        Message0 message0 = new Message0(BotMessageConstants.FAVORITE_CHANED);
                        message0.put("type", Integer.valueOf(c.f(c.d(i, -1), -1)));
                        message0.put("publisher_id", str);
                        if (com.xunmeng.pinduoduo.favorite.a.a.b() && hashMap.containsKey("like_from")) {
                            message0.put("like_from", hashMap.get("like_from"));
                        }
                        MessageCenter.getInstance().send(message0);
                        return;
                    }
                    iCommonCallBack.invoke(60000, jSONObject);
                } catch (Exception e) {
                    PLog.logE("FavoriteServiceImpl", "unifyPut(), e =" + e, "0");
                    iCommonCallBack.invoke(60000, null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                PLog.logE("FavoriteServiceImpl", "unifyPut(): onFailure, " + exc, "0");
                iCommonCallBack.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                PLog.logE("FavoriteServiceImpl", "unifyPut(): onResponseError, " + httpError, "0");
                iCommonCallBack.invoke(60000, null);
            }
        }).build().execute();
    }

    public static String getFavoriteKey(String str, int i) {
        if (com.aimi.android.common.auth.b.K()) {
            return com.aimi.android.common.auth.b.g() + str + "_" + i;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00073LQ", "0");
        return com.pushsdk.a.d;
    }

    private void loadGoodsStatus(Object obj, final String str, final ICommonCallBack<Boolean> iCommonCallBack) {
        HttpCall.get().method("post").url(getGoodsStatus(str)).tag(obj).params(h.h("{\"goods_id\":\"%s\"}", str)).header(a.c()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.impl.FavoriteServiceImpl.9
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (jSONObject == null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073KI", "0");
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073KJ\u0005\u0007%s", "0", String.valueOf(jSONObject));
                JSONObject optJSONObject = jSONObject.optJSONObject("result");
                if (optJSONObject != null) {
                    String optString = optJSONObject.optString("goods_id");
                    String optString2 = optJSONObject.optString(GroupMemberFTSPO.UID);
                    boolean optBoolean = optJSONObject.optBoolean("is_fav");
                    if (TextUtils.equals(optString, str) && (AbTest.isTrue("ab_favorite_core_ignore_uid_6630", true) || TextUtils.equals(com.aimi.android.common.auth.b.g(), optString2))) {
                        iCommonCallBack.invoke(0, Boolean.valueOf(optBoolean));
                        return;
                    } else {
                        iCommonCallBack.invoke(0, null);
                        return;
                    }
                }
                iCommonCallBack.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                PLog.w("FavoriteServiceImpl", exc);
                iCommonCallBack.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00073L1\u0005\u0007%d\u0005\u0007%s", "0", Integer.valueOf(i), String.valueOf(httpError));
                iCommonCallBack.invoke(60000, null);
            }
        }).build().execute();
    }

    private void safeCallback(final ICommonCallBack iCommonCallBack, final int i, final JSONObject jSONObject) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("com.xunmeng.pinduoduo.impl.FavoriteServiceImpl#safeCallback", new Runnable() { // from class: com.xunmeng.pinduoduo.impl.FavoriteServiceImpl.8
            @Override // java.lang.Runnable
            public void run() {
                ICommonCallBack iCommonCallBack2 = iCommonCallBack;
                if (iCommonCallBack2 != null) {
                    iCommonCallBack2.invoke(i, jSONObject);
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.interfaces.FavoriteService
    public void favAndCheck(Map<String, String> map, final String str, final ICommonCallBack iCommonCallBack, final Map<String, String> map2) {
        JSONObject jSONObject;
        if (!TextUtils.isEmpty(str) && iCommonCallBack != null) {
            if (map == null) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(map);
            }
            String str2 = a.a() + "/api/zenon/goods/fav_and_select";
            if (map != null && !map.containsKey("goods_id")) {
                try {
                    jSONObject.put("goods_id", str);
                } catch (JSONException e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
            HttpCall.get().method("post").url(str2).header(a.c()).params(jSONObject.toString()).callback(new CMTCallback<String>() { // from class: com.xunmeng.pinduoduo.impl.FavoriteServiceImpl.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    iCommonCallBack.invoke(60000, null);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    iCommonCallBack.invoke(60000, null);
                }

                /* JADX WARN: Removed duplicated region for block: B:22:0x0062 A[LOOP:0: B:20:0x005c->B:22:0x0062, LOOP_END] */
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: e */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void onResponseSuccess(int r7, java.lang.String r8) {
                    /*
                        r6 = this;
                        r7 = 60000(0xea60, float:8.4078E-41)
                        r0 = 0
                        r1 = 0
                        org.json.JSONObject r8 = com.xunmeng.pinduoduo.aop_defensor.k.a(r8)     // Catch: org.json.JSONException -> L22
                        java.lang.String r2 = "error_code"
                        int r2 = r8.optInt(r2)     // Catch: org.json.JSONException -> L20
                        r3 = 54001(0xd2f1, float:7.5672E-41)
                        if (r2 != r3) goto L1a
                        com.aimi.android.common.callback.ICommonCallBack r2 = r2     // Catch: org.json.JSONException -> L20
                        r2.invoke(r7, r1)     // Catch: org.json.JSONException -> L20
                        return
                    L1a:
                        com.aimi.android.common.callback.ICommonCallBack r2 = r2     // Catch: org.json.JSONException -> L20
                        r2.invoke(r0, r8)     // Catch: org.json.JSONException -> L20
                        goto L2c
                    L20:
                        r2 = move-exception
                        goto L24
                    L22:
                        r2 = move-exception
                        r8 = r1
                    L24:
                        com.aimi.android.common.callback.ICommonCallBack r3 = r2
                        r3.invoke(r7, r1)
                        com.google.devtools.build.android.desugar.runtime.ThrowableExtension.printStackTrace(r2)
                    L2c:
                        com.xunmeng.pinduoduo.basekit.message.Message0 r7 = new com.xunmeng.pinduoduo.basekit.message.Message0
                        java.lang.String r1 = "favorite_changed"
                        r7.<init>(r1)
                        r1 = -1
                        int r1 = com.xunmeng.pinduoduo.favorite.a.c.f(r0, r1)
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                        java.lang.String r2 = "type"
                        r7.put(r2, r1)
                        java.lang.String r1 = r3
                        java.lang.String r2 = "goods_id"
                        r7.put(r2, r1)
                        java.util.Map r1 = r4
                        if (r1 == 0) goto L78
                        int r1 = com.xunmeng.pinduoduo.aop_defensor.l.M(r1)
                        if (r1 <= 0) goto L78
                        java.util.Map r1 = r4
                        java.util.Set r1 = r1.entrySet()
                        java.util.Iterator r1 = r1.iterator()
                    L5c:
                        boolean r2 = r1.hasNext()
                        if (r2 == 0) goto L78
                        java.lang.Object r2 = r1.next()
                        java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                        java.lang.Object r3 = r2.getKey()
                        java.lang.String r3 = (java.lang.String) r3
                        java.lang.Object r2 = r2.getValue()
                        java.lang.String r2 = (java.lang.String) r2
                        r7.put(r3, r2)
                        goto L5c
                    L78:
                        com.xunmeng.pinduoduo.basekit.message.MessageCenter r1 = com.xunmeng.pinduoduo.basekit.message.MessageCenter.getInstance()
                        r1.send(r7)
                        com.xunmeng.core.ab.api.IAbTest r7 = com.xunmeng.core.ab.AbTest.instance()
                        java.lang.String r1 = "ab_favorite_core_favAndCheck_change_notification_6480"
                        r2 = 1
                        boolean r7 = r7.isFlowControl(r1, r2)
                        if (r7 == 0) goto Le6
                        if (r8 == 0) goto Le6
                        java.lang.String r7 = ""
                        java.lang.String r1 = com.xunmeng.pinduoduo.favorite.a.c.a(r0, r7)
                        java.lang.String r7 = com.xunmeng.pinduoduo.favorite.a.c.c(r0, r7)
                        java.lang.String r3 = "time"
                        long r3 = r8.optLong(r3)
                        com.aimi.android.common.e.d r8 = com.aimi.android.common.e.d.a()
                        com.aimi.android.common.e.a$a r8 = r8.l()
                        com.aimi.android.common.e.a$a r8 = r8.putLong(r1, r3)
                        r8.apply()
                        org.json.JSONObject r8 = new org.json.JSONObject
                        r8.<init>()
                        java.lang.String r5 = "action"
                        r8.put(r5, r2)     // Catch: org.json.JSONException -> Le0
                        java.lang.String r2 = r3     // Catch: org.json.JSONException -> Le0
                        r8.put(r7, r2)     // Catch: org.json.JSONException -> Le0
                        org.json.JSONArray r7 = new org.json.JSONArray     // Catch: org.json.JSONException -> Le0
                        r7.<init>()     // Catch: org.json.JSONException -> Le0
                        r7.put(r8)     // Catch: org.json.JSONException -> Le0
                        org.json.JSONObject r8 = new org.json.JSONObject     // Catch: org.json.JSONException -> Le0
                        r8.<init>()     // Catch: org.json.JSONException -> Le0
                        java.lang.String r2 = "changes"
                        r8.put(r2, r7)     // Catch: org.json.JSONException -> Le0
                        java.lang.String r7 = "favorite_type"
                        r8.put(r7, r0)     // Catch: org.json.JSONException -> Le0
                        r8.put(r1, r3)     // Catch: org.json.JSONException -> Le0
                        com.aimi.android.hybrid.module.AMNotification r7 = com.aimi.android.hybrid.module.AMNotification.get()     // Catch: org.json.JSONException -> Le0
                        java.lang.String r0 = "PDDUpdateFavoriteNotification"
                        r7.broadcast(r0, r8)     // Catch: org.json.JSONException -> Le0
                        goto Le6
                    Le0:
                        r7 = move-exception
                        java.lang.String r8 = "FavoriteServiceImpl"
                        com.xunmeng.core.log.Logger.i(r8, r7)
                    Le6:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.impl.FavoriteServiceImpl.AnonymousClass1.onResponseSuccess(int, java.lang.String):void");
                }
            }).build().execute();
        }
    }
}
