package com.xunmeng.pinduoduo.timeline.remindlist.b;

import android.app.Activity;
import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.FragmentActivity;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.transforms.CircleAvatarTransform;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.rich.entity.Content;
import com.xunmeng.pinduoduo.rich.entity.MiddleModuleItem;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.rich.span.j;
import com.xunmeng.pinduoduo.rich.view.RichTextView;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.extension.utils.ExtensionMeasureUtils;
import com.xunmeng.pinduoduo.timeline.remindlist.RemindListFragment;
import com.xunmeng.pinduoduo.timeline.remindlist.constant.RemindListConsts;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.HideRemindInfo;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.LeftModuleData;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.MiddleModuleData;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.Remind;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RightModuleData;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.TitleTag;
import com.xunmeng.pinduoduo.timeline.remindlist.view.r;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class cs extends RecyclerView.ViewHolder {
    protected final ConstraintLayout A;
    protected final ConstraintLayout B;
    protected final TextView C;
    protected final ImageView D;
    protected final ImageView E;
    protected final TextView F;
    protected final TextView G;
    protected final RichTextView H;
    protected final RichTextView I;
    protected final ViewStub J;
    protected View K;
    protected final ViewStub L;
    protected final LinearLayout M;
    protected final ConstraintLayout N;
    protected final LinearLayout O;
    protected com.xunmeng.pinduoduo.timeline.remindlist.view.r P;
    protected final ViewStub Q;
    protected View R;
    protected int S;
    protected Remind T;
    protected int U;
    protected final View.OnClickListener V;
    protected final View.OnClickListener W;

    /* renamed from: a  reason: collision with root package name */
    private final View.OnClickListener f24569a;
    protected RemindListFragment z;

    private void o(final Remind remind) {
        List<String> hideRemindsText;
        RemindListFragment remindListFragment;
        ViewStub viewStub;
        LinearLayout linearLayout;
        float f;
        final HideRemindInfo hideRemindInfo = remind.getHideRemindInfo();
        if (hideRemindInfo != null && (hideRemindsText = hideRemindInfo.getHideRemindsText()) != null && (remindListFragment = this.z) != null) {
            final FragmentActivity activity = remindListFragment.getActivity();
            if (!com.xunmeng.pinduoduo.util.x.a(activity) || (viewStub = this.Q) == null) {
                return;
            }
            viewStub.setVisibility(0);
            View view = this.R;
            if (view == null) {
                return;
            }
            if (view instanceof LinearLayout) {
                linearLayout = (LinearLayout) view;
            } else {
                linearLayout = null;
            }
            if (linearLayout == null) {
                this.Q.setVisibility(8);
                return;
            }
            linearLayout.removeAllViews();
            com.xunmeng.pinduoduo.social.common.util.as.k(this.R);
            if (ScreenUtil.getDisplayWidth(activity) < ScreenUtil.dip2px(360.0f)) {
                f = 12.0f;
            } else {
                f = 14.0f;
            }
            int dip2px = ScreenUtil.dip2px(f);
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(hideRemindsText); i++) {
                String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(hideRemindsText, i);
                if (!TextUtils.isEmpty(str)) {
                    if (i == com.xunmeng.pinduoduo.aop_defensor.l.u(hideRemindsText) - 1) {
                        LinearLayout linearLayout2 = new LinearLayout(this.itemView.getContext());
                        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
                        linearLayout2.setGravity(16);
                        linearLayout2.setOrientation(0);
                        FlexibleTextView flexibleTextView = new FlexibleTextView(this.itemView.getContext());
                        flexibleTextView.getRender().aN().a(ContextCompat.getColor(this.itemView.getContext(), R.color.pdd_res_0x7f060212)).b(ContextCompat.getColor(this.itemView.getContext(), R.color.pdd_res_0x7f06020f)).c();
                        flexibleTextView.setText(str);
                        flexibleTextView.setTextSize(0, dip2px);
                        flexibleTextView.setIncludeFontPadding(false);
                        IconSVGView iconSVGView = new IconSVGView(this.itemView.getContext());
                        iconSVGView.edit().b("\ue617").d(ContextCompat.getColor(this.itemView.getContext(), R.color.pdd_res_0x7f060212)).e(ContextCompat.getColor(this.itemView.getContext(), R.color.pdd_res_0x7f06020f)).f(dip2px - ScreenUtil.dip2px(2.0f)).g();
                        linearLayout2.addView(flexibleTextView);
                        linearLayout2.addView(iconSVGView);
                        linearLayout2.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, remind, hideRemindInfo, activity) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.cz
                            private final cs b;
                            private final Remind c;
                            private final HideRemindInfo d;
                            private final Activity e;

                            @Override // com.xunmeng.pinduoduo.social.common.view.q
                            public void a(View view2) {
                                this.b.ad(this.c, this.d, this.e, view2);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.b = this;
                                this.c = remind;
                                this.d = hideRemindInfo;
                                this.e = activity;
                            }

                            @Override // com.xunmeng.pinduoduo.social.common.view.q
                            public long getFastClickInterval() {
                                return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                            }

                            @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                            public void onClick(View view2) {
                                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
                            }
                        });
                        linearLayout.addView(linearLayout2);
                    } else {
                        TextView textView = new TextView(this.itemView.getContext());
                        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
                        textView.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.pdd_res_0x7f060362));
                        textView.setTextSize(0, dip2px);
                        textView.setIncludeFontPadding(false);
                        linearLayout.addView(textView);
                    }
                }
            }
            com.xunmeng.pinduoduo.amui.popupwindow.c cVar = new com.xunmeng.pinduoduo.amui.popupwindow.c(linearLayout);
            cVar.i = ContextCompat.getColor(this.itemView.getContext(), R.color.pdd_res_0x7f060232);
            cVar.b = ScreenUtil.dip2px(5.0f);
            cVar.f = ScreenUtil.dip2px(2.0f);
            cVar.f6415a = ScreenUtil.dip2px(2.0f);
            cVar.c = 257;
            cVar.d = -ScreenUtil.dip2px(28.0f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.CharSequence] */
    private void p(MiddleModuleItem middleModuleItem, String str, int i) {
        int i2;
        TextView textView = this.C;
        if (!TextUtils.isEmpty(middleModuleItem.getText())) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        textView.setVisibility(i2);
        this.C.setMaxLines(1);
        String textColor = middleModuleItem.getTextColor();
        com.xunmeng.pinduoduo.social.common.util.al.a(this.itemView.getContext()).d(textColor).f(middleModuleItem.getTextHighlightColor()).q(this.C);
        this.C.setTextSize(1, middleModuleItem.getTextSize());
        ?? r0 = (CharSequence) com.xunmeng.pinduoduo.arch.foundation.b.f.c(middleModuleItem.getText()).j(com.pushsdk.a.d);
        if (!q() || !middleModuleItem.isName()) {
            str = r0;
        }
        PLog.logI("remind_list.RemindUniversalTemplateViewHolder", "titleTextMaxWidth: " + i, "0");
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.C, TextUtils.ellipsize(str, this.C.getPaint(), (float) i, TextUtils.TruncateAt.END));
        TextPaint paint = this.C.getPaint();
        if (paint != null) {
            paint.setFakeBoldText(true);
        }
        this.C.setOnClickListener(this.f24569a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.xunmeng.pinduoduo.widget.IconSVGView] */
    private int r(MiddleModuleData middleModuleData, final Remind remind) {
        int dip2px;
        this.M.removeAllViews();
        List<TitleTag> titleSuffix = middleModuleData.getTitleSuffix();
        if (titleSuffix == null || titleSuffix.isEmpty()) {
            return 0;
        }
        float f = 0.0f;
        this.M.setVisibility(0);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(titleSuffix);
        while (V.hasNext()) {
            final TitleTag titleTag = (TitleTag) V.next();
            if (titleTag != null) {
                int type = titleTag.getType();
                if (type <= 0) {
                    type = 1;
                }
                FlexibleTextView flexibleTextView = 0;
                if (type == 1) {
                    if (!TextUtils.isEmpty(titleTag.getText())) {
                        FlexibleTextView flexibleTextView2 = new FlexibleTextView(this.itemView.getContext());
                        flexibleTextView2.getRender().aN().a(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(titleTag.getTextColor(), 0)).c();
                        flexibleTextView2.getRender().as().f(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(titleTag.getBgColor(), 0)).h(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(titleTag.getBorderColor(), 0)).i(ScreenUtil.dip2px(titleTag.getBorderWidth())).a(ScreenUtil.dip2px(titleTag.getBorderCornerRadius())).o();
                        float dip2px2 = f + (ScreenUtil.dip2px(titleTag.getBorderWidth()) * 2);
                        flexibleTextView2.setText(titleTag.getText());
                        flexibleTextView2.setTextSize(1, titleTag.getTextSize());
                        flexibleTextView2.setIncludeFontPadding(false);
                        int measureTextHeight = (((int) ExtensionMeasureUtils.measureTextHeight(flexibleTextView2.getPaint())) - ScreenUtil.dip2px(titleTag.getTextSize())) / 2;
                        PLog.logI("remind_list.RemindUniversalTemplateViewHolder", "setTitleSuffix: includePadding = " + measureTextHeight, "0");
                        int dip2px3 = ScreenUtil.dip2px((float) titleTag.getPaddingTop()) - measureTextHeight;
                        int dip2px4 = ScreenUtil.dip2px((float) titleTag.getPaddingBottom()) - measureTextHeight;
                        f = dip2px2 + flexibleTextView2.getPaint().measureText(titleTag.getText());
                        flexibleTextView2.setPadding(ScreenUtil.dip2px(titleTag.getPaddingLeft()), dip2px3, ScreenUtil.dip2px(titleTag.getPaddingRight()), dip2px4);
                        dip2px = ScreenUtil.dip2px(titleTag.getPaddingLeft() + titleTag.getPaddingRight());
                        flexibleTextView = flexibleTextView2;
                        f += dip2px;
                    }
                } else if (type == 2) {
                    if (!TextUtils.isEmpty(titleTag.getIconFont())) {
                        ?? iconSVGView = new IconSVGView(this.itemView.getContext());
                        iconSVGView.edit().b(titleTag.getIconFont()).d(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(titleTag.getIconColor(), 0)).f(ScreenUtil.dip2px(titleTag.getIconSize())).g();
                        dip2px = ScreenUtil.dip2px(titleTag.getIconSize());
                        flexibleTextView = iconSVGView;
                        f += dip2px;
                    }
                }
                if (flexibleTextView != null) {
                    this.M.addView(flexibleTextView);
                    this.M.setGravity(17);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) flexibleTextView.getLayoutParams();
                    layoutParams.leftMargin = ScreenUtil.dip2px(titleTag.getLeftMargin());
                    layoutParams.rightMargin = ScreenUtil.dip2px(titleTag.getRightMargin());
                    flexibleTextView.setLayoutParams(layoutParams);
                    f += ScreenUtil.dip2px(titleTag.getLeftMargin() + titleTag.getRightMargin());
                    if (!TextUtils.isEmpty(titleTag.getJumpUrl())) {
                        flexibleTextView.setOnClickListener(new View.OnClickListener(this, titleTag, remind) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.da

                            /* renamed from: a  reason: collision with root package name */
                            private final cs f24578a;
                            private final TitleTag b;
                            private final Remind c;

                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                this.f24578a.ac(this.b, this.c, view);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f24578a = this;
                                this.b = titleTag;
                                this.c = remind;
                            }
                        });
                    }
                }
            }
        }
        return (int) f;
    }

    private void s(MiddleModuleData middleModuleData, int i) {
        int i2;
        String charSequence;
        Iterator it;
        int i3;
        int i4;
        List<MiddleModuleItem> subTitle = middleModuleData.getSubTitle();
        g.a d = com.xunmeng.pinduoduo.rich.g.d(this.itemView.getContext());
        StringBuilder sb = new StringBuilder();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(subTitle);
        int i5 = i;
        while (V.hasNext()) {
            MiddleModuleItem middleModuleItem = (MiddleModuleItem) V.next();
            if (middleModuleItem != null) {
                String imageUrl = middleModuleItem.getImageUrl();
                int imageWidth = middleModuleItem.getImageWidth();
                int imageHeight = middleModuleItem.getImageHeight();
                if (!TextUtils.isEmpty(imageUrl) && imageWidth > 0 && imageHeight > 0) {
                    i5 -= ScreenUtil.dip2px(imageWidth + 1);
                }
                TextPaint textPaint = new TextPaint();
                textPaint.setTextSize(ScreenUtil.dip2px(middleModuleItem.getTextSize()));
                CharSequence ellipsize = TextUtils.ellipsize((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(middleModuleItem.getText()).j(com.pushsdk.a.d), textPaint, i5, TextUtils.TruncateAt.END);
                if (TextUtils.isEmpty(ellipsize)) {
                    charSequence = com.pushsdk.a.d;
                } else {
                    charSequence = ellipsize.toString();
                }
                int measureText = i5 - ((int) textPaint.measureText(charSequence));
                int length = sb.length();
                sb.append(charSequence);
                int length2 = sb.length();
                int a2 = com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(middleModuleItem.getTextColor(), 0);
                d.h(length, length2, middleModuleItem.getTextSize());
                d.f(length, length2, a2);
                if (!TextUtils.isEmpty(imageUrl) && imageWidth > 0 && imageHeight > 0) {
                    sb.append("#");
                    int length3 = sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#");
                    int length4 = sb.length();
                    it = V;
                    i3 = measureText;
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075n5\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(length), Integer.valueOf(length2));
                    i4 = length;
                    d.n(length3, length4, new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(1.0f)));
                    sb.append("#");
                    com.xunmeng.pinduoduo.rich.span.j o = new j.a().c(imageUrl).e(ScreenUtil.dip2px(imageHeight)).d(ScreenUtil.dip2px(imageWidth)).l(ScreenUtil.dip2px(1.0f)).o();
                    int length5 = sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#");
                    length2 = sb.length();
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075n6\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(length5), Integer.valueOf(length2));
                    d.i(length5, length2, this.G, o);
                } else {
                    it = V;
                    i3 = measureText;
                    i4 = length;
                }
                final String jumpUrl = middleModuleItem.getJumpUrl();
                if (!TextUtils.isEmpty(jumpUrl)) {
                    d.n(i4, length2, new com.xunmeng.pinduoduo.rich.span.r(a2, a2, 0, new View.OnClickListener(this, jumpUrl) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.db

                        /* renamed from: a  reason: collision with root package name */
                        private final cs f24579a;
                        private final String b;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            this.f24579a.ab(this.b, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f24579a = this;
                            this.b = jumpUrl;
                        }
                    }));
                }
                i5 = i3;
                V = it;
            }
        }
        TextView textView = this.G;
        if (!TextUtils.isEmpty(sb.toString())) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        textView.setVisibility(i2);
        d.d(sb.toString());
        d.c();
        d.q(this.G);
    }

    private void t() {
        HashSet hashSet = new HashSet();
        hashSet.add(Integer.valueOf((int) R.id.pdd_res_0x7f0904dd));
        hashSet.add(Integer.valueOf((int) R.id.pdd_res_0x7f0909c6));
        hashSet.add(Integer.valueOf((int) R.id.pdd_res_0x7f091be2));
        hashSet.add(Integer.valueOf((int) R.id.pdd_res_0x7f091c4c));
        hashSet.add(Integer.valueOf((int) R.id.pdd_res_0x7f09047c));
        hashSet.add(Integer.valueOf((int) R.id.pdd_res_0x7f091e1c));
        com.xunmeng.pinduoduo.timeline.remindlist.d.aa.b(this.itemView, hashSet, false);
    }

    public void Y(final Remind remind) {
        int i;
        String str;
        int i2;
        com.xunmeng.pinduoduo.timeline.remindlist.view.r rVar;
        if (remind == null) {
            return;
        }
        t();
        this.T = remind;
        this.itemView.setTag(remind);
        if (remind.isHasSection()) {
            ViewStub viewStub = this.J;
            if (viewStub != null) {
                viewStub.setVisibility(0);
            }
            View view = this.K;
            if (view != null) {
                com.xunmeng.pinduoduo.social.common.util.as.k(view);
            }
            b();
        }
        this.U = n((LeftModuleData) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getLefArea()).j(new LeftModuleData()));
        int b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getRightArea()).h(Cdo.f24591a).j(1));
        android.support.constraint.a aVar = new android.support.constraint.a();
        aVar.a((ConstraintLayout) this.itemView);
        if (b == 2) {
            aVar.e(R.id.pdd_res_0x7f0904bf, 3, R.id.pdd_res_0x7f091762, 3, 0);
            aVar.e(R.id.pdd_res_0x7f0904bf, 4, R.id.pdd_res_0x7f091762, 4, 0);
            aVar.e(R.id.pdd_res_0x7f09047c, 2, 0, 2, RemindListConsts.j);
        } else {
            aVar.e(R.id.pdd_res_0x7f0904bf, 3, R.id.pdd_res_0x7f0909c6, 3, 0);
            aVar.g(R.id.pdd_res_0x7f0904bf, 4);
            aVar.e(R.id.pdd_res_0x7f09047c, 2, R.id.pdd_res_0x7f0904bf, 1, RemindListConsts.f);
        }
        aVar.c((ConstraintLayout) this.itemView);
        if (this.N != null && (rVar = this.P) != null) {
            rVar.d = new r.a(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.dp
                private final cs b;

                @Override // com.xunmeng.pinduoduo.timeline.remindlist.view.r.a
                public boolean a(Remind remind2, RightModuleData rightModuleData) {
                    return this.b.j(remind2, rightModuleData);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
            this.P.c = this.W;
            this.P.i(remind);
            this.S = this.P.b;
        }
        i(remind);
        int g = g(remind);
        if (g > 0) {
            i = RemindListConsts.g + g;
        } else {
            i = g;
        }
        int displayWidth = ((((((ScreenUtil.getDisplayWidth(this.itemView.getContext()) - this.U) - RemindListConsts.d) - RemindListConsts.e) - RemindListConsts.f) - i) - this.S) - RemindListConsts.j;
        if (b == 2) {
            displayWidth += this.S;
        }
        PLog.logI("remind_list.RemindUniversalTemplateViewHolder", "remind: " + remind.getRemindSn() + ", left module width: " + this.U + ", quick comment width: " + g + ", right module width: " + this.S + ", middle module width: " + displayWidth, "0");
        MiddleModuleData middleModuleData = (MiddleModuleData) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getMidArea()).j(new MiddleModuleData());
        MiddleModuleItem middleModuleItem = (MiddleModuleItem) com.xunmeng.pinduoduo.arch.foundation.b.f.c(middleModuleData.getTitle()).j(new MiddleModuleItem());
        this.C.setTag(remind);
        int r = r(middleModuleData, remind);
        int i3 = (g + displayWidth) - r;
        if (com.xunmeng.pinduoduo.timeline.remindlist.d.d.o(remind, this.itemView.getContext())) {
            i3 = displayWidth - r;
        }
        p(middleModuleItem, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(dq.f24592a).j(ImString.get(R.string.im_default_nickname)), i3);
        s(middleModuleData, displayWidth);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.F.getLayoutParams();
        layoutParams.topMargin = ScreenUtil.dip2px(7.0f);
        com.xunmeng.pinduoduo.rich.c.a aVar2 = new com.xunmeng.pinduoduo.rich.c.a(this, remind) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.dr
            private final cs b;
            private final Remind c;

            @Override // com.xunmeng.pinduoduo.rich.c.a
            public void a(View view2, String str2) {
                this.b.ag(this.c, view2, str2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = remind;
            }
        };
        User contentRelatedUser = remind.getContentRelatedUser();
        String str2 = ImString.get(R.string.im_default_nickname);
        if (contentRelatedUser != null) {
            str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(contentRelatedUser.getDisplayName()).j(str2);
        } else {
            str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(cv.f24573a).j(str2);
        }
        String str3 = str;
        Content content = middleModuleData.getContent();
        Content bottomContent = middleModuleData.getBottomContent();
        this.H.setTag(remind);
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.H.getLayoutParams();
        layoutParams2.topMargin = ScreenUtil.dip2px(6.0f);
        if (content != null) {
            layoutParams2.width = -2;
            layoutParams2.height = -2;
            this.H.setLayoutParams(layoutParams2);
            m(remind);
            if (com.xunmeng.pinduoduo.timeline.remindlist.d.d.u(content)) {
                this.H.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.cw

                    /* renamed from: a  reason: collision with root package name */
                    private final cs f24574a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f24574a.X(view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24574a = this;
                    }
                });
            }
            i2 = -2;
            this.H.c(content, displayWidth, str3, displayWidth, aVar2);
            if (com.xunmeng.pinduoduo.timeline.remindlist.d.d.x(content)) {
                layoutParams2.topMargin = ScreenUtil.dip2px(8.0f) - this.H.getPaddingTop();
                if (bottomContent == null && this.O.getChildCount() == 0) {
                    layoutParams.topMargin = (RemindListConsts.k + RemindListConsts.i) - this.H.getPaddingBottom();
                }
            }
        } else {
            i2 = -2;
            layoutParams2.width = 0;
            layoutParams2.height = 0;
            this.H.setLayoutParams(layoutParams2);
        }
        this.I.setTag(remind);
        ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.I.getLayoutParams();
        layoutParams3.topMargin = ScreenUtil.dip2px(8.0f);
        if (bottomContent != null) {
            layoutParams3.width = i2;
            layoutParams3.height = i2;
            if (com.xunmeng.pinduoduo.timeline.remindlist.constant.a.c(remind.getInteractionStorageType())) {
                layoutParams3.topMargin = ScreenUtil.dip2px(7.0f);
            }
            if (com.xunmeng.pinduoduo.timeline.remindlist.d.d.x(bottomContent)) {
                layoutParams3.topMargin = ScreenUtil.dip2px(8.0f) - this.I.getPaddingTop();
                if (this.O.getChildCount() == 0) {
                    layoutParams.topMargin = (RemindListConsts.k + RemindListConsts.i) - this.I.getPaddingBottom();
                }
            }
            this.I.setLayoutParams(layoutParams3);
            if (com.xunmeng.pinduoduo.timeline.remindlist.d.d.u(bottomContent)) {
                this.I.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.cx

                    /* renamed from: a  reason: collision with root package name */
                    private final cs f24575a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        this.f24575a.X(view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24575a = this;
                    }
                });
            }
            this.I.c(bottomContent, displayWidth, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(cy.f24576a).j(ImString.get(R.string.im_default_nickname)), displayWidth, aVar2);
        } else {
            layoutParams3.width = 0;
            layoutParams3.height = 0;
            this.I.setLayoutParams(layoutParams3);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.F, com.xunmeng.pinduoduo.social.topic.b.a.a(middleModuleData.getTimestamp(), com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000));
        this.F.setLayoutParams(layoutParams);
        o(remind);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ab(String str, View view) {
        com.xunmeng.pinduoduo.timeline.remindlist.d.d.c(this.itemView, this.z, str, null, this.T, "remind_list.RemindUniversalTemplateViewHolder");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ac(TitleTag titleTag, Remind remind, View view) {
        com.xunmeng.pinduoduo.timeline.remindlist.d.d.c(this.itemView, this.z, titleTag.getJumpUrl(), null, remind, "remind_list.RemindUniversalTemplateViewHolder");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ad(final Remind remind, final HideRemindInfo hideRemindInfo, final Activity activity, View view) {
        com.xunmeng.pinduoduo.timeline.remindlist.d.c.b(this.z, remind.getRemindSn(), remind.getInteractionStorageType()).pageElSn(7428035).click().track();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("remind_type", Integer.valueOf(remind.getInteractionStorageType()));
        jsonObject.addProperty("biz_id", hideRemindInfo.getGuideBizId());
        com.xunmeng.pinduoduo.timeline.remindlist.c.a.a().k(com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.z).h(dc.f24580a).j(null), jsonObject.toString(), new ModuleServiceCallback(this, activity, hideRemindInfo, remind) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.dd

            /* renamed from: a  reason: collision with root package name */
            private final cs f24581a;
            private final Activity b;
            private final HideRemindInfo c;
            private final Remind d;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f24581a.ae(this.b, this.c, this.d, (JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24581a = this;
                this.b = activity;
                this.c = hideRemindInfo;
                this.d = remind;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str, String str2) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ae(Activity activity, HideRemindInfo hideRemindInfo, Remind remind, JSONObject jSONObject) {
        if (jSONObject != null && com.xunmeng.pinduoduo.util.x.a(activity)) {
            ActivityToastUtil.showActivityToast(activity, hideRemindInfo.getHideRemindsToast());
            remind.setHideRemindInfo(null);
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.Q).f(de.b);
            return;
        }
        com.xunmeng.pinduoduo.timeline.b.bo.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ag(Remind remind, View view, String str) {
        com.xunmeng.pinduoduo.timeline.remindlist.d.d.c(this.itemView, this.z, str, h(remind, view, new HashMap()), remind, "remind_list.RemindUniversalTemplateViewHolder");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ai(View view) {
        if (this.itemView.getTag() instanceof Remind) {
            Remind remind = (Remind) this.itemView.getTag();
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind).h(di.f24585a).h(dj.f24586a).j(com.pushsdk.a.d);
            PLog.logI("remind_list.RemindUniversalTemplateViewHolder", "leftModuleData click: jumpUrl is " + str, "0");
            com.xunmeng.pinduoduo.timeline.remindlist.d.d.c(this.itemView, this.z, str, f(remind), remind, "remind_list.RemindUniversalTemplateViewHolder");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void al(final View view, final com.xunmeng.pinduoduo.timeline.remindlist.service.a aVar, ViewStub viewStub, final View view2) {
        this.K = view2;
        if (c()) {
            final com.xunmeng.pinduoduo.timeline.remindlist.d.a aVar2 = null;
            RemindListFragment remindListFragment = this.z;
            if (remindListFragment != null && remindListFragment.i()) {
                aVar2 = this.z.G();
            }
            if (aVar2 != null) {
                view.setOnLongClickListener(new View.OnLongClickListener(aVar2, view, view2, aVar) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.dk

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.timeline.remindlist.d.a f24587a;
                    private final View b;
                    private final View c;
                    private final com.xunmeng.pinduoduo.timeline.remindlist.service.a d;

                    @Override // android.view.View.OnLongClickListener
                    public boolean onLongClick(View view3) {
                        boolean onLongClick;
                        com.xunmeng.pinduoduo.timeline.remindlist.d.a aVar3 = this.f24587a;
                        View view4 = this.b;
                        onLongClick = aVar3.j(view4).k(this.c).l(this.d).onLongClick(view3);
                        return onLongClick;
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24587a = aVar2;
                        this.b = view;
                        this.c = view2;
                        this.d = aVar;
                    }
                });
            } else {
                view.setOnLongClickListener(com.xunmeng.pinduoduo.timeline.remindlist.d.d.b(view, view2, this.z, aVar));
            }
        }
    }

    protected int n(LeftModuleData leftModuleData) {
        int i;
        int i2;
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.D.getLayoutParams();
        if (leftModuleData.getImageWidth() > 0) {
            i = ScreenUtil.dip2px(leftModuleData.getImageHeight());
        } else {
            i = RemindListConsts.c;
        }
        layoutParams.width = i;
        if (leftModuleData.getImageHeight() > 0) {
            i2 = ScreenUtil.dip2px(leftModuleData.getImageHeight());
        } else {
            i2 = RemindListConsts.b;
        }
        layoutParams.height = i2;
        com.xunmeng.pinduoduo.social.common.util.e.e(this.D.getContext()).load(com.xunmeng.pinduoduo.arch.foundation.b.f.c(leftModuleData.getImageUrl()).j(com.pushsdk.a.d)).centerCrop().into(this.D);
        this.D.setOnClickListener(this.V);
        this.D.setLayoutParams(layoutParams);
        int i3 = 0;
        if (!TextUtils.isEmpty(leftModuleData.getImageIcon())) {
            com.xunmeng.pinduoduo.social.common.util.e.c(this.E.getContext()).load(com.xunmeng.pinduoduo.arch.foundation.b.f.c(leftModuleData.getImageIcon()).j(com.pushsdk.a.d)).centerCrop().imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).transform(new CircleAvatarTransform(this.E.getContext(), 0.0f, 0, ScreenUtil.dip2px(1.0f), -1)).into(this.E);
        }
        ImageView imageView = this.E;
        if (TextUtils.isEmpty(leftModuleData.getImageIcon())) {
            i3 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i3);
        return layoutParams.width;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public cs(final View view, WeakReference<RemindListFragment> weakReference, final com.xunmeng.pinduoduo.timeline.remindlist.service.a<Remind> aVar) {
        super(view);
        final com.xunmeng.pinduoduo.timeline.remindlist.d.a aVar2;
        this.V = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.ct

            /* renamed from: a  reason: collision with root package name */
            private final cs f24571a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24571a.ai(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24571a = this;
            }
        };
        this.W = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.cs.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (com.xunmeng.pinduoduo.util.aa.a()) {
                    return;
                }
                Context context = view2.getContext();
                if (!com.xunmeng.pinduoduo.util.x.a(context)) {
                    return;
                }
                Activity d = com.xunmeng.pinduoduo.util.x.d(context);
                if (!(d instanceof BaseActivity)) {
                    return;
                }
                BaseActivity baseActivity = (BaseActivity) d;
                if (cs.this.T == null || !(view2.getTag() instanceof RightModuleData)) {
                    return;
                }
                RightModuleData rightModuleData = (RightModuleData) view2.getTag();
                cs csVar = cs.this;
                Map<String, String> l = csVar.l(csVar.T);
                cs csVar2 = cs.this;
                if (csVar2.k(baseActivity, csVar2.T)) {
                    return;
                }
                String btnJumpUrl = rightModuleData.getBtnJumpUrl();
                if (TextUtils.isEmpty(btnJumpUrl)) {
                    btnJumpUrl = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(cs.this.T).h(ds.f24593a).j(com.pushsdk.a.d);
                }
                String str = btnJumpUrl;
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075n4\u0005\u0007%s", "0", str);
                com.xunmeng.pinduoduo.timeline.remindlist.d.d.c(cs.this.itemView, cs.this.z, str, l, cs.this.T, "remind_list.RemindUniversalTemplateViewHolder");
            }
        };
        this.f24569a = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.cu

            /* renamed from: a  reason: collision with root package name */
            private final cs f24572a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24572a.ah(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24572a = this;
            }
        };
        if ((view.getContext() instanceof BaseActivity) && weakReference != null && weakReference.get() != null) {
            this.z = weakReference.get();
        }
        com.xunmeng.pinduoduo.social.common.util.al.a(view.getContext()).g(R.color.pdd_res_0x7f060086).h(R.color.pdd_res_0x7f0602b7).p(view);
        this.C = (TextView) view.findViewById(R.id.pdd_res_0x7f091c4c);
        this.A = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f0904dd);
        this.B = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09047c);
        this.D = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.E = (ImageView) view.findViewById(R.id.pdd_res_0x7f09268c);
        this.F = (TextView) view.findViewById(R.id.pdd_res_0x7f091be2);
        view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.df

            /* renamed from: a  reason: collision with root package name */
            private final cs f24582a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24582a.X(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24582a = this;
            }
        });
        this.G = (TextView) view.findViewById(R.id.pdd_res_0x7f091bbe);
        this.H = (RichTextView) view.findViewById(R.id.tv_content);
        this.I = (RichTextView) view.findViewById(R.id.pdd_res_0x7f091762);
        this.L = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091ead);
        this.O = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f2b);
        ViewStub viewStub = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e87);
        this.J = viewStub;
        if (viewStub != null) {
            viewStub.setOnInflateListener(new ViewStub.OnInflateListener(this, view, aVar) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.dl

                /* renamed from: a  reason: collision with root package name */
                private final cs f24588a;
                private final View b;
                private final com.xunmeng.pinduoduo.timeline.remindlist.service.a c;

                @Override // android.view.ViewStub.OnInflateListener
                public void onInflate(ViewStub viewStub2, View view2) {
                    this.f24588a.al(this.b, this.c, viewStub2, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24588a = this;
                    this.b = view;
                    this.c = aVar;
                }
            });
        }
        ViewStub viewStub2 = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e82);
        this.Q = viewStub2;
        if (viewStub2 != null) {
            viewStub2.setOnInflateListener(new ViewStub.OnInflateListener(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.dm

                /* renamed from: a  reason: collision with root package name */
                private final cs f24589a;

                @Override // android.view.ViewStub.OnInflateListener
                public void onInflate(ViewStub viewStub3, View view2) {
                    this.f24589a.ak(viewStub3, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24589a = this;
                }
            });
        }
        this.M = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091bf3);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f0904bf);
        this.N = constraintLayout;
        if (c()) {
            RemindListFragment remindListFragment = this.z;
            if (remindListFragment == null || !remindListFragment.i()) {
                aVar2 = null;
            } else {
                aVar2 = this.z.G();
            }
            if (aVar2 != null) {
                view.setOnLongClickListener(new View.OnLongClickListener(aVar2, view, aVar) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.dn

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.timeline.remindlist.d.a f24590a;
                    private final View b;
                    private final com.xunmeng.pinduoduo.timeline.remindlist.service.a c;

                    @Override // android.view.View.OnLongClickListener
                    public boolean onLongClick(View view2) {
                        boolean onLongClick;
                        onLongClick = this.f24590a.j(this.b).k(null).l(this.c).onLongClick(view2);
                        return onLongClick;
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24590a = aVar2;
                        this.b = view;
                        this.c = aVar;
                    }
                });
            } else {
                view.setOnLongClickListener(com.xunmeng.pinduoduo.timeline.remindlist.d.d.b(view, null, this.z, aVar));
            }
        }
        if (constraintLayout != null) {
            this.P = new com.xunmeng.pinduoduo.timeline.remindlist.view.r(constraintLayout, this.z);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void X(View view) {
        if (view.getTag() instanceof Remind) {
            Remind remind = (Remind) view.getTag();
            if (com.xunmeng.pinduoduo.util.aa.a()) {
                return;
            }
            Map<String, String> e = e(remind);
            if (remind.getIsDeletedTimeline() == 1) {
                AlertDialogHelper.build(view.getContext()).title(Z()).showCloseBtn(true).confirm(ImString.get(R.string.app_social_common_comment_moment_deleted_dialog_confirm_btn_text)).cancelable(false).canceledOnTouchOutside(true).show();
            } else if (remind.getIsDeletedPost() == 1) {
                AlertDialogHelper.build(view.getContext()).title(aa()).showCloseBtn(true).confirm(ImString.get(R.string.app_social_common_comment_moment_deleted_dialog_confirm_btn_text)).cancelable(false).canceledOnTouchOutside(true).show();
            } else if (d(view, remind)) {
            } else {
                String jumpUrl = remind.getJumpUrl();
                if (!TextUtils.isEmpty(jumpUrl)) {
                    com.xunmeng.pinduoduo.timeline.remindlist.d.d.c(this.itemView, this.z, jumpUrl, e, remind, "remind_list.RemindUniversalTemplateViewHolder");
                }
            }
        }
    }

    protected String Z() {
        return ImString.get(R.string.app_social_common_comment_moment_not_exist_new);
    }

    protected String aa() {
        return ImString.get(R.string.app_social_common_comment_post_not_exist_new);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ah(View view) {
        if (view.getTag() instanceof Remind) {
            Remind remind = (Remind) this.itemView.getTag();
            String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getMidArea()).h(dg.f24583a).h(dh.f24584a).j(com.pushsdk.a.d);
            PLog.logI("remind_list.RemindUniversalTemplateViewHolder", "MiddleModule title click: jumpUrl is " + str, "0");
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.timeline.remindlist.d.d.c(this.itemView, this.z, str, null, remind, "remind_list.RemindUniversalTemplateViewHolder");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void ak(ViewStub viewStub, View view) {
        this.R = view;
    }

    protected boolean d(View view, Remind remind) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean j(Remind remind, RightModuleData rightModuleData) {
        return false;
    }

    protected boolean k(BaseActivity baseActivity, Remind remind) {
        return false;
    }

    protected Map<String, String> e(Remind remind) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Map<String, String> f(Remind remind) {
        return null;
    }

    protected int g(Remind remind) {
        return 0;
    }

    protected void i(Remind remind) {
    }

    protected Map<String, String> l(Remind remind) {
        return null;
    }

    protected void m(Remind remind) {
    }

    private boolean q() {
        return true;
    }

    protected void b() {
    }

    protected boolean c() {
        return true;
    }

    protected Map<String, String> h(Remind remind, View view, Map<String, String> map) {
        return null;
    }
}
