package com.xunmeng.pinduoduo.popup.template.common;

import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.Priority;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.entity.StyleTextEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.popup.highlayer.PDDHighLayerFragment;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ShowOptions;
import com.xunmeng.pinduoduo.ui.widget.rich.RichTextUtil;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import com.xunmeng.pinduoduo.widget.CountDownTextView;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CommonCountDownFloatHighLayerFragment extends PDDHighLayerFragment {
    protected TextView f;
    protected TextView g;
    protected ImageView h;
    protected f i;
    protected int j;
    protected RelativeLayout k;
    protected IconSVGView l;
    private CountDownTextView u;
    private FrameLayout v;
    private boolean w = false;
    private CountDownListener x = new CountDownListener() { // from class: com.xunmeng.pinduoduo.popup.template.common.CommonCountDownFloatHighLayerFragment.1
        @Override // com.xunmeng.pinduoduo.widget.CountDownListener
        public void onFinish() {
            CommonCountDownFloatHighLayerFragment.this.e().g(new CompleteModel(0));
        }

        @Override // com.xunmeng.pinduoduo.widget.CountDownListener
        public void onTick(long j, long j2) {
            super.onTick(j, j2);
            CommonCountDownFloatHighLayerFragment.this.u.setText(CommonCountDownFloatHighLayerFragment.this.y(j - j2));
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public String y(long j) {
        long j2 = j / 1000;
        long j3 = j2 % 60;
        long j4 = j2 / 3600;
        long j5 = (j2 / 60) - (60 * j4);
        if (j4 >= 100) {
            return "99:59:59";
        }
        return h.h("%02d", Long.valueOf(j4)) + ":" + h.h("%02d", Long.valueOf(j5)) + ":" + h.h("%02d", Long.valueOf(j3));
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.PDDHighLayerFragment, com.xunmeng.pinduoduo.popup.highlayer.c
    public void b(String str, JSONObject jSONObject) {
        if (TextUtils.equals(str, "onPopupModelUpdate")) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074x1\u0005\u0007%s", "0", jSONObject.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA));
            this.i = (f) JSONFormatUtils.fromJson(jSONObject.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA), f.class);
            m();
        }
    }

    protected void m() {
        if (this.i.c()) {
            this.v.setVisibility(0);
            this.v.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.popup.template.common.a

                /* renamed from: a  reason: collision with root package name */
                private final CommonCountDownFloatHighLayerFragment f19502a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f19502a.p(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19502a = this;
                }
            });
            ((GradientDrawable) this.l.getBackground()).setColor(h.a(this.i.d()));
        } else {
            this.v.setVisibility(8);
        }
        if (this.i.l() <= p.c(TimeStamp.getRealLocalTime()) / 1000) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074xD", "0");
            e().h(630600, "target time is earlier than current");
        }
        if (TextUtils.isEmpty(this.i.f())) {
            this.f.setVisibility(8);
        } else {
            this.f.setVisibility(0);
            l.O(this.f, RichTextUtil.getStyleTextAndImageFromNet(JSONFormatUtils.fromJson2List(this.i.f(), StyleTextEntity.class), this.f));
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.f.setLineHeight(ScreenUtil.dip2px(1.0f));
        }
        String e = this.i.e();
        if (!TextUtils.isEmpty(e)) {
            this.u.setTextColor(h.a(e));
        }
        ((RelativeLayout.LayoutParams) this.u.getLayoutParams()).bottomMargin = ScreenUtil.dip2px(this.i.i());
        if (!TextUtils.isEmpty(this.i.h())) {
            this.h.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.popup.template.common.b

                /* renamed from: a  reason: collision with root package name */
                private final CommonCountDownFloatHighLayerFragment f19503a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f19503a.o(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19503a = this;
                }
            });
        } else {
            this.h.setOnClickListener(null);
        }
        this.u.stopResetInterval();
        this.u.start(this.i.l(), 1000L);
        this.u.setCountDownListener(this.x);
        n(this.i.g(), this.h);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected final View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c08e4, viewGroup, false);
    }

    protected void n(String str, ImageView imageView) {
        GlideUtils.with(getActivity()).priority(Priority.IMMEDIATE).load(str).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.popup.template.common.CommonCountDownFloatHighLayerFragment.2
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074wZ", "0");
                CommonCountDownFloatHighLayerFragment.this.e().h(630600, "loadImageFailed");
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                if (!CommonCountDownFloatHighLayerFragment.this.w) {
                    ShowOptions showOptions = new ShowOptions();
                    showOptions.overlayNavigationBar = 0;
                    CommonCountDownFloatHighLayerFragment commonCountDownFloatHighLayerFragment = CommonCountDownFloatHighLayerFragment.this;
                    commonCountDownFloatHighLayerFragment.w = commonCountDownFloatHighLayerFragment.e().b(showOptions);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074x0", "0");
                }
                return false;
            }
        }).isWebp(true).into(imageView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(View view) {
        if (!com.xunmeng.pinduoduo.popup.ad.a.b()) {
            e().l(new ForwardModel(this.i.h()));
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.f = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f090519);
        this.k = (RelativeLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090ff2);
        this.g = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f090517);
        this.l = (IconSVGView) this.rootView.findViewById(R.id.pdd_res_0x7f0907a9);
        this.v = (FrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f0904ea);
        this.h = (ImageView) this.rootView.findViewById(R.id.pdd_res_0x7f090940);
        this.u = (CountDownTextView) this.rootView.findViewById(R.id.pdd_res_0x7f09055c);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074x1\u0005\u0007%s", "0", e().d().data);
        this.i = (f) JSONFormatUtils.fromJson(e().d().data, f.class);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.k.getLayoutParams();
        int[] iArr = this.d.d().quadrant;
        if (iArr != null && iArr.length != 0) {
            this.j = l.b(iArr, 0);
        } else {
            this.j = 4;
        }
        if (this.i == null) {
            this.i = new f();
        }
        layoutParams.height = ScreenUtil.dip2px(this.i.b());
        layoutParams.width = ScreenUtil.dip2px(this.i.a());
        int i = this.j;
        float f = 10.0f;
        float f2 = 144.0f;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        this.k.setVisibility(8);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074xv", "0");
                    } else {
                        layoutParams.addRule(11);
                        layoutParams.addRule(12);
                        if (this.i.k() != -1) {
                            f2 = this.i.k();
                        }
                        layoutParams.bottomMargin = ScreenUtil.dip2px(f2);
                        if (this.i.j() != -1) {
                            f = this.i.j();
                        }
                        layoutParams.rightMargin = ScreenUtil.dip2px(f);
                    }
                } else {
                    layoutParams.addRule(9);
                    layoutParams.addRule(12);
                    if (this.i.k() != -1) {
                        f2 = this.i.k();
                    }
                    layoutParams.bottomMargin = ScreenUtil.dip2px(f2);
                    if (this.i.j() != -1) {
                        f = this.i.j();
                    }
                    layoutParams.leftMargin = ScreenUtil.dip2px(f);
                }
            } else {
                layoutParams.addRule(9);
                layoutParams.addRule(10);
                if (this.i.k() != -1) {
                    f2 = this.i.k();
                }
                layoutParams.topMargin = ScreenUtil.dip2px(f2);
                if (this.i.j() != -1) {
                    f = this.i.j();
                }
                layoutParams.leftMargin = ScreenUtil.dip2px(f);
            }
        } else {
            layoutParams.addRule(11);
            layoutParams.addRule(10);
            if (this.i.k() != -1) {
                f2 = this.i.k();
            }
            layoutParams.topMargin = ScreenUtil.dip2px(f2);
            if (this.i.j() != -1) {
                f = this.i.j();
            }
            layoutParams.rightMargin = ScreenUtil.dip2px(f);
        }
        this.k.setLayoutParams(layoutParams);
        m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(View view) {
        e().g(new CompleteModel(5));
    }
}
