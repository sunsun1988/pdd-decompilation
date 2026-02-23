package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.smart_list.business.bottom_recommend.entity.PriceInfo;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.app_base_photo_browser.widgets.PhotoBrowserViewPager;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mall.comment.MallCommentBrowserItemConfig;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.mall.holder.co;
import com.xunmeng.pinduoduo.mall.holder.cp;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import uk.co.senab.photoview.d;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class aj extends com.xunmeng.pinduoduo.app_base_photo_browser.b.b {
    private int am;
    private int an;
    private BaseLoadingListAdapter.OnLoadMoreListener ao;
    private com.xunmeng.pinduoduo.mall.a.e ap;
    private ICommentTrack aq;

    private void as(int i) {
        String extraParams;
        if (this.an != 3) {
            return;
        }
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this.d).pageElSn(6712619);
        ICommentTrack iCommentTrack = this.aq;
        if (iCommentTrack == null) {
            extraParams = com.pushsdk.a.d;
        } else {
            extraParams = iCommentTrack.getExtraParams();
        }
        pageElSn.append("exps", extraParams).append("pic_idx", i).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    /* renamed from: J */
    public void m(final int i, final com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar, final PhotoBrowserItemEntity photoBrowserItemEntity) {
        if (photoBrowserItemEntity == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(bVar.itemView, 8);
            return;
        }
        boolean z = false;
        com.xunmeng.pinduoduo.aop_defensor.l.T(bVar.itemView, 0);
        bVar.bindData(photoBrowserItemEntity);
        if (this.z != null) {
            z = this.z.onAnimationIn(i, bVar, photoBrowserItemEntity, this);
        }
        if (!z && K(i, bVar, photoBrowserItemEntity)) {
            L(i, bVar, photoBrowserItemEntity);
        } else {
            M(i, bVar, photoBrowserItemEntity);
        }
        bVar.q.setOnViewTapListener(new d.f(this, i, bVar, photoBrowserItemEntity) { // from class: com.xunmeng.pinduoduo.mall.b.ak

            /* renamed from: a  reason: collision with root package name */
            private final aj f17374a;
            private final int b;
            private final com.xunmeng.pinduoduo.app_base_photo_browser.c.b c;
            private final PhotoBrowserItemEntity d;

            @Override // uk.co.senab.photoview.d.f
            public void onViewTap(View view, float f, float f2) {
                this.f17374a.al(this.b, this.c, this.d, view, f, f2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17374a = this;
                this.b = i;
                this.c = bVar;
                this.d = photoBrowserItemEntity;
            }
        });
        bVar.q.setOnPhotoTapListener(new d.InterfaceC0967d(this, i, bVar, photoBrowserItemEntity) { // from class: com.xunmeng.pinduoduo.mall.b.al

            /* renamed from: a  reason: collision with root package name */
            private final aj f17375a;
            private final int b;
            private final com.xunmeng.pinduoduo.app_base_photo_browser.c.b c;
            private final PhotoBrowserItemEntity d;

            @Override // uk.co.senab.photoview.d.InterfaceC0967d
            public void e(View view, float f, float f2) {
                this.f17375a.ak(this.b, this.c, this.d, view, f, f2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17375a = this;
                this.b = i;
                this.c = bVar;
                this.d = photoBrowserItemEntity;
            }
        });
        if (this.y != null) {
            this.y.onBindViewHolder(i, bVar, photoBrowserItemEntity, this);
        }
        if (this.ao != null) {
            int count = getCount();
            if (count < 5 || (count - 1) - i < 5) {
                PLog.logI("MallCommentBrowserAdapter", "load at " + i + " (picture " + count + ")", "0");
                this.ao.onLoadMore();
            }
        }
    }

    public HashSet<String> ai() {
        MallCommentInfoEntity.CommentEntity commentEntity;
        MallCommentInfoEntity.GoodsEntity goodsInfo;
        HashSet<String> hashSet = new HashSet<>();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.c);
        while (V.hasNext()) {
            PhotoBrowserItemEntity photoBrowserItemEntity = (PhotoBrowserItemEntity) V.next();
            if (photoBrowserItemEntity != null) {
                PhotoBrowserItemConfig itemConfig = photoBrowserItemEntity.getItemConfig();
                if ((itemConfig instanceof MallCommentBrowserItemConfig) && (commentEntity = ((MallCommentBrowserItemConfig) itemConfig).comment) != null && (goodsInfo = commentEntity.getGoodsInfo()) != null) {
                    hashSet.add(goodsInfo.getGoodsId());
                }
            }
        }
        return hashSet;
    }

    public void aj(Map<String, PriceInfo> map) {
        MallCommentInfoEntity.CommentEntity commentEntity;
        MallCommentInfoEntity.GoodsEntity goodsInfo;
        PriceInfo priceInfo;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.c);
        while (V.hasNext()) {
            PhotoBrowserItemEntity photoBrowserItemEntity = (PhotoBrowserItemEntity) V.next();
            if (photoBrowserItemEntity != null) {
                PhotoBrowserItemConfig itemConfig = photoBrowserItemEntity.getItemConfig();
                if ((itemConfig instanceof MallCommentBrowserItemConfig) && (commentEntity = ((MallCommentBrowserItemConfig) itemConfig).comment) != null && (goodsInfo = commentEntity.getGoodsInfo()) != null && map.containsKey(goodsInfo.getGoodsId()) && (priceInfo = (PriceInfo) com.xunmeng.pinduoduo.aop_defensor.l.h(map, goodsInfo.getGoodsId())) != null) {
                    goodsInfo.priceType = priceInfo.getPriceType();
                    goodsInfo.setPrice(priceInfo.getPriceInfo());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ak(int i, com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar, PhotoBrowserItemEntity photoBrowserItemEntity, View view, float f, float f2) {
        if (this.z != null) {
            this.z.onAnimationOut(i, bVar, photoBrowserItemEntity, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void al(int i, com.xunmeng.pinduoduo.app_base_photo_browser.c.b bVar, PhotoBrowserItemEntity photoBrowserItemEntity, View view, float f, float f2) {
        if (this.z != null) {
            this.z.onAnimationOut(i, bVar, photoBrowserItemEntity, this);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    public int q(int i) {
        PhotoBrowserItemEntity photoBrowserItemEntity = (PhotoBrowserItemEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i);
        if (photoBrowserItemEntity == null) {
            return -1;
        }
        if (photoBrowserItemEntity.isVideoValid() && com.xunmeng.pinduoduo.mall.c.i.a()) {
            return 0;
        }
        return 1;
    }

    public aj(Context context, PhotoBrowserViewPager photoBrowserViewPager, PhotoBrowserConfig photoBrowserConfig, ICommentTrack iCommentTrack, com.xunmeng.pinduoduo.mall.a.e eVar, int i) {
        super(context, photoBrowserViewPager, photoBrowserConfig);
        this.an = i;
        this.ap = eVar;
        this.aq = iCommentTrack;
        t(photoBrowserConfig.getDefaultDataIndex());
        ar(photoBrowserConfig.getDefaultDataIndex());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.b.b, com.xunmeng.pinduoduo.app_base_photo_browser.b.a
    /* renamed from: I */
    public com.xunmeng.pinduoduo.app_base_photo_browser.c.b l(int i, LayoutInflater layoutInflater, ViewGroup viewGroup, PhotoBrowserItemEntity photoBrowserItemEntity) {
        boolean z;
        if (q(i) == 0) {
            if (this.am == i) {
                this.am = -1;
                z = true;
            } else {
                z = false;
            }
            Context context = this.d;
            return cp.d(layoutInflater, context, viewGroup, photoBrowserItemEntity, "tag_view_" + i, this.z, this, z, this.ap, this.aq);
        }
        as(i);
        return co.b(layoutInflater, viewGroup, Q(i, photoBrowserItemEntity), this.ap);
    }

    public com.xunmeng.pinduoduo.app_base_photo_browser.c.b ah(int i) {
        if (getCount() == 0) {
            return null;
        }
        return (com.xunmeng.pinduoduo.app_base_photo_browser.c.b) this.f6954a.get(i);
    }

    private void ar(int i) {
        this.am = i;
    }

    public void ag(BaseLoadingListAdapter.OnLoadMoreListener onLoadMoreListener) {
        this.ao = onLoadMoreListener;
    }
}
