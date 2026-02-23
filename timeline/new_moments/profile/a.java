package com.xunmeng.pinduoduo.timeline.new_moments.profile;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver;
import com.xunmeng.pinduoduo.social.common.util.cf;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.timeline.MomentUserProfileFragmentNew;
import com.xunmeng.pinduoduo.timeline.b.ap;
import com.xunmeng.pinduoduo.timeline.b.aq;
import com.xunmeng.pinduoduo.timeline.b.aw;
import com.xunmeng.pinduoduo.timeline.b.bc;
import com.xunmeng.pinduoduo.timeline.entity.AddFriendsRowEntity;
import com.xunmeng.pinduoduo.timeline.entity.AddFriendsRowTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentEntranceTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentInteractionActionTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentTrackable;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.entity.ProfileTrackable;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import com.xunmeng.pinduoduo.timeline.new_moments.a.az;
import com.xunmeng.pinduoduo.timeline.new_moments.base.AbstractSection;
import com.xunmeng.pinduoduo.timeline.new_moments.base.o;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ag;
import com.xunmeng.pinduoduo.timeline.new_moments.d.ai;
import com.xunmeng.pinduoduo.timeline.new_moments.d.u;
import com.xunmeng.pinduoduo.timeline.new_moments.profile.c.j;
import com.xunmeng.pinduoduo.timeline.new_moments.profile.c.k;
import com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.ah;
import com.xunmeng.pinduoduo.timeline.new_moments.profile.section.ProfileFriendRecSection;
import com.xunmeng.pinduoduo.timeline.new_moments.section.LegoTemplateBaseSection;
import com.xunmeng.pinduoduo.timeline.new_moments.section.ModuleBaseSection;
import com.xunmeng.pinduoduo.timeline.new_moments.section.MomentDetailSection;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends az implements i, ITrack {
    private static final boolean aK = ap.aj();
    private static final boolean aL = ap.al();
    public static com.android.efix.a ar;
    private MomentsUserProfileInfo aM;
    private String aN;
    private final boolean aO;
    private com.xunmeng.pinduoduo.timeline.new_moments.profile.c.c aP;
    private com.xunmeng.pinduoduo.timeline.new_moments.profile.c.d aQ;
    private boolean aR;
    private final String aS;
    private boolean aT;
    private boolean aU;
    public View as;

    private void aV() {
        MomentsUserProfileInfo momentsUserProfileInfo;
        MomentsUserProfileInfo.RecFriendsListInfo recFriendsListInfo;
        if (com.android.efix.d.c(new Object[0], this, ar, false, 17329).f1422a) {
            return;
        }
        this.aQ = null;
        if (!this.aO && (momentsUserProfileInfo = this.aM) != null && (recFriendsListInfo = momentsUserProfileInfo.getRecFriendsListInfo()) != null && recFriendsListInfo.isShow()) {
            if (this.aM.getRecFriendModuleStyle() == 2) {
                this.aQ = new com.xunmeng.pinduoduo.timeline.new_moments.profile.c.d(this.aM);
                aX(cc());
                return;
            }
            com.xunmeng.pinduoduo.timeline.new_moments.profile.c.e eVar = new com.xunmeng.pinduoduo.timeline.new_moments.profile.c.e(this.aM);
            eVar.b();
            this.o.add(eVar);
            aX(cc());
        }
    }

    private void aW() {
        List<MomentsUserProfileInfo.TopModel> topModels;
        if (com.android.efix.d.c(new Object[0], this, ar, false, 17331).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.profile.c.f fVar = new com.xunmeng.pinduoduo.timeline.new_moments.profile.c.f(this.aM, this.aO, this.aS);
        fVar.b();
        this.o.add(fVar);
        if (ci.ao()) {
            MomentsUserProfileInfo momentsUserProfileInfo = this.aM;
            if (momentsUserProfileInfo == null) {
                topModels = null;
            } else {
                topModels = momentsUserProfileInfo.getTopModels();
            }
            PLog.logI("MomentsUserProfileAdapter", "insertHeadSection topModel is " + topModels, "0");
            if (topModels != null && !topModels.isEmpty()) {
                Iterator V = l.V(topModels);
                while (V.hasNext()) {
                    MomentsUserProfileInfo.TopModel topModel = (MomentsUserProfileInfo.TopModel) V.next();
                    if (topModel != null) {
                        int type = topModel.getType();
                        if (type != 1) {
                            if (type != 2) {
                                if (type != 4) {
                                    if (type == 5) {
                                        this.o.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.c.h(topModel, this.aM.getOtherScid(), this.aM.getUserInfo()));
                                    }
                                } else {
                                    this.o.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.c.g(this.aM));
                                }
                            } else {
                                this.o.add(new k(this.aM, this.aO));
                            }
                        } else {
                            this.o.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.c.l(this.aM));
                        }
                    }
                }
            }
            List<com.xunmeng.pinduoduo.social.new_moments.b.a> list = this.o;
            com.xunmeng.pinduoduo.timeline.new_moments.profile.c.c cVar = new com.xunmeng.pinduoduo.timeline.new_moments.profile.c.c(this.aM);
            this.aP = cVar;
            list.add(cVar);
        }
    }

    private void aX(LifecycleOwner lifecycleOwner) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, ar, false, 17334).f1422a || lifecycleOwner == null || this.aT) {
            return;
        }
        PLog.logI("MomentsUserProfileAdapter", "registerFriendEvent owner is " + lifecycleOwner, "0");
        this.aT = true;
        com.xunmeng.pinduoduo.social.common.event.c.a().b(lifecycleOwner, new SocialObserver() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.MomentsUserProfileAdapter$1
            public static com.android.efix.a efixTag;

            @Override // com.xunmeng.pinduoduo.social.common.event.observer.SocialObserver
            public void onDataSetChanged(com.xunmeng.pinduoduo.social.common.event.b bVar) {
                if (com.android.efix.d.c(new Object[]{bVar}, this, efixTag, false, 17306).f1422a) {
                    return;
                }
                FriendInfo friendInfo = (FriendInfo) JSONFormatUtils.fromJson(bVar.b, FriendInfo.class);
                PLog.logI("MomentsUserProfileAdapter", "onDataSetChanged friendInfo  is " + friendInfo, "0");
                a.this.az(friendInfo, bVar);
            }
        });
    }

    private void aY() {
        MomentsUserProfileInfo momentsUserProfileInfo;
        Moment moment;
        if (com.android.efix.d.c(new Object[0], this, ar, false, 17336).f1422a || (momentsUserProfileInfo = this.aM) == null) {
            return;
        }
        if (this.aU) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ls", "0");
            return;
        }
        String broadcastTimeText = momentsUserProfileInfo.getBroadcastTimeText();
        if (TextUtils.isEmpty(broadcastTimeText)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075lN", "0");
            return;
        }
        String broadcastTimeRangeSn = this.aM.getBroadcastTimeRangeSn();
        long broadcastTimeStamp = this.aM.getBroadcastTimeStamp();
        for (int i = 0; i < l.u(this.o); i++) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) l.y(this.o, i);
            if ((aVar instanceof ai) && (moment = ((ai) aVar).u) != null) {
                if (TextUtils.equals(broadcastTimeRangeSn, moment.getBroadcastSn())) {
                    this.aU = true;
                    com.xunmeng.pinduoduo.timeline.new_moments.profile.c.a aVar2 = new com.xunmeng.pinduoduo.timeline.new_moments.profile.c.a(broadcastTimeText);
                    aVar2.b();
                    if (i == l.u(this.o) - 1) {
                        this.o.add(aVar2);
                        return;
                    } else {
                        l.C(this.o, i + 1, aVar2);
                        return;
                    }
                } else if (!this.aU && moment.getTimestamp() < broadcastTimeStamp) {
                    com.xunmeng.pinduoduo.timeline.new_moments.profile.c.a aVar3 = new com.xunmeng.pinduoduo.timeline.new_moments.profile.c.a(broadcastTimeText);
                    aVar3.b();
                    this.aU = true;
                    l.C(this.o, i, aVar3);
                    return;
                }
            }
        }
    }

    private void aZ(String str, List<com.xunmeng.pinduoduo.social.new_moments.b.a> list) {
        Moment moment;
        if (com.android.efix.d.c(new Object[]{str, list}, this, ar, false, 17346).f1422a || TextUtils.isEmpty(str)) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if ((aVar instanceof ai) && (moment = ((ai) aVar).u) != null && TextUtils.equals(str, moment.getBroadcastSn())) {
                V.remove();
                return;
            }
        }
    }

    private void ba() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 17347).f1422a) {
            return;
        }
        notifyDataSetChanged();
        if (l.u(this.o) == com.xunmeng.pinduoduo.social.common.e.a.b.d() - 1 || l.u(this.o) == com.xunmeng.pinduoduo.social.common.e.a.b.d() - 2) {
            BaseSocialFragment cc2 = cc();
            if (cc2 instanceof MomentUserProfileFragmentNew) {
                ((MomentUserProfileFragmentNew) cc2).Z();
            }
        }
    }

    private void bb(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 17349).f1422a) {
            return;
        }
        if (z) {
            aj();
        }
        Iterator V = l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            o oVar = (o) l.h(this.q, aVar);
            if (oVar == null) {
                oVar = new o(this, aVar);
                l.I(this.q, aVar, oVar);
            }
            if (((AbstractSection) l.h(this.p, aVar)) == null) {
                if (aVar instanceof ai) {
                    l.I(this.p, aVar, new MomentDetailSection((ai) aVar, oVar));
                } else if (aVar instanceof u) {
                    l.I(this.p, aVar, new LegoTemplateBaseSection((u) aVar, oVar));
                } else if (aVar instanceof ag) {
                    l.I(this.p, aVar, new ModuleBaseSection((ag) aVar, oVar));
                } else if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.profile.c.e) {
                    l.I(this.p, aVar, new ProfileFriendRecSection((com.xunmeng.pinduoduo.timeline.new_moments.profile.c.e) aVar, oVar));
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public void a() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 17342).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075mH", "0");
        notifyDataSetChanged();
    }

    public void aA(MomentsUserProfileInfo momentsUserProfileInfo) {
        if (com.android.efix.d.c(new Object[]{momentsUserProfileInfo}, this, ar, false, 17337).f1422a || momentsUserProfileInfo == null) {
            return;
        }
        this.aM = momentsUserProfileInfo;
        this.aN = momentsUserProfileInfo.getOtherScid();
    }

    public void aB(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, ar, false, 17344).f1422a || jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("broadcast_sn");
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075mX\u0005\u0007%s", "0", optString);
        aZ(optString, this.o);
        ba();
    }

    public int aC() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 17358);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int v = this.m.v(100);
        for (int u = this.m.u(100); u < v; u++) {
            int w = this.m.w(u);
            if (w >= 0 && w < l.u(this.o) && (((com.xunmeng.pinduoduo.social.new_moments.b.a) l.y(this.o, w)) instanceof ai)) {
                return u;
            }
        }
        return -1;
    }

    public void aD(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 17359).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075nf", "0");
        MomentsUserProfileInfo momentsUserProfileInfo = this.aM;
        if (momentsUserProfileInfo != null && momentsUserProfileInfo.getStarFriendVo() != null) {
            this.aM.getStarFriendVo().setStarFriend(z);
            a();
        }
    }

    public Pair<Integer, Moment> aE(String str) {
        Moment moment;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, ar, false, 17360);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int v = this.m.v(100);
        for (int u = this.m.u(100); u < v; u++) {
            int w = this.m.w(u);
            if (w >= 0 && w < l.u(this.o)) {
                com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) l.y(this.o, w);
                if ((aVar instanceof ai) && (moment = ((ai) aVar).u) != null && TextUtils.equals(str, moment.getBroadcastSn())) {
                    return new Pair<>(Integer.valueOf(u), moment);
                }
            }
        }
        return null;
    }

    public void aF(List<StarFriendEntity> list, String str) {
        if (com.android.efix.d.c(new Object[]{list, str}, this, ar, false, 17361).f1422a) {
            return;
        }
        boolean a2 = com.xunmeng.pinduoduo.social.common.star_friend.b.a(this.aN, list);
        char c = 65535;
        int i = l.i(str);
        if (i != -1881281404) {
            if (i != 96417) {
                if (i == 835260333 && l.R(str, "manager")) {
                    c = 2;
                }
            } else if (l.R(str, "add")) {
                c = 0;
            }
        } else if (l.R(str, "REMOVE")) {
            c = 1;
        }
        if (c != 0) {
            if (c != 1) {
                if (c == 2) {
                    aD(a2);
                }
            } else if (a2) {
                aD(false);
            }
        } else if (a2) {
            aD(true);
        }
    }

    public int aH() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 17362);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return cO(cG(300002, com.xunmeng.pinduoduo.timeline.new_moments.profile.c.e.class));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int aJ(int i) {
        com.xunmeng.pinduoduo.social.new_moments.b.a aVar;
        if (i < 0 || i >= l.u(this.o) || (aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) l.y(this.o, i)) == null) {
            return 0;
        }
        if (aL) {
            return aVar.d();
        }
        if (aK && (aVar instanceof ai)) {
            if (com.xunmeng.pinduoduo.timeline.d.a.c(aVar.i())) {
                return 0;
            }
            return aVar.d();
        }
        return aVar.d();
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j
    public int al() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 17363);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return this.m.u(100);
    }

    public void at(List<ai> list, boolean z) {
        int u;
        Moment moment;
        if (com.android.efix.d.c(new Object[]{list, new Byte(z ? (byte) 1 : (byte) 0)}, this, ar, false, 17316).f1422a) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("setData momentList is ");
        if (list == null) {
            u = 0;
        } else {
            u = l.u(list);
        }
        sb.append(u);
        sb.append(" isFirstLoad is ");
        sb.append(z);
        PLog.logI("MomentsUserProfileAdapter", sb.toString(), "0");
        if (z) {
            this.aU = false;
            this.o.clear();
            this.r.clear();
            aW();
            aV();
        }
        if (list != null && !list.isEmpty()) {
            this.r.addAll(list);
            this.o.addAll(list);
        }
        if (!this.hasMorePage && l.u(this.o) > 0) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) l.y(this.o, l.u(this.o) - 1);
            if ((aVar instanceof ai) && (moment = ((ai) aVar).u) != null) {
                moment.setHideGap(true);
                aVar.b();
            }
        }
        if (!this.hasMorePage) {
            if (this.r.isEmpty()) {
                if (this.aQ == null) {
                    this.o.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.c.b(this.aM));
                }
                av();
            }
            com.xunmeng.pinduoduo.timeline.new_moments.profile.c.d dVar = this.aQ;
            if (dVar != null) {
                dVar.q(!this.r.isEmpty());
                this.aQ.b();
                this.o.add(this.aQ);
            }
        }
        aY();
        bb(z);
        a();
    }

    public void au(List<ai> list) {
        int u;
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 17319).f1422a) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("setData with silent modelList size is ");
        if (list == null) {
            u = -1;
        } else {
            u = l.u(list);
        }
        sb.append(u);
        sb.append(", hasMore is ");
        sb.append(this.hasMorePage);
        PLog.logI("MomentsUserProfileAdapter", sb.toString(), "0");
        if (list != null && !list.isEmpty()) {
            aq.a(this.r, list);
            int u2 = l.u(list);
            if (u2 > 0) {
                PLog.logI("MomentsUserProfileAdapter", "add moment into head modelList size is " + u2, "0");
                this.r.addAll(0, list);
            }
            this.aU = false;
            this.o.clear();
            aW();
            if (!this.r.isEmpty()) {
                this.o.addAll(this.r);
            }
            if (!this.hasMorePage) {
                if (this.r.isEmpty()) {
                    if (this.aQ == null) {
                        this.o.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.c.b(this.aM));
                    }
                    av();
                }
                com.xunmeng.pinduoduo.timeline.new_moments.profile.c.d dVar = this.aQ;
                if (dVar != null) {
                    dVar.q(!this.r.isEmpty());
                    this.aQ.b();
                    this.o.add(this.aQ);
                }
            }
            aY();
            bb(true);
            ax(aw(list));
        }
    }

    public void av() {
        if (com.android.efix.d.c(new Object[0], this, ar, false, 17321).f1422a || this.aM == null) {
            return;
        }
        if (this.aP == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kj", "0");
        } else if (!m.j().x("ab_timeline_enable_remove_filter_6580", true)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kC", "0");
        } else {
            BaseSocialFragment baseSocialFragment = this.cC.get();
            if (!(baseSocialFragment instanceof MomentUserProfileFragmentNew)) {
                PLog.logI("MomentsUserProfileAdapter", "removeFilterCell fragment is " + baseSocialFragment, "0");
            } else if (!((MomentUserProfileFragmentNew) baseSocialFragment).y) {
                this.o.remove(this.aP);
            }
        }
    }

    public int aw(List<? extends com.xunmeng.pinduoduo.social.new_moments.b.a> list) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, ar, false, 17324);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
                if (aVar != null) {
                    i += aVar.d();
                }
            }
        }
        return i;
    }

    public void ax(int i) {
        LinearLayoutManager linearLayoutManager;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, ar, false, 17326).f1422a) {
            return;
        }
        if (i <= 0) {
            a();
            return;
        }
        BaseSocialFragment baseSocialFragment = this.cC.get();
        if (baseSocialFragment != null && baseSocialFragment.i()) {
            RecyclerView al = baseSocialFragment.al();
            if (al == null) {
                linearLayoutManager = null;
            } else {
                linearLayoutManager = (LinearLayoutManager) al.getLayoutManager();
            }
            if (linearLayoutManager == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075lb", "0");
                return;
            }
            int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            View findViewByPosition = linearLayoutManager.findViewByPosition(findFirstVisibleItemPosition);
            if (findViewByPosition != null) {
                i2 = findViewByPosition.getTop();
            }
            PLog.logI("MomentsUserProfileAdapter", "scroll firstVisiblePos is " + findFirstVisibleItemPosition + ", currentTop is " + i2, "0");
            a();
            if (findFirstVisibleItemPosition > 0) {
                linearLayoutManager.scrollToPositionWithOffset(findFirstVisibleItemPosition + i, i2);
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075kU", "0");
    }

    public void az(FriendInfo friendInfo, com.xunmeng.pinduoduo.social.common.event.b bVar) {
        MomentsUserProfileInfo momentsUserProfileInfo;
        List<FriendInfo> recUserList;
        int indexOf;
        if (com.android.efix.d.c(new Object[]{friendInfo, bVar}, this, ar, false, 17335).f1422a || (momentsUserProfileInfo = this.aM) == null) {
            return;
        }
        MomentsUserProfileInfo.RecFriendsListInfo recFriendsListInfo = momentsUserProfileInfo.getRecFriendsListInfo();
        if (friendInfo == null || this.aM == null || recFriendsListInfo == null || !recFriendsListInfo.isShow() || (indexOf = (recUserList = recFriendsListInfo.getRecUserList()).indexOf(friendInfo)) < 0) {
            return;
        }
        FriendInfo friendInfo2 = (FriendInfo) l.y(recUserList, indexOf);
        int d = bVar.d();
        if (d != 1) {
            if (d != 2) {
                if (d != 6) {
                    if (d == 9) {
                        friendInfo2.setSent(friendInfo.isSent());
                        if (AbTest.instance().isFlowControl("ab_friend_enable_setPass_6180", true)) {
                            friendInfo2.setPass(friendInfo.isPass());
                        }
                    }
                } else {
                    recUserList.remove(friendInfo2);
                }
            } else {
                friendInfo2.setPass(true);
            }
        } else {
            friendInfo2.setSent(true);
        }
        Iterator V = l.V(this.o);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) V.next();
            if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.profile.c.e) {
                an(aVar);
                return;
            } else if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.profile.c.d) {
                an(aVar);
                return;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.c.j, com.xunmeng.pinduoduo.social.common.g.b
    public void e(Moment moment) {
        if (com.android.efix.d.c(new Object[]{moment}, this, ar, false, 17343).f1422a) {
            return;
        }
        super.e(moment);
        if (moment != null) {
            aZ(moment.getBroadcastSn(), this.o);
            aw.f(moment.getBroadcastSn());
            ba();
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int i;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, ar, false, 17351);
        if (c.f1422a) {
            return (List) c.b;
        }
        if (list == null || l.u(list) == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            int b = p.b((Integer) V.next());
            int itemViewType = getItemViewType(b);
            int dataPosition = getDataPosition(b);
            if (dataPosition >= 0 && dataPosition < l.u(this.o)) {
                com.xunmeng.pinduoduo.social.new_moments.b.a aVar = (com.xunmeng.pinduoduo.social.new_moments.b.a) l.y(this.o, dataPosition);
                if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.profile.c.f) {
                    arrayList.add(new ProfileTrackable(Integer.valueOf(itemViewType)));
                } else if (aVar instanceof k) {
                    arrayList.add(new j(Integer.valueOf(itemViewType)));
                } else if (aVar instanceof com.xunmeng.pinduoduo.timeline.new_moments.profile.c.h) {
                    arrayList.add(new com.xunmeng.pinduoduo.timeline.new_moments.profile.c.i(Integer.valueOf(itemViewType)));
                } else if (itemViewType != 110038 && itemViewType != 113000) {
                    if (itemViewType == 113006) {
                        arrayList.add(new MomentEntranceTrackable(Integer.valueOf(itemViewType)));
                    } else if (itemViewType == 2000019) {
                        boolean g = p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aM).h(d.f24353a).h(e.f24354a).j(false));
                        List list2 = (List) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.aM).h(f.f24355a).h(g.f24356a).j(null);
                        int aH = aH();
                        if (g) {
                            i = 0;
                        } else {
                            i = 2;
                        }
                        int i2 = (b - (aH + i)) - 1;
                        ArrayList arrayList2 = new ArrayList(3);
                        for (int i3 = 0; i3 < 3; i3++) {
                            int i4 = (i2 * 3) + i3;
                            if (list2 != null && i4 >= 0 && i4 < l.u(list2)) {
                                arrayList2.add((FriendInfo) l.y(list2, i4));
                            }
                        }
                        if (l.u(arrayList2) > 0) {
                            AddFriendsRowEntity addFriendsRowEntity = new AddFriendsRowEntity();
                            addFriendsRowEntity.setFriendInfoList(arrayList2);
                            arrayList.add(new AddFriendsRowTrackable(addFriendsRowEntity));
                        }
                    }
                } else {
                    BaseSocialFragment cc2 = cc();
                    if (cc2 != null && (aVar instanceof ai)) {
                        int indexOf = this.o.indexOf(aVar);
                        if (itemViewType == 110038) {
                            MomentTrackable momentTrackable = new MomentTrackable(((ai) aVar).u, cc2.getListId(), indexOf);
                            if (!arrayList.contains(momentTrackable)) {
                                arrayList.add(momentTrackable);
                            }
                        } else {
                            MomentInteractionActionTrackable momentInteractionActionTrackable = new MomentInteractionActionTrackable(((ai) aVar).u, b, cc2.getListId());
                            if (!arrayList.contains(momentInteractionActionTrackable)) {
                                arrayList.add(momentInteractionActionTrackable);
                            }
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, ar, false, 17341);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        int s = this.m.s(i);
        if (s == 4000001) {
            if (this.aR) {
                return v(i);
            }
            return u(i);
        }
        return s;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public boolean isFirstPageLoaded() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, ar, false, 17339);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return l.u(this.o) > 0;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (com.android.efix.d.c(new Object[]{viewHolder}, this, ar, false, 17340).f1422a) {
            return;
        }
        if (viewHolder instanceof LoadingFooterHolder) {
            if (bc.a(this.aN, this.aM)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075m6", "0");
                ((LoadingFooterHolder) viewHolder).setNoMoreViewText(ImString.get(R.string.moment_footer_text_v2));
            } else {
                MomentsUserProfileInfo momentsUserProfileInfo = this.aM;
                if (momentsUserProfileInfo != null && !TextUtils.isEmpty(momentsUserProfileInfo.getFooterText())) {
                    ((LoadingFooterHolder) viewHolder).setNoMoreViewText(this.aM.getFooterText());
                } else {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075mn", "0");
                    ((LoadingFooterHolder) viewHolder).setNoMoreViewText(ImString.get(R.string.moment_footer_text_v2));
                }
            }
        }
        super.onBindLoadingFooter(viewHolder);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.a.az, com.xunmeng.pinduoduo.social.common.g.a, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, ar, false, 17338);
        if (c.f1422a) {
            return (RecyclerView.ViewHolder) c.b;
        }
        RecyclerView.ViewHolder onCreateHolder = super.onCreateHolder(viewGroup, i);
        PLog.logI("MomentsUserProfileAdapter", "onCreateHolder viewHolder is " + onCreateHolder, "0");
        if (onCreateHolder instanceof ah) {
            this.as = onCreateHolder.itemView;
        }
        return onCreateHolder;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        AddFriendsRowEntity addFriendsRowEntity;
        if (!com.android.efix.d.c(new Object[]{list}, this, ar, false, 17356).f1422a && list != null && l.u(list) != 0) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof MomentTrackable) {
                    MomentTrackable momentTrackable = (MomentTrackable) trackable;
                    Moment moment = (Moment) momentTrackable.t;
                    int i = momentTrackable.idx;
                    if (moment != null) {
                        moment.setIdx(i);
                        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(h.f24357a).j(com.pushsdk.a.d);
                        if (!TextUtils.isEmpty(str) && !this.cB.contains(str)) {
                            this.cB.add(str);
                        }
                        Context cF = cF();
                        EventTrackSafetyUtils.Builder a2 = com.xunmeng.pinduoduo.social.common.util.h.a(cF, moment);
                        if (!TextUtils.isEmpty(moment.getIRec())) {
                            a2.append("i_rec", moment.getIRec());
                        }
                        a2.pageElSn(97522).impr().track();
                        if (cF != null) {
                            ac(cF, moment);
                        }
                    }
                } else if (trackable instanceof MomentInteractionActionTrackable) {
                    Moment moment2 = ((MomentInteractionActionTrackable) trackable).getMoment();
                    if (moment2 != null) {
                        com.xunmeng.pinduoduo.social.common.util.h.a(cF(), moment2).pageElSn(7162525).impr().track();
                    }
                } else {
                    int i2 = -1;
                    if (trackable instanceof j) {
                        j jVar = (j) trackable;
                        if (jVar.t != 0) {
                            i2 = p.b((Integer) jVar.t);
                        }
                        if (i2 == 2000022) {
                            NewEventTrackerUtils.with(this.cC.get()).pageElSn(7790460).impr().track();
                        }
                    } else if (trackable instanceof com.xunmeng.pinduoduo.timeline.new_moments.profile.c.i) {
                        com.xunmeng.pinduoduo.timeline.new_moments.profile.c.i iVar = (com.xunmeng.pinduoduo.timeline.new_moments.profile.c.i) trackable;
                        if (iVar.t != 0) {
                            i2 = p.b((Integer) iVar.t);
                        }
                        if (i2 == 2000026) {
                            NewEventTrackerUtils.with(this.cC.get()).pageElSn(8058110).impr().track();
                        }
                    } else if (trackable instanceof ProfileTrackable) {
                        int b = p.b((Integer) ((ProfileTrackable) trackable).t);
                        MomentsUserProfileInfo momentsUserProfileInfo = this.aM;
                        if (momentsUserProfileInfo != null) {
                            if (b == 200002) {
                                EventTrackSafetyUtils.with(this.cC.get()).pageElSn(6254185).impr().track();
                            } else if (b == 200001) {
                                MomentsUserProfileInfo.InterestCellInfo interestCellInfo = momentsUserProfileInfo.getInterestCellInfo();
                                if (interestCellInfo != null) {
                                    NewEventTrackerUtils.with(this.cC.get()).pageElSn(6265704).appendSafely("type", (Object) Integer.valueOf(interestCellInfo.getType())).impr().track();
                                }
                            } else if (b == 2000021) {
                                NewEventTrackerUtils.with(this.cC.get()).pageElSn(7758315).impr().track();
                            } else if (b == 2000022) {
                                NewEventTrackerUtils.with(this.cC.get()).pageElSn(7790460).impr().track();
                            } else if (b == 2000024) {
                                NewEventTrackerUtils.with(this.cC.get()).pageElSn(7980431).impr().track();
                            }
                        } else {
                            return;
                        }
                    } else if (trackable instanceof MomentEntranceTrackable) {
                        Integer num = (Integer) trackable.t;
                        if (num != null && p.b(num) == 113006) {
                            EventTrackSafetyUtils.with(this.cC.get()).pageElSn(7542799).impr().track();
                        }
                    } else if ((trackable instanceof AddFriendsRowTrackable) && (addFriendsRowEntity = (AddFriendsRowEntity) ((AddFriendsRowTrackable) trackable).t) != null && !addFriendsRowEntity.getFriendInfoList().isEmpty()) {
                        Iterator V2 = l.V(addFriendsRowEntity.getFriendInfoList());
                        while (V2.hasNext()) {
                            FriendInfo friendInfo = (FriendInfo) V2.next();
                            if (friendInfo != null) {
                                EventTrackSafetyUtils.with(this.cC.get()).append("scid", friendInfo.getScid()).pageElSn(7547804).impr().track();
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, ar, false, 17364).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean aI() {
        if (this.aQ != null && !this.hasMorePage) {
            return false;
        }
        return !this.r.isEmpty();
    }

    public a(MomentUserProfileFragmentNew momentUserProfileFragmentNew, boolean z, String str) {
        super(momentUserProfileFragmentNew);
        this.aR = m.j().x("ab_timeline_enable_use_cell_type_6580", true);
        this.aU = false;
        this.m.g(100, this.o).l(100, 4000001, new cf.d(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.b
            private final a b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.aJ(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).h(9998, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.c

            /* renamed from: a  reason: collision with root package name */
            private final a f24310a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f24310a.aI();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24310a = this;
            }
        }).e(this.cA, this).q();
        this.aO = z;
        this.aS = str;
        com.xunmeng.pinduoduo.timeline.new_moments.base.g.b(this.cD);
        com.xunmeng.pinduoduo.timeline.new_moments.base.g.e(this.cD);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.profile.i
    public View aG() {
        return this.as;
    }

    @Override // com.xunmeng.pinduoduo.social.common.g.b
    public String g() {
        return "29446";
    }
}
