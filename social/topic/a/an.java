package com.xunmeng.pinduoduo.social.topic.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.social.common.util.cf;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.topic.base.BaseTopicFragment;
import com.xunmeng.pinduoduo.social.topic.entity.FriendZoneInfo;
import com.xunmeng.pinduoduo.social.topic.entity.TopicAdditionModule;
import com.xunmeng.pinduoduo.social.topic.entity.TopicAdditionRankModule;
import com.xunmeng.pinduoduo.social.topic.entity.TopicBanner;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.social.topic.entity.track.TopicAdditionModuleTrackable;
import com.xunmeng.pinduoduo.social.topic.entity.track.TopicMomentTimeTrackable;
import com.xunmeng.pinduoduo.social.topic.entity.track.TopicMomentTrackable;
import com.xunmeng.pinduoduo.social.topic.interfaces.TopicService;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class an extends h implements com.xunmeng.pinduoduo.social.topic.service.o {
    public TopicBanner K;
    public String L;
    protected final List<Object> M;
    private final boolean Y;
    private final boolean Z;
    private final boolean aa;
    private final BaseTopicFragment ab;
    private TopicAdditionRankModule ac;
    private List<TopicAdditionModule> ad;

    private void af() {
        ag(null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int T(int i) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.M)) {
            Object y = com.xunmeng.pinduoduo.aop_defensor.l.y(this.M, i);
            if (y instanceof TopicMoment) {
                return com.xunmeng.pinduoduo.aop_defensor.l.u(((TopicMoment) y).getFinalUniversalDetailConDefList());
            }
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.h, com.xunmeng.pinduoduo.social.topic.a.e
    public RecyclerView.ViewHolder g(ViewGroup viewGroup, int i) {
        if (i == 2) {
            return com.xunmeng.pinduoduo.social.topic.c.c.a(viewGroup, this);
        }
        if (i == 21) {
            return com.xunmeng.pinduoduo.social.topic.c.ar.m(viewGroup);
        }
        if (i == 1001) {
            return com.xunmeng.pinduoduo.social.topic.c.ac.a(viewGroup);
        }
        return super.g(viewGroup, i);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i == 4 && ap()) {
            return com.xunmeng.pinduoduo.social.topic.c.ae.r(viewGroup);
        }
        return super.onCreateHolder(viewGroup, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ae */
    public boolean Q() {
        if (TextUtils.equals("friend_zone", this.L) && this.c && !this.M.isEmpty() && !getHasMorePage()) {
            return true;
        }
        return false;
    }

    private void ai() {
        int position;
        List<TopicAdditionModule> list = this.ad;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.ad);
            while (V.hasNext()) {
                TopicAdditionModule topicAdditionModule = (TopicAdditionModule) V.next();
                if (topicAdditionModule != null && !topicAdditionModule.isHasAdded()) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000753n\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(topicAdditionModule.getType()), Integer.valueOf(topicAdditionModule.getPosition()));
                    if (this.aa) {
                        position = topicAdditionModule.getPositionData();
                    } else {
                        position = topicAdditionModule.getPosition();
                    }
                    if (position >= 0 && position <= com.xunmeng.pinduoduo.aop_defensor.l.u(this.M)) {
                        topicAdditionModule.setHasAdded(true);
                        com.xunmeng.pinduoduo.aop_defensor.l.C(this.M, position, topicAdditionModule);
                        if (topicAdditionModule.getType() == 1) {
                            ag((TopicAdditionRankModule) com.xunmeng.pinduoduo.social.common.h.b.c(topicAdditionModule.getData(), TopicAdditionRankModule.class));
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aj */
    public boolean W(int i) {
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.M)) {
            return com.xunmeng.pinduoduo.aop_defensor.l.y(this.M, i) instanceof TopicAdditionModule;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ak */
    public boolean V() {
        if (this.K != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: al */
    public boolean X(int i) {
        if (com.xunmeng.pinduoduo.social.common.h.b.d(this.ad, 1) == i && this.ac != null) {
            return true;
        }
        return false;
    }

    private void an(int i) {
        ((TopicService) Router.build("app_route_topic_service").getModuleService(TopicService.class)).reportAdditionModuleImport(this.w, i, 1, null);
    }

    private boolean ap() {
        return TextUtils.equals("friend_zone", this.L);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.h
    public void A(List<TopicMoment> list, boolean z) {
        if (z) {
            this.b.clear();
            this.M.clear();
        }
        com.xunmeng.pinduoduo.social.common.util.a.d(this.b, list);
        com.xunmeng.pinduoduo.social.common.util.a.d(this.M, list);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            TopicMoment topicMoment = (TopicMoment) V.next();
            if (topicMoment != null) {
                ah(topicMoment);
                topicMoment.mergeUniversalDetailConDef(topicMoment.getTemplateDetail(), this.f22348a);
            }
        }
        this.b.addAll(list);
        this.M.addAll(list);
        ai();
        notifyDataSetChanged();
        if (z) {
            O();
        }
    }

    public void O() {
        List<TopicMoment> list;
        if (this.b.isEmpty()) {
            return;
        }
        com.xunmeng.pinduoduo.social.topic.d.e c = com.xunmeng.pinduoduo.social.topic.d.e.c();
        String str = this.L;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) > 5) {
            list = this.b.subList(0, 5);
        } else {
            list = this.b;
        }
        c.b(str, a.b.h(list).m(aq.f22338a).j());
    }

    @Override // com.xunmeng.pinduoduo.social.topic.service.o
    public void P(TopicBanner topicBanner, String str, String str2, String str3) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("close", str2)) {
            this.K = null;
            notifyItemRangeChanged(this.d.u(2), getItemCount());
        }
        try {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("activity_id", str);
            jsonObject.addProperty("target", str2);
            jsonObject.addProperty("tab_id", str3);
            jsonObject.add("track_info", (JsonElement) a.C0881a.a(topicBanner).g(as.f22340a).c(new JsonObject()));
            jsonObject.addProperty("social_request_id", com.xunmeng.pinduoduo.social.common.util.ac.a());
            HttpCall.get().method("post").url(com.xunmeng.pinduoduo.social.topic.constant.a.o()).params(jsonObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.social.topic.a.an.1
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: b */
                public void onResponseSuccess(int i, JSONObject jSONObject) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000753l", "0");
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onErrorWithOriginResponse(int i, HttpError httpError, String str4) {
                    super.onErrorWithOriginResponse(i, httpError, str4);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000753A\u0005\u0007%s", "0", httpError);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    super.onFailure(exc);
                    PLog.logI(com.pushsdk.a.d, "\u0005\u000753B", "0");
                }
            }).build().execute();
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean R() {
        if (this.c && !this.M.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int S(int i) {
        if (i != com.xunmeng.pinduoduo.aop_defensor.l.u(this.M) - 1) {
            return 1;
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.h, com.xunmeng.pinduoduo.social.topic.a.e, com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        TopicMoment topicMoment;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType == 2) {
                    TopicBanner topicBanner = this.K;
                    if (topicBanner != null && !topicBanner.isCached()) {
                        arrayList.add(new com.xunmeng.pinduoduo.social.topic.entity.track.a(Integer.valueOf(itemViewType)));
                    } else {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u000753y", "0");
                    }
                } else if (itemViewType == 4) {
                    int dataPosition = getDataPosition(b);
                    if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) && (topicMoment = (TopicMoment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, dataPosition)) != null && !TextUtils.isEmpty(topicMoment.getPostSn())) {
                        arrayList.add(new TopicMomentTrackable(topicMoment));
                    }
                } else if (itemViewType != 7 && itemViewType != 6 && itemViewType != 8) {
                    if (itemViewType == 21) {
                        arrayList.add(new TopicAdditionModuleTrackable(1));
                    } else if (itemViewType == 1001) {
                        arrayList.add(new com.xunmeng.pinduoduo.social.topic.entity.track.a(Integer.valueOf(itemViewType)));
                    }
                } else {
                    int dataPosition2 = getDataPosition(b);
                    if (dataPosition2 >= 0 && dataPosition2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b)) {
                        TopicMoment topicMoment2 = (TopicMoment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, dataPosition2);
                        if (topicMoment2 != null && !TextUtils.isEmpty(topicMoment2.getPostSn())) {
                            arrayList.add(new com.xunmeng.pinduoduo.social.topic.entity.track.b(topicMoment2.getPostSn(), topicMoment2));
                        }
                        if (itemViewType == 6 && topicMoment2 != null) {
                            arrayList.add(new TopicMomentTimeTrackable(topicMoment2));
                            PLog.logI("BaseTopicAdapter", "findTrackables: find like area and moment is " + topicMoment2, "0");
                        }
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.h, com.xunmeng.pinduoduo.social.topic.a.e, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getDataPosition(int i) {
        return this.b.indexOf(com.xunmeng.pinduoduo.aop_defensor.l.y(this.M, this.d.w(i)));
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e
    public boolean j(TopicMoment topicMoment) {
        this.M.remove(topicMoment);
        return super.j(topicMoment);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e
    public void o(JSONObject jSONObject) {
        TopicMoment l;
        if (jSONObject == null || (l = l(jSONObject.optString("post_sn"))) == null) {
            return;
        }
        this.M.remove(l);
        super.o(jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.h, com.xunmeng.pinduoduo.social.topic.a.e, com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        TopicMoment topicMoment;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof TopicMomentTrackable) {
                    TopicMoment topicMoment2 = (TopicMoment) trackable.t;
                    if (topicMoment2 != null) {
                        EventTrackSafetyUtils.Builder impr = com.xunmeng.pinduoduo.social.topic.b.al.a(this.w, topicMoment2).pageElSn(6565115).impr();
                        if (!TextUtils.isEmpty(this.L)) {
                            impr.append("tab_id", this.L);
                        } else {
                            PLog.logI(com.pushsdk.a.d, "\u0005\u000753T", "0");
                        }
                        impr.track();
                        F(topicMoment2);
                        E(topicMoment2);
                        ao(topicMoment2);
                        am(topicMoment2);
                    }
                } else if (trackable instanceof com.xunmeng.pinduoduo.social.topic.entity.track.a) {
                    int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) trackable.t);
                    if (b == 2) {
                        TopicBanner topicBanner = this.K;
                        if (topicBanner != null) {
                            P(topicBanner, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(topicBanner.getActivityId()).j(com.pushsdk.a.d), "expose", this.L);
                            EventTrackSafetyUtils.with(this.w).pageElSn(6565108).impr().track();
                        }
                    } else if (b == 1001) {
                        EventTrackSafetyUtils.with(this.w).pageElSn(7344947).impr().track();
                    }
                } else if (trackable instanceof TopicAdditionModuleTrackable) {
                    int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) trackable.t);
                    an(b2);
                    if (b2 == 1) {
                        EventTrackSafetyUtils.with(this.w).pageElSn(6863061).impr().track();
                    }
                } else if ((trackable instanceof com.xunmeng.pinduoduo.social.topic.entity.track.b) && (topicMoment = ((com.xunmeng.pinduoduo.social.topic.entity.track.b) trackable).f22599a) != null) {
                    com.xunmeng.pinduoduo.social.topic.b.al.a(this.w, topicMoment).pageElSn(7162523).impr().track();
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e
    protected int v(TopicMoment topicMoment) {
        return this.M.indexOf(topicMoment);
    }

    public an(Context context, BaseTopicFragment baseTopicFragment) {
        super(context);
        boolean r = ci.r();
        this.Y = r;
        this.Z = AbTest.instance().isFlowControl("ab_social_topic_enable_handle_module_position_6160", true);
        this.aa = ci.Z();
        ArrayList arrayList = new ArrayList();
        this.M = arrayList;
        this.d.i(9999).h(2, new ICondition(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.ao

            /* renamed from: a  reason: collision with root package name */
            private final an f22336a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f22336a.V();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22336a = this;
            }
        }).h(1000, new ICondition(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.ap

            /* renamed from: a  reason: collision with root package name */
            private final an f22337a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f22337a.V();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22337a = this;
            }
        }).g(3, arrayList).j(3, 10002, new cf.c(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.at
            private final an b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.c
            public boolean a(int i) {
                return this.b.W(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).n(3, 10002, 21, new cf.c(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.au
            private final an b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.c
            public boolean a(int i) {
                return this.b.X(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).j(3, 10001, new cf.c(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.av
            private final an b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.c
            public boolean a(int i) {
                return this.b.U(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).p(3, 10001, 4).o(3, 10001, 5, new cf.d(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.aw
            private final an b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.T(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).p(3, 10001, 6).p(3, 10001, 7).p(3, 10001, 8).l(3, 1000, new cf.d(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.ax
            private final an b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.S(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).h(9998, new ICondition(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.ay

            /* renamed from: a  reason: collision with root package name */
            private final an f22341a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f22341a.R();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22341a = this;
            }
        }).h(1001, new ICondition(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.az

            /* renamed from: a  reason: collision with root package name */
            private final an f22342a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f22342a.Q();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22342a = this;
            }
        }).e(r, this).q();
        this.ab = baseTopicFragment;
    }

    private void ah(TopicMoment topicMoment) {
        if (TextUtils.isEmpty(topicMoment.getListId())) {
            topicMoment.setListId((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.x).h(ba.f22343a).j(null));
        }
    }

    private void am(TopicMoment topicMoment) {
        int i;
        FriendZoneInfo friendZoneInfo = topicMoment.getFriendZoneInfo();
        if (friendZoneInfo == null) {
            return;
        }
        User user = friendZoneInfo.getUser();
        EventTrackSafetyUtils.Builder a2 = com.xunmeng.pinduoduo.social.topic.b.al.a(this.w, topicMoment);
        if (user == null) {
            i = 7344944;
        } else {
            i = 7344943;
        }
        EventTrackSafetyUtils.Builder impr = a2.pageElSn(i).impr();
        if (!TextUtils.isEmpty(this.L)) {
            impr.append("tab_id", this.L);
        }
        impr.track();
    }

    private void ao(TopicMoment topicMoment) {
        if (com.xunmeng.pinduoduo.arch.foundation.b.f.c(topicMoment).h(ar.f22339a).e()) {
            com.xunmeng.pinduoduo.social.topic.b.al.a(this.w, topicMoment).pageElSn(7081144).impr().track();
        }
    }

    public void N(List<TopicAdditionModule> list) {
        com.xunmeng.pinduoduo.social.common.h.b.a(list);
        this.ad = list;
        if (this.Z) {
            com.xunmeng.pinduoduo.social.common.h.b.e(list);
        }
        af();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean U(int i) {
        return !W(i);
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.h, com.xunmeng.pinduoduo.social.topic.a.e
    public void f(RecyclerView.ViewHolder viewHolder, int i) {
        super.f(viewHolder, i);
        if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.c.c) {
            ((com.xunmeng.pinduoduo.social.topic.c.c) viewHolder).m(this.K, this.L);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.c.ar) {
            ((com.xunmeng.pinduoduo.social.topic.c.ar) viewHolder).n(this.ac);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.c.ae) {
            ((com.xunmeng.pinduoduo.social.topic.c.ae) viewHolder).p(i(i));
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        super.onBindLoadingFooter(viewHolder);
        if ((viewHolder instanceof LoadingFooterHolder) && TextUtils.equals("friend_zone", this.L)) {
            ((LoadingFooterHolder) viewHolder).setNoMoreViewText(ImString.get(R.string.app_social_topic_footer_empty_friend_tab));
        }
    }

    private void ag(TopicAdditionRankModule topicAdditionRankModule) {
        this.ac = topicAdditionRankModule;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.h
    public String B() {
        return this.L;
    }
}
