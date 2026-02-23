package com.xunmeng.pinduoduo.timeline.c;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.timeline.entity.LittleFriendRecInfo;
import com.xunmeng.pinduoduo.util.ItemFlex;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.SimpleTrackable;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bq extends BaseLoadingListAdapter implements ITrack {
    private Context d;
    private List<LittleFriendRecInfo> e = new ArrayList(0);
    private ItemFlex f;

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            return null;
        }
        return com.xunmeng.pinduoduo.timeline.h.ay.e(viewGroup);
    }

    public void a(List<LittleFriendRecInfo> list) {
        this.e.clear();
        this.e.addAll(list);
        CollectionUtils.removeDuplicate(this.e);
        notifyDataSetChanged();
    }

    public List<LittleFriendRecInfo> b() {
        if (this.e == null) {
            this.e = new ArrayList(0);
        }
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int c() {
        List<LittleFriendRecInfo> list = this.e;
        if (list == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(list);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
                if (getItemViewType(b) == 1) {
                    int positionStart = b - this.f.getPositionStart(1);
                    List<LittleFriendRecInfo> list2 = this.e;
                    if (list2 != null && positionStart >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(list2)) {
                        arrayList.add(new SimpleTrackable((LittleFriendRecInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, positionStart)));
                    }
                }
            }
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.f.getItemViewType(i);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof SimpleTrackable) {
                    T t = trackable.t;
                    if (t instanceof LittleFriendRecInfo) {
                        LittleFriendRecInfo littleFriendRecInfo = (LittleFriendRecInfo) t;
                        PLog.logI("MomentsFriendsRecLittleAdapter", "FriendsRecLittle:LittleFriendRecInfo=" + littleFriendRecInfo, "0");
                        EventTrackSafetyUtils.with(this.d).pageElSn(5180552).append("scid", littleFriendRecInfo.getScid()).append("select_state", littleFriendRecInfo.isSelected() ? 1 : 0).append(BaseFragment.EXTRA_KEY_SCENE, littleFriendRecInfo.getShowScene()).impr().track();
                    }
                }
            }
        }
    }

    public bq(Context context) {
        ItemFlex itemFlex = new ItemFlex();
        this.f = itemFlex;
        itemFlex.add(1, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.timeline.c.br
            private final bq b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.c();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).build();
        this.d = context;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (getItemViewType(i) == 1 && (viewHolder instanceof com.xunmeng.pinduoduo.timeline.h.ay)) {
            int positionStart = i - this.f.getPositionStart(1);
            List<LittleFriendRecInfo> list = this.e;
            if (list != null && positionStart >= 0 && positionStart < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                ((com.xunmeng.pinduoduo.timeline.h.ay) viewHolder).f((LittleFriendRecInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, positionStart));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
