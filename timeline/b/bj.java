package com.xunmeng.pinduoduo.timeline.b;

import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.social.common.entity.SubscribeFriendInfo;
import com.xunmeng.pinduoduo.social.common.media_browser.fragment.BaseMediaBrowserFragment;
import com.xunmeng.pinduoduo.social.common.star_friend.StarFriendGlobalData;
import com.xunmeng.pinduoduo.timeline.MomentUserProfileFragmentNew;
import com.xunmeng.pinduoduo.timeline.MomentsFragment;
import com.xunmeng.pinduoduo.timeline.entity.MomentListData;
import com.xunmeng.pinduoduo.timeline.entity.MomentModuleData;
import com.xunmeng.pinduoduo.timeline.entity.MomentsListResponse;
import com.xunmeng.pinduoduo.timeline.entity.NewTopUgcData;
import com.xunmeng.pinduoduo.timeline.entity.UgcEntity;
import com.xunmeng.pinduoduo.timeline.entity.UgcExtraInfo;
import com.xunmeng.pinduoduo.timeline.extension.selection.Selection;
import com.xunmeng.pinduoduo.timeline.extension.selection.SelectorCeilingModuleBuilder;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.StarFriendAttachAvatarTipManager;
import com.xunmeng.pinduoduo.timeline.manager.StarFriendAddGuideMomentsController;
import com.xunmeng.pinduoduo.timeline.moment_detail.MomentsDetailFragmentV2;
import com.xunmeng.pinduoduo.timeline.service.di;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bj {
    public static boolean g(List<StarFriendEntity> list, String str, String str2) {
        if (list == null || list.isEmpty() || str == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        com.xunmeng.pinduoduo.social.common.star_friend.a.c().d(str, str2);
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
            StarFriendEntity starFriendEntity = (StarFriendEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
            if (starFriendEntity != null && com.xunmeng.pinduoduo.aop_defensor.l.R(str, starFriendEntity.getScid())) {
                List<String> unReadBroadcastSnSet = starFriendEntity.getUnReadBroadcastSnSet();
                boolean z = !starFriendEntity.getUnReadBroadcastSnSet().isEmpty();
                unReadBroadcastSnSet.remove(str2);
                return z != (starFriendEntity.getUnReadBroadcastSnSet().isEmpty() ^ true);
            }
        }
        return false;
    }

    public static boolean j(UgcEntity ugcEntity) {
        boolean z;
        boolean z2 = false;
        if (ugcEntity == null) {
            return false;
        }
        UgcExtraInfo extraInfo = ugcEntity.getExtraInfo();
        if (extraInfo != null && extraInfo.isShowManagePromBanner()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            com.xunmeng.pinduoduo.timeline.manager.q.n().u();
            if (com.xunmeng.pinduoduo.timeline.manager.q.n().i) {
                return false;
            }
            int i = com.xunmeng.pinduoduo.timeline.manager.q.n().j;
            long j = com.xunmeng.pinduoduo.timeline.manager.q.n().f23494a;
            long c = com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime());
            z2 = (i < 10 || c - j >= 2592000000L) ? true : true;
            PLog.logI("StarFriendUtils", "NewTopUgcGuide:needShow" + z2 + ",imprCount=" + i + ",lastImprTimeStamp=" + j + ",currentTimeStamp=" + c, "0");
            return z2;
        }
        return false;
    }

    public static boolean k(String str, int i) {
        if (str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        if (di.Q(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ai", "0");
            return false;
        } else if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return false;
                }
                String S = di.S(str);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075aP", "0");
                return l(S);
            }
            String U = di.U(str);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075aQ", "0");
            return l(U);
        } else {
            String O = di.O(str);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075aC", "0");
            return l(O);
        }
    }

    public static void n(Fragment fragment, Moment moment, int i, StarFriendAddGuideMomentsController starFriendAddGuideMomentsController, View view, ViewGroup viewGroup) {
        o(fragment, moment, i, starFriendAddGuideMomentsController, view, viewGroup, null, null);
    }

    public static void p(String str, int i) {
        if (i == 0) {
            List fromJson2List = JSONFormatUtils.fromJson2List(di.O(str), Long.class);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) > 2) {
                fromJson2List = fromJson2List.subList(com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) - 2, com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List));
            }
            fromJson2List.add(TimeStamp.getRealLocalTime());
            di.P(str, JSONFormatUtils.toJson(fromJson2List));
        } else if (i == 1) {
            List fromJson2List2 = JSONFormatUtils.fromJson2List(di.U(str), Long.class);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List2) > 2) {
                fromJson2List2 = fromJson2List2.subList(com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List2) - 2, com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List2));
            }
            fromJson2List2.add(TimeStamp.getRealLocalTime());
            di.V(str, JSONFormatUtils.toJson(fromJson2List2));
        } else if (i == 2) {
            List fromJson2List3 = JSONFormatUtils.fromJson2List(di.S(str), Long.class);
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List3) > 2) {
                fromJson2List3 = fromJson2List3.subList(com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List3) - 2, com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List3));
            }
            fromJson2List3.add(TimeStamp.getRealLocalTime());
            di.T(str, JSONFormatUtils.toJson(fromJson2List3));
        } else {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00075bQ", "0");
        }
    }

    public static Pair<List<StarFriendEntity>, List<StarFriendEntity>> t(List<StarFriendEntity> list, List<StarFriendEntity> list2) {
        if (list != null && !list.isEmpty()) {
            if (list2 != null && !list2.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list2);
                while (V.hasNext()) {
                    StarFriendEntity starFriendEntity = (StarFriendEntity) V.next();
                    if (!com.xunmeng.pinduoduo.social.common.star_friend.b.a(starFriendEntity.getScid(), list)) {
                        arrayList.add(starFriendEntity);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
                while (V2.hasNext()) {
                    StarFriendEntity starFriendEntity2 = (StarFriendEntity) V2.next();
                    if (!com.xunmeng.pinduoduo.social.common.star_friend.b.a(starFriendEntity2.getScid(), list2)) {
                        arrayList2.add(starFriendEntity2);
                    }
                }
                return new Pair<>(arrayList, arrayList2);
            }
            return new Pair<>(new ArrayList(0), list);
        }
        return new Pair<>(list2, new ArrayList(0));
    }

    public static UgcEntity c(List<UgcEntity> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                UgcEntity ugcEntity = (UgcEntity) V.next();
                if (ugcEntity != null && ugcEntity.getType() == 26) {
                    return ugcEntity;
                }
            }
            return null;
        }
        return null;
    }

    public static void d(Context context, List<String> list, int i, String str) {
        PLog.logI("StarFriendUtils", "forwardStarFriendSelectFriends:maxStarFriendsCount=" + i, "0");
        Selection.Builder selectMode = Selection.Builder.get().scene("CLOSE_FRIENDS").setCanSelectNone(false).setSelectMode(Selection.SelectMode.MULTI_ONLY);
        PLog.logI("StarFriendUtils", "forwardStarFriendSelectFriends:defaultSelectedScids=" + list, "0");
        selectMode.setMainTitle(ImString.get(R.string.app_timeline_star_friends_select_main_title_add)).setMessageName(str).setMaxCount(i).setSelectedScids(list).build().c(context);
    }

    public static void e(Context context, List<StarFriendEntity> list, int i, String str) {
        PLog.logI("StarFriendUtils", "forwardStarFriendSelectFriendsManager:maxStarFriendsCount=" + i, "0");
        ArrayList arrayList = new ArrayList();
        if (list != null && !list.isEmpty()) {
            for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i2++) {
                FriendInfo friendInfo = (FriendInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2);
                if (friendInfo != null && !TextUtils.isEmpty(friendInfo.getScid())) {
                    arrayList.add(friendInfo.getScid());
                }
            }
        }
        Selection.Builder.get().scene("CLOSE_FRIENDS").setCanSelectNone(true).setSelectMode(Selection.SelectMode.MULTI_ONLY).setMainTitle(ImString.get(R.string.app_timeline_star_friends_title)).setMessageName(str).setMaxCount(i).setSelectedScids(arrayList).setCeilingModuleList(Collections.singletonList(new SelectorCeilingModuleBuilder().setModuleFriendScids(arrayList).setDrawRes(R.drawable.pdd_res_0x7f070460).setTitleWord(ImString.get(R.string.app_timeline_moment_chat_forward_index_title_v3)))).build().c(context);
    }

    public static void f(Context context, StarFriendEntity starFriendEntity) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("other_scid", starFriendEntity.getScid());
            jSONObject.put("display_name", starFriendEntity.getDisplayName());
            jSONObject.put("avatar", starFriendEntity.getAvatar());
            if (!starFriendEntity.getUnReadBroadcastSnSet().isEmpty()) {
                jSONObject.put("scroll_to_first_moment_scene", 1);
                jSONObject.put("soc_from", 10019);
            }
            jSONObject.put("unread_moments_number", com.xunmeng.pinduoduo.aop_defensor.l.u(starFriendEntity.getUnReadBroadcastSnSet()));
            com.xunmeng.pinduoduo.social.common.b.f(context, jSONObject);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public static void h(List<StarFriendEntity> list, String str) {
        if (list != null && !list.isEmpty()) {
            if (str != null && !TextUtils.isEmpty(str)) {
                PLog.logI("StarFriendUtils", "changeOrderByMark:scid=" + str, "0");
                StarFriendEntity starFriendEntity = null;
                int i = 0;
                while (true) {
                    if (i >= com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                        break;
                    }
                    StarFriendEntity starFriendEntity2 = (StarFriendEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                    if (starFriendEntity2 != null && TextUtils.equals(str, starFriendEntity2.getScid())) {
                        starFriendEntity = starFriendEntity2;
                        break;
                    }
                    i++;
                }
                if (starFriendEntity != null) {
                    list.remove(starFriendEntity);
                    list.add(starFriendEntity);
                    return;
                }
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000759F", "0");
        }
    }

    public static void i(List<UgcEntity> list) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000759Y", "0");
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                UgcEntity ugcEntity = (UgcEntity) V.next();
                if (ugcEntity != null && ugcEntity.getType() == 26) {
                    StarFriendGlobalData starFriendGlobalData = com.xunmeng.pinduoduo.social.common.star_friend.a.c().b;
                    if (!starFriendGlobalData.getStarFriendList().isEmpty()) {
                        ugcEntity.setStarFriends(starFriendGlobalData.getStarFriendList());
                    }
                    Boolean pushSetting = starFriendGlobalData.getPushSetting();
                    if (pushSetting != null) {
                        ugcEntity.setStarFriendPush(com.xunmeng.pinduoduo.aop_defensor.p.g(pushSetting));
                        return;
                    }
                    return;
                }
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000759Z", "0");
    }

    public static boolean l(String str) {
        if (str != null && !TextUtils.isEmpty(str)) {
            List fromJson2List = JSONFormatUtils.fromJson2List(str, Long.class);
            if (fromJson2List != null && com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) >= 3) {
                long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.aop_defensor.l.y(fromJson2List, 0));
                long c2 = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.aop_defensor.l.y(fromJson2List, com.xunmeng.pinduoduo.aop_defensor.l.u(fromJson2List) - 1));
                PLog.logI("StarFriendUtils", "canShowTipByMMKV:firstTime=" + c + ",lastTime=" + c2, "0");
                if (c2 - c > 2592000000L) {
                    return false;
                }
                return true;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075b7", "0");
            return false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075b6", "0");
        return false;
    }

    public static boolean m(Fragment fragment) {
        if (fragment != null && fragment.isAdded() && !com.xunmeng.pinduoduo.util.a.c(fragment.getContext())) {
            return true;
        }
        return false;
    }

    public static void q(String str, List<StarFriendEntity> list, Moment moment) {
        String momentScid;
        if (list != null && moment != null && moment.getSubscribeFriendInfo() != null && (momentScid = moment.getMomentScid()) != null && !TextUtils.isEmpty(momentScid) && !com.xunmeng.pinduoduo.timeline.extension.b.b.a(momentScid)) {
            char c = 65535;
            int i = com.xunmeng.pinduoduo.aop_defensor.l.i(str);
            if (i != -1881281404) {
                if (i != 96417) {
                    if (i == 835260333 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, "manager")) {
                        c = 2;
                    }
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "add")) {
                    c = 0;
                }
            } else if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, "REMOVE")) {
                c = 1;
            }
            if (c != 0) {
                if (c != 1) {
                    if (c == 2) {
                        moment.getSubscribeFriendInfo().setSubscribeFriend(com.xunmeng.pinduoduo.social.common.star_friend.b.a(momentScid, list));
                    }
                } else if (com.xunmeng.pinduoduo.social.common.star_friend.b.a(momentScid, list)) {
                    moment.getSubscribeFriendInfo().setSubscribeFriend(false);
                }
            } else if (com.xunmeng.pinduoduo.social.common.star_friend.b.a(momentScid, list)) {
                moment.getSubscribeFriendInfo().setSubscribeFriend(true);
            }
        }
    }

    public static void r(UgcEntity ugcEntity, List<Moment> list) {
        if (ugcEntity != null && list != null && !list.isEmpty()) {
            List<StarFriendEntity> starFriends = ugcEntity.getStarFriends();
            if (starFriends != null && !starFriends.isEmpty()) {
                for (int i = 0; i < Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(list), 3); i++) {
                    Moment moment = (Moment) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                    if (moment != null) {
                        String momentScid = moment.getMomentScid();
                        String broadcastSn = moment.getBroadcastSn();
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075cn", "0");
                        if (g(starFriends, momentScid, broadcastSn)) {
                            h(starFriends, momentScid);
                        }
                    }
                }
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075c7", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075c6", "0");
    }

    public static List<StarFriendEntity> a(List<UgcEntity> list) {
        UgcEntity c = c(list);
        if (c == null) {
            return null;
        }
        return c.getStarFriends();
    }

    public static List<StarFriendEntity> b(List<UgcEntity> list) {
        UgcEntity c = c(list);
        if (c == null) {
            return null;
        }
        return c.getRecStarFriends();
    }

    public static void o(Fragment fragment, Moment moment, int i, StarFriendAddGuideMomentsController starFriendAddGuideMomentsController, View view, ViewGroup viewGroup, RecyclerView.ViewHolder viewHolder, RecyclerView recyclerView) {
        boolean z;
        String str;
        if (m(fragment) && starFriendAddGuideMomentsController != null) {
            boolean z2 = fragment instanceof MomentsFragment;
            if (!z2 && !(fragment instanceof MomentsDetailFragmentV2) && !(fragment instanceof MomentUserProfileFragmentNew) && !(fragment instanceof BaseMediaBrowserFragment)) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                return;
            }
            if (com.xunmeng.pinduoduo.timeline.helper.e.c().b) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075bm", "0");
                return;
            }
            if (moment != null && moment.getUser() != null) {
                str = moment.getUser().getScid();
            } else {
                str = null;
            }
            if (moment != null && str != null && !TextUtils.isEmpty(str) && !com.xunmeng.pinduoduo.timeline.extension.b.b.a(str)) {
                SubscribeFriendInfo subscribeFriendInfo = moment.getSubscribeFriendInfo();
                if (subscribeFriendInfo != null && !subscribeFriendInfo.isSubscribeFriend() && !subscribeFriendInfo.isHistorySubscribeFriend()) {
                    p(str, i);
                    int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getUser()).h(bk.f22972a).j(0));
                    int i2 = i == 0 ? R.string.app_timeline_star_friends_add_friends_add_tip_text_moments : R.string.app_timeline_star_friends_add_friends_add_tip_text_browser;
                    if (recyclerView == null || viewHolder == null || (!z2 && !(fragment instanceof MomentsDetailFragmentV2) && !(fragment instanceof MomentUserProfileFragmentNew))) {
                        Object[] objArr = new Object[1];
                        objArr[0] = ImString.get(b == 1 ? R.string.app_timeline_male : R.string.app_timeline_female);
                        starFriendAddGuideMomentsController.tipText = ImString.getString(i2, objArr);
                        starFriendAddGuideMomentsController.moment = moment;
                        if (starFriendAddGuideMomentsController.show(view, viewGroup)) {
                            di.R(str, true);
                            return;
                        }
                        return;
                    }
                    StarFriendAttachAvatarTipManager starFriendAttachAvatarTipManager = (StarFriendAttachAvatarTipManager) ((com.xunmeng.pinduoduo.social.common.g.d) fragment).s().getTipManager(StarFriendAttachAvatarTipManager.class.getCanonicalName());
                    if (starFriendAttachAvatarTipManager != null) {
                        starFriendAttachAvatarTipManager.findTipsInHolderManually(viewHolder, recyclerView, false);
                        return;
                    }
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075bB", "0");
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075bA", "0");
        }
    }

    public static void s(List<UgcEntity> list) {
        UgcEntity c = c(list);
        if (c != null) {
            c.getRecStarFriends().clear();
        }
    }

    public static void u(MomentListData momentListData) {
        MomentsListResponse timelineData = momentListData.getTimelineData();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(momentListData.getTimelineAdditionList());
        while (V.hasNext()) {
            MomentModuleData momentModuleData = (MomentModuleData) V.next();
            if (momentModuleData != null && momentModuleData.getType() == 28) {
                Object object = momentModuleData.getObject();
                List<UgcEntity> list = null;
                if (object instanceof NewTopUgcData) {
                    list = ((NewTopUgcData) object).getUgcEntities();
                } else if (momentModuleData.getData() != null) {
                    list = JSONFormatUtils.fromJson2List(String.valueOf(momentModuleData.getData()), UgcEntity.class);
                }
                UgcEntity c = c(list);
                if (list != null && c != null) {
                    if (timelineData != null && !timelineData.getMomentList().isEmpty()) {
                        r(c, timelineData.getMomentList());
                    }
                    StarFriendGlobalData starFriendGlobalData = new StarFriendGlobalData();
                    starFriendGlobalData.setMaxStarLimit(Integer.valueOf(c.getMaxStarLimit()));
                    starFriendGlobalData.setStarFriendList(c.getStarFriends());
                    starFriendGlobalData.setPushSetting(Boolean.valueOf(c.getStarFriendPush()));
                    com.xunmeng.pinduoduo.social.common.star_friend.a.c().f(starFriendGlobalData);
                    return;
                }
                return;
            }
        }
    }
}
