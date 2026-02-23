package com.xunmeng.pinduoduo.timeline.c;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.StarFriendEntity;
import com.xunmeng.pinduoduo.timeline.entity.StarFriendEntityTrackable;
import com.xunmeng.pinduoduo.timeline.entity.UgcEntity;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.SimpleTrackable;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bu extends BaseLoadingListAdapter implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.timeline.listener.h f23051a;
    private final Context k;
    private List<StarFriendEntity> l = new ArrayList(0);
    private List<StarFriendEntity> m = new ArrayList(0);
    private UgcEntity n;
    private final ItemFlex o;

    private int p(int i, int i2) {
        return i - this.o.getPositionStart(i2);
    }

    public boolean b() {
        List<StarFriendEntity> list = this.m;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean c() {
        List<StarFriendEntity> list = this.l;
        if (list != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(StarFriendEntity starFriendEntity, View view) {
        if (starFriendEntity != null && !TextUtils.isEmpty(starFriendEntity.getScid())) {
            EventTrackSafetyUtils.with(this.k).pageElSn(4512482).appendSafely("scid", starFriendEntity.getScid()).append("style", 1).append("profile_status", !starFriendEntity.getUnReadBroadcastSnSet().isEmpty() ? 1 : 0).append("click_guidance", false).click().track();
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075ae", "0");
            com.xunmeng.pinduoduo.timeline.b.bj.f(this.k, starFriendEntity);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075a9", "0");
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType == 11) {
                    int p = p(b, 11);
                    List<StarFriendEntity> list2 = this.l;
                    if (list2 != null && p >= 0 && p < com.xunmeng.pinduoduo.aop_defensor.l.u(list2)) {
                        arrayList.add(new StarFriendEntityTrackable((StarFriendEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, p), 11));
                    }
                } else if (itemViewType == 15) {
                    int p2 = p(b, 15);
                    List<StarFriendEntity> list3 = this.m;
                    if (list3 != null && p2 >= 0 && p2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list3)) {
                        arrayList.add(new StarFriendEntityTrackable((StarFriendEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.m, p2), 15));
                    }
                } else if (itemViewType == 12 || itemViewType == 13 || itemViewType == 14) {
                    arrayList.add(new SimpleTrackable(Integer.valueOf(itemViewType)));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.o.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.o.getItemViewType(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int i() {
        List<StarFriendEntity> list = this.m;
        if (list == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int j() {
        List<StarFriendEntity> list = this.l;
        if (list == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof StarFriendEntityTrackable) {
                    StarFriendEntity starFriendEntity = (StarFriendEntity) trackable.t;
                    int i = ((StarFriendEntityTrackable) trackable).viewType;
                    if (starFriendEntity != null) {
                        if (i == 11) {
                            EventTrackSafetyUtils.with(this.k).pageElSn(4512482).appendSafely("scid", starFriendEntity.getScid()).append("style", 1).append("profile_status", !starFriendEntity.getUnReadBroadcastSnSet().isEmpty() ? 1 : 0).impr().track();
                        } else if (i == 15) {
                            EventTrackSafetyUtils.with(this.k).pageElSn(5651064).appendSafely("scid", starFriendEntity.getScid()).impr().track();
                        }
                    }
                } else if (trackable instanceof SimpleTrackable) {
                    switch (com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) trackable.t)) {
                        case 12:
                            EventTrackSafetyUtils.with(this.k).pageElSn(4512469).append("style", 1).impr().track();
                            continue;
                        case 13:
                            UgcEntity ugcEntity = this.n;
                            if (ugcEntity != null && ugcEntity.getStarFriendPush()) {
                                z = true;
                            } else {
                                z = false;
                            }
                            EventTrackSafetyUtils.with(this.k).pageElSn(4636563).append("button_status", z).append("style", 1).impr().track();
                            continue;
                        case 14:
                            EventTrackSafetyUtils.with(this.k).pageElSn(4512622).append("style", 1).impr().track();
                            continue;
                    }
                }
            }
        }
    }

    public bu(Context context) {
        ItemFlex itemFlex = new ItemFlex();
        this.o = itemFlex;
        itemFlex.add(11, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.timeline.c.bv
            private final bu b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.j();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(15, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.timeline.c.bw
            private final bu b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.i();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).add(12, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.c.bx

            /* renamed from: a  reason: collision with root package name */
            private final bu f23052a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f23052a.h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23052a = this;
            }
        }).add(14, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.c.by

            /* renamed from: a  reason: collision with root package name */
            private final bu f23053a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f23053a.g();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23053a = this;
            }
        }).add(13, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.c.bz

            /* renamed from: a  reason: collision with root package name */
            private final bu f23054a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f23054a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23054a = this;
            }
        }).add(16, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.c.ca

            /* renamed from: a  reason: collision with root package name */
            private final bu f23056a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f23056a.b();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23056a = this;
            }
        }).build();
        this.k = context;
    }

    public void d(List<UgcEntity> list) {
        this.l = com.xunmeng.pinduoduo.timeline.b.bj.a(list);
        this.n = com.xunmeng.pinduoduo.timeline.b.bj.c(list);
        this.m = com.xunmeng.pinduoduo.timeline.b.bj.b(list);
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean f() {
        List<StarFriendEntity> list;
        if (!b() && (list = this.l) != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean g() {
        List<StarFriendEntity> list;
        if (!b() && ((list = this.l) == null || !list.isEmpty())) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean h() {
        List<StarFriendEntity> list;
        if (!b() && (list = this.l) != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        boolean z = true;
        switch (getItemViewType(i)) {
            case 11:
                if (viewHolder instanceof com.xunmeng.pinduoduo.timeline.j.a.f) {
                    int p = p(i, 11);
                    List<StarFriendEntity> list = this.l;
                    if (list != null && p >= 0 && p < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                        final StarFriendEntity starFriendEntity = (StarFriendEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.l, p);
                        com.xunmeng.pinduoduo.timeline.j.a.f fVar = (com.xunmeng.pinduoduo.timeline.j.a.f) viewHolder;
                        if (p != 0) {
                            z = false;
                        }
                        fVar.f(starFriendEntity, z);
                        fVar.itemView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, starFriendEntity) { // from class: com.xunmeng.pinduoduo.timeline.c.cb
                            private final bu b;
                            private final StarFriendEntity c;

                            @Override // com.xunmeng.pinduoduo.social.common.view.q
                            public void a(View view) {
                                this.b.e(this.c, view);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.b = this;
                                this.c = starFriendEntity;
                            }

                            @Override // com.xunmeng.pinduoduo.social.common.view.q
                            public long getFastClickInterval() {
                                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                            }

                            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                            public void onClick(View view) {
                                com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            case 12:
                if (viewHolder instanceof com.xunmeng.pinduoduo.timeline.j.a.d) {
                    ((com.xunmeng.pinduoduo.timeline.j.a.d) viewHolder).h("manager");
                    return;
                }
                return;
            case 13:
                if (viewHolder instanceof com.xunmeng.pinduoduo.timeline.j.a.h) {
                    com.xunmeng.pinduoduo.timeline.j.a.h hVar = (com.xunmeng.pinduoduo.timeline.j.a.h) viewHolder;
                    UgcEntity ugcEntity = this.n;
                    hVar.i((ugcEntity == null || !ugcEntity.getStarFriendPush()) ? false : false);
                    return;
                }
                return;
            case 14:
                if (viewHolder instanceof com.xunmeng.pinduoduo.timeline.j.a.d) {
                    com.xunmeng.pinduoduo.timeline.j.a.d dVar = (com.xunmeng.pinduoduo.timeline.j.a.d) viewHolder;
                    if (b()) {
                        str = "rec_add";
                    } else {
                        str = "add";
                    }
                    dVar.h(str);
                    return;
                }
                return;
            case 15:
                if (viewHolder instanceof com.xunmeng.pinduoduo.timeline.j.a.k) {
                    int p2 = p(i, 15);
                    List<StarFriendEntity> list2 = this.m;
                    if (list2 != null && p2 >= 0 && p2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list2)) {
                        List<StarFriendEntity> list3 = this.l;
                        if ((list3 != null && !list3.isEmpty()) || p2 != 0) {
                            z = false;
                        }
                        ((com.xunmeng.pinduoduo.timeline.j.a.k) viewHolder).e((StarFriendEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.m, p2), z);
                        return;
                    }
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        switch (i) {
            case 11:
                return com.xunmeng.pinduoduo.timeline.j.a.f.e(viewGroup);
            case 12:
            case 14:
                return com.xunmeng.pinduoduo.timeline.j.a.d.g(viewGroup, this.f23051a);
            case 13:
                return com.xunmeng.pinduoduo.timeline.j.a.h.h(viewGroup, this.f23051a);
            case 15:
                return com.xunmeng.pinduoduo.timeline.j.a.k.a(viewGroup);
            case 16:
                return com.xunmeng.pinduoduo.timeline.j.a.i.g(viewGroup, this.f23051a);
            default:
                return com.xunmeng.pinduoduo.timeline.j.a.c.a(viewGroup);
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
