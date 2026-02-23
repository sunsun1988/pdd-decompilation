package com.xunmeng.pinduoduo.social.topic.a;

import android.content.Context;
import android.os.SystemClock;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.util.cf;
import com.xunmeng.pinduoduo.social.topic.c.ah;
import com.xunmeng.pinduoduo.social.topic.entity.LikeInfo;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.social.topic.entity.track.TopicMomentTimeTrackable;
import com.xunmeng.pinduoduo.social.topic.entity.track.TopicMomentTrackable;
import com.xunmeng.pinduoduo.social.topic.viewmodel.BaseTopicViewModel;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class h extends e implements ah.a {
    protected final Context w;
    protected BaseTopicViewModel<?> x;
    protected RecyclerView y;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int J(int i) {
        TopicMoment topicMoment;
        if (i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) || (topicMoment = (TopicMoment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i)) == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(topicMoment.getFinalUniversalDetailConDefList());
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e
    public RecyclerView.ViewHolder g(ViewGroup viewGroup, int i) {
        if (i == 7) {
            return com.xunmeng.pinduoduo.social.topic.c.ai.a(viewGroup);
        }
        if (i == 18) {
            return com.xunmeng.pinduoduo.social.topic.c.ah.q(viewGroup, this);
        }
        return null;
    }

    public void A(List<TopicMoment> list, boolean z) {
        if (z) {
            this.b.clear();
        }
        com.xunmeng.pinduoduo.social.common.util.a.d(this.b, list);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            TopicMoment topicMoment = (TopicMoment) V.next();
            if (topicMoment != null) {
                topicMoment.mergeUniversalDetailConDef(topicMoment.getTemplateDetail(), this.f22348a);
            }
        }
        this.b.addAll(list);
        notifyDataSetChanged();
    }

    public void D() {
        if (this.b.isEmpty()) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000752X", "0");
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            ((TopicMoment) V.next()).setEnableCommentAutoQuote(true);
        }
        notifyDataSetChanged();
    }

    public void G() {
        this.d.i(9999).g(3, this.b).m(3, 4).l(3, 5, new cf.d(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.i
            private final h b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.J(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).m(3, 6).m(3, 7).m(3, 8).l(3, 1000, new cf.d(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.j
            private final h b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.I(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).h(9998, new ICondition(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.k

            /* renamed from: a  reason: collision with root package name */
            private final h f22351a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f22351a.H();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22351a = this;
            }
        }).q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean H() {
        if (this.c && !this.b.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int I(int i) {
        if (i != com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) - 1) {
            return 1;
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e
    public void f(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.c.ai) {
            ((com.xunmeng.pinduoduo.social.topic.c.ai) viewHolder).m(i(i), this.x, e());
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.c.ah) {
            ((com.xunmeng.pinduoduo.social.topic.c.ah) viewHolder).p(i(i), this.f22348a);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.social.topic.c.aj) {
            ((com.xunmeng.pinduoduo.social.topic.c.aj) viewHolder).n(i(i), B(), e());
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e, com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        TopicMoment topicMoment;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType == 4) {
                    int dataPosition = getDataPosition(b);
                    if (dataPosition >= 0 && dataPosition < com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) && (topicMoment = (TopicMoment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, dataPosition)) != null && !TextUtils.isEmpty(topicMoment.getPostSn())) {
                        arrayList.add(new TopicMomentTrackable(topicMoment));
                    }
                } else if (itemViewType == 7 || itemViewType == 6 || itemViewType == 8) {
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

    @Override // com.xunmeng.pinduoduo.social.topic.a.e, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public int getDataPosition(int i) {
        return this.d.w(i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.d.r();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int s = this.d.s(i);
        if (s == 5) {
            return h(i);
        }
        return s;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e, com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        TopicMoment topicMoment;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof TopicMomentTrackable) {
                    TopicMoment topicMoment2 = (TopicMoment) trackable.t;
                    if (topicMoment2 != null) {
                        com.xunmeng.pinduoduo.social.topic.b.al.a(this.w, topicMoment2).pageElSn(6565115).impr().track();
                        F(topicMoment2);
                        E(topicMoment2);
                    }
                } else if ((trackable instanceof com.xunmeng.pinduoduo.social.topic.entity.track.b) && (topicMoment = ((com.xunmeng.pinduoduo.social.topic.entity.track.b) trackable).f22599a) != null) {
                    com.xunmeng.pinduoduo.social.topic.b.al.a(this.w, topicMoment).pageElSn(7162523).impr().track();
                }
            }
        }
    }

    public h(Context context) {
        this.w = context;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void E(TopicMoment topicMoment) {
        User user = topicMoment.getUser();
        if (user != null && !user.isFriend && !user.isApply()) {
            com.xunmeng.pinduoduo.social.topic.b.al.a(this.w, topicMoment).pageElSn(6565117).impr().track();
        }
        ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(topicMoment.getFinalUniversalDetailConDefList()));
        arrayList.addAll(topicMoment.getFinalUniversalDetailConDefList());
        com.xunmeng.pinduoduo.social.topic.b.al.c(this.w, topicMoment, arrayList);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void F(TopicMoment topicMoment) {
        LikeInfo likeInfo = topicMoment.getLikeInfo();
        if (likeInfo != null && likeInfo.getLikeCount() != 0 && !likeInfo.getLikedStrangers().isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(likeInfo.getLikedStrangers());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.social.topic.b.al.a(this.w, topicMoment).pageElSn(6565122).append("like_scid", ((User) V.next()).getScid()).impr().track();
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        this.y = recyclerView;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e, com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List<Trackable> list) {
        TopicMoment topicMoment;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if ((trackable instanceof TopicMomentTimeTrackable) && (topicMoment = (TopicMoment) trackable.t) != null && !topicMoment.isCached()) {
                PLog.logI("BaseTopicAdapter", "trackEnd: post is " + topicMoment + " identify is " + topicMoment.getIdentifyImpr() + " , time is " + trackable.elaspedTime + " , start time is " + trackable.time + " , current time is " + SystemClock.uptimeMillis(), "0");
                EventTrackSafetyUtils.Builder impr = com.xunmeng.pinduoduo.social.topic.b.al.a(this.w, topicMoment).pageElSn(7395796).impr();
                if (impr != null) {
                    impr.append("impr_duration", (Object) Long.valueOf(trackable.elaspedTime));
                    impr.append("dismiss_time", (Object) Long.valueOf(System.currentTimeMillis()));
                    impr.append("track_page_scene", e());
                    impr.track();
                }
                topicMoment.resetIdentifyImpr();
            }
        }
    }

    public void z(BaseTopicViewModel<?> baseTopicViewModel) {
        this.x = baseTopicViewModel;
    }

    protected String B() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.c.ah.a
    public void C() {
        notifyDataSetChanged();
    }
}
