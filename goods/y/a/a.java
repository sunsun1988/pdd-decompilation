package com.xunmeng.pinduoduo.goods.y.a;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.bottom.section.BottomCarouselSpecialTitle;
import com.xunmeng.pinduoduo.goods.entity.bubble.a;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.an;
import com.xunmeng.pinduoduo.threadpool.ao;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a implements ViewSwitcher.ViewFactory {
    List<com.xunmeng.pinduoduo.goods.entity.bubble.a> elementList;
    protected View rootView;
    protected ViewSwitcher viewSwitcher;
    final float DP_200 = ScreenUtil.dip2px(200.0f);
    protected final List<TextView> canShowViews = new ArrayList();
    final PddHandler handler = HandlerBuilder.getMainHandler(ThreadBiz.Goods);
    final an playScrollRunnable = new an(this) { // from class: com.xunmeng.pinduoduo.goods.y.a.b

        /* renamed from: a  reason: collision with root package name */
        private final a f16309a;

        @Override // java.lang.Runnable
        public void run() {
            this.f16309a.playScrollTitleAction();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f16309a = this;
        }

        @Override // com.xunmeng.pinduoduo.threadpool.an
        public String getSubName() {
            return ao.a(this);
        }

        @Override // com.xunmeng.pinduoduo.threadpool.an
        public boolean isNoLog() {
            return ao.b(this);
        }
    };
    final an countDownRunnable = new an(this) { // from class: com.xunmeng.pinduoduo.goods.y.a.c

        /* renamed from: a  reason: collision with root package name */
        private final a f16310a;

        @Override // java.lang.Runnable
        public void run() {
            this.f16310a.countDownAction();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f16310a = this;
        }

        @Override // com.xunmeng.pinduoduo.threadpool.an
        public String getSubName() {
            return ao.a(this);
        }

        @Override // com.xunmeng.pinduoduo.threadpool.an
        public boolean isNoLog() {
            return ao.b(this);
        }
    };
    protected int contentGravity = 17;
    protected int delayMillis = 2500;
    int playingPosition = 0;
    boolean playingScroll = false;

    protected float getIconTotalWidth(List<a.C0663a> list) {
        float f = 0.0f;
        if (list == null) {
            return 0.0f;
        }
        for (int i = 0; i < l.u(list); i++) {
            a.C0663a c0663a = (a.C0663a) l.y(list, i);
            if (c0663a.f15796a != null) {
                f += ScreenUtil.dip2px(c0663a.f15796a.b);
            }
        }
        return f;
    }

    protected boolean canShowView(TextView textView, List<a.C0663a> list, SpannableStringBuilder spannableStringBuilder) {
        float f;
        View view = this.rootView;
        if (view != null) {
            f = view.getMeasuredWidth();
        } else {
            f = 0.0f;
        }
        if (f == 0.0f) {
            f = this.DP_200;
        }
        float measureText = textView.getPaint().measureText(spannableStringBuilder.toString()) + getIconTotalWidth(list);
        Logger.logI("GoodsDetail.CarouselSpacialTitle", "textViewWidth = " + measureText + " maxWidth = " + f, "0");
        if (measureText < f - com.xunmeng.pinduoduo.goods.utils.a.k) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void countDownAction() {
        int i;
        List<com.xunmeng.pinduoduo.goods.entity.bubble.a> list;
        int i2;
        List<TextView> list2 = this.canShowViews;
        if (list2 != null && (i = this.playingPosition) >= 0 && i < l.u(list2) && (list = this.elementList) != null && (i2 = this.playingPosition) >= 0 && i2 < l.u(list)) {
            TextView textView = (TextView) l.y(this.canShowViews, this.playingPosition);
            List<a.C0663a> list3 = null;
            List<com.xunmeng.pinduoduo.goods.entity.bubble.a> list4 = this.elementList;
            if (list4 != null) {
                list3 = ((com.xunmeng.pinduoduo.goods.entity.bubble.a) l.y(list4, this.playingPosition)).b();
            }
            l.O(textView, com.xunmeng.pinduoduo.goods.util.b.a(list3, textView, true, false));
            textView.setSingleLine();
            this.handler.postDelayed("GoodsDetail.CarouselSpacialTitle#playScrollTitleAction", this.countDownRunnable, 500L);
        }
    }

    public int getCanShowViewSize() {
        return l.u(this.canShowViews);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void initCarouselTextViews() {
        List<com.xunmeng.pinduoduo.goods.entity.bubble.a> list = this.elementList;
        if (list == null) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            List<a.C0663a> b = ((com.xunmeng.pinduoduo.goods.entity.bubble.a) V.next()).b();
            TextView textView = null;
            if (this.rootView != null) {
                textView = new TextView(this.rootView.getContext());
            }
            textView.setPadding(0, 2, 0, 0);
            textView.setIncludeFontPadding(false);
            SpannableStringBuilder a2 = com.xunmeng.pinduoduo.goods.util.b.a(b, textView, true, false);
            l.O(textView, a2);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setSingleLine();
            new FrameLayout.LayoutParams(-2, -2).gravity = 17;
            adaptForLimitWidth(textView, b, a2);
            if (canShowView(textView, b, a2)) {
                this.canShowViews.add(textView);
            }
        }
        Logger.logI("GoodsDetail.CarouselSpacialTitle", "elementList.size = " + l.u(this.elementList) + " canShowViews.size = " + l.u(this.canShowViews), "0");
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        if (this.rootView == null) {
            return null;
        }
        FrameLayout frameLayout = new FrameLayout(this.rootView.getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = this.contentGravity;
        frameLayout.setLayoutParams(layoutParams);
        return frameLayout;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void playScrollTitleAction() {
        View view;
        int i;
        if (l.u(this.canShowViews) < 2) {
            return;
        }
        int i2 = 1;
        int i3 = this.playingPosition + 1;
        this.playingPosition = i3;
        this.playingPosition = i3 % l.u(this.canShowViews);
        Logger.logI("GoodsDetail.CarouselSpacialTitle", "playScrollTitleAction playingPosition = " + this.playingPosition, "0");
        ViewSwitcher viewSwitcher = this.viewSwitcher;
        List<a.C0663a> list = null;
        if (viewSwitcher != null) {
            view = viewSwitcher.getNextView();
        } else {
            view = null;
        }
        if (view instanceof FrameLayout) {
            FrameLayout frameLayout = (FrameLayout) view;
            frameLayout.removeAllViews();
            frameLayout.addView((View) l.y(this.canShowViews, this.playingPosition));
        }
        ViewSwitcher viewSwitcher2 = this.viewSwitcher;
        if (viewSwitcher2.getDisplayedChild() != 0) {
            i2 = 0;
        }
        viewSwitcher2.setDisplayedChild(i2);
        if (this.playingScroll) {
            this.handler.postDelayed("GoodsDetail.CarouselSpacialTitle#playScrollTitleAction", this.playScrollRunnable, this.delayMillis);
        }
        this.handler.removeCallbacks(this.countDownRunnable);
        TextView textView = (TextView) l.y(this.canShowViews, this.playingPosition);
        List<com.xunmeng.pinduoduo.goods.entity.bubble.a> list2 = this.elementList;
        if (list2 != null && (i = this.playingPosition) >= 0 && i < l.u(list2) && l.u(this.elementList) == l.u(this.canShowViews)) {
            list = ((com.xunmeng.pinduoduo.goods.entity.bubble.a) l.y(this.elementList, this.playingPosition)).b();
        }
        if (canCountdownShow(textView, list) && (this instanceof BottomCarouselSpecialTitle)) {
            this.handler.post("GoodsDetail.CarouselSpacialTitle#playScrollTitleAction", this.countDownRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void restartLoop() {
        if (!this.playingScroll && l.u(this.canShowViews) > 1) {
            this.handler.postDelayed("GoodsDetail.CarouselSpacialTitle#restartLoop", this.playScrollRunnable, 2000L);
            this.playingScroll = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showFirstCarouselTitle() {
        ViewSwitcher viewSwitcher;
        if (l.u(this.canShowViews) > 0 && (viewSwitcher = this.viewSwitcher) != null) {
            View currentView = viewSwitcher.getCurrentView();
            if (currentView instanceof FrameLayout) {
                FrameLayout frameLayout = (FrameLayout) currentView;
                frameLayout.removeAllViews();
                frameLayout.addView((View) l.y(this.canShowViews, 0));
                Logger.logI("GoodsDetail.CarouselSpacialTitle", "CarouselTitle mPosition = " + this.playingPosition, "0");
            }
        }
    }

    public void stopScroll() {
        this.handler.removeCallbacks(this.countDownRunnable);
        this.handler.removeCallbacks(this.playScrollRunnable);
        this.playingScroll = false;
    }

    public a(List<com.xunmeng.pinduoduo.goods.entity.bubble.a> list) {
        this.elementList = list;
    }

    protected void adaptForLimitWidth(TextView textView, List<a.C0663a> list, SpannableStringBuilder spannableStringBuilder) {
    }

    protected boolean canCountdownShow(TextView textView, List<a.C0663a> list) {
        return false;
    }
}
