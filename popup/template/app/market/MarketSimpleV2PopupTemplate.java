package com.xunmeng.pinduoduo.popup.template.app.market;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.aimi.android.common.stat.EventStat;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.r;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.operation.a.b;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.popup.template.app.market.MarketSimplePopupDataEntity;
import com.xunmeng.pinduoduo.popup.template.app.market.MarketSimpleV2PopupTemplate;
import com.xunmeng.pinduoduo.popup.template.base.n;
import com.xunmeng.pinduoduo.popup.u.e;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MarketSimpleV2PopupTemplate extends com.xunmeng.pinduoduo.popup.template.app.a implements View.OnClickListener, n {
    public boolean closeBtLoaded;
    private int closeHeight;
    private int closeWidth;
    public boolean imageLoaded;
    private int mainHeight;
    private int mainWidth;
    private MarketSimplePopupDataEntity marketSimpleEntity;
    private View.OnLayoutChangeListener onLayoutChangeListener;
    private ImageView popupCloseBtn;
    public ImageView popupImageView;
    private View root;
    private float scaleRatio;
    private Map<String, String> statData;
    private String statDataJson;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.popup.template.app.market.MarketSimpleV2PopupTemplate$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 implements View.OnLayoutChangeListener {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void b() {
            MarketSimpleV2PopupTemplate.this.adjustPopupArea();
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            b.a().post("MarketSimpleV2PopupTemplate#onLayoutChange", new Runnable(this) { // from class: com.xunmeng.pinduoduo.popup.template.app.market.a

                /* renamed from: a  reason: collision with root package name */
                private final MarketSimpleV2PopupTemplate.AnonymousClass1 f19475a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f19475a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19475a = this;
                }
            });
        }
    }

    public boolean isContextInValid(Context context) {
        if (context == null) {
            return true;
        }
        return (context instanceof Activity) && ((Activity) context).isFinishing();
    }

    private void loadIntoImageView(final String str, final ImageView imageView, int i, int i2) {
        if (i > 0 && i2 > 0) {
            imageView.getLayoutParams().width = (int) (i * this.scaleRatio);
            imageView.getLayoutParams().height = (int) (i2 * this.scaleRatio);
        }
        Logger.logV(com.pushsdk.a.d, "\u0005\u00074xq\u0005\u0007%s", "0", str);
        GlideUtils.with(this.hostActivity).load(str).isWebp(true).priority(Priority.IMMEDIATE).diskCacheStrategy(DiskCacheStrategy.NONE).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.popup.template.app.market.MarketSimpleV2PopupTemplate.2
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                Logger.logV(com.pushsdk.a.d, "\u0005\u00074wI\u0005\u0007%s", "0", str);
                MarketSimpleV2PopupTemplate marketSimpleV2PopupTemplate = MarketSimpleV2PopupTemplate.this;
                if (marketSimpleV2PopupTemplate.isContextInValid(marketSimpleV2PopupTemplate.hostActivity)) {
                    return false;
                }
                if (imageView == MarketSimpleV2PopupTemplate.this.popupImageView) {
                    MarketSimpleV2PopupTemplate.this.dismissWithError(630601, "market popup image load failed");
                    return false;
                }
                imageView.setImageResource(R.drawable.pdd_res_0x7f0700f5);
                MarketSimpleV2PopupTemplate.this.closeBtLoaded = true;
                if (MarketSimpleV2PopupTemplate.this.canShow()) {
                    MarketSimpleV2PopupTemplate.this.show();
                }
                return true;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                Logger.logV(com.pushsdk.a.d, "\u0005\u00074x8\u0005\u0007%s", "0", str);
                MarketSimpleV2PopupTemplate marketSimpleV2PopupTemplate = MarketSimpleV2PopupTemplate.this;
                if (marketSimpleV2PopupTemplate.isContextInValid(marketSimpleV2PopupTemplate.hostActivity)) {
                    return false;
                }
                if (imageView == MarketSimpleV2PopupTemplate.this.popupImageView) {
                    MarketSimpleV2PopupTemplate.this.imageLoaded = true;
                } else {
                    MarketSimpleV2PopupTemplate.this.closeBtLoaded = true;
                }
                if (MarketSimpleV2PopupTemplate.this.canShow()) {
                    MarketSimpleV2PopupTemplate.this.show();
                }
                return false;
            }
        }).into(imageView);
    }

    private Map<String, String> track(EventStat.Event event, String str) {
        HashMap hashMap = new HashMap();
        l.I(hashMap, "page_el_sn", str);
        Map<String, String> map = this.statData;
        if (map != null) {
            hashMap.putAll(map);
        }
        EventTrackSafetyUtils.trackEvent(this.hostActivity, event, hashMap);
        return hashMap;
    }

    public void adjustPopupArea() {
        Logger.logV(com.pushsdk.a.d, "\u0005\u00074wM", "0");
        this.scaleRatio = (e.a() * ScreenUtil.getDisplayWidth()) / 750.0f;
        if (this.mainHeight != 0) {
            this.popupImageView.getLayoutParams().height = (int) (this.mainHeight * this.scaleRatio);
        }
        if (this.mainWidth != 0) {
            this.popupImageView.getLayoutParams().width = (int) (this.mainWidth * this.scaleRatio);
        }
        if (this.closeHeight != 0) {
            this.popupCloseBtn.getLayoutParams().height = (int) (this.closeHeight * this.scaleRatio);
        }
        if (this.closeWidth != 0) {
            this.popupCloseBtn.getLayoutParams().width = (int) (this.closeWidth * this.scaleRatio);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    protected View onCreateView(ViewGroup viewGroup) {
        this.marketSimpleEntity = (MarketSimplePopupDataEntity) this.dataEntity;
        View inflate = LayoutInflater.from(this.hostActivity).inflate(R.layout.pdd_res_0x7f0c00b0, viewGroup, false);
        this.root = inflate;
        this.popupImageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f09018a);
        this.popupCloseBtn = (ImageView) this.root.findViewById(R.id.pdd_res_0x7f090188);
        this.popupImageView.addOnLayoutChangeListener(this.onLayoutChangeListener);
        this.scaleRatio = (e.a() * ScreenUtil.getDisplayWidth()) / 750.0f;
        this.popupImageView.setOnClickListener(this);
        this.popupCloseBtn.setOnClickListener(this);
        parseStatData(this.statDataJson, this.marketSimpleEntity.url);
        return this.root;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void onImpr() {
        track(EventStat.Event.GENERAL_IMPR, "98084");
    }

    public MarketSimpleV2PopupTemplate(PopupEntity popupEntity) {
        super(popupEntity);
        this.scaleRatio = 1.0f;
        this.closeBtLoaded = false;
        this.imageLoaded = false;
        this.onLayoutChangeListener = new AnonymousClass1();
        this.statDataJson = popupEntity.getStatData();
    }

    private void parseStatData(String str, String str2) {
        Map<String, String> a2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.statData = JSONFormatUtils.json2Map(k.a(str));
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        if (TextUtils.isEmpty(str2) || (a2 = r.a(str2, true)) == null) {
            return;
        }
        String[] strArr = {"_x_src", "_x_sid", "_x_platform"};
        if (this.statData == null) {
            this.statData = new HashMap();
        }
        for (int i = 0; i < 3; i++) {
            String str3 = strArr[i];
            if (a2.containsKey(str3)) {
                l.I(this.statData, str3, (String) l.h(a2, str3));
            }
        }
    }

    public boolean canShow() {
        if (!isLoading() || !this.imageLoaded || !this.closeBtLoaded) {
            return false;
        }
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f09018a) {
            track(EventStat.Event.GENERAL_CLICK, "98082");
            if (!TextUtils.isEmpty(this.marketSimpleEntity.url)) {
                dismissAndForward(this.marketSimpleEntity.url);
            } else {
                dismiss(true);
            }
        } else if (id == R.id.pdd_res_0x7f090188) {
            dismiss();
            track(EventStat.Event.GENERAL_CLICK, "98083");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    public void onViewCreated(View view) {
        super.onViewCreated(view);
        MarketSimplePopupDataEntity marketSimplePopupDataEntity = this.marketSimpleEntity;
        if (marketSimplePopupDataEntity == null) {
            dismiss();
            return;
        }
        MarketSimplePopupDataEntity.MarketSimplePopupParamsData marketSimplePopupParamsData = marketSimplePopupDataEntity.params;
        if (!TextUtils.isEmpty(this.marketSimpleEntity.url) && marketSimplePopupParamsData != null && marketSimplePopupParamsData.isDataValid()) {
            if (!TextUtils.isEmpty(marketSimplePopupParamsData.main_pic)) {
                loadIntoImageView(marketSimplePopupParamsData.main_pic, this.popupImageView, marketSimplePopupParamsData.main_pic_width, marketSimplePopupParamsData.main_pic_height);
                this.mainHeight = marketSimplePopupParamsData.main_pic_height;
                this.mainWidth = marketSimplePopupParamsData.main_pic_width;
                if (marketSimplePopupParamsData.useCustomCross()) {
                    loadIntoImageView(marketSimplePopupParamsData.cross_pic, this.popupCloseBtn, marketSimplePopupParamsData.cross_pic_width, marketSimplePopupParamsData.cross_pic_height);
                    this.closeHeight = marketSimplePopupParamsData.cross_pic_height;
                    this.closeWidth = marketSimplePopupParamsData.cross_pic_width;
                    return;
                }
                this.closeBtLoaded = true;
                if (canShow()) {
                    show();
                    return;
                }
                return;
            }
            dismiss();
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00074x5", "0");
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public boolean delayShow() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public Class<? extends com.xunmeng.pinduoduo.interfaces.n> getSupportDataEntityClazz() {
        return MarketSimplePopupDataEntity.class;
    }
}
