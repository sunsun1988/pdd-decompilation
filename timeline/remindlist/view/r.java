package com.xunmeng.pinduoduo.timeline.remindlist.view;

import android.graphics.drawable.ColorDrawable;
import android.support.constraint.ConstraintLayout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.social.common.view.PressAlphaLinearLayout;
import com.xunmeng.pinduoduo.timeline.remindlist.constant.RemindListConsts;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.Remind;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.RightModuleData;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    protected Remind f24672a = new Remind();
    public int b;
    public View.OnClickListener c;
    public a d;
    protected ViewStub e;
    protected ViewStub f;
    protected ViewStub g;
    protected ViewStub h;
    private final ConstraintLayout r;
    private final PDDFragment s;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        boolean a(Remind remind, RightModuleData rightModuleData);
    }

    public void m(FlexibleTextView flexibleTextView, RightModuleData rightModuleData, int i) {
        int i2;
        this.b = 0;
        ConstraintLayout constraintLayout = this.r;
        if (i > 0) {
            i2 = ScreenUtil.dip2px(i);
        } else {
            i2 = RemindListConsts.b;
        }
        constraintLayout.setMinHeight(i2);
        flexibleTextView.setVisibility(0);
        flexibleTextView.setMaxWidth(ScreenUtil.dip2px(rightModuleData.getTagMaxWidth()));
        flexibleTextView.getRender().as().f(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(rightModuleData.getTagBgColor(), -1)).i(ScreenUtil.dip2px(rightModuleData.getTagBorderWidth())).h(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(rightModuleData.getTagBorderColor(), -1)).a(ScreenUtil.dip2px(((Math.max(rightModuleData.getTagTextSize(), rightModuleData.getTagImageHeight()) + rightModuleData.getTagPaddingTop()) + rightModuleData.getTagPaddingBottom()) / 2.0f)).o();
        flexibleTextView.setPadding(ScreenUtil.dip2px(rightModuleData.getTagPaddingLeft()), ScreenUtil.dip2px(rightModuleData.getTagPaddingTop()), ScreenUtil.dip2px(rightModuleData.getTagPaddingRight()), ScreenUtil.dip2px(rightModuleData.getTagPaddingBottom()));
        int dip2px = (ScreenUtil.dip2px(rightModuleData.getTagMaxWidth()) - ScreenUtil.dip2px(rightModuleData.getTagPaddingLeft())) - ScreenUtil.dip2px(rightModuleData.getTagPaddingRight());
        this.b += ScreenUtil.dip2px(rightModuleData.getTagPaddingLeft() + rightModuleData.getTagPaddingRight());
        g.a d = com.xunmeng.pinduoduo.rich.g.d(this.r.getContext());
        StringBuilder sb = new StringBuilder();
        TextPaint paint = flexibleTextView.getPaint();
        paint.setTextSize(ScreenUtil.dip2px(rightModuleData.getTagTextSize()));
        if (TextUtils.isEmpty(rightModuleData.getTagImageUrl())) {
            u(rightModuleData, dip2px, d, sb, paint, 0);
        } else if (rightModuleData.isTagImageHead()) {
            com.xunmeng.pinduoduo.rich.span.e eVar = new com.xunmeng.pinduoduo.rich.span.e(flexibleTextView, rightModuleData.getTagImageUrl(), ScreenUtil.dip2px(rightModuleData.getTagImageWidth()), ScreenUtil.dip2px(rightModuleData.getTagImageHeight()), new com.bumptech.glide.load.resource.bitmap.h(this.r.getContext()));
            eVar.k(0, ScreenUtil.dip2px(rightModuleData.getTagImageTextMargin()));
            sb.append("#");
            d.n(0, com.xunmeng.pinduoduo.aop_defensor.l.m("#"), eVar);
            int dip2px2 = ScreenUtil.dip2px(rightModuleData.getTagImageWidth()) + ScreenUtil.dip2px(rightModuleData.getTagImageTextMargin());
            this.b += dip2px2;
            u(rightModuleData, dip2px - dip2px2, d, sb, paint, com.xunmeng.pinduoduo.aop_defensor.l.m("#"));
        } else {
            com.xunmeng.pinduoduo.rich.span.e eVar2 = new com.xunmeng.pinduoduo.rich.span.e(flexibleTextView, rightModuleData.getTagImageUrl(), ScreenUtil.dip2px(rightModuleData.getTagImageWidth()), ScreenUtil.dip2px(rightModuleData.getTagImageHeight()), new com.bumptech.glide.load.resource.bitmap.h(this.r.getContext()));
            eVar2.k(ScreenUtil.dip2px(rightModuleData.getTagImageTextMargin()), 0);
            int dip2px3 = ScreenUtil.dip2px(rightModuleData.getTagImageWidth()) + ScreenUtil.dip2px(rightModuleData.getTagImageTextMargin());
            this.b += dip2px3;
            u(rightModuleData, dip2px - dip2px3, d, sb, paint, 0);
            sb.append("#");
            d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), eVar2);
        }
        d.d(sb.toString()).c().q(flexibleTextView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.remindlist.view.r$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f24673a;

        static {
            int[] iArr = new int[RemindListConsts.RemindUniversalTemplateRightPartType.values().length];
            f24673a = iArr;
            try {
                iArr[RemindListConsts.RemindUniversalTemplateRightPartType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24673a[RemindListConsts.RemindUniversalTemplateRightPartType.TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24673a[RemindListConsts.RemindUniversalTemplateRightPartType.BUTTON.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24673a[RemindListConsts.RemindUniversalTemplateRightPartType.TAG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public void i(Remind remind) {
        if (!com.xunmeng.pinduoduo.util.x.c(this.s)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075nv", "0");
            this.b = 0;
            return;
        }
        this.f24672a = remind;
        a aVar = this.d;
        if (aVar != null && aVar.a(remind, remind.getRightArea())) {
            return;
        }
        RightModuleData rightArea = remind.getRightArea();
        if (!remind.isBtnOrigin() && remind.getRightAreaAfterClick() != null) {
            rightArea = remind.getRightAreaAfterClick();
        }
        if (rightArea == null) {
            this.r.setVisibility(8);
            return;
        }
        this.r.setVisibility(0);
        t(rightArea);
    }

    public void j(ConstraintLayout constraintLayout, RightModuleData rightModuleData, int i) {
        int i2;
        int i3;
        int i4;
        ConstraintLayout constraintLayout2 = this.r;
        if (i > 0) {
            i2 = ScreenUtil.dip2px(i);
        } else {
            i2 = RemindListConsts.f24613a;
        }
        constraintLayout2.setMinHeight(i2);
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(rightModuleData.getImageUrl()).j(com.pushsdk.a.d);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) constraintLayout.getLayoutParams();
        layoutParams.width = ScreenUtil.dip2px(rightModuleData.getImageWidth());
        layoutParams.height = ScreenUtil.dip2px(rightModuleData.getImageHeight());
        RoundedImageView roundedImageView = (RoundedImageView) constraintLayout.findViewById(R.id.pdd_res_0x7f090bd7);
        RoundedImageView roundedImageView2 = (RoundedImageView) constraintLayout.findViewById(R.id.pdd_res_0x7f090bd8);
        ImageView imageView = (ImageView) constraintLayout.findViewById(R.id.pdd_res_0x7f090b94);
        if (roundedImageView != null) {
            roundedImageView.setVisibility(0);
            roundedImageView.setBorderColor(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(rightModuleData.getImageBorderColor(), 0));
            roundedImageView.setBorderWidth(ScreenUtil.dip2px(rightModuleData.getImageBorderWidth()) * 1.0f);
            roundedImageView.setCornerRadius(ScreenUtil.dip2px(rightModuleData.getImageCornerRadius()));
            if (!TextUtils.isEmpty(str)) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            roundedImageView.setVisibility(i4);
            com.xunmeng.pinduoduo.social.common.util.e.a(this.r.getContext()).load(str).into(roundedImageView);
        }
        if (roundedImageView2 != null) {
            if (!TextUtils.isEmpty(rightModuleData.getImageMaskColor())) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            roundedImageView2.setVisibility(i3);
            roundedImageView2.setImageDrawable(new ColorDrawable(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(rightModuleData.getImageMaskColor(), 0)));
            roundedImageView2.setCornerRadius(ScreenUtil.dip2px(rightModuleData.getImageCornerRadius()));
        }
        if (imageView != null) {
            if (TextUtils.isEmpty(rightModuleData.getImageIconUrl())) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
                com.xunmeng.pinduoduo.social.common.util.e.d(this.r.getContext(), R.color.pdd_res_0x7f0602b7).load(rightModuleData.getImageIconUrl()).into(imageView);
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) imageView.getLayoutParams();
            layoutParams2.width = ScreenUtil.dip2px(rightModuleData.getImageIconWidth());
            layoutParams2.height = ScreenUtil.dip2px(rightModuleData.getImageIconHeight());
        }
        this.b = layoutParams.width;
    }

    public void k(TextView textView, RightModuleData rightModuleData, int i) {
        int i2;
        ConstraintLayout constraintLayout = this.r;
        if (i > 0) {
            i2 = ScreenUtil.dip2px(i);
        } else {
            i2 = RemindListConsts.f24613a;
        }
        constraintLayout.setMinHeight(i2);
        textView.setVisibility(0);
        textView.setTextSize(1, rightModuleData.getTextSize());
        textView.setMaxLines(rightModuleData.getMaxLine());
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) textView.getLayoutParams();
        layoutParams.width = ScreenUtil.dip2px(rightModuleData.getTextWidth());
        textView.setEllipsize(TextUtils.TruncateAt.END);
        if (rightModuleData.getGravity() == 1) {
            textView.setGravity(21);
        } else {
            textView.setGravity(17);
        }
        textView.setTextColor(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(rightModuleData.getTextColor(), 0));
        com.xunmeng.pinduoduo.rich.g.a(rightModuleData.getText()).c().q(textView);
        this.b = layoutParams.width;
    }

    public void l(FlexibleLinearLayout flexibleLinearLayout, RightModuleData rightModuleData, int i) {
        this.r.setMinHeight(ScreenUtil.dip2px(i));
        flexibleLinearLayout.removeAllViews();
        flexibleLinearLayout.setVisibility(0);
        FlexibleTextView flexibleTextView = new FlexibleTextView(flexibleLinearLayout.getContext());
        com.xunmeng.pinduoduo.rich.g.a(rightModuleData.getBtnText()).c().q(flexibleTextView);
        flexibleTextView.setTextSize(1, rightModuleData.getBtnTextSize());
        flexibleTextView.getRender().aN().a(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(rightModuleData.getBtnNormalTextColor(), 0)).b(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(rightModuleData.getBtnHighlightTextColor(), 0)).c();
        flexibleLinearLayout.getRender().as().f(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(rightModuleData.getBtnNormalBgColor(), 0)).j(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(rightModuleData.getBtnHighlightBgColor(), 0)).h(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(rightModuleData.getBtnBorderColor(), 0)).k(com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(rightModuleData.getBtnBorderColor(), 0)).i(ScreenUtil.dip2px(rightModuleData.getBtnBorderWidth())).l(ScreenUtil.dip2px(rightModuleData.getBtnBorderWidth())).a(ScreenUtil.dip2px(rightModuleData.getBtnCornerRadius())).o();
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) flexibleLinearLayout.getLayoutParams();
        layoutParams.width = ScreenUtil.dip2px(rightModuleData.getBtnWidth());
        layoutParams.height = ScreenUtil.dip2px(rightModuleData.getBtnHeight());
        if (rightModuleData.getGravity() == 1) {
            flexibleLinearLayout.setGravity(21);
        } else {
            flexibleLinearLayout.setGravity(17);
        }
        flexibleLinearLayout.addView(flexibleTextView, 0);
        flexibleLinearLayout.setTag(rightModuleData);
        flexibleLinearLayout.setOnClickListener(this.c);
        this.b = layoutParams.width;
        if (!TextUtils.isEmpty(rightModuleData.getBtnImageUrl())) {
            PressAlphaLinearLayout pressAlphaLinearLayout = new PressAlphaLinearLayout(flexibleLinearLayout.getContext(), null);
            ImageView imageView = new ImageView(flexibleLinearLayout.getContext());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(ScreenUtil.dip2px(rightModuleData.getBtnImageWidth()), ScreenUtil.dip2px(rightModuleData.getBtnImageHeight()));
            if (rightModuleData.isBtnImageHead()) {
                layoutParams2.rightMargin = ScreenUtil.dip2px(rightModuleData.getBtnImageTextMargin());
            } else {
                layoutParams2.leftMargin = ScreenUtil.dip2px(rightModuleData.getBtnImageTextMargin());
            }
            imageView.setLayoutParams(layoutParams2);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            com.xunmeng.pinduoduo.social.common.util.e.a(this.r.getContext()).load(rightModuleData.getBtnImageUrl()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).fitCenter().into(imageView);
            pressAlphaLinearLayout.addView(imageView);
            if (rightModuleData.isBtnImageHead()) {
                flexibleLinearLayout.addView(pressAlphaLinearLayout, 0);
            } else {
                flexibleLinearLayout.addView(pressAlphaLinearLayout, 1);
            }
        }
    }

    public r(ConstraintLayout constraintLayout, PDDFragment pDDFragment) {
        this.r = constraintLayout;
        this.s = pDDFragment;
        this.e = (ViewStub) constraintLayout.findViewById(R.id.pdd_res_0x7f091eb4);
        this.f = (ViewStub) constraintLayout.findViewById(R.id.pdd_res_0x7f091eb6);
        this.g = (ViewStub) constraintLayout.findViewById(R.id.pdd_res_0x7f091eb7);
        this.h = (ViewStub) constraintLayout.findViewById(R.id.pdd_res_0x7f091eb3);
    }

    private void t(final RightModuleData rightModuleData) {
        int b = com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f24673a, RemindListConsts.RemindUniversalTemplateRightPartType.getByValue(rightModuleData.getType()).ordinal());
        if (b != 1) {
            if (b != 2) {
                if (b != 3) {
                    if (b != 4) {
                        this.b = 0;
                        return;
                    }
                    this.g.setOnInflateListener(new ViewStub.OnInflateListener(this, rightModuleData) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.view.x

                        /* renamed from: a  reason: collision with root package name */
                        private final r f24679a;
                        private final RightModuleData b;

                        @Override // android.view.ViewStub.OnInflateListener
                        public void onInflate(ViewStub viewStub, View view) {
                            this.f24679a.n(this.b, viewStub, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f24679a = this;
                            this.b = rightModuleData;
                        }
                    });
                    FlexibleTextView flexibleTextView = (FlexibleTextView) this.g.getTag();
                    if (flexibleTextView != null) {
                        flexibleTextView.setVisibility(0);
                        m(flexibleTextView, rightModuleData, com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24672a.getLefArea()).h(y.f24680a).j(0)));
                    }
                    this.g.setVisibility(0);
                    return;
                }
                final int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24672a.getRightArea()).h(v.f24677a).j(0));
                this.h.setOnInflateListener(new ViewStub.OnInflateListener(this, rightModuleData, b2) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.view.w

                    /* renamed from: a  reason: collision with root package name */
                    private final r f24678a;
                    private final RightModuleData b;
                    private final int c;

                    @Override // android.view.ViewStub.OnInflateListener
                    public void onInflate(ViewStub viewStub, View view) {
                        this.f24678a.o(this.b, this.c, viewStub, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24678a = this;
                        this.b = rightModuleData;
                        this.c = b2;
                    }
                });
                FlexibleLinearLayout flexibleLinearLayout = (FlexibleLinearLayout) this.h.getTag();
                if (flexibleLinearLayout != null) {
                    flexibleLinearLayout.setVisibility(0);
                    l(flexibleLinearLayout, rightModuleData, b2);
                }
                this.h.setVisibility(0);
                return;
            }
            this.e.setOnInflateListener(new ViewStub.OnInflateListener(this, rightModuleData) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.view.t

                /* renamed from: a  reason: collision with root package name */
                private final r f24675a;
                private final RightModuleData b;

                @Override // android.view.ViewStub.OnInflateListener
                public void onInflate(ViewStub viewStub, View view) {
                    this.f24675a.p(this.b, viewStub, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24675a = this;
                    this.b = rightModuleData;
                }
            });
            TextView textView = (TextView) this.e.getTag();
            if (textView != null) {
                textView.setVisibility(0);
                k(textView, rightModuleData, com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24672a.getRightArea()).h(u.f24676a).j(0)));
            }
            this.e.setVisibility(0);
            return;
        }
        this.f.setOnInflateListener(new ViewStub.OnInflateListener(this, rightModuleData) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.view.s

            /* renamed from: a  reason: collision with root package name */
            private final r f24674a;
            private final RightModuleData b;

            @Override // android.view.ViewStub.OnInflateListener
            public void onInflate(ViewStub viewStub, View view) {
                this.f24674a.q(this.b, viewStub, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24674a = this;
                this.b = rightModuleData;
            }
        });
        ConstraintLayout constraintLayout = (ConstraintLayout) this.f.getTag();
        if (constraintLayout != null) {
            constraintLayout.setVisibility(0);
            j(constraintLayout, rightModuleData, rightModuleData.getImageHeight());
        }
        this.f.setVisibility(0);
    }

    private void u(RightModuleData rightModuleData, int i, g.a aVar, StringBuilder sb, TextPaint textPaint, int i2) {
        if (!TextUtils.isEmpty(rightModuleData.getTagText())) {
            CharSequence ellipsize = TextUtils.ellipsize(com.xunmeng.pinduoduo.rich.g.c(new SpannableString(rightModuleData.getTagText())).c().r(), textPaint, i, TextUtils.TruncateAt.END);
            sb.append(ellipsize);
            aVar.f(i2, sb.length(), com.xunmeng.pinduoduo.timeline.remindlist.d.aa.a(rightModuleData.getTagTextColor(), -16777216));
            aVar.h(i2, sb.length(), rightModuleData.getTagTextSize());
            textPaint.setTextSize(ScreenUtil.dip2px(rightModuleData.getTagTextSize()));
            this.b = (int) (this.b + textPaint.measureText(ellipsize, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(ellipsize)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(RightModuleData rightModuleData, ViewStub viewStub, View view) {
        viewStub.setTag(view);
        m((FlexibleTextView) view, rightModuleData, com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24672a.getLefArea()).h(z.f24681a).j(0)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(RightModuleData rightModuleData, int i, ViewStub viewStub, View view) {
        viewStub.setTag(view);
        l((FlexibleLinearLayout) view, rightModuleData, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(RightModuleData rightModuleData, ViewStub viewStub, View view) {
        viewStub.setTag(view);
        k((TextView) view, rightModuleData, com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f24672a.getRightArea()).h(aa.f24663a).j(0)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(RightModuleData rightModuleData, ViewStub viewStub, View view) {
        viewStub.setTag(view);
        j((ConstraintLayout) view, rightModuleData, rightModuleData.getImageHeight());
    }
}
