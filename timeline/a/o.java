package com.xunmeng.pinduoduo.timeline.a;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.util.BarUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class o extends com.xunmeng.pinduoduo.widget.j {
    private TextView e;
    private IconView g;
    private View h;
    private LinearLayout i;
    private TextView j;
    private TextView k;
    private LinearLayout l;
    private TextView q;
    private TextView r;

    private void s(MomentsUserProfileInfo.RelatedInfo relatedInfo) {
        if (relatedInfo == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, ImString.get(R.string.app_timeline_profile_related_info));
        t(this.l, this.r, relatedInfo.getInteractions());
        t(this.i, this.k, relatedInfo.getRelations());
    }

    private void t(LinearLayout linearLayout, TextView textView, List<MomentsUserProfileInfo.TextTag> list) {
        if (textView != null && linearLayout != null) {
            if (list != null && !list.isEmpty()) {
                linearLayout.setVisibility(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
                for (int i = 0; i < u; i++) {
                    MomentsUserProfileInfo.TextTag textTag = (MomentsUserProfileInfo.TextTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
                    if (textTag != null) {
                        spannableStringBuilder.append((CharSequence) textTag.getText());
                        if (i < u - 1) {
                            spannableStringBuilder.append((CharSequence) "#");
                            Drawable drawable = getContext().getResources().getDrawable(R.drawable.pdd_res_0x7f070467);
                            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                            com.xunmeng.pinduoduo.rich.span.f fVar = new com.xunmeng.pinduoduo.rich.span.f(drawable);
                            fVar.a(ScreenUtil.dip2px(6.0f), ScreenUtil.dip2px(6.0f));
                            spannableStringBuilder.setSpan(fVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                        }
                    }
                }
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, spannableStringBuilder);
                return;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u000758G", "0");
            linearLayout.setVisibility(8);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u000758d", "0");
    }

    public o(Context context, MomentsUserProfileInfo.RelatedInfo relatedInfo) {
        super(context, R.layout.pdd_res_0x7f0c06b4);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.PopupDialog");
        s(relatedInfo);
    }

    @Override // com.xunmeng.pinduoduo.widget.j
    public void a(Context context, int i) {
        super.a(context, i);
        setCanceledOnTouchOutside(true);
        this.h = findViewById(R.id.pdd_res_0x7f0906b9);
        findViewById(R.id.pdd_res_0x7f090575).getLayoutParams().height = (int) (ScreenUtil.getDisplayHeight(getContext()) * 0.6f);
        this.e = (TextView) findViewById(R.id.tv_title);
        this.g = (IconView) findViewById(R.id.pdd_res_0x7f090032);
        this.i = (LinearLayout) findViewById(R.id.pdd_res_0x7f090f3c);
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f091ad8);
        this.j = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_profile_relation));
        this.k = (TextView) findViewById(R.id.pdd_res_0x7f091ad6);
        this.l = (LinearLayout) findViewById(R.id.pdd_res_0x7f090ea2);
        TextView textView2 = (TextView) findViewById(R.id.pdd_res_0x7f09191b);
        this.q = textView2;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.get(R.string.app_timeline_profile_interaction));
        this.r = (TextView) findViewById(R.id.pdd_res_0x7f091918);
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.p

            /* renamed from: a  reason: collision with root package name */
            private final o f22920a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22920a.d(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22920a = this;
            }
        });
        this.g.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.q

            /* renamed from: a  reason: collision with root package name */
            private final o f22921a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22921a.b(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22921a = this;
            }
        });
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BarUtils.m(getWindow());
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.8f;
            }
            window.setGravity(80);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        dismiss();
    }
}
