package com.xunmeng.pinduoduo.app_default_home;

import android.content.Context;
import android.graphics.Matrix;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_default_home.banner.ActivityBannerInfo;
import com.xunmeng.pinduoduo.app_default_home.banner.BannerViewFlipper;
import com.xunmeng.pinduoduo.app_default_home.banner.SquareImageView;
import com.xunmeng.pinduoduo.app_default_home.header.AbsHeaderViewHolder;
import com.xunmeng.pinduoduo.app_default_home.util.k;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.log.LogUtils;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ak;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class EventBannerHolder extends AbsHeaderViewHolder {
    private final int MSG_SHOW_NEXT;
    private ActivityBannerInfo bannerInfo;
    public ImageView bannerView;
    private PDDFragment fragment;
    public BannerViewFlipper imageFlipper;
    private boolean isNewCustomerBannerShowing;
    private boolean isVisible;
    private ImageView leftImageView;
    private TextView leftTextView;
    private int mBannerStyle;
    private int mBannerType;
    private float mDownX;
    private float mDownY;
    private int mTouchSlop;
    private View.OnLayoutChangeListener onBannerLayoutChangedListener;
    private BannerViewFlipper.a onGoodsInfoViewChangedListener;
    private View.OnAttachStateChangeListener onImageFlipperAttachStateChangeListener;
    private PddHandler pddHandler;
    private int retryCnt;
    private ImageView rightImageView;
    private TextView rightTextView;
    private boolean showBanner;
    private boolean tracked;
    private List<String> trackedGoodsInfo;
    private ViewGroup verticalList;

    private void bindGoodsImage(final ActivityBannerInfo.BannerGoodsDetail bannerGoodsDetail, ImageView imageView) {
        imageView.setAdjustViewBounds(true);
        GlideUtils.with(this.fragment).load(bannerGoodsDetail.image_url).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.5
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                PLog.logE("PddHome.EventBannerHolder", "bindGoodsImage failed:" + obj, "0");
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                return false;
            }
        }).build().into(imageView);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Map<String, String> track;
                if (EventBannerHolder.this.mBannerStyle == 2) {
                    Map<String, String> expTrackMap = EventBannerHolder.this.bannerInfo.getExpTrackMap();
                    EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(EventBannerHolder.this.fragment).pageElSn(706527).appendTrans("p_rec", bannerGoodsDetail.p_rec).append("channel", EventBannerHolder.this.bannerInfo.channel).append("content_id", EventBannerHolder.this.bannerInfo.id);
                    k.b(append, expTrackMap);
                    track = append.click().track();
                    k.c(track, expTrackMap);
                } else {
                    track = EventTrackSafetyUtils.with(EventBannerHolder.this.fragment).pageElSn(32827).append("rec_goods_id", bannerGoodsDetail.goods_id).append("channel", EventBannerHolder.this.bannerInfo.channel).appendTrans("p_rec", bannerGoodsDetail.p_rec).append("content_id", EventBannerHolder.this.bannerInfo.id).click().track();
                }
                String str = EventBannerHolder.this.bannerInfo.link_url;
                if (TextUtils.isEmpty(str)) {
                    PLog.logE("PddHome.EventBannerHolder", "onClickGoodsImage url=" + str, "0");
                    return;
                }
                if (EventBannerHolder.this.bannerInfo.hasGoodsInfo()) {
                    String listToken = EventBannerHolder.this.bannerInfo.getListToken();
                    if (!TextUtils.isEmpty(listToken)) {
                        if (str.contains("?")) {
                            str = str + "&list_token=" + listToken;
                        } else {
                            str = str + "?list_token=" + listToken;
                        }
                    }
                }
                PLog.logI("PddHome.EventBannerHolder", "onClickGoodsImage " + str, "0");
                if (track != null) {
                    l.I(track, "refer_content_id", EventBannerHolder.this.bannerInfo.id);
                }
                com.xunmeng.pinduoduo.router.e.a(EventBannerHolder.this.fragment.getActivity(), com.xunmeng.pinduoduo.router.e.C(str), track);
            }
        });
    }

    private void clearOldStatus() {
        setTracked(false);
        this.trackedGoodsInfo.clear();
    }

    static /* synthetic */ int access$1412(EventBannerHolder eventBannerHolder, int i) {
        int i2 = eventBannerHolder.retryCnt + i;
        eventBannerHolder.retryCnt = i2;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adaptSideElementSize(int i, ActivityBannerInfo.ActivityBannerAttribute activityBannerAttribute) {
        int i2 = activityBannerAttribute.width;
        if (i2 == 0) {
            PLog.logE("PddHome.EventBannerHolder", "config_width=" + i2, "0");
            return;
        }
        float f = (i * 1.0f) / i2;
        adaptSideViewSize(f, activityBannerAttribute.left_entrance, this.leftImageView);
        adaptSideViewSize(f, activityBannerAttribute.right_entrance, this.rightImageView);
        adaptSideTitleViewSize(f, activityBannerAttribute.left_entrance, this.leftTextView);
        adaptSideTitleViewSize(f, activityBannerAttribute.right_entrance, this.rightTextView);
    }

    private void adaptSideTitleViewSize(float f, ActivityBannerInfo.SideElementInfo sideElementInfo, TextView textView) {
        if (sideElementInfo != null && !TextUtils.isEmpty(sideElementInfo.title)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000720L", "0");
            textView.setTextSize(0, sideElementInfo.title_size * f);
            double b = (sideElementInfo.title_padding_left * f) - (ak.b(textView, sideElementInfo.title) / 2.0f);
            Double.isNaN(b);
            int i = (int) (b + 0.5d);
            double d = sideElementInfo.title_padding_top * f;
            Double.isNaN(d);
            int i2 = (int) (d + 0.5d);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
            if (i == marginLayoutParams.leftMargin && i2 == marginLayoutParams.topMargin) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000721i", "0");
                return;
            }
            marginLayoutParams.topMargin = i2;
            marginLayoutParams.leftMargin = i;
            textView.setLayoutParams(marginLayoutParams);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000720K", "0");
    }

    private void adaptSideViewSize(float f, ActivityBannerInfo.SideElementInfo sideElementInfo, final View view) {
        if (sideElementInfo == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000721j", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000721k", "0");
        double d = sideElementInfo.padding_left * f;
        Double.isNaN(d);
        int i = (int) (d + 0.5d);
        double d2 = sideElementInfo.padding_top * f;
        Double.isNaN(d2);
        int i2 = (int) (d2 + 0.5d);
        int i3 = (int) (sideElementInfo.width * f);
        int i4 = (int) (sideElementInfo.height * f);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (i3 == marginLayoutParams.width && i4 == marginLayoutParams.height && i2 == marginLayoutParams.topMargin && i == marginLayoutParams.leftMargin) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000721l", "0");
            return;
        }
        PLog.logI("PddHome.EventBannerHolder", "adaptSideViewSize topMargin=" + i2 + " leftMargin=" + i + " width=" + i3 + " height=" + i4, "0");
        marginLayoutParams.topMargin = i2;
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.width = i3;
        marginLayoutParams.height = i4;
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "EventBannerHolder#requestLayout", new Runnable() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.9
            @Override // java.lang.Runnable
            public void run() {
                view.requestLayout();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adaptViewFlipperSize(int i, ActivityBannerInfo.ActivityBannerAttribute activityBannerAttribute) {
        int i2 = activityBannerAttribute.width;
        if (i2 == 0) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000721n", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000721o", "0");
        float f = (i * 1.0f) / i2;
        double d = activityBannerAttribute.padding_left * f;
        Double.isNaN(d);
        int i3 = (int) (d + 0.5d);
        double d2 = activityBannerAttribute.padding_top * f;
        Double.isNaN(d2);
        int i4 = (int) (d2 + 0.5d);
        int i5 = (int) (activityBannerAttribute.inner_img_width * f);
        int i6 = (int) (activityBannerAttribute.inner_img_height * f);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.imageFlipper.getLayoutParams();
        if (i5 == marginLayoutParams.width && i6 == marginLayoutParams.height && i4 == marginLayoutParams.topMargin && i3 == marginLayoutParams.leftMargin) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000721p", "0");
            return;
        }
        PLog.logI("PddHome.EventBannerHolder", "adaptViewFlipperSize topMargin=" + i4 + " leftMargin=" + i3 + " width=" + i5 + " height=" + i6, "0");
        marginLayoutParams.topMargin = i4;
        marginLayoutParams.leftMargin = i3;
        marginLayoutParams.width = i5;
        marginLayoutParams.height = i6;
        ThreadPool.getInstance().uiTask(ThreadBiz.Home, "EventBannerHolder#adaptViewFlipperSizeRunnable", new Runnable() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.10
            @Override // java.lang.Runnable
            public void run() {
                EventBannerHolder.this.imageFlipper.requestLayout();
                EventBannerHolder.this.imageFlipper.setDisplayedChild(0);
                if (EventBannerHolder.this.isBannerVisibleToUser()) {
                    EventBannerHolder.this.imprGoodsInfo(0);
                    EventBannerHolder.this.scheduleNext();
                }
            }
        });
    }

    private void bindSideElement(ActivityBannerInfo.SideElementInfo sideElementInfo, ImageView imageView, TextView textView, boolean z) {
        int i;
        if (sideElementInfo != null && !TextUtils.isEmpty(sideElementInfo.image_url)) {
            l.U(imageView, 0);
            GlideUtils.with(this.fragment).load(sideElementInfo.image_url).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.7
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                    PLog.logE("PddHome.EventBannerHolder", "bindSideElement image load failed:" + obj, "0");
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                    return false;
                }
            }).build().into(imageView);
            EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(this.fragment);
            if (z) {
                i = 706525;
            } else {
                i = 706526;
            }
            EventTrackSafetyUtils.Builder append = with.pageElSn(i).append("channel", this.bannerInfo.channel).append("content_id", this.bannerInfo.id);
            k.b(append, this.bannerInfo.getExpTrackMap());
            append.impr().track();
        } else {
            PLog.logE("PddHome.EventBannerHolder", "elementInfo=" + sideElementInfo, "0");
            l.U(imageView, 8);
        }
        if (sideElementInfo != null && !TextUtils.isEmpty(sideElementInfo.title)) {
            textView.setTextColor(r.b(sideElementInfo.title_color, 0));
            l.O(textView, sideElementInfo.title);
            textView.setVisibility(0);
            return;
        }
        PLog.logE("PddHome.EventBannerHolder", "bindSideElement titleView with illegal data: " + sideElementInfo, "0");
        textView.setVisibility(8);
    }

    private void bindSideElement(ActivityBannerInfo activityBannerInfo) {
        if (this.mBannerType != 0) {
            return;
        }
        bindSideElement(activityBannerInfo.getLeftElement(), this.leftImageView, this.leftTextView, true);
        bindSideElement(activityBannerInfo.getRightElement(), this.rightImageView, this.rightTextView, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, String> getNewCustomerStatMap() {
        ActivityBannerInfo activityBannerInfo = this.bannerInfo;
        if (activityBannerInfo != null && activityBannerInfo.stat_track != null && this.bannerInfo.stat_track.isJsonObject()) {
            try {
                return com.xunmeng.pinduoduo.app_default_home.util.i.f(new JSONObject(this.bannerInfo.stat_track.toString()));
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                return null;
            }
        }
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "page_el_sn", "12215");
        return hashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasGoodsToScroll() {
        ActivityBannerInfo activityBannerInfo = this.bannerInfo;
        if (activityBannerInfo == null || activityBannerInfo.getGoodsList() == null) {
            return false;
        }
        int u = l.u(this.bannerInfo.getGoodsList());
        int i = this.mBannerStyle;
        if (i == 1) {
            if (u <= 1) {
                return false;
            }
            return true;
        } else if (i != 2 || u < 4) {
            return false;
        } else {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasImageFlipper() {
        ActivityBannerInfo activityBannerInfo;
        if (this.showBanner && (activityBannerInfo = this.bannerInfo) != null && activityBannerInfo.hasGoodsInfo()) {
            return true;
        }
        return false;
    }

    private void imprGoods(ActivityBannerInfo.BannerGoodsDetail bannerGoodsDetail) {
        String str = bannerGoodsDetail.goods_id;
        if (this.trackedGoodsInfo.contains(str)) {
            return;
        }
        if (this.mBannerStyle == 1) {
            EventTrackSafetyUtils.with(this.fragment).pageElSn(32827).append("rec_goods_id", str).append("channel", this.bannerInfo.channel).appendTrans("p_rec", bannerGoodsDetail.p_rec).append("content_id", this.bannerInfo.id).impr().track();
        } else {
            EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(this.fragment).pageElSn(706527).appendTrans("p_rec", bannerGoodsDetail.p_rec).append("channel", this.bannerInfo.channel).append("content_id", this.bannerInfo.id);
            k.b(append, this.bannerInfo.getExpTrackMap());
            append.impr().track();
        }
        this.trackedGoodsInfo.add(str);
        PLog.logI("PddHome.EventBannerHolder", "impr on banner goods goods_id=" + str, "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isBannerVisibleToUser() {
        if (this.itemView.getHeight() == 0 || this.bannerView.getDrawable() == null || this.itemView.getParent() == null) {
            return false;
        }
        int top = this.itemView.getTop();
        for (ViewParent parent = this.itemView.getParent(); parent != this.verticalList; parent = parent.getParent()) {
            if (!(parent instanceof ViewGroup)) {
                return false;
            }
            top += ((ViewGroup) parent).getTop();
        }
        int height = this.itemView.getHeight() + top;
        if (top - this.verticalList.getScrollY() < 0 || height - this.verticalList.getScrollY() > this.verticalList.getHeight()) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadImageUrl(final ActivityBannerInfo activityBannerInfo) {
        if (!this.fragment.isAdded() || !isContextValid(this.fragment.getActivity())) {
            return;
        }
        if (this.bannerView == null) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u000721Z", "0");
            return;
        }
        final String str = activityBannerInfo.img_url;
        final String str2 = activityBannerInfo.link_url;
        if (TextUtils.isEmpty(str)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007220", "0");
            return;
        }
        if (this.itemView.getVisibility() == 8) {
            showView();
        }
        PLog.logI("PddHome.EventBannerHolder", "loadImageUrl url=" + activityBannerInfo.img_url, "0");
        ActivityBannerInfo.ActivityBannerAttribute activityBannerAttribute = this.bannerInfo.attribute;
        if (activityBannerAttribute != null && activityBannerAttribute.width > 0 && activityBannerAttribute.height > 0) {
            float displayWidth = (ScreenUtil.getDisplayWidth(this.fragment.getActivity()) * 1.0f) / activityBannerAttribute.width;
            Matrix matrix = new Matrix();
            matrix.setScale(displayWidth, displayWidth);
            this.bannerView.setImageMatrix(matrix);
            this.bannerView.getLayoutParams().height = (int) (((ScreenUtil.getDisplayWidth(this.fragment.getActivity()) * 1.0f) * activityBannerAttribute.height) / activityBannerAttribute.width);
            this.bannerView.requestLayout();
        } else {
            this.bannerView.getLayoutParams().height = -2;
            this.bannerView.setAdjustViewBounds(true);
            this.bannerView.requestLayout();
        }
        ImageView imageView = this.bannerView;
        if (!TextUtils.equals(str, (CharSequence) imageView.getTag(imageView.getId()))) {
            GlideUtils.with(this.fragment.getActivity()).load(str).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.3
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    PLog.d("PddHome.EventBannerHolder", exc);
                    if (EventBannerHolder.this.retryCnt > 2) {
                        return false;
                    }
                    EventBannerHolder.this.pddHandler.postDelayed("EventBannerHolder#onException", new Runnable() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            EventBannerHolder.this.loadImageUrl(activityBannerInfo);
                        }
                    }, 1000L);
                    EventBannerHolder.access$1412(EventBannerHolder.this, 1);
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    PLog.logI("PddHome.EventBannerHolder", "banner load success url=" + obj2, "0");
                    EventBannerHolder.this.bannerView.setTag(EventBannerHolder.this.bannerView.getId(), str);
                    ThreadPool.getInstance().uiTaskDelay(ThreadBiz.Home, "EventBannerHolder#ResourceReadyRunnable", new Runnable() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.3.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (!x.c(EventBannerHolder.this.fragment)) {
                                return;
                            }
                            if (EventBannerHolder.this.isBannerVisibleToUser()) {
                                EventBannerHolder.this.setVisible(true);
                            }
                            EventBannerHolder.this.imprBanner();
                            EventBannerHolder.this.scheduleNext();
                        }
                    }, 500L);
                    return false;
                }
            }).diskCacheStrategy(DiskCacheStrategy.SOURCE).build().into(this.bannerView);
        }
        initImageFlipper(activityBannerInfo);
        bindSideElement(activityBannerInfo);
        this.bannerView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                JsonElement jsonElement;
                String str3 = str2;
                if (!TextUtils.isEmpty(str3)) {
                    HashMap hashMap = new HashMap();
                    if (EventBannerHolder.this.bannerInfo.hasGoodsInfo()) {
                        String listToken = EventBannerHolder.this.bannerInfo.getListToken();
                        if (!TextUtils.isEmpty(listToken)) {
                            if (str3.contains("?")) {
                                str3 = str3 + "&list_token=" + listToken;
                            } else {
                                str3 = str3 + "?list_token=" + listToken;
                            }
                        }
                        List<ActivityBannerInfo.BannerGoodsDetail> goodsList = EventBannerHolder.this.bannerInfo.getGoodsList();
                        if (goodsList != null && l.u(goodsList) > 0 && (jsonElement = ((ActivityBannerInfo.BannerGoodsDetail) l.y(goodsList, 0)).p_rec) != null) {
                            l.I(hashMap, "p_rec", jsonElement.toString());
                        }
                    }
                    if (EventBannerHolder.this.mBannerType != 0) {
                        HashMap newCustomerStatMap = EventBannerHolder.this.getNewCustomerStatMap();
                        if (newCustomerStatMap != null) {
                            hashMap.putAll(newCustomerStatMap);
                            EventTrackSafetyUtils.trackEvent(EventBannerHolder.this.fragment, EventStat.Event.GENERAL_CLICK, hashMap);
                        }
                    } else {
                        l.I(hashMap, "page_el_sn", "99679");
                        l.I(hashMap, "page_section", "campaign_banner");
                        l.I(hashMap, "channel", EventBannerHolder.this.bannerInfo.channel + com.pushsdk.a.d);
                        l.I(hashMap, "content_id", EventBannerHolder.this.bannerInfo.id);
                        Map<String, String> expTrackMap = EventBannerHolder.this.bannerInfo.getExpTrackMap();
                        if (expTrackMap != null) {
                            hashMap.putAll(expTrackMap);
                        }
                        EventTrackSafetyUtils.trackEvent(EventBannerHolder.this.fragment, EventStat.Event.PROMOTION_BANNER_CLICK, hashMap);
                        l.I(hashMap, "refer_content_id", EventBannerHolder.this.bannerInfo.id);
                        k.c(hashMap, expTrackMap);
                    }
                    com.xunmeng.pinduoduo.router.e.a(view.getContext(), com.xunmeng.pinduoduo.router.e.C(str3), hashMap);
                    LogUtils.d("PddHome.EventBannerHolder", "forward to " + str3);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scheduleNext() {
        if (this.isNewCustomerBannerShowing || !hasImageFlipper() || !hasGoodsToScroll() || !isBannerVisibleToUser()) {
            return;
        }
        if (this.pddHandler.hasMessages(0)) {
            this.pddHandler.removeMessages(0);
        }
        this.pddHandler.sendEmptyMessageDelayed("EventBannerHolder#showNext", 0, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void unScheduleNext() {
        if (this.pddHandler.hasMessages(0)) {
            this.pddHandler.removeMessages(0);
        }
    }

    public void setActivityBanner(ActivityBannerInfo activityBannerInfo, boolean z) {
        if (activityBannerInfo == null) {
            hideBanner();
        } else if (!activityBannerInfo.isActivityTime()) {
            hideBanner();
        } else if (TextUtils.isEmpty(activityBannerInfo.img_url)) {
            hideBanner();
        } else if (activityBannerInfo.attribute == null) {
            hideBanner();
        } else {
            ActivityBannerInfo.ActivityBannerAttribute activityBannerAttribute = activityBannerInfo.attribute;
            boolean z2 = true;
            if (activityBannerAttribute.position != 1) {
                z2 = false;
            }
            int i = activityBannerAttribute.margin;
            if (!z2 && i > 0) {
                ((ViewGroup.MarginLayoutParams) this.itemView.getLayoutParams()).topMargin = ScreenUtil.dip2px(i);
            } else {
                ((ViewGroup.MarginLayoutParams) this.itemView.getLayoutParams()).topMargin = 0;
            }
            setNewCustomerBannerShowing(z);
            setConfig(activityBannerInfo);
        }
    }

    public void setConfig(ActivityBannerInfo activityBannerInfo) {
        if (activityBannerInfo.goods_info != null) {
            CollectionUtils.removeNull(activityBannerInfo.goods_info.goods);
        }
        if (this.bannerInfo != null && !TextUtils.equals(activityBannerInfo.id, this.bannerInfo.id)) {
            clearOldStatus();
        }
        this.retryCnt = 0;
        this.bannerInfo = activityBannerInfo;
        this.mBannerStyle = activityBannerInfo.getBannerStyle();
        PLog.logI("PddHome.EventBannerHolder", "banner style =" + this.mBannerStyle, "0");
        this.showBanner = true;
        loadImageUrl(activityBannerInfo);
    }

    public void setNewCustomerBannerShowing(boolean z) {
        if (z) {
            this.pddHandler.removeMessages(0);
        }
        this.isNewCustomerBannerShowing = z;
    }

    public EventBannerHolder(View view, final PDDFragment pDDFragment, ViewGroup viewGroup, int i) {
        super(view);
        this.MSG_SHOW_NEXT = 0;
        this.tracked = false;
        this.retryCnt = 0;
        this.showBanner = false;
        this.mBannerType = 0;
        this.isNewCustomerBannerShowing = false;
        this.pddHandler = ThreadPool.getInstance().newMainHandler(ThreadBiz.Home, new PddHandler.b() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.1
            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
            public void handleMessage(Message message) {
                if (message.what != 0 || !EventBannerHolder.this.hasImageFlipper()) {
                    return;
                }
                EventBannerHolder.this.imageFlipper.showNext();
                if (EventBannerHolder.this.pddHandler.hasMessages(0)) {
                    EventBannerHolder.this.pddHandler.removeMessages(0);
                }
                if (EventBannerHolder.this.hasGoodsToScroll()) {
                    EventBannerHolder.this.pddHandler.sendEmptyMessageDelayed("EventBannerHolder#showNext", 0, 2500L);
                }
            }
        });
        this.trackedGoodsInfo = new ArrayList();
        this.onBannerLayoutChangedListener = new View.OnLayoutChangeListener() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.8
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                if (EventBannerHolder.this.bannerInfo != null && EventBannerHolder.this.bannerInfo.attribute != null) {
                    int i10 = i5 - i3;
                    if (i10 == 0) {
                        PLog.logI("PddHome.EventBannerHolder", "height=" + i10, "0");
                        return;
                    }
                    PLog.logI("PddHome.EventBannerHolder", "onLayoutChange old_height=" + (i9 - i7) + " height=" + i10, "0");
                    ActivityBannerInfo.ActivityBannerAttribute activityBannerAttribute = EventBannerHolder.this.bannerInfo.attribute;
                    if (EventBannerHolder.this.hasImageFlipper()) {
                        EventBannerHolder.this.adaptViewFlipperSize(i4 - i2, activityBannerAttribute);
                    }
                    if (EventBannerHolder.this.mBannerStyle == 2) {
                        EventBannerHolder.this.adaptSideElementSize(i4 - i2, activityBannerAttribute);
                    }
                }
            }
        };
        this.onImageFlipperAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.11
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
                EventBannerHolder.this.scheduleNext();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
                EventBannerHolder.this.unScheduleNext();
            }
        };
        this.onGoodsInfoViewChangedListener = new BannerViewFlipper.a() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.12
            @Override // com.xunmeng.pinduoduo.app_default_home.banner.BannerViewFlipper.a
            public void b(int i2) {
                if (!EventBannerHolder.this.isBannerVisibleToUser()) {
                    return;
                }
                EventBannerHolder.this.imprGoodsInfo(i2);
            }
        };
        view.setTag(R.id.pdd_res_0x7f091126, "32827");
        this.fragment = pDDFragment;
        this.verticalList = viewGroup;
        this.mBannerType = i;
        this.bannerView = (ImageView) view.findViewById(R.id.image);
        this.leftImageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090214);
        this.rightImageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090216);
        this.leftTextView = (TextView) view.findViewById(R.id.pdd_res_0x7f090215);
        this.rightTextView = (TextView) view.findViewById(R.id.pdd_res_0x7f090217);
        BannerViewFlipper bannerViewFlipper = (BannerViewFlipper) view.findViewById(R.id.pdd_res_0x7f090213);
        this.imageFlipper = bannerViewFlipper;
        bannerViewFlipper.setOnViewChangedListener(this.onGoodsInfoViewChangedListener);
        this.imageFlipper.addOnAttachStateChangeListener(this.onImageFlipperAttachStateChangeListener);
        this.bannerView.addOnLayoutChangeListener(this.onBannerLayoutChangedListener);
        this.mTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.bannerView.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.app_default_home.EventBannerHolder.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1 || action == 2 || action == 3) {
                        float x = motionEvent.getX();
                        float y = motionEvent.getY();
                        if (Math.abs(x - EventBannerHolder.this.mDownX) > EventBannerHolder.this.mTouchSlop * 2 || Math.abs(y - EventBannerHolder.this.mDownY) > EventBannerHolder.this.mTouchSlop * 2) {
                            EventBannerHolder.this.bannerView.setPressed(false);
                            return true;
                        }
                    }
                } else {
                    EventBannerHolder.this.mDownX = motionEvent.getX();
                    EventBannerHolder.this.mDownY = motionEvent.getY();
                }
                return false;
            }
        });
        View.OnClickListener onClickListener = new View.OnClickListener(this, pDDFragment) { // from class: com.xunmeng.pinduoduo.app_default_home.a

            /* renamed from: a  reason: collision with root package name */
            private final EventBannerHolder f7093a;
            private final PDDFragment b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f7093a.lambda$new$0$EventBannerHolder(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7093a = this;
                this.b = pDDFragment;
            }
        };
        this.leftImageView.setTag(R.id.pdd_res_0x7f090214, true);
        this.leftImageView.setOnClickListener(onClickListener);
        this.leftTextView.setTag(R.id.pdd_res_0x7f090214, true);
        this.leftTextView.setOnClickListener(onClickListener);
        this.rightImageView.setTag(R.id.pdd_res_0x7f090214, false);
        this.rightImageView.setOnClickListener(onClickListener);
        this.rightTextView.setTag(R.id.pdd_res_0x7f090214, false);
        this.rightTextView.setOnClickListener(onClickListener);
    }

    public static EventBannerHolder create(LayoutInflater layoutInflater, ViewGroup viewGroup, PDDFragment pDDFragment, int i) {
        return new EventBannerHolder(layoutInflater.inflate(R.layout.pdd_res_0x7f0c07f4, viewGroup, false), pDDFragment, viewGroup, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void imprGoodsInfo(int i) {
        int i2;
        int i3;
        if (!hasImageFlipper() || this.mBannerType != 0) {
            return;
        }
        List<ActivityBannerInfo.BannerGoodsDetail> goodsList = this.bannerInfo.getGoodsList();
        int i4 = this.mBannerStyle;
        if (i4 == 1) {
            if (i >= 0 && i < l.u(goodsList)) {
                imprGoods((ActivityBannerInfo.BannerGoodsDetail) l.y(goodsList, i));
            }
        } else if (i4 == 2 && i >= 0 && (i3 = (i2 = i * 2) + 1) < l.u(goodsList)) {
            imprGoods((ActivityBannerInfo.BannerGoodsDetail) l.y(goodsList, i2));
            imprGoods((ActivityBannerInfo.BannerGoodsDetail) l.y(goodsList, i3));
        }
    }

    private void initImageFlipper(ActivityBannerInfo activityBannerInfo) {
        if (!hasImageFlipper()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000722v", "0");
            BannerViewFlipper bannerViewFlipper = this.imageFlipper;
            bannerViewFlipper.setTag(bannerViewFlipper.getId(), "0");
            this.imageFlipper.setVisibility(8);
            return;
        }
        List<ActivityBannerInfo.BannerGoodsDetail> goodsList = activityBannerInfo.getGoodsList();
        if (goodsList == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000722w", "0");
            return;
        }
        BannerViewFlipper bannerViewFlipper2 = this.imageFlipper;
        String flipperTag = activityBannerInfo.getFlipperTag();
        if (TextUtils.equals((String) bannerViewFlipper2.getTag(bannerViewFlipper2.getId()), flipperTag)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000722y", "0");
            return;
        }
        BannerViewFlipper bannerViewFlipper3 = this.imageFlipper;
        bannerViewFlipper3.setTag(bannerViewFlipper3.getId(), flipperTag);
        int i = 0;
        if (this.imageFlipper.getVisibility() == 8) {
            this.imageFlipper.setVisibility(0);
        }
        this.imageFlipper.removeAllViews();
        Context context = this.itemView.getContext();
        int i2 = this.mBannerStyle;
        if (i2 == 1) {
            this.imageFlipper.setInAnimation(context, R.anim.pdd_res_0x7f01000d);
            this.imageFlipper.setOutAnimation(context, R.anim.pdd_res_0x7f01000e);
            int u = l.u(goodsList);
            while (i < u) {
                ImageView imageView = new ImageView(this.itemView.getContext());
                this.imageFlipper.addView(imageView, new ViewGroup.LayoutParams(-1, -1));
                bindGoodsImage((ActivityBannerInfo.BannerGoodsDetail) l.y(goodsList, i), imageView);
                i++;
            }
        } else if (i2 == 2) {
            this.imageFlipper.setInAnimation(context, R.anim.pdd_res_0x7f01000c);
            this.imageFlipper.setOutAnimation(context, R.anim.pdd_res_0x7f01000f);
            int u2 = l.u(goodsList);
            if (u2 < 2) {
                PLog.logE("PddHome.EventBannerHolder", "goods image size invalid:" + u2, "0");
                return;
            }
            int i3 = u2 / 2;
            PLog.logI("PddHome.EventBannerHolder", "flipper view_size=" + i3, "0");
            while (i < i3) {
                FrameLayout frameLayout = new FrameLayout(context);
                int i4 = i * 2;
                SquareImageView squareImageView = new SquareImageView(context);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
                layoutParams.gravity = 19;
                frameLayout.addView(squareImageView, layoutParams);
                bindGoodsImage((ActivityBannerInfo.BannerGoodsDetail) l.y(goodsList, i4), squareImageView);
                SquareImageView squareImageView2 = new SquareImageView(context);
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
                layoutParams2.gravity = 21;
                frameLayout.addView(squareImageView2, layoutParams2);
                bindGoodsImage((ActivityBannerInfo.BannerGoodsDetail) l.y(goodsList, i4 + 1), squareImageView2);
                ViewGroup.LayoutParams layoutParams3 = new ViewGroup.LayoutParams(-1, -1);
                PLog.logI(com.pushsdk.a.d, "\u0005\u0007234", "0");
                this.imageFlipper.addView(frameLayout, layoutParams3);
                i++;
            }
        }
    }

    private boolean isContextValid(Context context) {
        return x.a(context);
    }

    public void hideBanner() {
        hideView();
        unScheduleNext();
        this.showBanner = false;
    }

    public void imprBanner() {
        if (isVisible() && !isTracked()) {
            int i = this.mBannerType;
            if (i == 0) {
                PLog.logD(com.pushsdk.a.d, "\u0005\u000721W", "0");
                EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(this.fragment).pageElSn(99679).append("channel", this.bannerInfo.channel).append("content_id", this.bannerInfo.id);
                k.b(append, this.bannerInfo.getExpTrackMap());
                append.impr().track();
            } else if (i == 1) {
                PLog.logD(com.pushsdk.a.d, "\u0005\u000721X", "0");
                HashMap<String, String> newCustomerStatMap = getNewCustomerStatMap();
                if (newCustomerStatMap != null) {
                    EventTrackSafetyUtils.trackEvent(this.fragment, EventStat.Event.GENERAL_IMPR, newCustomerStatMap);
                }
            }
            setTracked(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$new$0$EventBannerHolder(PDDFragment pDDFragment, View view) {
        boolean z;
        ActivityBannerInfo.SideElementInfo rightElement;
        int i;
        if (view.getTag(view.getId()) instanceof Boolean) {
            z = p.g((Boolean) view.getTag(view.getId()));
        } else {
            z = false;
        }
        if (z) {
            rightElement = this.bannerInfo.getLeftElement();
        } else {
            rightElement = this.bannerInfo.getRightElement();
        }
        if (rightElement == null) {
            return;
        }
        String str = rightElement.link_url;
        if (TextUtils.isEmpty(str)) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u0007236", "0");
            return;
        }
        PLog.logI("PddHome.EventBannerHolder", "onClickSideElement " + str, "0");
        Map<String, String> expTrackMap = this.bannerInfo.getExpTrackMap();
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(pDDFragment);
        if (z) {
            i = 706525;
        } else {
            i = 706526;
        }
        EventTrackSafetyUtils.Builder append = with.pageElSn(i).append("channel", this.bannerInfo.channel).append("content_id", this.bannerInfo.id);
        k.b(append, expTrackMap);
        Map<String, String> track = append.click().track();
        l.I(track, "refer_content_id", this.bannerInfo.id);
        k.c(track, expTrackMap);
        com.xunmeng.pinduoduo.router.e.a(pDDFragment.getActivity(), com.xunmeng.pinduoduo.router.e.C(str), track);
    }

    public void onPageBecomeVisible(boolean z) {
        if (!hasImageFlipper()) {
            return;
        }
        if (z) {
            scheduleNext();
        } else {
            unScheduleNext();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.header.AbsHeaderViewHolder
    public void onPageVisibilityChange(boolean z) {
        if (!hasImageFlipper()) {
            return;
        }
        if (z) {
            scheduleNext();
        } else {
            unScheduleNext();
        }
    }

    public void onParentListScrolled() {
        setVisible(isBannerVisibleToUser());
        imprBanner();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.header.AbsHeaderViewHolder
    public void onParentListScrolled(ViewGroup viewGroup) {
        setVisible(isBannerVisibleToUser());
        imprBanner();
    }

    public void setVisible(boolean z) {
        if (hasImageFlipper()) {
            boolean z2 = this.isVisible;
            if (z2 && !z) {
                unScheduleNext();
            } else if (!z2 && z) {
                scheduleNext();
                imprGoodsInfo(this.imageFlipper.getDisplayedChild());
            }
        }
        this.isVisible = z;
    }

    public void setTracked(boolean z) {
        this.tracked = z;
    }

    public boolean isTracked() {
        return this.tracked;
    }

    public boolean isVisible() {
        return this.isVisible;
    }
}
