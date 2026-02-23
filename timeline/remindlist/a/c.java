package com.xunmeng.pinduoduo.timeline.remindlist.a;

import android.app.Activity;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.hybrid.module.AMNotification;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.app_dynamic_view.entity.DynamicViewEntity;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.b.aw;
import com.xunmeng.pinduoduo.timeline.entity.MomentTemplateInfo;
import com.xunmeng.pinduoduo.timeline.entity.PxqDynamicViewTrackableV8;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager;
import com.xunmeng.pinduoduo.timeline.remindlist.RemindListFragment;
import com.xunmeng.pinduoduo.timeline.remindlist.b.ax;
import com.xunmeng.pinduoduo.timeline.remindlist.b.bb;
import com.xunmeng.pinduoduo.timeline.remindlist.b.bd;
import com.xunmeng.pinduoduo.timeline.remindlist.b.be;
import com.xunmeng.pinduoduo.timeline.remindlist.b.bj;
import com.xunmeng.pinduoduo.timeline.remindlist.b.bl;
import com.xunmeng.pinduoduo.timeline.remindlist.b.bo;
import com.xunmeng.pinduoduo.timeline.remindlist.b.bz;
import com.xunmeng.pinduoduo.timeline.remindlist.b.cm;
import com.xunmeng.pinduoduo.timeline.remindlist.b.co;
import com.xunmeng.pinduoduo.timeline.remindlist.b.cp;
import com.xunmeng.pinduoduo.timeline.remindlist.b.cs;
import com.xunmeng.pinduoduo.timeline.remindlist.constant.RemindListConsts;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.HideRemindInfo;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.LeftModuleData;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.MiddleModuleData;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.QuickPraiseMoment;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.Remind;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RemindAdditionModule;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RemindAdditionModuleTrackable;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RemindListLegoAdditionModule;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RemindNotificationGuideTrackable;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RemindPraiseAdditionTrackable;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RemindTrackable;
import com.xunmeng.pinduoduo.timeline.service.di;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class c extends BaseLoadingListAdapter implements cm.a, ITrack {

    /* renamed from: a  reason: collision with root package name */
    protected WeakReference<RemindListFragment> f24498a;
    private final List<RemindAdditionModule> av;
    private List<User> aw;
    private boolean ax;
    private List<User> ay;
    private Runnable az;
    protected final List<Remind> b;
    protected final List<Pair<Integer, Integer>> c;
    protected RemindAdditionModule d;
    protected RemindAdditionModule e;
    protected RemindAdditionModule f;
    protected RemindAdditionModule g;
    protected final int h;
    public boolean i;
    public boolean j;
    public boolean k;
    public int l;
    public RemindListConsts.RemindListLoadMoreStyle m;
    public int n;
    protected Set<String> o;
    public boolean p;
    public DynamicViewEntity q;
    public RemindListLegoAdditionModule r;
    public boolean s;
    protected final ItemFlex t;

    protected void K(Remind remind, RemindListFragment remindListFragment, JSONObject jSONObject) {
        boolean z;
        if (jSONObject != null && jSONObject.optBoolean("executed")) {
            z = true;
        } else {
            z = false;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075nh\u0005\u0007%s", "0", jSONObject);
        if (z) {
            ActivityToastUtil.showActivityToast(remindListFragment.getActivity(), ImString.get(R.string.app_social_common_remindlist_delete_success));
            L(remind, remindListFragment);
            Message0 message0 = new Message0("PDD_REMIND_DELETE_SUCCESS");
            message0.put("remind", remind);
            MessageCenter.getInstance().send(message0);
            return;
        }
        ActivityToastUtil.showActivityToast(remindListFragment.getActivity(), ImString.get(R.string.no_network));
    }

    public int S(List<RemindAdditionModule> list, boolean z, boolean z2) {
        int i;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        if (z2) {
            this.av.clear();
            this.av.addAll(list);
        }
        this.c.clear();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.av);
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (V.hasNext()) {
            RemindAdditionModule remindAdditionModule = (RemindAdditionModule) V.next();
            if (TextUtils.equals(remindAdditionModule.getCellType(), "like_my_broadcast_cell")) {
                this.d = remindAdditionModule;
                i2 = com.xunmeng.pinduoduo.aop_defensor.l.u(remindAdditionModule.getLikeList());
                if (i2 > 0) {
                    this.c.add(new Pair<>(16, 0));
                    if (this.d.isExpand() || i2 <= (i = this.h)) {
                        i = i2;
                    }
                    for (int i6 = 0; i6 < i && i6 < i2; i6++) {
                        this.c.add(new Pair<>(18, Integer.valueOf(i6)));
                    }
                    this.c.add(new Pair<>(17, 0));
                }
            } else if (TextUtils.equals(remindAdditionModule.getCellType(), "receive_application_cell")) {
                this.f = remindAdditionModule;
                Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(remindAdditionModule.getUsers());
                while (V2.hasNext()) {
                    ((User) V2.next()).setSelected(true);
                }
                if (!this.f.getUsers().isEmpty()) {
                    this.c.add(new Pair<>(19, 0));
                    i4 = 1;
                }
            } else if (TextUtils.equals(remindAdditionModule.getCellType(), "medal_upgrade_cell")) {
                this.e = remindAdditionModule;
                if (!remindAdditionModule.getMedalList().isEmpty()) {
                    this.c.add(new Pair<>(20, 0));
                    i3 = 1;
                }
            } else if (TextUtils.equals(remindAdditionModule.getCellType(), "application_passed_cell")) {
                this.g = remindAdditionModule;
                if (!remindAdditionModule.getUsers().isEmpty()) {
                    this.c.add(new Pair<>(22, 0));
                    i5 = 1;
                }
            }
        }
        if (z) {
            ac();
        }
        return RemindListConsts.z(i2, i3, i4, i5);
    }

    public void T(Remind remind) {
        int i;
        int i2 = 0;
        while (true) {
            if (i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b)) {
                Remind remind2 = (Remind) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i2);
                if (remind2 != null && TextUtils.equals(remind.getRemindSn(), remind2.getRemindSn())) {
                    i = i2 + this.t.getPositionStart(1);
                    break;
                }
                i2++;
            } else {
                i = -1;
                break;
            }
        }
        if (i >= 0) {
            notifyItemChanged(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ad() {
        this.az = null;
        RemindListFragment remindListFragment = this.f24498a.get();
        if (remindListFragment != null && remindListFragment.i()) {
            notifyDataSetChanged();
        }
    }

    private void aC(final Remind remind, String str) {
        if (com.xunmeng.pinduoduo.timeline.remindlist.d.d.m(remind, (Context) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24498a).h(at.f24497a).h(f.f24502a).j(null))) {
            remind.setQuickCommentState(di.B(str));
        } else if (this.ax && aE(remind)) {
            if (remind.getInteractionStorageType() == 7) {
                if (remind.isShowNewStyleOfFriendPassed()) {
                    int aA = di.aA(str);
                    if (aA == 5) {
                        List<QuickPraiseMoment> fromJson2List = JSONFormatUtils.fromJson2List(di.ax(str), QuickPraiseMoment.class);
                        remind.setQuickPraiseMomentList(fromJson2List);
                        if (!fromJson2List.isEmpty()) {
                            com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getMidArea()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(remind) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.g
                                private final Remind b;

                                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                                public void a(Object obj) {
                                    ((MiddleModuleData) obj).setContent(this.b.getNewStyleOfFriendPassedContent());
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.b = remind;
                                }
                            });
                            remind.setQuickCommentStateV2(aA);
                        }
                    } else if (com.xunmeng.pinduoduo.timeline.remindlist.d.d.n(remind)) {
                        com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getMidArea()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(remind) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.h
                            private final Remind b;

                            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                            public void a(Object obj) {
                                ((MiddleModuleData) obj).setContent(this.b.getNewStyleOfFriendPassedContent());
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.b = remind;
                            }
                        });
                        remind.setQuickCommentStateV2(aA);
                    }
                } else {
                    remind.setQuickPraiseMomentList(null);
                }
            }
            remind.setQuickCommentState(di.B(str));
        } else {
            remind.setQuickCommentState(0);
        }
    }

    private boolean aF() {
        boolean z;
        boolean z2;
        boolean z3 = this.i;
        if (z3 && this.q != null) {
            z = true;
        } else {
            z = false;
        }
        if (z3 && this.q == null && (this.p || this.s)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            return true;
        }
        return false;
    }

    private Remind aG(int i) {
        if (this.d == null) {
            return null;
        }
        int H = H(i);
        List<Remind> likeList = this.d.getLikeList();
        if (H >= com.xunmeng.pinduoduo.aop_defensor.l.u(likeList) || H < 0) {
            return null;
        }
        return (Remind) com.xunmeng.pinduoduo.aop_defensor.l.y(likeList, H);
    }

    private com.xunmeng.pinduoduo.app_dynamic_view.f.b<DynamicViewEntity> aH(ViewGroup viewGroup) {
        return LegoDynamicHolderManager.a(viewGroup, new LegoDynamicHolderManager.a() { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.c.2
            @Override // com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager.a
            public Activity a() {
                return c.this.A();
            }

            @Override // com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager.a
            public void b(String str, boolean z) {
                c.this.B(str, z);
            }

            @Override // com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager.a
            public String c(String str) {
                return com.xunmeng.pinduoduo.timeline.manager.c.a(this, str);
            }

            @Override // com.xunmeng.pinduoduo.timeline.manager.LegoDynamicHolderManager.a
            public JSONObject d(String str) {
                return com.xunmeng.pinduoduo.timeline.manager.c.b(this, str);
            }
        });
    }

    private void aI(RemindListFragment remindListFragment, RemindAdditionModuleTrackable remindAdditionModuleTrackable) {
        RemindAdditionModule remindAdditionModule = (RemindAdditionModule) remindAdditionModuleTrackable.t;
        if (remindAdditionModule != null) {
            PLog.logI("remindlist.RemindListAdapter", "module.getCellType() = " + remindAdditionModule.getCellType(), "0");
            if (TextUtils.equals(remindAdditionModule.getCellType(), "like_my_broadcast_cell")) {
                EventTrackSafetyUtils.with(remindListFragment).append("group_card_number", com.xunmeng.pinduoduo.aop_defensor.l.u(remindAdditionModule.getLikeList())).append("like_remind_number", aL(remindAdditionModule.getLikeList())).pageElSn(6700494).impr().track();
            } else if (TextUtils.equals(remindAdditionModule.getCellType(), "receive_application_cell")) {
                EventTrackSafetyUtils.with(remindListFragment).append("friend_remind_number", com.xunmeng.pinduoduo.aop_defensor.l.u(remindAdditionModule.getUsers())).pageElSn(6700495).impr().track();
            } else if (TextUtils.equals(remindAdditionModule.getCellType(), "medal_upgrade_cell")) {
                EventTrackSafetyUtils.with(remindListFragment).append("medal_remind_number", com.xunmeng.pinduoduo.aop_defensor.l.u(remindAdditionModule.getMedalList())).pageElSn(6700511).impr().track();
                List<User> friendList = remindAdditionModule.getFriendList();
                if (friendList == null || friendList.isEmpty()) {
                    EventTrackSafetyUtils.with(remindListFragment).pageElSn(6700566).impr().track();
                }
            } else if (TextUtils.equals(remindAdditionModule.getCellType(), "application_passed_cell")) {
                EventTrackSafetyUtils.with(remindListFragment).append("friend_remind_number", com.xunmeng.pinduoduo.aop_defensor.l.u(remindAdditionModule.getUsers())).pageElSn(6700512).impr().track();
            }
        }
    }

    private void aM() {
        boolean z;
        if (this.az != null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return;
        }
        this.az = new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.an

            /* renamed from: a  reason: collision with root package name */
            private final c f24492a;

            @Override // java.lang.Runnable
            public void run() {
                this.f24492a.ad();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24492a = this;
            }
        };
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "RemindListAdapter#postNotifyDataChanged", this.az);
    }

    public Activity A() {
        return (Activity) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24498a).h(l.f24505a).h(m.f24506a).j(null);
    }

    public void B(String str, boolean z) {
        String str2;
        DynamicViewEntity dynamicViewEntity = this.q;
        if (z) {
            str2 = "activity_id";
        } else {
            str2 = "identifier";
        }
        String k = com.xunmeng.pinduoduo.timeline.manager.n.k(dynamicViewEntity, str2);
        PLog.logI("remindlist.RemindListAdapter", "removeCurrentCell uniqueKey = " + str + ", curUniqueKey = " + k, "0");
        if (!TextUtils.isEmpty(k) && TextUtils.equals(k, str)) {
            this.q = null;
            this.p = false;
            this.s = false;
            ac();
        }
    }

    public void C(int i) {
        if (i == 0 && this.p) {
            this.p = false;
            int positionStart = this.t.getPositionStart(25);
            if (positionStart >= 0) {
                notifyItemRemoved(positionStart);
            }
        }
        if (i == 1 && this.s) {
            this.s = false;
            int positionStart2 = this.t.getPositionStart(25);
            if (positionStart2 >= 0) {
                notifyItemRemoved(positionStart2);
            }
        }
    }

    protected com.xunmeng.pinduoduo.timeline.remindlist.service.a<Remind> G(final WeakReference<RemindListFragment> weakReference) {
        return new com.xunmeng.pinduoduo.timeline.remindlist.service.a(weakReference) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.n
            private final WeakReference b;

            @Override // com.xunmeng.pinduoduo.timeline.remindlist.service.a
            public void a(Object obj) {
                c.ak(this.b, (Remind) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = weakReference;
            }
        };
    }

    protected int H(int i) {
        int positionStart = i - this.t.getPositionStart(5);
        if (positionStart >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
            return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) ((Pair) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, positionStart)).second);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075mU", "0");
        return -1;
    }

    protected int I(Remind remind) {
        RemindListConsts.RemindUniversalTemplateQuickCommentType remindUniversalTemplateQuickCommentType;
        int i = 1 << (RemindListConsts.l + RemindListConsts.m);
        if (aD(remind) && remind.getQuickCommentState() != 0) {
            remindUniversalTemplateQuickCommentType = RemindListConsts.RemindUniversalTemplateQuickCommentType.VIEW_TYPE_UNIVERSAL_TEMPLATE_QUICK;
        } else {
            remindUniversalTemplateQuickCommentType = RemindListConsts.RemindUniversalTemplateQuickCommentType.VIEW_TYPE_UNIVERSAL_TEMPLATE_NORMAL;
        }
        return i + (remindUniversalTemplateQuickCommentType.ordinal() << RemindListConsts.m) + com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getRightArea()).h(t.f24512a).h(u.f24513a).j(Integer.valueOf(RemindListConsts.RemindUniversalTemplateRightPartType.UNKNOWN.ordinal())));
    }

    public void L(Remind remind, RemindListFragment remindListFragment) {
        int i;
        int indexOf = this.b.indexOf(remind);
        if (indexOf == -1) {
            return;
        }
        if (remind.isHasSection() && (i = indexOf + 1) < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b)) {
            ((Remind) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i)).setHasSection(true);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ni", "0");
        }
        this.b.remove(remind);
        ac();
        if (getHasMorePage() && com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) == remindListFragment.S() - 1) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075nj", "0");
            remindListFragment.onLoadMore();
        }
    }

    public void M(String str) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        boolean z = false;
        while (V.hasNext()) {
            Remind remind = (Remind) V.next();
            if (remind != null) {
                if (TextUtils.equals(str, remind.getScid())) {
                    remind.setIsDeletedTimeline(1);
                    z = true;
                }
                if (TextUtils.equals((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(v.f24514a).j(com.pushsdk.a.d), str) && com.xunmeng.pinduoduo.timeline.remindlist.constant.a.b(remind.getInteractionStorageType())) {
                    V.remove();
                    z = true;
                }
            }
        }
        if (z) {
            ac();
        }
    }

    public void P(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("broadcast_sn");
        if (TextUtils.isEmpty(optString)) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            Remind remind = (Remind) V.next();
            if (remind != null && TextUtils.equals(optString, remind.getBroadcastSn())) {
                remind.setIsDeletedTimeline(1);
                remind.setRightArea(com.xunmeng.pinduoduo.timeline.remindlist.d.d.h());
                remind.setRightAreaAfterClick(null);
            }
        }
        ac();
    }

    public void Q(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("comment_sn");
        boolean z = false;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            Remind remind = (Remind) V.next();
            if (remind != null && TextUtils.equals(optString, remind.getCommentSn())) {
                remind.setIsDeletedComment(1);
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getMidArea()).f(al.b);
                z = true;
            }
        }
        if (z) {
            ac();
        }
    }

    public void V(Map<String, Remind> map) {
        PLog.logI("remindlist.RemindListAdapter", "updateRemind: " + com.xunmeng.pinduoduo.aop_defensor.l.M(map), "0");
        boolean z = false;
        for (Map.Entry<String, Remind> entry : map.entrySet()) {
            String key = entry.getKey();
            Remind value = entry.getValue();
            aC(value, key);
            aB(value);
            int i = -1;
            int i2 = 0;
            while (true) {
                if (i2 >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.b)) {
                    break;
                }
                Remind remind = (Remind) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i2);
                if (remind != null && TextUtils.equals(key, remind.getRemindSn())) {
                    i = i2;
                    break;
                }
                i2++;
            }
            if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b)) {
                this.b.set(i, value);
                z = true;
            }
        }
        if (z) {
            ac();
        }
    }

    public void W(List<MomentTemplateInfo> list) {
        String str;
        boolean z;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075o3", "0");
        RemindListLegoAdditionModule remindListLegoAdditionModule = this.r;
        if (remindListLegoAdditionModule == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075o4", "0");
            return;
        }
        JsonObject data = remindListLegoAdditionModule.getData();
        if (com.xunmeng.pinduoduo.social.common.util.c.c(data)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075o5", "0");
            return;
        }
        String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.r.getLegoTemplateData()).h(am.f24491a).j(null);
        if (TextUtils.isEmpty(str2)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075o6", "0");
            return;
        }
        PLog.logI("remindlist.RemindListAdapter", "updateTemplateInfoList templateName = " + str2, "0");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (true) {
            if (V.hasNext()) {
                MomentTemplateInfo momentTemplateInfo = (MomentTemplateInfo) V.next();
                if (TextUtils.equals(momentTemplateInfo.getTemplateName(), str2)) {
                    str = momentTemplateInfo.getTemplate();
                    break;
                }
            } else {
                str = com.pushsdk.a.d;
                break;
            }
        }
        DynamicViewEntity h = com.xunmeng.pinduoduo.timeline.manager.n.h(str2, str, data, "10189");
        if (h != null) {
            this.q = h;
            z = true;
        } else {
            z = false;
        }
        if (z) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075o7", "0");
            ac();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.remindlist.b.cm.a
    public void X() {
        S(this.av, true, false);
    }

    public void Y(RemindListFragment remindListFragment) {
        this.f24498a = new WeakReference<>(remindListFragment);
    }

    public void Z() {
        notifyItemChanged(this.t.getPositionStart(4));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ah(int i, List list) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean aj(int i, List list) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int ao() {
        return !this.i ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ap() {
        if (this.i && !this.b.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean aq() {
        if (this.i && !this.k && !this.b.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean as() {
        if (this.i && this.q == null && (this.p || this.s)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean at() {
        if (this.i && this.q != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean au() {
        if (this.i && this.q != null) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getDataPosition(int i) {
        return i - this.t.getPositionStart(1);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.t.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int itemViewType = this.t.getItemViewType(i);
        if (itemViewType == 1) {
            final int dataPosition = getDataPosition(i);
            Remind remind = (Remind) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.b).g(new com.xunmeng.pinduoduo.arch.foundation.a.d(this, dataPosition) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.p

                /* renamed from: a  reason: collision with root package name */
                private final c f24508a;
                private final int b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return this.f24508a.aj(this.b, (List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24508a = this;
                    this.b = dataPosition;
                }
            }).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(dataPosition) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.q

                /* renamed from: a  reason: collision with root package name */
                private final int f24509a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return c.ai(this.f24509a, (List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24509a = dataPosition;
                }
            }).j(new Remind());
            if (J(remind)) {
                int I = I(remind);
                PLog.logD("remindlist.RemindListAdapter", "remind position = " + i + " ,type = " + remind.getInteractionStorageType() + " ,viewType = " + I, "0");
                return I;
            }
            return 3;
        } else if (itemViewType == 5) {
            final int positionStart = i - this.t.getPositionStart(5);
            return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) ((Pair) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.c).g(new com.xunmeng.pinduoduo.arch.foundation.a.d(this, positionStart) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.r

                /* renamed from: a  reason: collision with root package name */
                private final c f24510a;
                private final int b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return this.f24510a.ah(this.b, (List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24510a = this;
                    this.b = positionStart;
                }
            }).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(positionStart) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.s

                /* renamed from: a  reason: collision with root package name */
                private final int f24511a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return c.ag(this.f24511a, (List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24511a = positionStart;
                }
            }).j(new Pair(0, 0))).first);
        } else {
            return this.t.getItemViewType(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof LoadingFooterHolder) {
            int i = this.l;
            int i2 = -723724;
            if (i != 0) {
                if (i == 1) {
                    View view = viewHolder.itemView;
                    if (getHasMorePage()) {
                        i2 = -1;
                    }
                    view.setBackgroundColor(i2);
                    ((LoadingFooterHolder) viewHolder).setNoMoreViewText(ImString.get(R.string.app_social_common_remindlist_footer_empty));
                    viewHolder.itemView.setOnClickListener(null);
                }
            } else {
                viewHolder.itemView.setBackgroundColor(-723724);
                ((LoadingFooterHolder) viewHolder).setNoMoreViewText(" ");
                viewHolder.itemView.setOnClickListener(null);
            }
        }
        super.onBindLoadingFooter(viewHolder);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (((-RemindListConsts.n) & i) == 8) {
            return E(viewGroup, this.f24498a);
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    switch (i) {
                        case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                            return bl.a(viewGroup, this.f24498a);
                        case 25:
                            return bz.c(viewGroup, this.f24498a, new com.xunmeng.pinduoduo.timeline.remindlist.service.a(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.k
                                private final c b;

                                @Override // com.xunmeng.pinduoduo.timeline.remindlist.service.a
                                public void a(Object obj) {
                                    this.b.C(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) obj));
                                }

                                /* JADX INFO: Access modifiers changed from: package-private */
                                {
                                    this.b = this;
                                }
                            });
                        case 26:
                            return aH(viewGroup);
                        case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
                            return bd.a(viewGroup, this.f24498a);
                        default:
                            return D(viewGroup, i);
                    }
                }
                return bj.b(viewGroup, this.f24498a);
            }
            return F(viewGroup, this.f24498a);
        }
        return be.a(viewGroup, this.f24498a);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        RemindListFragment remindListFragment;
        int interactionStorageType;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0 || (remindListFragment = this.f24498a.get()) == null) {
            return;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof RemindTrackable) {
                Remind remind = (Remind) ((RemindTrackable) trackable).t;
                if (remind != null) {
                    if (remind.getInteractionStorageType() == 0) {
                        interactionStorageType = remind.getInteractionType();
                    } else {
                        interactionStorageType = remind.getInteractionStorageType();
                    }
                    EventTrackSafetyUtils.Builder pageElSn = com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), interactionStorageType).pageElSn(839530);
                    if (remind.getInteractionStorageType() == 6) {
                        pageElSn.append("apply", 0).append("is_topic", remind.isFromTopic() ? 1 : 0).appendSafely("apply_scid", (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(ab.f24481a).j(com.pushsdk.a.d));
                    } else if (remind.getInteractionStorageType() == 7) {
                        pageElSn.append("apply", 1);
                    }
                    pageElSn.impr().track();
                    if (com.xunmeng.pinduoduo.timeline.remindlist.constant.b.a(remind.getInteractionType()) && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getRightArea()).h(ac.f24482a).j(-1)) == RemindListConsts.RemindUniversalTemplateRightPartType.BUTTON.ordinal()) {
                        com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), interactionStorageType).pageElSn(4695110).impr().track();
                    }
                    if (com.xunmeng.pinduoduo.timeline.remindlist.constant.a.a(interactionStorageType) && com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getMidArea()).h(ad.f24483a).j(null) != null) {
                        com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), interactionStorageType).pageElSn(4822971).impr().track();
                    }
                    aK(remindListFragment, remind, interactionStorageType);
                    aJ(remindListFragment, remind, interactionStorageType);
                    if (remind.getHideRemindInfo() != null) {
                        com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), interactionStorageType).pageElSn(7428035).impr().track();
                    }
                }
            } else if (trackable instanceof RemindAdditionModuleTrackable) {
                aI(remindListFragment, (RemindAdditionModuleTrackable) trackable);
            } else if (trackable instanceof RemindPraiseAdditionTrackable) {
                Remind remind2 = (Remind) ((RemindPraiseAdditionTrackable) trackable).t;
                if (remind2 != null && remind2.getLefArea() != null) {
                    com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind2.getRemindSn(), remind2.getInteractionStorageType()).append("like_remind_number", com.xunmeng.pinduoduo.aop_defensor.l.u(remind2.getLefArea().getFriendList())).pageElSn(6700574).impr().track();
                }
            } else if (trackable instanceof PxqDynamicViewTrackableV8) {
                ((PxqDynamicViewTrackableV8) trackable).track();
                String k = com.xunmeng.pinduoduo.timeline.manager.n.k(((com.xunmeng.pinduoduo.app_dynamic_view.d.a) trackable).getDynamicViewEntity(), "identifier");
                if (!TextUtils.isEmpty(k)) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("identifier", k);
                    } catch (Exception e) {
                        PLog.e("remindlist.RemindListAdapter", "track: PxqDynamicViewTrackableV8", e);
                    }
                    PLog.logI("remindlist.RemindListAdapter", "send PDD_TIMELINE_EVENT_EXTRA_REPORT_TO_LEGO, identifier = " + k, "0");
                    AMNotification.get().broadcast("PDDMomentsLegoCellImpr", jSONObject);
                }
            } else if (trackable instanceof RemindNotificationGuideTrackable) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c((Integer) ((RemindNotificationGuideTrackable) trackable).t).h(ae.f24484a).j(0));
                if (b == 0) {
                    EventTrackSafetyUtils.with(remindListFragment).pageElSn(7605173).impr().track();
                } else if (b == 1) {
                    EventTrackSafetyUtils.with(remindListFragment).pageElSn(7827314).impr().track();
                    com.xunmeng.pinduoduo.social.common.util.y.x(TimeStamp.getRealLocalTimeV2());
                }
            }
        }
    }

    protected int u() {
        return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24498a).h(d.f24500a).h(e.f24501a).j(0));
    }

    protected boolean v() {
        if (this.d == null && this.f == null && this.e == null && this.g == null && this.b.isEmpty()) {
            return true;
        }
        return false;
    }

    public void w(List<Remind> list, boolean z, boolean z2) {
        if (list == null) {
            return;
        }
        if (z) {
            this.b.clear();
        }
        this.ax = z2;
        x(list);
        CollectionUtils.removeDuplicate(this.b, list);
        this.b.addAll(list);
        ac();
    }

    protected void y(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof co) {
            ((co) viewHolder).b(this.d);
        } else if (viewHolder instanceof cm) {
            ((cm) viewHolder).f(this.d, this.h);
        } else if (viewHolder instanceof cp) {
            ((cp) viewHolder).Y(aG(i));
        } else if (viewHolder instanceof bo) {
            ((bo) viewHolder).e(this.e);
        } else if (viewHolder instanceof bb) {
            ((bb) viewHolder).e(this.f);
        } else if (viewHolder instanceof ax) {
            ((ax) viewHolder).b(this.g);
        }
    }

    protected boolean z(int i) {
        if (i != 16 && i != 17 && i != 18 && i != 19 && i != 20 && i != 22) {
            return false;
        }
        return true;
    }

    public c() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.c = arrayList2;
        this.av = new ArrayList();
        this.h = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.remind_list_praise_addition_number", GalerieService.APPID_C), 3);
        this.o = new HashSet();
        ItemFlex itemFlex = new ItemFlex();
        this.t = itemFlex;
        itemFlex.add(5, arrayList2).add(26, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.o

            /* renamed from: a  reason: collision with root package name */
            private final c f24507a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f24507a.au();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24507a = this;
            }
        }).add(27, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.z

            /* renamed from: a  reason: collision with root package name */
            private final c f24517a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f24517a.at();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24517a = this;
            }
        }).add(25, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.ak

            /* renamed from: a  reason: collision with root package name */
            private final c f24490a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f24490a.as();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24490a = this;
            }
        }).add(1, arrayList).add(4, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.ap

            /* renamed from: a  reason: collision with root package name */
            private final c f24494a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f24494a.ar();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24494a = this;
            }
        }).add(24, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.aq

            /* renamed from: a  reason: collision with root package name */
            private final c f24495a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f24495a.aq();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24495a = this;
            }
        }).add(9998, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.ar

            /* renamed from: a  reason: collision with root package name */
            private final c f24496a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f24496a.ap();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24496a = this;
            }
        }).add(2, new ICondition() { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.c.1
            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                if (!c.this.i) {
                    return false;
                }
                if (c.this.j) {
                    int u = c.this.u();
                    if (u == 0 || u != 2) {
                        return false;
                    }
                    return c.this.v();
                }
                return c.this.b.isEmpty();
            }
        }).add(9997, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.as
            private final c b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.ao();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).build();
    }

    private String aA(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        return str + "_" + i;
    }

    private void aB(Remind remind) {
        HideRemindInfo hideRemindInfo = remind.getHideRemindInfo();
        if (hideRemindInfo != null) {
            String aA = aA(hideRemindInfo.getGuideBizId(), remind.getInteractionStorageType());
            if (TextUtils.isEmpty(aA)) {
                remind.setHideRemindInfo(null);
            } else if (this.o.contains(aA)) {
                remind.setHideRemindInfo(null);
            } else {
                this.o.add(aA);
            }
        }
    }

    private boolean aD(Remind remind) {
        if (remind.getIsDeletedTimeline() == 1) {
            return false;
        }
        if (!aE(remind) && !com.xunmeng.pinduoduo.timeline.remindlist.d.d.m(remind, (Context) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24498a).h(i.f24503a).h(j.f24504a).j(null))) {
            return false;
        }
        return true;
    }

    private boolean aE(Remind remind) {
        if ((remind.getInteractionStorageType() == 1 && !remind.isHideQuickCommentBtn()) || remind.getInteractionStorageType() == 4 || remind.getInteractionStorageType() == 7) {
            return true;
        }
        return false;
    }

    private void aJ(RemindListFragment remindListFragment, Remind remind, int i) {
        if (remind.getInteractionStorageType() == 42) {
            com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), i).pageElSn(6425617).impr().track();
        }
        if (remind.getInteractionStorageType() == 44) {
            com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), i).pageElSn(6428812).impr().track();
        }
        if (com.xunmeng.pinduoduo.timeline.remindlist.constant.a.d(remind.getInteractionStorageType()) && !com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getNeedRecommendGoodsInfo()).h(af.f24485a).h(ag.f24486a).j(true))) {
            if (remind.getNeedRecommendGoodsInfo().getRecommendType() == 1) {
                com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), i).pageElSn(7613734).append("cat_id", remind.getNeedRecommendGoodsInfo().getCatId3()).impr().track();
            } else if (remind.getNeedRecommendGoodsInfo().getRecommendType() == 3) {
                com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), i).pageElSn(7613735).append("cat_id", remind.getNeedRecommendGoodsInfo().getCatId3()).impr().track();
            }
        }
    }

    private void aK(RemindListFragment remindListFragment, Remind remind, int i) {
        List<QuickPraiseMoment> quickPraiseMomentList = remind.getQuickPraiseMomentList();
        if (com.xunmeng.pinduoduo.timeline.remindlist.d.d.n(remind) && quickPraiseMomentList != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(quickPraiseMomentList);
            while (V.hasNext()) {
                QuickPraiseMoment quickPraiseMoment = (QuickPraiseMoment) V.next();
                com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), i).pageElSn(6833501).impr().track();
            }
        }
        if (remind.getQuickCommentState() == 1 || remind.getQuickCommentState() == 3) {
            if (com.xunmeng.pinduoduo.timeline.remindlist.d.d.m(remind, (Context) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24498a).h(ah.f24487a).h(ai.f24488a).j(null))) {
                com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), i).pageElSn(7561363).impr().track();
            } else if (i == 1) {
                if (!remind.isHideQuickCommentBtn()) {
                    com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), i).pageElSn(4911212).impr().track();
                }
            } else if (i == 4) {
                com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), i).pageElSn(4911213).impr().track();
            } else if (i == 7) {
                if (com.xunmeng.pinduoduo.timeline.remindlist.d.d.n(remind) && (remind.getQuickCommentStateV2() == 1 || remind.getQuickCommentStateV2() == 3)) {
                    com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), i).pageElSn(6833496).impr().track();
                } else {
                    com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(remindListFragment, remind.getRemindSn(), i).pageElSn(4911214).impr().track();
                }
            }
        }
    }

    private int aL(List<Remind> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        int i = 0;
        while (V.hasNext()) {
            LeftModuleData lefArea = ((Remind) V.next()).getLefArea();
            if (lefArea != null) {
                i += com.xunmeng.pinduoduo.aop_defensor.l.u(lefArea.getFriendList());
            }
        }
        return i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void ae(MiddleModuleData middleModuleData) {
        middleModuleData.setSubTitle(com.xunmeng.pinduoduo.timeline.remindlist.d.d.i());
        middleModuleData.setContent(null);
        middleModuleData.setBottomContent(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Pair ag(int i, List list) {
        return (Pair) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Remind ai(int i, List list) {
        return (Remind) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void ak(final WeakReference weakReference, final Remind remind) {
        RemindListFragment remindListFragment = (RemindListFragment) weakReference.get();
        if (remindListFragment != null && remindListFragment.i()) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("remind_sn", remind.getRemindSn());
            jsonObject.addProperty("social_request_id", com.xunmeng.pinduoduo.social.common.util.ac.a());
            PLog.logI("remindlist.RemindListAdapter", "start deleting " + jsonObject, "0");
            com.xunmeng.pinduoduo.timeline.remindlist.c.a.a().d(remindListFragment.requestTag(), jsonObject.toString(), new ModuleServiceCallback(weakReference, remind) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.ao

                /* renamed from: a  reason: collision with root package name */
                private final WeakReference f24493a;
                private final Remind b;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    c.al(this.f24493a, this.b, (JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24493a = weakReference;
                    this.b = remind;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void al(WeakReference weakReference, Remind remind, JSONObject jSONObject) {
        c X;
        RemindListFragment remindListFragment = (RemindListFragment) weakReference.get();
        if (remindListFragment != null && remindListFragment.i() && (X = remindListFragment.X()) != null) {
            X.K(remind, remindListFragment, jSONObject);
        }
    }

    protected RecyclerView.ViewHolder D(ViewGroup viewGroup, int i) {
        switch (i) {
            case 16:
                return co.a(viewGroup);
            case 17:
                return cm.e(viewGroup, this);
            case 18:
                WeakReference<RemindListFragment> weakReference = this.f24498a;
                return cp.a(viewGroup, weakReference, G(weakReference));
            case 19:
                return bb.a(viewGroup, this.f24498a);
            case 20:
                return bo.a(viewGroup, this.f24498a);
            case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
            default:
                return null;
            case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                return ax.a(viewGroup, this.f24498a);
        }
    }

    protected cs E(ViewGroup viewGroup, WeakReference<RemindListFragment> weakReference) {
        boolean z;
        com.xunmeng.pinduoduo.timeline.remindlist.b.e c = com.xunmeng.pinduoduo.timeline.remindlist.b.e.c(viewGroup, weakReference, G(weakReference));
        if (u() == 2) {
            z = true;
        } else {
            z = false;
        }
        c.f24594a = z;
        return c;
    }

    protected com.xunmeng.pinduoduo.timeline.remindlist.b.aq F(ViewGroup viewGroup, WeakReference<RemindListFragment> weakReference) {
        if (u() == 2) {
            return com.xunmeng.pinduoduo.timeline.remindlist.b.a.a(viewGroup, weakReference, G(weakReference));
        }
        return com.xunmeng.pinduoduo.timeline.remindlist.b.aq.h(viewGroup, weakReference, G(weakReference));
    }

    protected boolean J(Remind remind) {
        return com.xunmeng.pinduoduo.timeline.remindlist.constant.b.a(remind.getInteractionType());
    }

    public void N(List<QuickPraiseMoment> list) {
        if (com.xunmeng.pinduoduo.social.common.util.a.c(list)) {
            return;
        }
        PLog.logI("remindlist.RemindListAdapter", "updateFriendStateAcceptLikeMoments: quickPraiseMomentList = " + com.xunmeng.pinduoduo.aop_defensor.l.u(list), "0");
        boolean z = false;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            QuickPraiseMoment quickPraiseMoment = (QuickPraiseMoment) V.next();
            String scid = quickPraiseMoment.getScid();
            Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
            while (V2.hasNext()) {
                final Remind remind = (Remind) V2.next();
                if (remind != null && TextUtils.equals((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(w.f24515a).j(com.pushsdk.a.d), scid) && remind.getInteractionStorageType() == 7) {
                    remind.setQuickCommentStateV2(5);
                    di.az(remind.getRemindSn(), 5);
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(quickPraiseMoment);
                    remind.setQuickPraiseMomentList(arrayList);
                    String json = JSONFormatUtils.toJson(arrayList);
                    PLog.logI("remindlist.RemindListAdapter", "Quick like success data = " + json, "0");
                    aw.m(a.b.h(remind.getQuickPraiseMomentList()).m(x.f24516a).j());
                    di.ay(remind.getRemindSn(), json);
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getMidArea()).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(remind) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.a.y
                        private final Remind b;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            ((MiddleModuleData) obj).setContent(this.b.getNewStyleOfFriendPassedContent());
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = remind;
                        }
                    });
                    z = true;
                }
            }
        }
        if (z) {
            ac();
        }
    }

    public List<String> O(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            Remind remind = (Remind) V.next();
            if (remind != null) {
                String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(aa.f24480a).j(com.pushsdk.a.d);
                if (remind.getInteractionStorageType() == 6 && TextUtils.equals(str2, str)) {
                    arrayList.add(remind.getRemindSn());
                }
            }
        }
        return arrayList;
    }

    public void R(String str, String str2) {
        int i = 0;
        if (!TextUtils.isEmpty(str)) {
            int i2 = 0;
            while (i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b)) {
                Remind remind = (Remind) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i);
                if (remind != null) {
                    User fromUser = remind.getFromUser();
                    if (fromUser != null && TextUtils.equals(fromUser.getScid(), str) && !TextUtils.equals(fromUser.getDisplayName(), str2)) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075nr", "0");
                        fromUser.setDisplayName(str2);
                        i2 = 1;
                    }
                    User contentRelatedUser = remind.getContentRelatedUser();
                    if (contentRelatedUser != null && TextUtils.equals(contentRelatedUser.getScid(), str) && !TextUtils.equals(contentRelatedUser.getDisplayName(), str2)) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ns", "0");
                        contentRelatedUser.setDisplayName(str2);
                        i2 = 1;
                    }
                }
                i++;
            }
            i = i2;
        }
        if (i != 0) {
            ac();
        }
    }

    public void U(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075nU", "0");
            return;
        }
        PLog.logI("remindlist.RemindListAdapter", "switchRemindState: remindSn = " + str + ", switchToNew = " + z, "0");
        int i = -1;
        int i2 = 0;
        while (true) {
            if (i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b)) {
                Remind remind = (Remind) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i2);
                if (remind != null && TextUtils.equals(str, remind.getRemindSn())) {
                    remind.setBtnOrigin(!z);
                    i = i2 + this.t.getPositionStart(1);
                    break;
                }
                i2++;
            } else {
                break;
            }
        }
        if (i >= 0) {
            notifyItemChanged(i);
        }
    }

    public void ac() {
        if (com.xunmeng.pinduoduo.timeline.b.ap.U()) {
            aM();
        } else {
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean ar() {
        if (u() == 2) {
            return !v();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int H;
        RemindAdditionModule remindAdditionModule;
        RemindListFragment remindListFragment;
        RecyclerView v;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
            int itemViewType = this.t.getItemViewType(b);
            if (itemViewType == 5) {
                int positionStart = b - this.t.getPositionStart(5);
                if (positionStart >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(this.c)) {
                    int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) ((Pair) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, positionStart)).first);
                    if (b2 == 16) {
                        RemindAdditionModule remindAdditionModule2 = this.d;
                        if (remindAdditionModule2 != null) {
                            arrayList.add(new RemindAdditionModuleTrackable(remindAdditionModule2));
                        }
                    } else if (b2 == 18) {
                        RemindAdditionModule remindAdditionModule3 = this.d;
                        if (remindAdditionModule3 != null && !remindAdditionModule3.getLikeList().isEmpty() && (H = H(b)) >= 0 && H < com.xunmeng.pinduoduo.aop_defensor.l.u(this.d.getLikeList())) {
                            arrayList.add(new RemindPraiseAdditionTrackable((Remind) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d.getLikeList(), H)));
                        }
                    } else if (b2 == 19) {
                        RemindAdditionModule remindAdditionModule4 = this.f;
                        if (remindAdditionModule4 != null) {
                            arrayList.add(new RemindAdditionModuleTrackable(remindAdditionModule4));
                        }
                    } else if (b2 == 20) {
                        RemindAdditionModule remindAdditionModule5 = this.e;
                        if (remindAdditionModule5 != null) {
                            arrayList.add(new RemindAdditionModuleTrackable(remindAdditionModule5));
                        }
                    } else if (b2 == 22 && (remindAdditionModule = this.g) != null) {
                        arrayList.add(new RemindAdditionModuleTrackable(remindAdditionModule));
                    }
                }
            } else if (itemViewType == 26) {
                int positionStart2 = this.t.getPositionStart(26);
                if (positionStart2 >= 0 && positionStart2 < this.t.getCount() && (remindListFragment = (RemindListFragment) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24498a).h(aj.f24489a).j(null)) != null && remindListFragment.i() && this.q != null && (v = remindListFragment.v()) != null) {
                    RecyclerView.ViewHolder findViewHolderForAdapterPosition = v.findViewHolderForAdapterPosition(b);
                    if (findViewHolderForAdapterPosition instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
                        arrayList.add(new PxqDynamicViewTrackableV8(remindListFragment.getContext(), this.q, ((com.xunmeng.pinduoduo.app_dynamic_view.f.b) findViewHolderForAdapterPosition).af(), null, b, remindListFragment.getListId()));
                    }
                }
            } else if (itemViewType == 25) {
                int i = 0;
                if (!this.p && this.s) {
                    i = 1;
                }
                arrayList.add(new RemindNotificationGuideTrackable(Integer.valueOf(i)));
            } else {
                int dataPosition = getDataPosition(b);
                if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b)) {
                    arrayList.add(new RemindTrackable((Remind) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, dataPosition), dataPosition));
                }
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Remind remind;
        List<User> list;
        if (z(getItemViewType(i))) {
            y(viewHolder, i);
        } else if (viewHolder instanceof be) {
            ((be) viewHolder).b(ImString.get(R.string.app_social_common_no_pin_circle_notify), aF());
        } else if (viewHolder instanceof bj) {
            ((bj) viewHolder).c(this.n);
        } else if (viewHolder instanceof bl) {
            ((bl) viewHolder).b(this.m);
        } else {
            if (viewHolder instanceof com.xunmeng.pinduoduo.app_dynamic_view.f.b) {
                ((com.xunmeng.pinduoduo.app_dynamic_view.f.b) viewHolder).bindData(this.q);
            }
            if (viewHolder instanceof bd) {
                ((bd) viewHolder).b(RemindListConsts.y);
            }
            if (viewHolder instanceof bz) {
                int i2 = 0;
                if (this.p) {
                    list = this.aw;
                } else if (this.s) {
                    i2 = 1;
                    list = this.ay;
                } else {
                    list = this.aw;
                }
                ((bz) viewHolder).d(list, i2);
                return;
            }
            int dataPosition = getDataPosition(i);
            if (dataPosition >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) || dataPosition < 0 || (remind = (Remind) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, dataPosition)) == null) {
                return;
            }
            if (viewHolder instanceof cs) {
                ((cs) viewHolder).Y(remind);
            } else if (viewHolder instanceof com.xunmeng.pinduoduo.timeline.remindlist.b.aq) {
                ((com.xunmeng.pinduoduo.timeline.remindlist.b.aq) viewHolder).i(remind);
            }
        }
    }

    protected void x(List<Remind> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Remind remind = (Remind) V.next();
            if (remind != null) {
                String remindSn = remind.getRemindSn();
                if (!TextUtils.isEmpty(remindSn)) {
                    aC(remind, remindSn);
                    aB(remind);
                }
            }
        }
    }

    public void aa(List<User> list) {
        this.aw = list;
    }

    public void ab(List<User> list) {
        this.ay = list;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
