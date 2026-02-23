package com.xunmeng.pinduoduo.chat.foundation.utils;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.BreakTextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.entity.chat.EnrichBlock;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Size;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.datasdk.submsg.image.Photo;
import com.xunmeng.pinduoduo.drag.EasyTransitionOptions;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class aq {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f11364a;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends ClickableSpan {

        /* renamed from: a  reason: collision with root package name */
        EnrichBlock.RichElement f11366a;
        x<EnrichBlock.RichElement> b;
        private Context c;

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            EnrichBlock.RichElement richElement = this.f11366a;
            if (richElement != null && richElement.getClick_action() != null) {
                x<EnrichBlock.RichElement> xVar = this.b;
                if (xVar != null) {
                    xVar.a(this.f11366a, view);
                    return;
                }
                return;
            }
            PLog.logE(com.pushsdk.a.d, "\u0005\u00072YD", "0");
        }

        public a(Context context, EnrichBlock.RichElement richElement, x<EnrichBlock.RichElement> xVar) {
            this.f11366a = richElement;
            this.b = xVar;
            this.c = context;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            int a2;
            super.updateDrawState(textPaint);
            EnrichBlock.ElementStyle style = this.f11366a.getStyle();
            if (this.f11366a.getStyle().isUnder_score()) {
                textPaint.setUnderlineText(true);
            } else {
                textPaint.setUnderlineText(false);
            }
            if (style.isBold() && style.isItalic()) {
                textPaint.setTypeface(Typeface.defaultFromStyle(3));
            } else if (style.isBold()) {
                textPaint.setTypeface(Typeface.defaultFromStyle(1));
            } else if (style.isItalic()) {
                textPaint.setTypeface(Typeface.defaultFromStyle(2));
            }
            Context context = this.c;
            if (context != null) {
                a2 = context.getResources().getColor(R.color.pdd_res_0x7f0600c5);
            } else {
                a2 = com.xunmeng.pinduoduo.aop_defensor.h.a("#151516");
            }
            textPaint.setColor(j.b(style.getColor(), a2));
        }
    }

    public static Pair<View, Integer> b(final Context context, final EnrichBlock.RichElement richElement, boolean z) throws Exception {
        int dip2px;
        int i;
        int i2;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, richElement, new Byte(z ? (byte) 1 : (byte) 0)}, null, f11364a, true, 5170);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072YG", "0");
        if (richElement == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072YH", "0");
            return null;
        }
        final ImageView imageView = new ImageView(context);
        if (z) {
            i = ScreenUtil.getDisplayWidth(NewBaseApplication.c()) - ScreenUtil.dip2px(40.0f);
            dip2px = ScreenUtil.dip2px(20.0f);
        } else {
            dip2px = ScreenUtil.dip2px(12.0f);
            i = i(context);
        }
        PLog.logI("RichViewFactory", "richMessage: width:" + richElement.getStyle().getImg_width() + ",height:" + richElement.getStyle().getImg_height(), "0");
        if (richElement.getStyle().getImg_width() > 0) {
            i2 = (richElement.getStyle().getImg_height() * i) / richElement.getStyle().getImg_width();
        } else {
            i2 = i;
        }
        int i3 = i2 + dip2px;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(i, i3);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        GlideUtils.with(imageView.getContext()).load(richElement.getContent()).build().into(imageView);
        imageView.setLayoutParams(marginLayoutParams);
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072YI", "0");
        g(imageView, z);
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_rich_view_image_preview_5670", true)) {
            imageView.setOnClickListener(new View.OnClickListener(richElement, context, imageView) { // from class: com.xunmeng.pinduoduo.chat.foundation.utils.ar

                /* renamed from: a  reason: collision with root package name */
                private final EnrichBlock.RichElement f11367a;
                private final Context b;
                private final ImageView c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    aq.f(this.f11367a, this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11367a = richElement;
                    this.b = context;
                    this.c = imageView;
                }
            });
        }
        return new Pair<>(imageView, Integer.valueOf(i3));
    }

    public static Pair<View, Integer> c(Context context, final EnrichBlock.RichElement richElement, final x<EnrichBlock.RichElement> xVar, boolean z) throws Exception {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, richElement, xVar, new Byte(z ? (byte) 1 : (byte) 0)}, null, f11364a, true, 5171);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072YN", "0");
        if (richElement == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zc", "0");
            return null;
        }
        EnrichBlock.ElementStyle style = richElement.getStyle();
        Button button = new Button(context);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.chat.foundation.utils.aq.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                x xVar2 = x.this;
                if (xVar2 != null) {
                    xVar2.a(richElement, view);
                }
            }
        });
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setStroke(ScreenUtil.dip2px(0.5f), j.b(style.getBorder_color(), context.getResources().getColor(R.color.pdd_res_0x7f060089)));
        gradientDrawable.setColor(j.b(style.getBackground_color(), context.getResources().getColor(R.color.pdd_res_0x7f060089)));
        gradientDrawable.setCornerRadius(ScreenUtil.dip2px(4.0f));
        button.setBackgroundDrawable(gradientDrawable);
        button.setTextColor(j.b(style.getColor(), context.getResources().getColor(R.color.pdd_res_0x7f0600c5)));
        button.setTextSize(1, 14.0f);
        button.setText(richElement.getContent());
        button.setGravity(17);
        if (style.isBold() && style.isItalic()) {
            button.setTypeface(Typeface.defaultFromStyle(3));
        } else if (style.isBold()) {
            button.setTypeface(Typeface.defaultFromStyle(1));
        } else if (style.isItalic()) {
            button.setTypeface(Typeface.defaultFromStyle(2));
        } else {
            button.setTypeface(Typeface.defaultFromStyle(0));
        }
        button.setMaxLines(1);
        button.setPadding(ScreenUtil.dip2px(12.0f), 0, ScreenUtil.dip2px(12.0f), 0);
        int dip2px = ScreenUtil.dip2px(30.0f);
        button.setLayoutParams(new ViewGroup.MarginLayoutParams(-1, dip2px));
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zg", "0");
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        g(relativeLayout, z);
        relativeLayout.addView(button);
        return new Pair<>(relativeLayout, Integer.valueOf(dip2px));
    }

    public static Pair<View, Integer> d(View view, List<EnrichBlock.RichElement> list, x<EnrichBlock.RichElement> xVar, boolean z) throws Exception {
        BreakTextView breakTextView;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view, list, xVar, new Byte(z ? (byte) 1 : (byte) 0)}, null, f11364a, true, 5172);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zh", "0");
        if (list != null && view != null) {
            Context context = view.getContext();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (EnrichBlock.RichElement richElement : list) {
                if (richElement != null && PayChannel.IconContentVO.TYPE_TEXT.equals(richElement.getType())) {
                    int length = richElement.getContent().length();
                    richElement.setLastCharIndex(length);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(richElement.getContent());
                    spannableStringBuilder2.setSpan(new AbsoluteSizeSpan(16, true), 0, length, 34);
                    spannableStringBuilder2.setSpan(new a(context, richElement, xVar), 0, length, 33);
                    spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                }
            }
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_use_break_textview_ab_4920", false)) {
                breakTextView = new BreakTextView(context);
            } else {
                breakTextView = new TextView(context);
            }
            if (Build.VERSION.SDK_INT >= 23) {
                breakTextView.setBreakStrategy(0);
            }
            breakTextView.setIncludeFontPadding(false);
            breakTextView.setText(spannableStringBuilder);
            breakTextView.setTypeface(Typeface.MONOSPACE);
            breakTextView.setLineSpacing(ScreenUtil.dip2px(2.0f), 1.0f);
            breakTextView.setMovementMethod(LinkMovementMethod.getInstance());
            if (!z) {
                marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                marginLayoutParams.bottomMargin = ScreenUtil.dip2px(12.0f);
            } else {
                marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
                marginLayoutParams.bottomMargin = ScreenUtil.dip2px(20.0f);
            }
            breakTextView.setLayoutParams(marginLayoutParams);
            if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_fix_rich_text_height_5580", false)) {
                return new Pair<>(breakTextView, Integer.valueOf(h(breakTextView, breakTextView.getText().toString(), i(context)) + marginLayoutParams.bottomMargin + marginLayoutParams.topMargin));
            }
            return new Pair<>(breakTextView, 0);
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Zi", "0");
        return null;
    }

    public static Pair<View, Integer> e(List<EnrichBlock.RichElement> list, View view, x<EnrichBlock.RichElement> xVar, boolean z) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list, view, xVar, new Byte(z ? (byte) 1 : (byte) 0)}, null, f11364a, true, 5176);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        if (list == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0) {
            return null;
        }
        String type = ((EnrichBlock.RichElement) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getType();
        PLog.logI("RichViewFactory", "richMessage:first element type:" + type, "0");
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(PayChannel.IconContentVO.TYPE_TEXT, type)) {
            try {
                return d(view, list, xVar, z);
            } catch (Exception e) {
                PLog.logI("RichViewFactory", "decode textview error:" + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
                return null;
            }
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.R("button", type)) {
            try {
                return c(view.getContext(), list.get(0), xVar, z);
            } catch (Exception e2) {
                PLog.logI("RichViewFactory", "decode button error:" + com.xunmeng.pinduoduo.aop_defensor.l.s(e2), "0");
                return null;
            }
        } else if (!com.xunmeng.pinduoduo.aop_defensor.l.R("picture", type)) {
            return null;
        } else {
            try {
                return b(view.getContext(), list.get(0), z);
            } catch (Exception e3) {
                PLog.logI("RichViewFactory", "decode imageview error:" + com.xunmeng.pinduoduo.aop_defensor.l.s(e3), "0");
                return null;
            }
        }
    }

    private static void g(View view, boolean z) {
        int dip2px;
        if (com.android.efix.d.c(new Object[]{view, new Byte(z ? (byte) 1 : (byte) 0)}, null, f11364a, true, 5173).f1422a) {
            return;
        }
        if (z) {
            dip2px = ScreenUtil.dip2px(20.0f);
        } else {
            dip2px = ScreenUtil.dip2px(12.0f);
        }
        view.setPadding(0, 0, 0, dip2px);
    }

    private static int h(TextView textView, String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, str, new Integer(i)}, null, f11364a, true, 5175);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        return d.d(textView, str, i, Integer.MAX_VALUE, ScreenUtil.dip2px(2.0f), Layout.Alignment.ALIGN_NORMAL);
    }

    private static int i(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, f11364a, true, 5179);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (context == null) {
            return ScreenUtil.dip2px(234.0f);
        }
        return c.b(context) - (ScreenUtil.dip2px(12.0f) * 2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(EnrichBlock.RichElement richElement, Context context, ImageView imageView, View view) {
        Photo photo = new Photo();
        photo.setSize(new Size(richElement.getStyle().getImg_width(), richElement.getStyle().getImg_height()));
        photo.setUri(richElement.getContent());
        o.a(context, "EMPTY_SESSION_ID").p(EasyTransitionOptions.a(imageView)).e(0).o(new ArrayList<>(Collections.singleton(photo))).i(false).r();
    }
}
