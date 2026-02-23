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
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.StyleTextEntity;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.popup.highlayer.PDDHighLayerFragment;
import com.xunmeng.pinduoduo.popup.highlayer.model.CompleteModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ForwardModel;
import com.xunmeng.pinduoduo.popup.highlayer.model.ShowOptions;
import com.xunmeng.pinduoduo.ui.widget.rich.RichTextUtil;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CommonFloatHighLayerFragment extends PDDHighLayerFragment {
    protected TextView f;
    protected TextView g;
    protected ImageView h;
    protected int i;
    protected RelativeLayout j;
    protected IconSVGView k;
    protected e l;
    private FrameLayout s;
    private boolean t = false;

    @Override // com.xunmeng.pinduoduo.popup.highlayer.PDDHighLayerFragment, com.xunmeng.pinduoduo.popup.highlayer.c
    public void b(String str, JSONObject jSONObject) {
        if (TextUtils.equals(str, "onPopupModelUpdate")) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074wY\u0005\u0007%s", "0", jSONObject.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA));
            this.l = (e) JSONFormatUtils.fromJson(jSONObject.optString(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA), e.class);
            m();
        }
    }

    protected void m() {
        if (this.l.d()) {
            this.s.setVisibility(0);
            this.s.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.popup.template.common.c

                /* renamed from: a  reason: collision with root package name */
                private final CommonFloatHighLayerFragment f19504a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f19504a.p(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19504a = this;
                }
            });
            ((GradientDrawable) this.k.getBackground()).setColor(h.a(this.l.c()));
        } else {
            this.s.setVisibility(8);
        }
        if (TextUtils.isEmpty(this.l.e())) {
            this.f.setVisibility(8);
        } else {
            this.f.setVisibility(0);
            l.O(this.f, RichTextUtil.getStyleTextAndImageFromNet(JSONFormatUtils.fromJson2List(this.l.e(), StyleTextEntity.class), this.f));
        }
        if (TextUtils.isEmpty(this.l.g())) {
            this.g.setVisibility(8);
        } else {
            this.g.setVisibility(0);
            l.O(this.g, RichTextUtil.getStyleTextAndImageFromNet(JSONFormatUtils.fromJson2List(this.l.g(), StyleTextEntity.class), this.g));
        }
        if (Build.VERSION.SDK_INT >= 28) {
            this.f.setLineHeight(ScreenUtil.dip2px(1.0f));
            this.g.setLineHeight(ScreenUtil.dip2px(1.0f));
        }
        ((RelativeLayout.LayoutParams) this.g.getLayoutParams()).bottomMargin = ScreenUtil.dip2px(this.l.k());
        if (!TextUtils.isEmpty(this.l.h())) {
            this.h.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.popup.template.common.d

                /* renamed from: a  reason: collision with root package name */
                private final CommonFloatHighLayerFragment f19505a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f19505a.o(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19505a = this;
                }
            });
        } else {
            this.h.setOnClickListener(null);
        }
        n(this.l.f(), this.h);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected final View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c08e5, viewGroup, false);
    }

    protected void n(String str, ImageView imageView) {
        GlideUtils.with(getActivity()).priority(Priority.IMMEDIATE).load(str).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.popup.template.common.CommonFloatHighLayerFragment.1
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074xw", "0");
                CommonFloatHighLayerFragment.this.e().h(630600, "loadImageFailed");
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                if (!CommonFloatHighLayerFragment.this.t) {
                    ShowOptions showOptions = new ShowOptions();
                    showOptions.overlayNavigationBar = 0;
                    CommonFloatHighLayerFragment commonFloatHighLayerFragment = CommonFloatHighLayerFragment.this;
                    commonFloatHighLayerFragment.t = commonFloatHighLayerFragment.e().b(showOptions);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074xx", "0");
                }
                return false;
            }
        }).isWebp(true).into(imageView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(View view) {
        if (!com.xunmeng.pinduoduo.popup.ad.a.b()) {
            e().l(new ForwardModel(this.l.h()));
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.j = (RelativeLayout) this.rootView.findViewById(R.id.pdd_res_0x7f090ff2);
        this.f = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f090519);
        this.g = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f090517);
        this.h = (ImageView) this.rootView.findViewById(R.id.pdd_res_0x7f090940);
        this.k = (IconSVGView) this.rootView.findViewById(R.id.pdd_res_0x7f0907a9);
        this.s = (FrameLayout) this.rootView.findViewById(R.id.pdd_res_0x7f0904ea);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074wY\u0005\u0007%s", "0", e().d().data);
        this.l = (e) JSONFormatUtils.fromJson(e().d().data, e.class);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.j.getLayoutParams();
        int[] iArr = this.d.d().quadrant;
        if (iArr != null && iArr.length != 0) {
            this.i = l.b(iArr, 0);
        } else {
            this.i = 4;
        }
        if (this.l == null) {
            this.l = new e();
        }
        layoutParams.height = ScreenUtil.dip2px(this.l.b());
        layoutParams.width = ScreenUtil.dip2px(this.l.a());
        int i = this.i;
        float f = 10.0f;
        float f2 = 144.0f;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        this.j.setVisibility(8);
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074xy", "0");
                    } else {
                        layoutParams.addRule(11);
                        layoutParams.addRule(12);
                        if (this.l.j() != -1) {
                            f2 = this.l.j();
                        }
                        layoutParams.bottomMargin = ScreenUtil.dip2px(f2);
                        if (this.l.i() != -1) {
                            f = this.l.i();
                        }
                        layoutParams.rightMargin = ScreenUtil.dip2px(f);
                    }
                } else {
                    layoutParams.addRule(9);
                    layoutParams.addRule(12);
                    if (this.l.j() != -1) {
                        f2 = this.l.j();
                    }
                    layoutParams.bottomMargin = ScreenUtil.dip2px(f2);
                    if (this.l.i() != -1) {
                        f = this.l.i();
                    }
                    layoutParams.leftMargin = ScreenUtil.dip2px(f);
                }
            } else {
                layoutParams.addRule(9);
                layoutParams.addRule(10);
                if (this.l.j() != -1) {
                    f2 = this.l.j();
                }
                layoutParams.topMargin = ScreenUtil.dip2px(f2);
                if (this.l.i() != -1) {
                    f = this.l.i();
                }
                layoutParams.leftMargin = ScreenUtil.dip2px(f);
            }
        } else {
            layoutParams.addRule(11);
            layoutParams.addRule(10);
            if (this.l.j() != -1) {
                f2 = this.l.j();
            }
            layoutParams.topMargin = ScreenUtil.dip2px(f2);
            if (this.l.i() != -1) {
                f = this.l.i();
            }
            layoutParams.rightMargin = ScreenUtil.dip2px(f);
        }
        this.j.setLayoutParams(layoutParams);
        m();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(View view) {
        e().g(new CompleteModel(5));
    }
}
