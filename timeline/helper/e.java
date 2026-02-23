package com.xunmeng.pinduoduo.timeline.helper;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.entity.ModuleGuideStarFriendData;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.service.di;
import com.xunmeng.pinduoduo.util.x;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f23389a;
    public boolean b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final e f23391a = new e();
    }

    public static void f(ModuleGuideStarFriendData moduleGuideStarFriendData) {
        if (com.android.efix.d.c(new Object[]{moduleGuideStarFriendData}, null, f23389a, true, 23523).f1422a) {
            return;
        }
        Message0 message0 = new Message0("PDD_MOMENT_INSERT_GUIDE_STAR_FRIEND_CELL");
        message0.put("module_data", moduleGuideStarFriendData);
        MessageCenter.getInstance().send(message0);
    }

    private void h(final Context context, final Moment moment, final ModuleServiceCallback<ModuleGuideStarFriendData> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{context, moment, moduleServiceCallback}, this, f23389a, false, 23522).f1422a) {
            return;
        }
        final String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(h.f23394a).h(i.f23395a).j(com.pushsdk.a.d);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("other_scid", str);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.get().url(com.xunmeng.pinduoduo.timeline.constant.b.e()).method("POST").params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<ModuleGuideStarFriendData>() { // from class: com.xunmeng.pinduoduo.timeline.helper.e.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f23390a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: g */
            public void onResponseSuccess(int i, ModuleGuideStarFriendData moduleGuideStarFriendData) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), moduleGuideStarFriendData}, this, f23390a, false, 23519).f1422a) {
                    return;
                }
                PLog.logI("Pdd.MomentActionStarFriendSetterHelper", JSONFormatUtils.toJson(moduleGuideStarFriendData), "0");
                if (x.a(context)) {
                    if (moduleGuideStarFriendData != null && moduleGuideStarFriendData.isShowCell()) {
                        moduleGuideStarFriendData.setScid(str);
                        moduleGuideStarFriendData.setBroadcastSn(moment.getBroadcastSn());
                        ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                        if (moduleServiceCallback2 != null) {
                            moduleServiceCallback2.onAction(moduleGuideStarFriendData);
                            return;
                        } else {
                            e.f(moduleGuideStarFriendData);
                            return;
                        }
                    }
                    e.this.g(moduleServiceCallback, null);
                    return;
                }
                e.this.g(moduleServiceCallback, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f23390a, false, 23525).f1422a) {
                    return;
                }
                super.onFailure(exc);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075dC", "0");
                e.this.g(moduleServiceCallback, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f23390a, false, 23526).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075dD", "0");
                e.this.g(moduleServiceCallback, null);
            }
        }).build().execute();
    }

    private boolean i(int i, int i2) {
        boolean z;
        if (501 == i && 203 == i2) {
            z = true;
        } else {
            z = false;
        }
        return 101 == i || 102 == i || 129 == i || 201 == i || z || 601 == i;
    }

    public void d(Context context, Moment moment) {
        if (com.android.efix.d.c(new Object[]{context, moment}, this, f23389a, false, 23520).f1422a) {
            return;
        }
        e(context, moment, false, null);
    }

    public void e(Context context, Moment moment, boolean z, ModuleServiceCallback<ModuleGuideStarFriendData> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{context, moment, new Byte(z ? (byte) 1 : (byte) 0), moduleServiceCallback}, this, f23389a, false, 23521).f1422a) {
            return;
        }
        if (moment != null && x.a(context)) {
            if (z && !i(moment.getType(), moment.getStorageType())) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075dE", "0");
                g(moduleServiceCallback, null);
                return;
            }
            if (AbTest.isTrue("ab_timeline_star_friend_cell_limit_7010", true)) {
                long c = p.c(TimeStamp.getRealLocalTime());
                if (c - di.ab() < 2592000000L) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075dK", "0");
                    g(moduleServiceCallback, null);
                    return;
                }
                long af = di.af();
                int ad = di.ad();
                boolean isSameDay = DateUtil.isSameDay(af, c);
                if (isSameDay && ad >= 2) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ee", "0");
                    g(moduleServiceCallback, null);
                    return;
                }
                String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(f.f23392a).h(g.f23393a).j(com.pushsdk.a.d);
                if (TextUtils.isEmpty(str)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075ef", "0");
                    g(moduleServiceCallback, null);
                    return;
                }
                String ah = di.ah();
                if (isSameDay && TextUtils.equals(ah, str)) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075eu", "0");
                    g(moduleServiceCallback, null);
                    return;
                }
            }
            h(context, moment, moduleServiceCallback);
            return;
        }
        g(moduleServiceCallback, null);
    }

    public void g(ModuleServiceCallback<ModuleGuideStarFriendData> moduleServiceCallback, ModuleGuideStarFriendData moduleGuideStarFriendData) {
        if (!com.android.efix.d.c(new Object[]{moduleServiceCallback, moduleGuideStarFriendData}, this, f23389a, false, 23524).f1422a && moduleServiceCallback != null) {
            moduleServiceCallback.onAction(moduleGuideStarFriendData);
        }
    }

    private e() {
        this.b = false;
    }

    public static e c() {
        return a.f23391a;
    }
}
