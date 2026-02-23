package com.xunmeng.pinduoduo.util.impr;

import android.content.Context;
import android.text.TextUtils;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.IEvent;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class GoodsTrackerDelegate {
    private Context context;
    private BaseFragment fragment;
    private IEvent imprAdEvent;
    private IEvent imprEvent;
    private boolean isRec;
    private a listener;
    private c trackingKeyProvider;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void e(Goods goods, Map<String, String> map);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface c {
        String getGoodsIdKey();

        String getPageElement();

        String getPageElementSN();

        String getPageSection();
    }

    public GoodsTrackerDelegate(Context context, IEvent iEvent, boolean z) {
        this(context, iEvent, (IEvent) null, z);
    }

    public GoodsTrackerDelegate(BaseFragment baseFragment, IEvent iEvent, boolean z) {
        this(baseFragment, iEvent, (IEvent) null, z);
    }

    private String getPageElementSN() {
        c cVar = this.trackingKeyProvider;
        if (cVar != null) {
            return cVar.getPageElementSN();
        }
        return com.pushsdk.a.d;
    }

    protected String getGoodsIdKey() {
        c cVar = this.trackingKeyProvider;
        if (cVar != null) {
            return cVar.getGoodsIdKey();
        }
        if (this.isRec) {
            return "rec_goods_id";
        }
        return "goods_id";
    }

    protected String getPageElement() {
        c cVar = this.trackingKeyProvider;
        if (cVar != null) {
            return cVar.getPageElement();
        }
        return "goods";
    }

    protected String getPageSection() {
        c cVar = this.trackingKeyProvider;
        if (cVar != null) {
            return cVar.getPageSection();
        }
        if (this.isRec) {
            return "rec_list";
        }
        return "goods_list";
    }

    public void track(List<Trackable> list) {
        Map<String, String> pageMap;
        if (list == null) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable != null && trackable.t != 0 && (trackable instanceof GoodsTrackable)) {
                if (!TextUtils.isEmpty(getPageElementSN())) {
                    pageMap = NewEventTrackerUtils.getPageMap(getPageElementSN());
                } else {
                    pageMap = NewEventTrackerUtils.getPageMap(getPageSection(), getPageElement());
                }
                GoodsTrackable goodsTrackable = (GoodsTrackable) trackable;
                String str = ((Goods) goodsTrackable.t).goods_id;
                String valueOf = String.valueOf(goodsTrackable.idx);
                l.I(pageMap, getGoodsIdKey(), str);
                l.I(pageMap, "idx", valueOf);
                NewEventTrackerUtils.appendTrans(pageMap, "ad", ((Goods) goodsTrackable.t).ad);
                NewEventTrackerUtils.appendTrans(pageMap, "p_rec", ((Goods) goodsTrackable.t).p_rec);
                NewEventTrackerUtils.appendTrans(pageMap, "p_search", ((Goods) goodsTrackable.t).p_search);
                if (!TextUtils.isEmpty(goodsTrackable.getTagTrackInfo())) {
                    l.I(pageMap, "tag_track_info", goodsTrackable.getTagTrackInfo());
                }
                if (goodsTrackable.getGoodsViewTrackInfo() != null) {
                    pageMap.putAll(goodsTrackable.getGoodsViewTrackInfo());
                }
                a aVar = this.listener;
                if (aVar != null) {
                    aVar.e((Goods) goodsTrackable.t, pageMap);
                }
                BaseFragment baseFragment = this.fragment;
                if (baseFragment == null) {
                    EventTrackSafetyUtils.trackEvent(this.context, this.imprEvent, pageMap);
                } else {
                    EventTrackSafetyUtils.trackEvent(baseFragment, this.imprEvent, pageMap);
                }
            }
        }
    }

    public GoodsTrackerDelegate(Context context, IEvent iEvent, IEvent iEvent2, boolean z) {
        this.context = context;
        this.imprEvent = iEvent;
        this.imprAdEvent = iEvent2;
        this.isRec = z;
        if (iEvent2 == null) {
            this.imprAdEvent = EventWrapper.toAd(iEvent);
        }
    }

    public GoodsTrackerDelegate(BaseFragment baseFragment, IEvent iEvent, IEvent iEvent2, boolean z) {
        this.fragment = baseFragment;
        this.imprEvent = iEvent;
        this.imprAdEvent = iEvent2;
        this.isRec = z;
        if (iEvent2 == null) {
            this.imprAdEvent = EventWrapper.toAd(iEvent);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class b implements a {
        @Override // com.xunmeng.pinduoduo.util.impr.GoodsTrackerDelegate.a
        public void e(Goods goods, Map<String, String> map) {
        }
    }

    public void setOnTrackingListener(a aVar) {
        this.listener = aVar;
    }

    public void setTrackingKeyProvider(c cVar) {
        this.trackingKeyProvider = cVar;
    }
}
