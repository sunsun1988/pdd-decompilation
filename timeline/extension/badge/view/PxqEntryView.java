package com.xunmeng.pinduoduo.timeline.extension.badge.view;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.arch.foundation.b.f;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.e.e;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.home.base.skin.SmallCircleSkin;
import com.xunmeng.pinduoduo.timeline.extension.badge.dispatcher.EntranceRender;
import com.xunmeng.pinduoduo.timeline.extension.badge.entity.SmallCircleInfo;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.r;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PxqEntryView extends PxqEntryBaseView implements View.OnClickListener {
    private ImageView A;
    private TextView B;
    private TextView C;
    private ImageView D;
    private FlexibleView E;
    private boolean F;
    private a G;
    public SmallCircleInfo j;
    public SmallCircleSkin k;
    public boolean l;
    private final EntranceRender w;
    private View x;
    private View y;
    private RelativeLayout z;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    public PxqEntryView(Context context) {
        this(context, null);
    }

    public PxqEntryView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void H(SmallCircleSkin smallCircleSkin, boolean z) {
        this.k = smallCircleSkin;
        this.l = z;
        this.w.setSkin(smallCircleSkin);
    }

    private void J() {
        this.C.setVisibility(8);
    }

    private void K(SmallCircleInfo smallCircleInfo) {
        l.O(this.B, smallCircleInfo.title);
        this.B.getPaint().setFakeBoldText(true);
        this.E.setContentDescription(smallCircleInfo.title);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.A.getLayoutParams();
        layoutParams.rightMargin = ScreenUtil.dip2px(6.0f);
        this.A.setLayoutParams(layoutParams);
        this.w.updateView(getEntryDynamicBrief());
        o();
    }

    private int L(SmallCircleSkin smallCircleSkin) {
        return this.w.getLogoPaddingLeft(smallCircleSkin);
    }

    private void M(SmallCircleInfo smallCircleInfo) {
        JsonElement jsonElement;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075bW", "0");
        if (smallCircleInfo.transferDataImplDisable) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075cv", "0");
            return;
        }
        if (!smallCircleInfo.cacheRender && e.c("ab_home_timeline_enter_impr_6540", false)) {
            Message0 message0 = new Message0("msg_timeline_pxq_entry_on_imr");
            try {
                Map<String, JsonElement> map = smallCircleInfo.trackMap;
                if (map != null && (jsonElement = (JsonElement) l.h(map, "timeline_status")) != null && jsonElement.isJsonPrimitive()) {
                    message0.put("timeline_status", Integer.valueOf(jsonElement.getAsInt()));
                }
            } catch (Exception e) {
                PLog.i("PxqEntryView", "timeline status error ", e);
            }
            MessageCenter.getInstance().send(message0);
        }
        NewEventTrackerUtils.with(getContext()).pageElSn(523894).append(this.w.getStatMap(smallCircleInfo.trackMap)).impr().track();
    }

    private void setCircleData(SmallCircleInfo smallCircleInfo) {
        this.j = smallCircleInfo;
        this.w.setCircleData(smallCircleInfo);
    }

    public int getMaxTipBriefWidth() {
        return this.w.getMaxTipBriefWidth();
    }

    public void m(SmallCircleInfo smallCircleInfo, SmallCircleSkin smallCircleSkin, boolean z) {
        float f;
        if (smallCircleInfo == null) {
            b();
            J();
            return;
        }
        setCircleData(smallCircleInfo);
        H(smallCircleSkin, z);
        if (smallCircleSkin != null) {
            f = smallCircleSkin.getCellHeight();
        } else {
            f = 0.0f;
        }
        int dip2px = ScreenUtil.dip2px(f);
        if (dip2px <= 0) {
            dip2px = ScreenUtil.dip2px(52.0f);
        }
        ViewGroup.LayoutParams layoutParams = this.z.getLayoutParams();
        if (dip2px > 0 && layoutParams != null && layoutParams.height != dip2px) {
            layoutParams.height = dip2px;
            this.z.setLayoutParams(layoutParams);
        }
        I();
    }

    public boolean n() {
        SmallCircleInfo smallCircleInfo;
        if (this.l && (smallCircleInfo = this.j) != null && !smallCircleInfo.forceHideEntrance) {
            return true;
        }
        return false;
    }

    protected void o() {
        if (this.k == null) {
            p();
            return;
        }
        final Context context = getContext();
        if (context == null) {
            return;
        }
        String normalBgImage = this.k.getNormalBgImage();
        PLog.logI("PxqEntryView", "updateSkinColorCommon, smallCircleSkin.normalBgImage = " + normalBgImage, "0");
        if (!TextUtils.isEmpty(normalBgImage)) {
            GlideUtils.with(context).load(normalBgImage).build().into(new EmptyTarget<Drawable>() { // from class: com.xunmeng.pinduoduo.timeline.extension.badge.view.PxqEntryView.1
                @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                /* renamed from: b */
                public void onResourceReady(Drawable drawable) {
                    if (drawable == null) {
                        PxqEntryView.this.z.setBackgroundColor(-1);
                    } else {
                        PxqEntryView.this.z.setBackgroundDrawable(drawable);
                    }
                }
            });
        } else {
            this.z.setBackgroundColor(-1);
        }
        PLog.logI("PxqEntryView", "updateSkinColorCommon, smallCircleSkin.marginLeft = " + this.k.marginLeft + ", smallCircleSkin.marginRight = " + this.k.marginRight, "0");
        int max = Math.max(this.k.marginRight, 0);
        this.z.setPadding(L(this.k), 0, ScreenUtil.dip2px((float) max), 0);
        String iconImage = this.k.getIconImage();
        PLog.logI("PxqEntryView", "updateSkinColorCommon, smallCircleSkin.iconImage = " + iconImage, "0");
        if (!TextUtils.isEmpty(iconImage)) {
            if (!TextUtils.equals((String) this.A.getTag(R.id.pdd_res_0x7f0902b5), iconImage)) {
                GlideUtils.with(getContext()).placeHolder(R.color.pdd_res_0x7f060287).error(R.color.pdd_res_0x7f060287).load(iconImage).into(this.A);
                this.A.setTag(R.id.pdd_res_0x7f0902b5, iconImage);
            }
        } else {
            this.A.setBackgroundResource(R.color.pdd_res_0x7f060287);
        }
        final String str = this.k.arrowImage;
        PLog.logI("PxqEntryView", "updateSkinColorCommon, smallCircleSkin.arrowImage = " + str, "0");
        if (!TextUtils.isEmpty(str)) {
            GlideUtils.with(context).load(str).build().into(new EmptyTarget<Drawable>() { // from class: com.xunmeng.pinduoduo.timeline.extension.badge.view.PxqEntryView.2
                @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                /* renamed from: d */
                public void onResourceReady(Drawable drawable) {
                    if (PxqEntryView.this.k == null || !TextUtils.equals(str, PxqEntryView.this.k.arrowImage)) {
                        return;
                    }
                    if (drawable == null) {
                        drawable = context.getResources().getDrawable(R.drawable.pdd_res_0x7f07044b);
                    }
                    PxqEntryView.this.D.setBackgroundDrawable(drawable);
                }
            });
        } else {
            this.D.setBackgroundResource(R.drawable.pdd_res_0x7f07044b);
        }
        String str2 = this.k.titleFontColor;
        PLog.logI("PxqEntryView", "updateSkinColorCommon, titleTextView color = " + str2, "0");
        this.B.setTextColor(r.b(str2, -15395562));
        String str3 = this.k.topSeparatorColor;
        PLog.logI("PxqEntryView", "updateSkinColorCommon, upCutOffView bg color = " + str3, "0");
        f(this.x, str3, -723724);
        PLog.logI("PxqEntryView", "updateSkinColorCommon, upCutOffView margin top = " + this.k.marginTop, "0");
        if (this.k.marginTop != 0) {
            ViewGroup.LayoutParams layoutParams = this.x.getLayoutParams();
            layoutParams.height = ScreenUtil.dip2px(this.k.marginTop);
            this.x.setLayoutParams(layoutParams);
            l.T(this.x, 0);
        } else {
            l.T(this.x, 8);
        }
        String bottomSeparatorColor = this.k.getBottomSeparatorColor();
        PLog.logI("PxqEntryView", "updateSkinColorCommon, belowCutOffView bg color = " + bottomSeparatorColor, "0");
        f(this.y, bottomSeparatorColor, -723724);
        PLog.logI("PxqEntryView", "updateSkinColorCommon, belowCutOffView margin bottom = " + this.k.getMarginBottom(), "0");
        if (this.k.getMarginBottom() != 0) {
            ViewGroup.LayoutParams layoutParams2 = this.y.getLayoutParams();
            layoutParams2.height = ScreenUtil.dip2px(this.k.getMarginBottom());
            this.y.setLayoutParams(layoutParams2);
            l.T(this.y, 0);
        } else {
            l.T(this.y, 8);
        }
        String clickBgImage = this.k.getClickBgImage();
        PLog.logI("PxqEntryView", "updateSkinColorCommon, smallCircleSkin.clickBgImage = " + clickBgImage, "0");
        if (!TextUtils.isEmpty(clickBgImage)) {
            GlideUtils.with(context).load(clickBgImage).build().into(new EmptyTarget<Drawable>() { // from class: com.xunmeng.pinduoduo.timeline.extension.badge.view.PxqEntryView.3
                @Override // com.xunmeng.pinduoduo.glide.target.EmptyTarget
                /* renamed from: c */
                public void onResourceReady(Drawable drawable) {
                    if (drawable == null) {
                        if (PxqEntryView.this.F) {
                            PxqEntryView.this.E.getRender().as().f(ContextCompat.getColor(context, R.color.pdd_res_0x7f060282)).j(ContextCompat.getColor(context, R.color.pdd_res_0x7f060284)).o();
                            PxqEntryView.this.F = false;
                            return;
                        }
                        return;
                    }
                    PxqEntryView.this.E.setBackgroundDrawable(PxqEntryBaseView.g(new ColorDrawable(16777215), drawable));
                    PxqEntryView.this.F = true;
                }
            });
        } else if (this.F) {
            this.E.getRender().as().f(ContextCompat.getColor(context, R.color.pdd_res_0x7f060282)).j(ContextCompat.getColor(context, R.color.pdd_res_0x7f060284)).o();
            this.F = false;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!aa.b(800L) && view.getId() == R.id.pdd_res_0x7f091ecf && this.j != null) {
            Map<String, String> track = NewEventTrackerUtils.with(getContext()).pageElSn(523894).append(this.w.getStatMap(this.j.trackMap)).click().track();
            String str = (String) f.c(this.j.entrance).h(b.f23113a).j(null);
            if (TextUtils.isEmpty(str)) {
                str = this.j.routeUrl;
            }
            PLog.logI("PxqEntryView", "onClick(), routerUrl = " + str, "0");
            ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps(str);
            if (url2ForwardProps != null) {
                com.xunmeng.pinduoduo.router.e.a(view.getContext(), url2ForwardProps, track);
            } else {
                PLog.logE(com.pushsdk.a.d, "\u0005\u00075d7", "0");
            }
            SmallCircleSkin smallCircleSkin = this.k;
            if (smallCircleSkin != null) {
                smallCircleSkin.clickSmallCircle();
                a aVar = this.G;
                if (aVar != null) {
                    aVar.a();
                }
            }
        }
    }

    protected void p() {
        this.B.setTextColor(-15395562);
        this.z.setPadding(L(null), 0, 0, 0);
        this.z.setBackgroundColor(-1);
        if (this.F) {
            this.E.getRender().as().f(ContextCompat.getColor(getContext(), R.color.pdd_res_0x7f060282)).j(ContextCompat.getColor(getContext(), R.color.pdd_res_0x7f060284)).o();
            this.F = false;
        }
        this.A.setBackgroundResource(R.drawable.pdd_res_0x7f07044a);
        this.D.setBackgroundResource(R.drawable.pdd_res_0x7f07044b);
        f(this.x, null, -460552);
        ViewGroup.LayoutParams layoutParams = this.x.getLayoutParams();
        layoutParams.height = ScreenUtil.dip2px(8.0f);
        this.x.setLayoutParams(layoutParams);
        l.T(this.x, 0);
        f(this.y, null, -655495699);
        l.T(this.y, 0);
    }

    public void q() {
        if (this.j != null && n()) {
            PLog.logI("PxqEntryView", "imprTrackEntrance track, smallCircleInfo = " + this.j, "0");
            M(this.j);
        }
    }

    public PxqEntryView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.F = false;
        this.w = new EntranceRender(context);
    }

    private void I() {
        J();
        if (this.j != null) {
            PLog.logI("PxqEntryView", "bindData timeLineVisible = " + this.l, "0");
            if (n()) {
                d();
                K(this.j);
                return;
            }
            c();
            return;
        }
        PLog.logE(com.pushsdk.a.d, "\u0005\u00075ax", "0");
        c();
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.badge.view.PxqEntryBaseView
    public void h(View view) {
        this.x = view.findViewById(R.id.pdd_res_0x7f091ed0);
        this.y = view.findViewById(R.id.pdd_res_0x7f091ece);
        this.z = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913a0);
        this.A = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909a4);
        this.B = (TextView) view.findViewById(R.id.pdd_res_0x7f0916ee);
        this.C = (TextView) view.findViewById(R.id.pdd_res_0x7f0916ed);
        this.D = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909a3);
        FlexibleView flexibleView = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091ecf);
        this.E = flexibleView;
        flexibleView.setOnClickListener(this);
    }

    public void setEntryCallback(a aVar) {
        this.G = aVar;
    }

    public TextView getEntryDynamicBrief() {
        return this.C;
    }

    @Override // com.xunmeng.pinduoduo.timeline.extension.badge.view.PxqEntryBaseView, android.view.View
    public String getTag() {
        return "PxqEntryView";
    }
}
