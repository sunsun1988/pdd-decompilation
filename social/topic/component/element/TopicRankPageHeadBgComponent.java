package com.xunmeng.pinduoduo.social.topic.component.element;

import android.app.Activity;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.util.BarUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.component.Event;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicRankPageHeadBgComponent extends AbsTopicUiComponent implements com.xunmeng.pinduoduo.social.topic.component.a.a {
    private FlexibleIconView ivBack;
    private ImageView ivTitleLeft;
    private ImageView ivTitleRight;
    private RelativeLayout relativeLayoutBg;
    private View rootView;
    private TextView titleDesc;
    private TextView titleTvRedBg;

    private void initView() {
        int l;
        View view = this.rootView;
        if (view != null) {
            this.ivBack = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f090afc);
            this.relativeLayoutBg = (RelativeLayout) this.rootView.findViewById(R.id.pdd_res_0x7f09051b);
            this.titleTvRedBg = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f091bf0);
            this.titleDesc = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f091aad);
            Activity activity = getActivity();
            if (activity != null) {
                if (com.xunmeng.pinduoduo.basekit.c.e.c(activity)) {
                    l = 0;
                } else {
                    l = BarUtils.l(activity);
                }
                int dip2px = ScreenUtil.dip2px(69.0f);
                if (getProps().g) {
                    dip2px += l;
                }
                RelativeLayout relativeLayout = this.relativeLayoutBg;
                if (relativeLayout != null) {
                    relativeLayout.getLayoutParams().height = dip2px;
                }
            }
            FlexibleIconView flexibleIconView = this.ivBack;
            if (flexibleIconView != null) {
                flexibleIconView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.bh

                    /* renamed from: a  reason: collision with root package name */
                    private final TopicRankPageHeadBgComponent f22511a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f22511a.lambda$initView$0$TopicRankPageHeadBgComponent(view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f22511a = this;
                    }
                });
            }
            this.ivTitleLeft = (ImageView) this.rootView.findViewById(R.id.pdd_res_0x7f090c4c);
            this.ivTitleRight = (ImageView) this.rootView.findViewById(R.id.pdd_res_0x7f090c4e);
            com.xunmeng.pinduoduo.social.common.util.e.a(this.mContext).load("https://commimg.pddpic.com/upload/pxq/ea134d0a-23c8-4209-a58d-6fbdeede9418.png.slim.png").into(this.ivTitleLeft);
            com.xunmeng.pinduoduo.social.common.util.e.a(this.mContext).load("https://commimg.pddpic.com/upload/pxq/8f5f3155-aeb0-4b0b-b8bf-0e0c3f8d129b.png.slim.png").into(this.ivTitleRight);
            com.xunmeng.pinduoduo.social.common.util.e.a(this.mContext).load("https://commimg.pddpic.com/upload/pxq/da796e5e-d1b3-4619-9351-f89209fa6e4e.png").into((ImageView) this.rootView.findViewById(R.id.pdd_res_0x7f0909f0));
            com.xunmeng.pinduoduo.social.common.util.e.a(this.mContext).load("https://commimg.pddpic.com/upload/pxq/2468a96c-a40c-4709-8c19-3eb8569ccfbe.png").into((ImageView) this.rootView.findViewById(R.id.pdd_res_0x7f0909f1));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$0$TopicRankPageHeadBgComponent(View view) {
        dispatchSingleEvent(Event.obtain("event_back_click", null));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$setPageTitle$2$TopicRankPageHeadBgComponent(Pair pair) {
        if (pair != null) {
            ImageView imageView = this.ivTitleLeft;
            if (imageView != null && this.ivTitleRight != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.ivTitleRight, 0);
            }
            TextView textView = this.titleTvRedBg;
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, (CharSequence) pair.first);
            }
            TextView textView2 = this.titleDesc;
            if (textView2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, (CharSequence) pair.second);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.component.a.a
    public void setAlpha(float f) {
        boolean z;
        int i;
        int i2;
        RelativeLayout relativeLayout = this.relativeLayoutBg;
        if (relativeLayout == null) {
            return;
        }
        if (f >= 1.0d) {
            z = true;
        } else {
            z = false;
        }
        float f2 = 0.0f;
        if (f == 1.0f && relativeLayout.getAlpha() == 0.0f) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u000754B", "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000754C\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), Float.valueOf(f));
        RelativeLayout relativeLayout2 = this.relativeLayoutBg;
        if (!z) {
            f2 = 1.0f - f;
        }
        relativeLayout2.setAlpha(f2);
        if (this.ivBack != null && this.mContext != null) {
            com.xunmeng.pinduoduo.amui.flexibleview.a.b render = this.ivBack.getRender();
            Context context = this.mContext;
            if (z) {
                i = R.color.pdd_res_0x7f060245;
            } else {
                i = R.color.pdd_res_0x7f06024b;
            }
            render.aJ(ContextCompat.getColor(context, i));
            com.xunmeng.pinduoduo.amui.flexibleview.a.b render2 = this.ivBack.getRender();
            Context context2 = this.mContext;
            if (z) {
                i2 = R.color.pdd_res_0x7f060248;
            } else {
                i2 = R.color.pdd_res_0x7f060086;
            }
            render2.aI(ContextCompat.getColor(context2, i2));
        }
        if (getProps().g && getActivity() != null) {
            if (com.xunmeng.pinduoduo.social.common.util.f.b(getActivity())) {
                com.xunmeng.pinduoduo.social.common.util.f.a(getActivity(), z);
            } else {
                BarUtils.n(getActivity().getWindow(), Integer.MIN_VALUE);
            }
        }
    }

    private void iniAlphaListener(com.xunmeng.pinduoduo.social.topic.component.c.b bVar) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(bVar).h(bi.f22512a).h(bj.f22513a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.bk
            private final TopicRankPageHeadBgComponent b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$iniAlphaListener$1$TopicRankPageHeadBgComponent((com.xunmeng.pinduoduo.social.topic.component.d.a) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    private void setPageTitle() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().d).h(bl.f22514a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.bm
            private final TopicRankPageHeadBgComponent b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$setPageTitle$3$TopicRankPageHeadBgComponent((MutableLiveData) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$setPageTitle$3$TopicRankPageHeadBgComponent(MutableLiveData mutableLiveData) {
        if (getProps().b != null) {
            mutableLiveData.observe(getProps().b, new Observer(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.bn

                /* renamed from: a  reason: collision with root package name */
                private final TopicRankPageHeadBgComponent f22515a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f22515a.lambda$setPageTitle$2$TopicRankPageHeadBgComponent((Pair) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22515a = this;
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.topic.component.c.b bVar) {
        super.onComponentCreate(context, view, (View) bVar);
        this.rootView = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c05c0, (ViewGroup) view);
        initView();
        setPageTitle();
        iniAlphaListener(bVar);
        this.mUiView = this.rootView;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$iniAlphaListener$1$TopicRankPageHeadBgComponent(com.xunmeng.pinduoduo.social.topic.component.d.a aVar) {
        aVar.a(this);
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.b
    public String getName() {
        return "component_moments_rank_page_head";
    }
}
