package com.xunmeng.pinduoduo.timeline.at_friends.a;

import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.TransparentInfo;
import com.xunmeng.pinduoduo.timeline.at_friends.MomentAtFriendListPopupFragment;
import com.xunmeng.pinduoduo.timeline.at_friends.g;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends BaseLoadingListAdapter implements ITrack {
    private final List<TransparentInfo.RemindUser> c;
    private final MomentAtFriendListPopupFragment d;
    private final ItemFlex e;

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return com.xunmeng.pinduoduo.timeline.at_friends.b.a.a(viewGroup);
        }
        return null;
    }

    public void a(List<TransparentInfo.RemindUser> list) {
        if (list != null && !list.isEmpty()) {
            this.c.clear();
            this.c.addAll(list);
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean b() {
        return this.c.isEmpty();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && l.u(list) != 0) {
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int b = p.b((Integer) V.next());
                if (b >= 0 && b < l.u(this.c)) {
                    arrayList.add(new g((TransparentInfo.RemindUser) l.y(this.c, b)));
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.e.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.e.getItemViewType(i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (i >= 0 && i < l.u(this.c) && (viewHolder instanceof com.xunmeng.pinduoduo.timeline.at_friends.b.a)) {
            ((com.xunmeng.pinduoduo.timeline.at_friends.b.a) viewHolder).e((TransparentInfo.RemindUser) l.y(this.c, i));
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        TransparentInfo.RemindUser remindUser;
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if ((trackable instanceof g) && (remindUser = (TransparentInfo.RemindUser) ((g) trackable).t) != null) {
                    NewEventTrackerUtils.with(this.d).pageElSn(6519711).append("friend_scid", remindUser.getScid()).impr().track();
                }
            }
        }
    }

    public a(MomentAtFriendListPopupFragment momentAtFriendListPopupFragment) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        ItemFlex itemFlex = new ItemFlex();
        this.e = itemFlex;
        itemFlex.add(1, arrayList).add(9997, new ICondition(this) { // from class: com.xunmeng.pinduoduo.timeline.at_friends.a.b

            /* renamed from: a  reason: collision with root package name */
            private final a f22940a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f22940a.b();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22940a = this;
            }
        }).build();
        this.d = momentAtFriendListPopupFragment;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
