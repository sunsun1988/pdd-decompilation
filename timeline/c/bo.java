package com.xunmeng.pinduoduo.timeline.c;

import android.support.v7.widget.RecyclerView;
import android.util.Pair;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.CommentPostcard;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.entity.PostcardMallTrackable;
import com.xunmeng.pinduoduo.timeline.goods_selection.MomentsCommentPostcardMallFragment;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bo extends BaseLoadingListAdapter implements ITrack {
    private final MomentsCommentPostcardMallFragment g;
    private int h;
    private final int e = 1;
    private final int f = 2;
    private List<Moment.Mall> i = new ArrayList();

    private Pair<Integer, Moment.Mall> k(int i) {
        if (i == 0) {
            return new Pair<>(9999, null);
        }
        if (i == 1) {
            if (j()) {
                return new Pair<>(9997, null);
            }
            return new Pair<>(2, null);
        } else if (i == getItemCount() - 1) {
            return new Pair<>(9998, null);
        } else {
            return new Pair<>(1, (Moment.Mall) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, Math.max(i - 2, 0)));
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return com.xunmeng.pinduoduo.timeline.h.ad.a(viewGroup);
        }
        return com.xunmeng.pinduoduo.timeline.h.ao.g(viewGroup);
    }

    private boolean j() {
        if (this.h == 2) {
            return true;
        }
        return false;
    }

    public void a(List<Moment.Mall> list, boolean z) {
        if (list != null) {
            if (z) {
                this.i.clear();
            }
            CollectionUtils.removeDuplicate(this.i, list);
            this.i.addAll(list);
            notifyDataSetChanged();
        }
    }

    public boolean b() {
        return this.i.isEmpty();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(final List<Integer> list) {
        final ArrayList arrayList = new ArrayList();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, list, arrayList) { // from class: com.xunmeng.pinduoduo.timeline.c.bp
                private final bo b;
                private final List c;
                private final List d;

                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    this.b.d(this.c, this.d);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = list;
                    this.d = arrayList;
                }
            }).c("find Trackables");
            return arrayList;
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) > 0) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) + 2;
        } else {
            i = 0;
        }
        return i + 1;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof com.xunmeng.pinduoduo.timeline.h.ao) {
            ((com.xunmeng.pinduoduo.timeline.h.ao) viewHolder).f((Moment.Mall) k(i).second);
        } else if (viewHolder instanceof com.xunmeng.pinduoduo.timeline.h.ad) {
            ((com.xunmeng.pinduoduo.timeline.h.ad) viewHolder).b(ImString.get(R.string.app_timeline_comments_postcard_mall_lite));
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        String str;
        if (viewHolder instanceof LoadingFooterHolder) {
            LoadingFooterHolder loadingFooterHolder = (LoadingFooterHolder) viewHolder;
            if (j()) {
                str = ImString.getString((int) R.string.app_timeline_comment_mall_footer_tip);
            } else {
                str = ImString.get(R.string.app_timeline_comment_goods_postcard_mall_tab_footer_tip);
            }
            loadingFooterHolder.setNoMoreViewText(str);
        }
        super.onBindLoadingFooter(viewHolder);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        Moment.Mall mall;
        if (list != null && !list.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable != null && (trackable instanceof PostcardMallTrackable) && (mall = (Moment.Mall) trackable.t) != null) {
                    EventTrackSafetyUtils.with(this.g).pageElSn(3664788).append("mall_id", mall.getMallId()).impr().track();
                }
            }
        }
    }

    public bo(MomentsCommentPostcardMallFragment momentsCommentPostcardMallFragment, int i) {
        this.g = momentsCommentPostcardMallFragment;
        this.h = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(List list, List list2) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
            if (getItemViewType(b) == 1) {
                list2.add(new PostcardMallTrackable((Moment.Mall) k(b).second));
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) k(i).first);
    }

    public void c(CommentPostcard commentPostcard) {
        notifyDataSetChanged();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
