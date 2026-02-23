package com.xunmeng.pinduoduo.timeline.helper;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.timeline.MomentsFragment;
import com.xunmeng.pinduoduo.timeline.b.ar;
import com.xunmeng.pinduoduo.timeline.entity.TlHeaderCustomIconItem;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class k {
    private final WeakReference<BaseSocialFragment> d;
    private LinearLayout e;
    private final List<TlHeaderCustomIconItem> f = new ArrayList(0);

    private void g(View view) {
        LinearLayout linearLayout = this.e;
        if (linearLayout == null) {
            return;
        }
        linearLayout.removeAllViews();
        this.f.add(new TlHeaderCustomIconItem(1, 7980380, R.drawable.pdd_res_0x7f070450, R.drawable.pdd_res_0x7f070451));
        this.f.add(new TlHeaderCustomIconItem(2, 7980381, R.drawable.pdd_res_0x7f070452, R.drawable.pdd_res_0x7f070453));
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.f);
        while (V.hasNext()) {
            h(view, (TlHeaderCustomIconItem) V.next());
        }
    }

    private void h(final View view, final TlHeaderCustomIconItem tlHeaderCustomIconItem) {
        if (this.e != null) {
            FrameLayout frameLayout = new FrameLayout(view.getContext());
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(ScreenUtil.dip2px(44.0f), -1);
            frameLayout.setOnClickListener(new q(this, view, tlHeaderCustomIconItem) { // from class: com.xunmeng.pinduoduo.timeline.helper.l
                private final k b;
                private final View c;
                private final TlHeaderCustomIconItem d;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.c(this.c, this.d, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = view;
                    this.d = tlHeaderCustomIconItem;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view2) {
                    r.a(this, view2);
                }
            });
            PLog.logI("PxqHeaderHelper", "insertCustomIconItem:item=" + tlHeaderCustomIconItem, "0");
            final ImageView imageView = new ImageView(view.getContext());
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            imageView.setImageResource(tlHeaderCustomIconItem.normalIconRes);
            frameLayout.setOnTouchListener(new View.OnTouchListener(imageView, tlHeaderCustomIconItem) { // from class: com.xunmeng.pinduoduo.timeline.helper.m

                /* renamed from: a  reason: collision with root package name */
                private final ImageView f23398a;
                private final TlHeaderCustomIconItem b;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return k.b(this.f23398a, this.b, view2, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23398a = imageView;
                    this.b = tlHeaderCustomIconItem;
                }
            });
            frameLayout.addView(imageView, new FrameLayout.LayoutParams(ScreenUtil.dip2px(20.0f), ScreenUtil.dip2px(20.0f), 17));
            this.e.addView(frameLayout, layoutParams);
            EventTrackSafetyUtils.with(view.getContext()).pageElSn(tlHeaderCustomIconItem.pageElSn).impr().track();
        }
    }

    public k(MomentsFragment momentsFragment) {
        this.d = new WeakReference<>(momentsFragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean b(ImageView imageView, TlHeaderCustomIconItem tlHeaderCustomIconItem, View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (imageView != null) {
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    imageView.setImageResource(tlHeaderCustomIconItem.normalIconRes);
                    return false;
                }
                return false;
            }
            imageView.setImageResource(tlHeaderCustomIconItem.pressedIconRes);
            return false;
        }
        return false;
    }

    public void a(View view) {
        this.e = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090dc1);
        g(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view, TlHeaderCustomIconItem tlHeaderCustomIconItem, View view2) {
        Map<String, String> track = EventTrackSafetyUtils.with(view.getContext()).pageElSn(tlHeaderCustomIconItem.pageElSn).click().track();
        if (tlHeaderCustomIconItem.itemType == 1) {
            ar.g(view2.getContext(), com.xunmeng.pinduoduo.timeline.extension.b.b.b(), com.xunmeng.pinduoduo.timeline.extension.b.a.b(), com.aimi.android.common.auth.b.p());
        } else if (tlHeaderCustomIconItem.itemType == 2) {
            RouterService.getInstance().go(this.d.get().getContext(), com.xunmeng.pinduoduo.timeline.constant.b.i(), track);
        }
    }
}
