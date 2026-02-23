package com.xunmeng.pinduoduo.friend.d;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.friend.entity.IgnoreResponse;
import com.xunmeng.pinduoduo.friend.entity.SuccessResponse;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.social.common.entity.CommonSuccResponse;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.event.SocialFriendOperatorRecord;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.IMService;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15414a;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.friend.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    private static class C0649a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f15426a = new a();
    }

    private Object A(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, f15414a, false, 21933);
        if (c.f1422a) {
            return c.b;
        }
        if (context instanceof BaseActivity) {
            return ((BaseActivity) context).requestTag();
        }
        return null;
    }

    public void c(Object obj, final FriendInfo friendInfo, String str, final String str2, final ModuleServiceCallback<Pair<Boolean, String>> moduleServiceCallback) {
        if (com.android.efix.d.c(new Object[]{obj, friendInfo, str, str2, moduleServiceCallback}, this, f15414a, false, 21909).f1422a) {
            return;
        }
        boolean h = com.xunmeng.pinduoduo.friend.i.f.h(friendInfo);
        String str3 = com.pushsdk.a.d;
        if (h) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073vP", "0");
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_scid", friendInfo.getScid());
        if (!TextUtils.isEmpty(friendInfo.getChatGroupName())) {
            str3 = friendInfo.getChatGroupName();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "chat_group_name", str3);
        if (!TextUtils.isEmpty(friendInfo.getChatGroupId())) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "chat_group_id", friendInfo.getChatGroupId());
        }
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, str2);
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "verify_info", str);
        }
        String personalCardFromScid = friendInfo.getPersonalCardFromScid();
        if (!TextUtils.isEmpty(personalCardFromScid)) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "share_from_scid", personalCardFromScid);
        }
        final com.xunmeng.pinduoduo.friend.e.c cVar = new com.xunmeng.pinduoduo.friend.e.c();
        HttpCall.get().tag(obj).url(com.xunmeng.pinduoduo.friend.constant.a.j()).method("post").header(com.xunmeng.pinduoduo.friend.constant.a.b()).params(hashMap).callback(new CMTCallback<CommonSuccResponse>() { // from class: com.xunmeng.pinduoduo.friend.d.a.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15415a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: g */
            public void onResponseSuccess(int i, CommonSuccResponse commonSuccResponse) {
                String str4;
                if (com.android.efix.d.c(new Object[]{new Integer(i), commonSuccResponse}, this, f15415a, false, 6951).f1422a) {
                    return;
                }
                if (a.this.r(commonSuccResponse)) {
                    cVar.b(friendInfo);
                    if (moduleServiceCallback != null) {
                        if (TextUtils.equals(str2, "ADD_FRIEND_OPTIMIZE_TL_MID")) {
                            str4 = ImString.getString((int) R.string.app_social_common_add_friends_horizontal_scroll_add_toast);
                        } else {
                            str4 = ImString.get(R.string.im_msg_add_friend);
                        }
                        moduleServiceCallback.onAction(new Pair(true, str4));
                    } else {
                        ToastUtil.showCustomToast(ImString.get(R.string.im_msg_add_friend));
                    }
                    SocialFriendOperatorRecord.a().c(friendInfo.getScid(), "add");
                    return;
                }
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(false, ImString.get(R.string.im_err_add_friend_v2)));
                } else {
                    ToastUtil.showCustomToast(ImString.get(R.string.im_err_add_friend_v2));
                }
                SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "add", -1, com.pushsdk.a.d);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f15415a, false, 6954).f1422a) {
                    return;
                }
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(false, ImString.get(R.string.im_err_add_friend_v2)));
                } else {
                    a.this.u();
                }
                SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "add", -1, com.pushsdk.a.d);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                boolean z = false;
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15415a, false, 6956).f1422a) {
                    return;
                }
                String str4 = ImString.get(R.string.im_err_add_friend_v2);
                if (httpError != null) {
                    int error_code = httpError.getError_code();
                    PLog.logI("Pdd.FriendInfoModel", "code:" + i + ":getError_code() " + error_code, "0");
                    cVar.c(friendInfo, error_code);
                    if (!TextUtils.isEmpty(httpError.getError_msg())) {
                        str4 = httpError.getError_msg();
                    }
                }
                if (moduleServiceCallback != null) {
                    if (TextUtils.equals(str2, "ADD_FRIEND_OPTIMIZE_TL_MID")) {
                        if (httpError != null && httpError.getError_code() == 53201) {
                            z = true;
                        }
                        moduleServiceCallback.onAction(new Pair(Boolean.valueOf(z), str4));
                    } else {
                        moduleServiceCallback.onAction(new Pair(false, str4));
                    }
                } else {
                    ToastUtil.showCustomToast(str4);
                }
                SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "add", com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(b.f15427a).j(-1)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(c.f15428a).j(com.pushsdk.a.d));
            }
        }).build().execute();
    }

    public void d(Context context, FriendInfo friendInfo, String str) {
        if (com.android.efix.d.c(new Object[]{context, friendInfo, str}, this, f15414a, false, 21913).f1422a) {
            return;
        }
        e(context, friendInfo, str, null);
    }

    public void e(Context context, FriendInfo friendInfo, String str, ModuleServiceCallback<Pair<Boolean, String>> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, friendInfo, str, moduleServiceCallback}, this, f15414a, false, 21914).f1422a) {
            return;
        }
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        c(obj, friendInfo, com.pushsdk.a.d, str, moduleServiceCallback);
    }

    public void f(Context context, final FriendInfo friendInfo, String str, final ModuleServiceCallback<Pair<Boolean, String>> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, friendInfo, str, moduleServiceCallback}, this, f15414a, false, 21915).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073wd", "0");
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_scid", friendInfo.getScid());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "is_self_accept_as_new_friend", "true");
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, str);
        HttpCall.Builder builder = HttpCall.get();
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        builder.tag(obj).url(com.xunmeng.pinduoduo.friend.constant.a.h()).method("post").header(com.xunmeng.pinduoduo.friend.constant.a.b()).params(hashMap).callback(new CMTCallback<SuccessResponse>() { // from class: com.xunmeng.pinduoduo.friend.d.a.6

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15422a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, SuccessResponse successResponse) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), successResponse}, this, f15422a, false, 6962).f1422a) {
                    return;
                }
                if (a.this.s(successResponse)) {
                    new com.xunmeng.pinduoduo.friend.e.b().b(friendInfo);
                    ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                    if (moduleServiceCallback2 != null) {
                        moduleServiceCallback2.onAction(new Pair(true, ImString.getString((int) R.string.app_friend_accept_success)));
                    }
                    SocialFriendOperatorRecord.a().c(friendInfo.getScid(), "accept");
                    return;
                }
                ModuleServiceCallback moduleServiceCallback3 = moduleServiceCallback;
                if (moduleServiceCallback3 != null) {
                    moduleServiceCallback3.onAction(new Pair(false, ImString.getString((int) R.string.app_friend_network_error_v2)));
                }
                SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "accept", -1, com.pushsdk.a.d);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f15422a, false, 6965).f1422a) {
                    return;
                }
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(false, ImString.getString((int) R.string.app_friend_network_error_v2)));
                }
                SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "accept", -1, com.pushsdk.a.d);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15422a, false, 6968).f1422a) {
                    return;
                }
                String string = ImString.getString((int) R.string.app_friend_network_error_v2);
                if (httpError == null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073w6", "0");
                } else {
                    if (!TextUtils.isEmpty(httpError.getError_msg())) {
                        string = httpError.getError_msg();
                    }
                    if (53103 == i) {
                        string = ImString.getString((int) R.string.app_friend_accept_one_key_max_error);
                    }
                }
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(false, string));
                }
                SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "accept", com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(h.f15433a).j(-1)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(i.f15434a).j(com.pushsdk.a.d));
            }
        }).build().execute();
    }

    public void g(final Context context, final FriendInfo friendInfo, String str) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, friendInfo, str}, this, f15414a, false, 21916).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073wd", "0");
            return;
        }
        CMTCallback<SuccessResponse> cMTCallback = new CMTCallback<SuccessResponse>() { // from class: com.xunmeng.pinduoduo.friend.d.a.7

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15423a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, SuccessResponse successResponse) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), successResponse}, this, f15423a, false, 6963).f1422a) {
                    return;
                }
                if (a.this.s(successResponse)) {
                    new com.xunmeng.pinduoduo.friend.e.b().b(friendInfo);
                    ToastUtil.showCustomToast(ImString.get(R.string.app_friend_accept_application_toast_text));
                    com.xunmeng.pinduoduo.friend.c.b.b();
                    SocialFriendOperatorRecord.a().c(friendInfo.getScid(), "accept");
                    return;
                }
                a.this.u();
                SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "accept", -1, com.pushsdk.a.d);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f15423a, false, 6967).f1422a) {
                    return;
                }
                a.this.u();
                SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "accept", -1, com.pushsdk.a.d);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15423a, false, 6970).f1422a) {
                    return;
                }
                super.onResponseError(i, httpError);
                if (httpError != null) {
                    PLog.logI("Pdd.FriendInfoModel", "code:" + i + ":getError_code() " + httpError.getError_code(), "0");
                    if (53102 == httpError.getError_code()) {
                        a.this.i(context, ImString.get(R.string.app_friend_accept_exceed_maximum_title), ImString.get(R.string.app_friend_accept_exceed_maximum_content), ImString.get(R.string.app_friend_accept_exceed_maximum_confirm_text));
                    } else if (53101 == httpError.getError_code()) {
                        a.this.i(context, ImString.get(R.string.app_friend_accept_exceed_maximum_title_v2), ImString.get(R.string.app_friend_accept_exceed_maximum_content_v2), ImString.get(R.string.app_friend_accept_exceed_maximum_confirm_text));
                    } else {
                        ToastUtil.showCustomToast(httpError.getError_msg());
                    }
                } else {
                    a.this.u();
                }
                SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "accept", com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(j.f15435a).j(-1)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(k.f15436a).j(com.pushsdk.a.d));
            }
        };
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_scid", friendInfo.getScid());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "is_self_accept_as_new_friend", "true");
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, str);
        HttpCall.Builder builder = HttpCall.get();
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        builder.tag(obj).url(com.xunmeng.pinduoduo.friend.constant.a.h()).method("post").header(com.xunmeng.pinduoduo.friend.constant.a.b()).params(hashMap).callback(cMTCallback).build().execute();
    }

    public void h(Context context, final FriendInfo friendInfo, String str, String str2, final ModuleServiceCallback<Pair<Boolean, String>> moduleServiceCallback) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, friendInfo, str, str2, moduleServiceCallback}, this, f15414a, false, 21917).f1422a) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073wO", "0");
            return;
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_uin", str);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "uin", com.aimi.android.common.auth.b.N());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "secret_key", str2);
        HttpCall.Builder builder = HttpCall.get();
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        builder.tag(obj).url(com.xunmeng.pinduoduo.friend.constant.a.i()).method("post").header(com.xunmeng.pinduoduo.friend.constant.a.b()).params(hashMap).callback(new CMTCallback<SuccessResponse>() { // from class: com.xunmeng.pinduoduo.friend.d.a.8

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15424a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, SuccessResponse successResponse) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), successResponse}, this, f15424a, false, 6964).f1422a) {
                    return;
                }
                if (a.this.s(successResponse)) {
                    new com.xunmeng.pinduoduo.friend.e.b().b(friendInfo);
                    ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                    if (moduleServiceCallback2 != null) {
                        moduleServiceCallback2.onAction(new Pair(true, ImString.getString((int) R.string.app_friend_accept_success)));
                    }
                    SocialFriendOperatorRecord.a().c(friendInfo.getScid(), "accept");
                    return;
                }
                ModuleServiceCallback moduleServiceCallback3 = moduleServiceCallback;
                if (moduleServiceCallback3 != null) {
                    moduleServiceCallback3.onAction(new Pair(false, ImString.getString((int) R.string.app_friend_network_error_v2)));
                }
                SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "accept", -1, com.pushsdk.a.d);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f15424a, false, 6969).f1422a) {
                    return;
                }
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(false, ImString.getString((int) R.string.app_friend_network_error_v2)));
                }
                SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "accept", -1, com.pushsdk.a.d);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15424a, false, 6966).f1422a) {
                    return;
                }
                String string = ImString.getString((int) R.string.app_friend_network_error_v2);
                if (httpError == null) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073w6", "0");
                } else {
                    if (!TextUtils.isEmpty(httpError.getError_msg())) {
                        string = httpError.getError_msg();
                    }
                    if (53103 == i) {
                        string = ImString.getString((int) R.string.app_friend_accept_one_key_max_error);
                    }
                }
                ModuleServiceCallback moduleServiceCallback2 = moduleServiceCallback;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(new Pair(false, string));
                }
                SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "accept", com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(l.f15437a).j(-1)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(m.f15438a).j(com.pushsdk.a.d));
            }
        }).build().execute();
    }

    public void i(Context context, String str, String str2, String str3) {
        if (!com.android.efix.d.c(new Object[]{context, str, str2, str3}, this, f15414a, false, 21920).f1422a && !com.xunmeng.pinduoduo.util.a.c(context)) {
            AlertDialogHelper.build(context).title(str).showCloseBtn(true).content(str2).confirm(str3).show();
        }
    }

    public void j(Context context, FriendInfo friendInfo, String str) {
        if (com.android.efix.d.c(new Object[]{context, friendInfo, str}, this, f15414a, false, 21922).f1422a) {
            return;
        }
        k(context, friendInfo, null, str);
    }

    public void k(Context context, final FriendInfo friendInfo, CMTCallback<IgnoreResponse> cMTCallback, String str) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, friendInfo, cMTCallback, str}, this, f15414a, false, 21923).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073wV", "0");
            return;
        }
        if (cMTCallback == null) {
            cMTCallback = new CMTCallback<IgnoreResponse>() { // from class: com.xunmeng.pinduoduo.friend.d.a.9

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15425a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, IgnoreResponse ignoreResponse) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), ignoreResponse}, this, f15425a, false, 6971).f1422a) {
                        return;
                    }
                    if (a.this.t(ignoreResponse)) {
                        new com.xunmeng.pinduoduo.friend.e.f().b(friendInfo);
                        SocialFriendOperatorRecord.a().c(friendInfo.getScid(), "ignore");
                        return;
                    }
                    a.this.u();
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "ignore", -1, com.pushsdk.a.d);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (com.android.efix.d.c(new Object[]{exc}, this, f15425a, false, 6972).f1422a) {
                        return;
                    }
                    a.this.u();
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "ignore", -1, com.pushsdk.a.d);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15425a, false, 6973).f1422a) {
                        return;
                    }
                    super.onResponseError(i, httpError);
                    if (httpError != null) {
                        PLog.logD("Pdd.FriendInfoModel", "code:" + i + ":getError_code() " + httpError.getError_code(), "0");
                        ToastUtil.showCustomToast(httpError.getError_msg());
                    }
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "ignore", com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(n.f15439a).j(-1)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(o.f15440a).j(com.pushsdk.a.d));
                }
            };
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "ignore_scid", friendInfo.getScid());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, str);
        HttpCall.Builder builder = HttpCall.get();
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        builder.tag(obj).url(com.xunmeng.pinduoduo.friend.constant.a.d()).method("post").header(com.xunmeng.pinduoduo.friend.constant.a.b()).params(hashMap).callback(cMTCallback).build().execute();
    }

    public void l(FriendInfo friendInfo) {
        if (com.android.efix.d.c(new Object[]{friendInfo}, this, f15414a, false, 21924).f1422a) {
            return;
        }
        m(new com.xunmeng.pinduoduo.friend.e.e(), friendInfo);
    }

    public void m(com.xunmeng.pinduoduo.friend.e.e eVar, FriendInfo friendInfo) {
        if (com.android.efix.d.c(new Object[]{eVar, friendInfo}, this, f15414a, false, 21928).f1422a) {
            return;
        }
        eVar.b(friendInfo);
        com.xunmeng.pinduoduo.friend.c.b.a(friendInfo.getScid());
        SocialFriendOperatorRecord.a().c(friendInfo.getScid(), "delete");
    }

    public void n(Context context, FriendInfo friendInfo, IMService.a aVar, String str) {
        if (com.android.efix.d.c(new Object[]{context, friendInfo, aVar, str}, this, f15414a, false, 21929).f1422a) {
            return;
        }
        o(context, friendInfo, null, aVar, str);
    }

    public void o(Context context, final FriendInfo friendInfo, CMTCallback<SuccessResponse> cMTCallback, final IMService.a aVar, String str) {
        if (com.android.efix.d.c(new Object[]{context, friendInfo, cMTCallback, aVar, str}, this, f15414a, false, 21930).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073xk", "0");
            return;
        }
        if (aVar != null) {
            aVar.a();
        }
        final com.xunmeng.pinduoduo.friend.e.e eVar = new com.xunmeng.pinduoduo.friend.e.e();
        if (cMTCallback == null) {
            cMTCallback = new CMTCallback<SuccessResponse>() { // from class: com.xunmeng.pinduoduo.friend.d.a.10

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15416a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: f */
                public void onResponseSuccess(int i, SuccessResponse successResponse) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), successResponse}, this, f15416a, false, 6977).f1422a) {
                        return;
                    }
                    if (a.this.s(successResponse)) {
                        IMService.a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.b(com.pushsdk.a.d);
                        }
                        a.this.m(eVar, friendInfo);
                        return;
                    }
                    IMService.a aVar3 = aVar;
                    if (aVar3 != null) {
                        aVar3.c();
                    }
                    a.this.u();
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "delete", -1, com.pushsdk.a.d);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (com.android.efix.d.c(new Object[]{exc}, this, f15416a, false, 6978).f1422a) {
                        return;
                    }
                    IMService.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.c();
                    }
                    a.this.u();
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "delete", -1, com.pushsdk.a.d);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15416a, false, 6979).f1422a) {
                        return;
                    }
                    if (httpError != null) {
                        PLog.logI("Pdd.FriendInfoModel", "code:" + i + ":getError_code() " + httpError.getError_code(), "0");
                        IMService.a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.c();
                        }
                        ToastUtil.showCustomToast(httpError.getError_msg());
                        eVar.c(friendInfo, httpError.getError_code());
                    }
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "delete", com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(p.f15441a).j(-1)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(q.f15442a).j(com.pushsdk.a.d));
                }
            };
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_scid", friendInfo.getScid());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, str);
        HttpCall.get().tag(A(context)).url(com.xunmeng.pinduoduo.friend.constant.a.c()).method("post").header(com.xunmeng.pinduoduo.friend.constant.a.b()).params(hashMap).callback(cMTCallback).build().execute();
    }

    public void p(Object obj, final FriendInfo friendInfo, CMTCallback<SuccessResponse> cMTCallback, final IMService.a aVar, String str) {
        if (com.android.efix.d.c(new Object[]{obj, friendInfo, cMTCallback, aVar, str}, this, f15414a, false, 21931).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073xw", "0");
            return;
        }
        if (aVar != null) {
            aVar.a();
        }
        if (cMTCallback == null) {
            cMTCallback = new CMTCallback<SuccessResponse>() { // from class: com.xunmeng.pinduoduo.friend.d.a.11

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15417a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: e */
                public void onResponseSuccess(int i, SuccessResponse successResponse) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), successResponse}, this, f15417a, false, 6974).f1422a) {
                        return;
                    }
                    if (a.this.s(successResponse)) {
                        IMService.a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.b(com.pushsdk.a.d);
                        }
                        ToastUtil.showCustomToast(ImString.get(R.string.app_friend_block_success));
                        new com.xunmeng.pinduoduo.friend.e.d().b(friendInfo);
                        SocialFriendOperatorRecord.a().c(friendInfo.getScid(), "block");
                        com.xunmeng.pinduoduo.social.common.star_friend.f.b(false, 0, friendInfo);
                        return;
                    }
                    IMService.a aVar3 = aVar;
                    if (aVar3 != null) {
                        aVar3.c();
                    }
                    a.this.u();
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "block", -1, com.pushsdk.a.d);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (com.android.efix.d.c(new Object[]{exc}, this, f15417a, false, 6975).f1422a) {
                        return;
                    }
                    IMService.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.c();
                    }
                    a.this.u();
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "block", -1, com.pushsdk.a.d);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15417a, false, 6976).f1422a) {
                        return;
                    }
                    super.onResponseError(i, httpError);
                    IMService.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.c();
                    }
                    if (httpError != null) {
                        PLog.logI("Pdd.FriendInfoModel", "code:" + i + ":getError_code() " + httpError.getError_code(), "0");
                        ToastUtil.showCustomToast(httpError.getError_msg());
                    } else {
                        a.this.u();
                    }
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "block", com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(r.f15443a).j(-1)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(s.f15444a).j(com.pushsdk.a.d));
                }
            };
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_scid", friendInfo.getScid());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, str);
        HttpCall.get().tag(obj).url(com.xunmeng.pinduoduo.friend.constant.a.y()).method("post").header(com.xunmeng.pinduoduo.friend.constant.a.b()).params(hashMap).callback(cMTCallback).build().execute();
    }

    public void q(Object obj, final FriendInfo friendInfo, CMTCallback<SuccessResponse> cMTCallback, IMService.a aVar, String str) {
        if (com.android.efix.d.c(new Object[]{obj, friendInfo, cMTCallback, aVar, str}, this, f15414a, false, 21932).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073xw", "0");
            return;
        }
        if (cMTCallback == null) {
            cMTCallback = new CMTCallback<SuccessResponse>() { // from class: com.xunmeng.pinduoduo.friend.d.a.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15418a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: d */
                public void onResponseSuccess(int i, SuccessResponse successResponse) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), successResponse}, this, f15418a, false, 6952).f1422a) {
                        return;
                    }
                    if (a.this.s(successResponse)) {
                        ToastUtil.showCustomToast(ImString.get(R.string.app_friend_unblock_success));
                        new com.xunmeng.pinduoduo.friend.e.h().b(friendInfo);
                        SocialFriendOperatorRecord.a().c(friendInfo.getScid(), "unblock");
                        return;
                    }
                    a.this.u();
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "unblock", -1, com.pushsdk.a.d);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (com.android.efix.d.c(new Object[]{exc}, this, f15418a, false, 6955).f1422a) {
                        return;
                    }
                    a.this.u();
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "unblock", -1, com.pushsdk.a.d);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15418a, false, 6958).f1422a) {
                        return;
                    }
                    super.onResponseError(i, httpError);
                    if (httpError != null) {
                        PLog.logI("Pdd.FriendInfoModel", "code:" + i + ":getError_code() " + httpError.getError_code(), "0");
                        ToastUtil.showCustomToast(httpError.getError_msg());
                    } else {
                        a.this.u();
                    }
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "unblock", com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(d.f15429a).j(-1)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(e.f15430a).j(com.pushsdk.a.d));
                }
            };
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_scid", friendInfo.getScid());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, str);
        HttpCall.get().tag(obj).url(com.xunmeng.pinduoduo.friend.constant.a.z()).method("post").header(com.xunmeng.pinduoduo.friend.constant.a.b()).params(hashMap).callback(cMTCallback).build().execute();
    }

    public boolean r(CommonSuccResponse commonSuccResponse) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{commonSuccResponse}, this, f15414a, false, 21934);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return commonSuccResponse != null && commonSuccResponse.isSuccess();
    }

    public boolean s(SuccessResponse successResponse) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{successResponse}, this, f15414a, false, 21935);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return successResponse != null && successResponse.isSuccess();
    }

    public boolean t(IgnoreResponse ignoreResponse) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{ignoreResponse}, this, f15414a, false, 21936);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return ignoreResponse != null && ignoreResponse.isSuccess();
    }

    public void u() {
        if (com.android.efix.d.c(new Object[0], this, f15414a, false, 21938).f1422a) {
            return;
        }
        ToastUtil.showCustomToast(ImString.get(R.string.app_friend_network_error_v2));
    }

    public void v() {
        if (com.android.efix.d.c(new Object[0], this, f15414a, false, 21939).f1422a) {
            return;
        }
        HttpCall.get().method("post").url(com.xunmeng.pinduoduo.friend.constant.a.r()).header(com.xunmeng.pinduoduo.friend.constant.a.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.friend.d.a.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15419a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, f15419a, false, 6950).f1422a) {
                    return;
                }
                com.xunmeng.pinduoduo.friend.c.b.c();
            }
        }).build().execute();
    }

    public void w(Context context, String str, boolean z, String str2) {
        Object obj;
        if (com.android.efix.d.c(new Object[]{context, str, new Byte(z ? (byte) 1 : (byte) 0), str2}, this, f15414a, false, 21940).f1422a) {
            return;
        }
        String s = com.xunmeng.pinduoduo.friend.constant.a.s();
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_scid", str);
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "messages_required", String.valueOf(z));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, Consts.PAGE_SOURCE, str2);
        HttpCall.Builder builder = HttpCall.get();
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        builder.tag(obj).url(s).method("post").header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.friend.d.a.4

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f15420a;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, f15420a, false, 6953).f1422a) {
                    return;
                }
                if (jSONObject != null) {
                    String optString = jSONObject.optString(ErrorPayload.STYLE_TOAST);
                    if (!TextUtils.isEmpty(optString)) {
                        ToastUtil.showCustomToast(optString);
                        return;
                    }
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00073wg", "0");
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_friend_profile_ask_who_failed));
                    return;
                }
                ToastUtil.showCustomToast(ImString.getString((int) R.string.app_friend_profile_ask_who_failed));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15420a, false, 6957).f1422a) {
                    return;
                }
                if (httpError != null && !TextUtils.isEmpty(httpError.getError_msg())) {
                    ToastUtil.showCustomToast(httpError.getError_msg());
                } else {
                    ToastUtil.showCustomToast(ImString.getString((int) R.string.app_friend_profile_ask_who_failed));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
            }
        }).build().execute();
    }

    public void x(Context context, String str, String str2) {
        if (!com.android.efix.d.c(new Object[]{context, str, str2}, this, f15414a, false, 21941).f1422a && !com.xunmeng.pinduoduo.util.a.c(context)) {
            AlertDialogHelper.build(context).showCloseBtn(true).content(str).confirm(str2).show();
        }
    }

    public void y(Context context, FriendInfo friendInfo, String str) {
        if (com.android.efix.d.c(new Object[]{context, friendInfo, str}, this, f15414a, false, 21942).f1422a) {
            return;
        }
        z(context, friendInfo, null, str);
    }

    public void z(final Context context, final FriendInfo friendInfo, CMTCallback<SuccessResponse> cMTCallback, String str) {
        if (com.android.efix.d.c(new Object[]{context, friendInfo, cMTCallback, str}, this, f15414a, false, 21943).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.friend.i.f.h(friendInfo)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073y5", "0");
            return;
        }
        final com.xunmeng.pinduoduo.friend.e.g gVar = new com.xunmeng.pinduoduo.friend.e.g();
        if (cMTCallback == null) {
            cMTCallback = new CMTCallback<SuccessResponse>() { // from class: com.xunmeng.pinduoduo.friend.d.a.5

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f15421a;

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: f */
                public void onResponseSuccess(int i, SuccessResponse successResponse) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), successResponse}, this, f15421a, false, 6959).f1422a) {
                        return;
                    }
                    if (a.this.s(successResponse)) {
                        gVar.b(friendInfo);
                        SocialFriendOperatorRecord.a().c(friendInfo.getScid(), "recall");
                        return;
                    }
                    a.this.u();
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "recall", -1, com.pushsdk.a.d);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    if (com.android.efix.d.c(new Object[]{exc}, this, f15421a, false, 6960).f1422a) {
                        return;
                    }
                    a.this.u();
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "recall", -1, com.pushsdk.a.d);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onResponseError(int i, HttpError httpError) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f15421a, false, 6961).f1422a) {
                        return;
                    }
                    super.onResponseError(i, httpError);
                    if (httpError != null) {
                        PLog.logD("Pdd.FriendInfoModel", "code:" + i + ":getError_code() " + httpError.getError_code(), "0");
                        gVar.c(friendInfo, httpError.getError_code());
                        if (httpError.getError_code() == 53222) {
                            a.this.x(context, ImString.getString((int) R.string.app_friend_recall_request_failed_content), ImString.getString((int) R.string.app_friend_recall_request_failed_confirm));
                        } else if (!TextUtils.isEmpty(httpError.getError_msg())) {
                            ToastUtil.showCustomToast(httpError.getError_msg());
                        } else {
                            a.this.u();
                        }
                    } else {
                        a.this.u();
                    }
                    SocialFriendOperatorRecord.a().d(friendInfo.getScid(), "recall", com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(f.f15431a).j(-1)), (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(httpError).h(g.f15432a).j(com.pushsdk.a.d));
                }
            };
        }
        HashMap<String, String> hashMap = new HashMap<>();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "other_scid", friendInfo.getScid());
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, BaseFragment.EXTRA_KEY_SCENE, str);
        HttpCall.get().tag(A(context)).url(com.xunmeng.pinduoduo.friend.constant.a.w()).method("post").header(com.xunmeng.pinduoduo.friend.constant.a.b()).params(hashMap).callback(cMTCallback).build().execute();
    }

    public static a b() {
        return C0649a.f15426a;
    }
}
