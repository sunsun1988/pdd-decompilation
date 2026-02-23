package com.xunmeng.pinduoduo.timeline.b;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.util.ToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.FriendSelectAtFriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.timeline.entity.InviteFriendsResponse;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.timeline.extension.selection.SelectorCeilingModuleBuilder;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k {
    public static void c(Moment moment) {
        if (moment == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000759D", "0");
            return;
        }
        User user = moment.getUser();
        if (user == null) {
            return;
        }
        String broadcastSn = moment.getBroadcastSn();
        String scid = user.getScid();
        if (!TextUtils.isEmpty(broadcastSn) && !TextUtils.isEmpty(scid)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000759E", "0");
            com.xunmeng.pinduoduo.timeline.helper.n.a(broadcastSn, scid);
        }
    }

    private static boolean i(BaseSocialFragment baseSocialFragment) {
        if (baseSocialFragment != null && baseSocialFragment.i()) {
            return false;
        }
        return true;
    }

    public static void a(BaseSocialFragment baseSocialFragment, Moment moment) {
        if (!i(baseSocialFragment) && moment != null && !TextUtils.isEmpty(moment.getBroadcastSn())) {
            g(baseSocialFragment, moment);
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000758Q", "0");
        }
    }

    public static void b(BaseSocialFragment baseSocialFragment, Moment moment) {
        if (!i(baseSocialFragment) && moment != null && !TextUtils.isEmpty(moment.getBroadcastSn())) {
            h(baseSocialFragment, moment);
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007592", "0");
        }
    }

    public static void d(final Context context, final FriendSelectAtFriendInfo friendSelectAtFriendInfo) {
        if (!com.xunmeng.pinduoduo.util.x.a(context)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075a0", "0");
        } else if (friendSelectAtFriendInfo != null && !TextUtils.isEmpty(friendSelectAtFriendInfo.getBroadcastSn())) {
            List<String> j = a.b.h(friendSelectAtFriendInfo.getRemindUserInfos()).m(o.f22983a).j();
            Activity d = com.xunmeng.pinduoduo.util.x.d(context);
            if (d instanceof FragmentActivity) {
                SelectorCeilingModuleBuilder titleWord = new SelectorCeilingModuleBuilder().setTitleWord(ImString.getString((int) R.string.app_timeline_friend_selector_default_select_module_title));
                titleWord.setModuleFriendsCacheKey(com.xunmeng.pinduoduo.social.common.m.a.d.f(friendSelectAtFriendInfo.getRemindUserInfos()));
                titleWord.setDrawRes(R.drawable.pdd_res_0x7f07045e);
                titleWord.setShrinkSize(3);
                Selection.Builder.get().scene("TEMPLATE_AT_TEXT_AT_FRIEND").setCanSelectNone(false).setSelectMode(Selection.SelectMode.MULTI_ONLY).setMultiTitle(friendSelectAtFriendInfo.getFriendSelectorTitle()).setDefaultSelectedScids(j).setMaxCount(com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.max_count_moment_at_friend", "200"), CommandConfig.VIDEO_DUMP)).setCeilingModuleList(Collections.singletonList(titleWord)).build().d((FragmentActivity) d, new Selection.a() { // from class: com.xunmeng.pinduoduo.timeline.b.k.1
                    @Override // com.xunmeng.pinduoduo.timeline.extension.selection.Selection.a
                    public void e(Bundle bundle) {
                        if (bundle != null && com.xunmeng.pinduoduo.util.x.a(context)) {
                            k.e(context, friendSelectAtFriendInfo.getBroadcastSn(), friendSelectAtFriendInfo.getBroadcastScid(), friendSelectAtFriendInfo.getAtSource(), (List) bundle.getSerializable("selected_friends"));
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.selection.Selection.a
                    public void g(boolean z) {
                        com.xunmeng.pinduoduo.timeline.extension.selection.c.b(this, z);
                    }

                    @Override // com.xunmeng.pinduoduo.timeline.extension.selection.Selection.a
                    public void f() {
                        com.xunmeng.pinduoduo.timeline.extension.selection.c.a(this);
                    }
                });
            }
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ah", "0");
        }
    }

    public static void e(final Context context, final String str, final String str2, int i, List<FriendInfo> list) {
        if (!com.xunmeng.pinduoduo.util.x.a(context)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075aD", "0");
        } else if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            JSONArray jSONArray = new JSONArray();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                FriendInfo friendInfo = (FriendInfo) V.next();
                if (!TextUtils.isEmpty(friendInfo.getScid())) {
                    jSONArray.put(friendInfo.getScid());
                }
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("friend_scid_list", jSONArray);
                jSONObject.put("broadcast_sn", str);
                if (i <= 0) {
                    i = 32;
                }
                jSONObject.put("at_source", i);
                jSONObject.put("at_choose_friend_type", 0);
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
            ((TimelineInternalService) Router.build("app_route_timeline_internal_service").getGlobalService(TimelineInternalService.class)).sendInviteFriends(null, jSONObject.toString(), 0, new ModuleServiceCallback(context, str, str2) { // from class: com.xunmeng.pinduoduo.timeline.b.p

                /* renamed from: a  reason: collision with root package name */
                private final Context f22984a;
                private final String b;
                private final String c;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    k.f(this.f22984a, this.b, this.c, (Pair) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22984a = context;
                    this.b = str;
                    this.c = str2;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str3) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i2, str3);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i2, String str3, String str4) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i2, str3, str4);
                }
            });
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075aO", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(Context context, String str, String str2, Pair pair) {
        InviteFriendsResponse inviteFriendsResponse;
        if (com.xunmeng.pinduoduo.util.x.a(context)) {
            if (pair != null && (inviteFriendsResponse = (InviteFriendsResponse) pair.first) != null && inviteFriendsResponse.isExecuted()) {
                String str3 = ImString.get(R.string.app_timeline_faq_invite_friends_succeed);
                if (!TextUtils.isEmpty(inviteFriendsResponse.getToast())) {
                    str3 = inviteFriendsResponse.getToast();
                }
                ToastUtil.showCustomToast(str3);
                com.xunmeng.pinduoduo.timeline.helper.n.a(str, str2);
                return;
            }
            ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_faq_invite_friends_failed));
        }
    }

    private static void g(BaseSocialFragment baseSocialFragment, Moment moment) {
        Selection.Builder selectMode = Selection.Builder.get().setCanSelectNone(false).setMessageName("moments_normal_invite_friends_resp").setSelectMode(Selection.SelectMode.MULTI_ONLY);
        selectMode.scene("INVITE_PANEL").setDefaultSelectedScids((List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getAtInfo()).h(l.f22980a).h(m.f22981a).j(null));
        selectMode.build().b(baseSocialFragment);
    }

    private static void h(BaseSocialFragment baseSocialFragment, Moment moment) {
        String str = null;
        Moment.AtGuide atGuide = (Moment.AtGuide) a.C0881a.a(moment.getAtInfo()).g(n.f22982a).c(null);
        if (atGuide == null) {
            return;
        }
        String inviteFriendsTitle = atGuide.getInviteFriendsTitle();
        boolean isInviteFriendsCanGetRedEnvelope = atGuide.isInviteFriendsCanGetRedEnvelope();
        List<String> invitedFriends = atGuide.getInvitedFriends();
        if (TextUtils.isEmpty(inviteFriendsTitle)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000759r", "0");
            return;
        }
        if (isInviteFriendsCanGetRedEnvelope) {
            str = "https://funimg.pddpic.com/pxq/73813738-fd95-4459-888c-f356955940e1.png.slim.png";
        }
        Selection.Builder builder = Selection.Builder.get();
        builder.scene("TEMPLATE_INVITED_FRIENDS_" + moment.getStorageType()).setCanSelectNone(false).setSelectMode(Selection.SelectMode.MULTI_ONLY).setMainTitle(inviteFriendsTitle).setMainTitleRightTag(str).setMessageName("moments_template_invite_friends_resp").setDefaultSelectedScids(invitedFriends).build().b(baseSocialFragment);
    }
}
