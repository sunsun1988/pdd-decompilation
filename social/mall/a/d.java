package com.xunmeng.pinduoduo.social.mall.a;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_base_ui.holder.LoadingFooterHolder;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.util.cf;
import com.xunmeng.pinduoduo.social.mall.base.fragment.BaseMallMomentFragment;
import com.xunmeng.pinduoduo.social.mall.entity.CommentInfo;
import com.xunmeng.pinduoduo.social.mall.entity.MallMoment;
import com.xunmeng.pinduoduo.social.mall.entity.RecMallMoment;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends com.xunmeng.pinduoduo.social.mall.base.a.b {
    private static final boolean e = com.xunmeng.pinduoduo.social.mall.c.a.j();

    public void a(List<RecMallMoment> list, boolean z) {
        PLog.logI("Mall.MallMomentListAdapter", "setMallMomentList recMallMomentList = " + l.u(list) + ", isLoadMore = " + z, "0");
        if (!z) {
            A();
        }
        int itemCount = getItemCount();
        int i = 0;
        Iterator V = l.V(list);
        while (V.hasNext()) {
            i += n(new com.xunmeng.pinduoduo.social.mall.a.h.d((RecMallMoment) V.next()));
        }
        if (this.t.isEmpty() && !this.hasMorePage) {
            o(new com.xunmeng.pinduoduo.social.mall.a.h.b());
            B();
        } else if (z) {
            if (e) {
                C(itemCount, i);
            } else {
                B();
            }
        } else {
            B();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.mall.base.a.c
    protected void b() {
        com.xunmeng.pinduoduo.social.mall.a.a.a.b.b(this.s);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean c() {
        if (l.u(this.u) > 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int d(int i) {
        if (i >= 0 && i < l.u(this.t)) {
            return ((com.xunmeng.pinduoduo.social.mall.a.h.a) l.y(this.t, i)).d();
        }
        return 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int s = this.h.s(i);
        if (s != 100000) {
            return s;
        }
        return x(i);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindLoadingFooter(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder instanceof LoadingFooterHolder) {
            ((LoadingFooterHolder) viewHolder).setNoMoreViewText(ImString.get(R.string.app_social_mall_no_more_mall_moments));
        }
        super.onBindLoadingFooter(viewHolder);
    }

    public d(BaseMallMomentFragment baseMallMomentFragment) {
        super(baseMallMomentFragment, baseMallMomentFragment, baseMallMomentFragment);
        this.h.i(9999).g(8, this.t).l(8, 100000, new cf.d(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.e
            private final d b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.d(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).h(9998, new ICondition(this) { // from class: com.xunmeng.pinduoduo.social.mall.a.f

            /* renamed from: a  reason: collision with root package name */
            private final d f22287a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f22287a.c();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22287a = this;
            }
        }).e(true, this).q();
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int itemViewType;
        PDDFragment m = m();
        if (m == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Integer num = (Integer) V.next();
            if (num != null && ((itemViewType = getItemViewType(p.b(num))) == 1000002 || itemViewType == 1000003 || itemViewType == 1000007 || itemViewType == 1000009 || itemViewType == 1000008 || itemViewType == 1000004 || itemViewType == 1000005 || itemViewType == 1000011 || itemViewType == 1000012)) {
                com.xunmeng.pinduoduo.social.mall.a.h.a z = z(p.b(num));
                if (z instanceof com.xunmeng.pinduoduo.social.mall.a.h.c) {
                    arrayList.add(new com.xunmeng.pinduoduo.social.mall.entity.a.c(((com.xunmeng.pinduoduo.social.mall.a.h.c) z).g, m.getListId(), itemViewType));
                }
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        PDDFragment m = m();
        if (m == null) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof com.xunmeng.pinduoduo.social.mall.entity.a.c) {
                com.xunmeng.pinduoduo.social.mall.entity.a.c cVar = (com.xunmeng.pinduoduo.social.mall.entity.a.c) trackable;
                MallMoment mallMoment = (MallMoment) cVar.t;
                if (mallMoment != null) {
                    switch (cVar.f22307a) {
                        case 1000002:
                            EventTrackSafetyUtils.Builder a2 = com.xunmeng.pinduoduo.social.mall.c.c.a(m.getContext(), mallMoment, this.f);
                            if (!TextUtils.isEmpty(mallMoment.getIRec())) {
                                a2.append("i_rec", mallMoment.getIRec());
                            }
                            a2.pageElSn(8542288).impr().track();
                            continue;
                        case 1000003:
                            UniversalDetailConDef mainText = mallMoment.getMainText();
                            if (mainText != null && mainText.isShowExpand() && !mainText.isExpand()) {
                                com.xunmeng.pinduoduo.social.mall.c.c.a(m.getContext(), mallMoment, this.f).pageElSn(8542287).impr().track();
                            }
                            com.xunmeng.pinduoduo.social.mall.c.c.a(m.getContext(), mallMoment, this.f).pageElSn(8542273).impr().track();
                            continue;
                        case 1000004:
                            CommentInfo commentInfo = mallMoment.getCommentInfo();
                            if (commentInfo != null && commentInfo.getCommentCount() > 2) {
                                com.xunmeng.pinduoduo.social.mall.c.c.a(m.getContext(), mallMoment, this.f).pageElSn(8542279).impr().track();
                            }
                            com.xunmeng.pinduoduo.social.mall.c.c.a(m.getContext(), mallMoment, this.f).pageElSn(8542277).impr().track();
                            continue;
                        case 1000005:
                            com.xunmeng.pinduoduo.social.mall.c.c.a(m.getContext(), mallMoment, this.f).pageElSn(8542274).impr().track();
                            continue;
                        case 1000007:
                        case 1000009:
                            List<Moment.Goods> goodsList = mallMoment.getGoodsList();
                            if (l.u(goodsList) > 0) {
                                Moment.Goods goods = (Moment.Goods) l.y(goodsList, 0);
                                if (goods == null) {
                                    break;
                                } else {
                                    com.xunmeng.pinduoduo.social.mall.c.c.a(m.getContext(), mallMoment, this.f).append("goods_id", goods.getGoodsId()).pageElSn(8542271).impr().track();
                                    break;
                                }
                            } else {
                                continue;
                            }
                        case 1000008:
                            com.xunmeng.pinduoduo.social.mall.c.c.a(m.getContext(), mallMoment, this.f).pageElSn(8545458).impr().track();
                            continue;
                        case 1000011:
                            com.xunmeng.pinduoduo.social.mall.c.c.a(m.getContext(), mallMoment, this.f).pageElSn(8590634).impr().track();
                            continue;
                        case 1000012:
                            com.xunmeng.pinduoduo.social.mall.c.c.a(m.getContext(), mallMoment, this.f).pageElSn(8636596).impr().track();
                            continue;
                    }
                }
            }
        }
    }
}
