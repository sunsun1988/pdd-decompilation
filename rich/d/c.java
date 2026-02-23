package com.xunmeng.pinduoduo.rich.d;

import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.support.v4.content.ContextCompat;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.entity.Content;
import com.xunmeng.pinduoduo.rich.entity.MiddleModuleItem;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.rich.service.IPxqIconService;
import com.xunmeng.pinduoduo.rich.span.n;
import com.xunmeng.pinduoduo.rich.span.p;
import com.xunmeng.pinduoduo.rich.span.r;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.o;
import com.xunmeng.router.Router;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public static final int f19936a = ScreenUtil.dip2px(32.0f);

    public static int b(List<MiddleModuleItem> list, g.a aVar, StringBuilder sb, TextView textView, int i, String str, int i2, final com.xunmeng.pinduoduo.rich.c.a aVar2) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        float f = 0.0f;
        int i3 = 0;
        String str2 = com.pushsdk.a.d;
        String str3 = null;
        final String str4 = null;
        float f2 = 0.0f;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        boolean z = false;
        int i19 = 0;
        while (V.hasNext()) {
            MiddleModuleItem middleModuleItem = (MiddleModuleItem) V.next();
            if (middleModuleItem == null) {
                return i3;
            }
            int type = middleModuleItem.getType();
            Iterator it = V;
            if (type != 1) {
                if (type != 3) {
                    if (type != 4) {
                        return 0;
                    }
                    i9 = e(middleModuleItem.getBgColor(), 0);
                    i10 = ScreenUtil.dip2px(middleModuleItem.getBgCornerRadius());
                    i13 = e(middleModuleItem.getBgBorderColor(), 0);
                    i11 = ScreenUtil.dip2px(middleModuleItem.getPaddingLeft());
                    i12 = ScreenUtil.dip2px(middleModuleItem.getPaddingRight());
                    f2 = ScreenUtil.dip2px(middleModuleItem.getBgHeight());
                    f = ScreenUtil.dip2px(middleModuleItem.getBgBorderWidth());
                } else {
                    str2 = middleModuleItem.getImageUrl();
                    i7 = ScreenUtil.dip2px(middleModuleItem.getImageWidth());
                    i14 = ScreenUtil.dip2px(middleModuleItem.getImageHeight());
                    i16 = e(middleModuleItem.getImageBorderColor(), 0);
                    i15 = ScreenUtil.dip2px(middleModuleItem.getImageBorderWidth());
                    i17 = ScreenUtil.dip2px(middleModuleItem.getImageCornerRadius());
                    i8 += ScreenUtil.dip2px(middleModuleItem.getRightMargin());
                    i5 = ScreenUtil.dip2px(middleModuleItem.getLeftMargin());
                }
            } else {
                String text = middleModuleItem.getText();
                if (middleModuleItem.isName()) {
                    text = TextUtils.isEmpty(str) ? ImString.get(R.string.im_default_nickname) : str;
                }
                if (TextUtils.isEmpty(text)) {
                    text = com.pushsdk.a.d;
                }
                i18 = e(middleModuleItem.getTextColor(), 0);
                i4 = ScreenUtil.dip2px(middleModuleItem.getTextSize());
                i19 = e(middleModuleItem.getTextHighlightColor(), 0);
                z = middleModuleItem.isTextBold();
                String jumpUrl = middleModuleItem.getJumpUrl();
                i8 += ScreenUtil.dip2px(middleModuleItem.getLeftMargin());
                i6 = ScreenUtil.dip2px(middleModuleItem.getRightMargin());
                str3 = text;
                str4 = jumpUrl;
            }
            V = it;
            i3 = 0;
        }
        textView.setTextSize(0, i4);
        CharSequence ellipsize = TextUtils.ellipsize(str3, textView.getPaint(), Math.max(f19936a, (((((i2 - i) - i5) - i6) - i7) - i8) - (i4 * 2)), TextUtils.TruncateAt.END);
        int i20 = i18;
        com.xunmeng.pinduoduo.rich.span.b a2 = com.xunmeng.pinduoduo.rich.span.b.s(textView).b(i5).c(i6).d(i9).e(i10).f(i11).g(i12).i(f).j(f2).h(i13).p(str2).k(i7).l(i14).m(i15).o(i16).n(i17).q(ellipsize).r(i4).s(i20).t(z).u(i8).a();
        if (a2 != null) {
            int length = sb.length();
            sb.append(ellipsize);
            int length2 = sb.length();
            aVar.n(length, length2, a2);
            if (!TextUtils.isEmpty(str4)) {
                aVar.n(length, length2, new r(i20, i19 == 0 ? i20 : i19, 0, new View.OnClickListener(aVar2, str4) { // from class: com.xunmeng.pinduoduo.rich.d.d

                    /* renamed from: a  reason: collision with root package name */
                    private final com.xunmeng.pinduoduo.rich.c.a f19937a;
                    private final String b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f19937a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(view, this.b) { // from class: com.xunmeng.pinduoduo.rich.d.l
                            private final View b;
                            private final String c;

                            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                            public void a(Object obj) {
                                ((com.xunmeng.pinduoduo.rich.c.a) obj).a(this.b, this.c);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.b = view;
                                this.c = r2;
                            }
                        });
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f19937a = aVar2;
                        this.b = str4;
                    }
                }));
                aVar.l(new p(e.b));
            }
        }
        return (int) (i5 + i6 + i7 + i8 + textView.getPaint().measureText(ellipsize, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(ellipsize)));
    }

    public static Layout f(TextView textView, CharSequence charSequence, int i) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new StaticLayout(charSequence, textView.getPaint(), (i - textView.getPaddingLeft()) - textView.getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, textView.getLineSpacingMultiplier(), textView.getLineSpacingExtra(), false);
        }
        return new StaticLayout(charSequence, textView.getPaint(), (i - textView.getPaddingLeft()) - textView.getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    public static CharSequence g(TextView textView, CharSequence charSequence, int i, int i2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (i2 != -1) {
            Layout f = f(textView, spannableStringBuilder, i);
            if (f.getLineCount() > i2) {
                int lineEnd = f.getLineEnd((i2 - 1) - 1);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder.subSequence(0, lineEnd));
                PLog.logI("RichTextViewUtils", "workingText: " + ((Object) spannableStringBuilder2), "0");
                spannableStringBuilder2.append(TextUtils.ellipsize(new SpannableStringBuilder(com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, lineEnd, com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence))), textView.getPaint(), (float) ((i - textView.getPaddingLeft()) - textView.getPaddingRight()), TextUtils.TruncateAt.END));
                spannableStringBuilder = spannableStringBuilder2;
            }
        }
        PLog.logI("RichTextViewUtils", "workingText: " + ((Object) spannableStringBuilder), "0");
        return spannableStringBuilder;
    }

    public static CharSequence h(String str, TextView textView, Content content, String str2, int i, int i2, com.xunmeng.pinduoduo.rich.c.a aVar) {
        int i3;
        TextView textView2;
        float f;
        int i4;
        int i5;
        int i6;
        g.a aVar2;
        int i7;
        final com.xunmeng.pinduoduo.rich.c.a aVar3;
        SparseArray sparseArray;
        int i8;
        String str3;
        StringBuilder sb;
        StringBuilder sb2;
        final com.xunmeng.pinduoduo.rich.c.a aVar4;
        int i9;
        g.a aVar5;
        int i10;
        String str4;
        List list;
        int i11;
        int i12;
        String str5;
        List list2;
        int i13;
        int i14;
        StringBuilder sb3;
        String str6;
        String str7;
        String str8;
        String str9;
        int i15;
        Content content2 = content;
        int i16 = i;
        com.xunmeng.pinduoduo.rich.c.a aVar6 = aVar;
        if (content2 == null) {
            return null;
        }
        String str10 = "0";
        PLog.logI(str, "setContent: middleModuleWidth = " + i16, "0");
        SparseArray sparseArray2 = new SparseArray();
        sparseArray2.clear();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(content.getElements());
        int i17 = 16;
        while (V.hasNext()) {
            MiddleModuleItem middleModuleItem = (MiddleModuleItem) V.next();
            if (middleModuleItem != null) {
                int textSize = middleModuleItem.getTextSize();
                if (textSize > 0) {
                    i17 = textSize;
                }
                List list3 = (List) sparseArray2.get(middleModuleItem.getClassification());
                if (list3 == null) {
                    list3 = new ArrayList();
                }
                list3.add(middleModuleItem);
                sparseArray2.put(middleModuleItem.getClassification(), list3);
            }
        }
        g.a d = com.xunmeng.pinduoduo.rich.g.d(textView.getContext());
        StringBuilder sb4 = new StringBuilder();
        p pVar = null;
        int color = textView.getPaint().getColor();
        boolean z = false;
        int i18 = 0;
        int i19 = 0;
        int i20 = 16;
        while (i19 < sparseArray2.size()) {
            List list4 = (List) sparseArray2.valueAt(i19);
            if (list4 == null || list4.isEmpty()) {
                i5 = i19;
                i6 = i20;
                aVar2 = d;
                i7 = i17;
                aVar3 = aVar6;
                sparseArray = sparseArray2;
                i8 = i16;
                str3 = str10;
                sb = sb4;
                color = color;
                pVar = pVar;
                i18 = i18;
            } else {
                int length = sb4.length();
                if (d(list4)) {
                    int i21 = i18;
                    i5 = i19;
                    i6 = i20;
                    sparseArray = sparseArray2;
                    i18 = i21 + b(list4, d, sb4, textView, i21, str2, i2, aVar);
                    color = color;
                    pVar = pVar;
                    aVar3 = aVar6;
                    str3 = str10;
                    aVar2 = d;
                    i7 = i17;
                    z = true;
                    i8 = i16;
                    sb = sb4;
                } else {
                    i5 = i19;
                    StringBuilder sb5 = sb4;
                    g.a aVar7 = d;
                    int i22 = i17;
                    sparseArray = sparseArray2;
                    int i23 = i18;
                    int i24 = color;
                    p pVar2 = pVar;
                    Iterator V2 = com.xunmeng.pinduoduo.aop_defensor.l.V(list4);
                    String str11 = com.pushsdk.a.d;
                    String str12 = com.pushsdk.a.d;
                    int i25 = i24;
                    p pVar3 = pVar2;
                    int i26 = i20;
                    int i27 = 0;
                    boolean z2 = z;
                    String str13 = str12;
                    String str14 = str13;
                    while (V2.hasNext()) {
                        MiddleModuleItem middleModuleItem2 = (MiddleModuleItem) V2.next();
                        if (middleModuleItem2 != null) {
                            int type = middleModuleItem2.getType();
                            if (type != 1) {
                                if (type != 2) {
                                    if (type != 3) {
                                        if (type != 4) {
                                            if (type != 5) {
                                                sb3 = sb5;
                                                str6 = str12;
                                                str5 = str11;
                                                list2 = list4;
                                                str7 = str13;
                                                str8 = str14;
                                                i15 = length;
                                                str9 = str10;
                                                aVar5 = aVar7;
                                                i14 = i22;
                                            } else {
                                                List<String> avatarList = middleModuleItem2.getAvatarList();
                                                if (avatarList != null && !avatarList.isEmpty()) {
                                                    int length2 = sb5.length();
                                                    StringBuilder sb6 = sb5;
                                                    sb6.append("#");
                                                    int length3 = sb6.length();
                                                    int dip2px = ScreenUtil.dip2px(middleModuleItem2.getLeftMargin());
                                                    int dip2px2 = ScreenUtil.dip2px(middleModuleItem2.getRightMargin());
                                                    int dip2px3 = ScreenUtil.dip2px(middleModuleItem2.getImageWidth());
                                                    int dip2px4 = ScreenUtil.dip2px(middleModuleItem2.getImageHeight());
                                                    int dip2px5 = ScreenUtil.dip2px(middleModuleItem2.getImageOffset());
                                                    int u = (com.xunmeng.pinduoduo.aop_defensor.l.u(avatarList) * dip2px3) - ((com.xunmeng.pinduoduo.aop_defensor.l.u(avatarList) - 1) * dip2px5);
                                                    str5 = str11;
                                                    list2 = list4;
                                                    i13 = i23;
                                                    g.a aVar8 = aVar7;
                                                    i9 = length;
                                                    aVar5 = aVar8;
                                                    i14 = i22;
                                                    com.xunmeng.pinduoduo.rich.span.a aVar9 = new com.xunmeng.pinduoduo.rich.span.a(textView, avatarList, middleModuleItem2.isImageLastMask(), ScreenUtil.dip2px(middleModuleItem2.getImageBorderWidth()), ContextCompat.getColor(textView.getContext(), R.color.pdd_res_0x7f060382), dip2px3, dip2px4, dip2px5, new com.xunmeng.pinduoduo.glide.d(textView.getContext(), ScreenUtil.dip2px(middleModuleItem2.getImageCornerRadius()), ScreenUtil.dip2px(middleModuleItem2.getImageBorderWidth()), e(middleModuleItem2.getImageBorderColor(), 0)));
                                                    aVar9.a(dip2px, dip2px2);
                                                    aVar5.n(length2, length3, aVar9);
                                                    i27 += dip2px + u + dip2px2;
                                                    i10 = i;
                                                    aVar4 = aVar;
                                                    str4 = str10;
                                                    str12 = str12;
                                                    str13 = str13;
                                                    str14 = str14;
                                                    sb2 = sb6;
                                                }
                                            }
                                        } else {
                                            sb3 = sb5;
                                            str6 = str12;
                                            str5 = str11;
                                            list2 = list4;
                                            str7 = str13;
                                            str8 = str14;
                                            str9 = str10;
                                            i14 = i22;
                                            g.a aVar10 = aVar7;
                                            int i28 = length;
                                            aVar5 = aVar10;
                                            int length4 = sb3.length();
                                            i15 = i28;
                                            aVar5.n(i15, length4, new n(e(middleModuleItem2.getBgColor(), 0), i15, length4).e(i23 + i27).a(e(middleModuleItem2.getBgBorderColor(), 0)).b(middleModuleItem2.getBgBorderWidth()).d(middleModuleItem2.getBgHeight()).c(middleModuleItem2.getBgCornerRadius()).h(middleModuleItem2.getPaddingTop()).i(middleModuleItem2.getPaddingBottom()).f(ScreenUtil.px2dip(i23) + middleModuleItem2.getPaddingLeft()).g(middleModuleItem2.getPaddingRight()));
                                        }
                                        i10 = i;
                                        aVar4 = aVar;
                                        i9 = i15;
                                        i11 = i23;
                                        str4 = str9;
                                        str12 = str6;
                                        str13 = str7;
                                        str14 = str8;
                                        sb2 = sb3;
                                        i12 = i14;
                                    } else {
                                        StringBuilder sb7 = sb5;
                                        String str15 = str12;
                                        str5 = str11;
                                        list2 = list4;
                                        String str16 = str13;
                                        String str17 = str14;
                                        int i29 = length;
                                        String str18 = str10;
                                        aVar5 = aVar7;
                                        int i30 = i22;
                                        int length5 = sb7.length();
                                        sb2 = sb7;
                                        sb2.append("#");
                                        int length6 = sb2.length();
                                        int dip2px6 = ScreenUtil.dip2px(middleModuleItem2.getLeftMargin());
                                        int dip2px7 = ScreenUtil.dip2px(middleModuleItem2.getRightMargin());
                                        int dip2px8 = ScreenUtil.dip2px(middleModuleItem2.getImageWidth());
                                        i9 = i29;
                                        int i31 = i23;
                                        com.xunmeng.pinduoduo.rich.span.e eVar = new com.xunmeng.pinduoduo.rich.span.e(textView, middleModuleItem2.getImageUrl(), dip2px8, ScreenUtil.dip2px(middleModuleItem2.getImageHeight()), new com.xunmeng.pinduoduo.glide.d(textView.getContext(), ScreenUtil.dip2px(middleModuleItem2.getImageCornerRadius()), ScreenUtil.dip2px(middleModuleItem2.getImageBorderWidth()), e(middleModuleItem2.getImageBorderColor(), 0)));
                                        eVar.k(dip2px6, dip2px7);
                                        aVar5.n(length5, length6, eVar);
                                        final String imageJumpUrl = middleModuleItem2.getImageJumpUrl();
                                        if (TextUtils.isEmpty(imageJumpUrl)) {
                                            aVar4 = aVar;
                                        } else {
                                            aVar4 = aVar;
                                            aVar5.n(length5, length6, new r(0, 0, 0, new View.OnClickListener(aVar4, imageJumpUrl) { // from class: com.xunmeng.pinduoduo.rich.d.f

                                                /* renamed from: a  reason: collision with root package name */
                                                private final com.xunmeng.pinduoduo.rich.c.a f19938a;
                                                private final String b;

                                                @Override // android.view.View.OnClickListener
                                                public void onClick(View view) {
                                                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f19938a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(view, this.b) { // from class: com.xunmeng.pinduoduo.rich.d.k
                                                        private final View b;
                                                        private final String c;

                                                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                                                        public void a(Object obj) {
                                                            ((com.xunmeng.pinduoduo.rich.c.a) obj).a(this.b, this.c);
                                                        }

                                                        /* JADX INFO: Access modifiers changed from: package-private */
                                                        {
                                                            this.b = view;
                                                            this.c = r2;
                                                        }
                                                    });
                                                }

                                                /* JADX INFO: Access modifiers changed from: package-private */
                                                {
                                                    this.f19938a = aVar4;
                                                    this.b = imageJumpUrl;
                                                }
                                            }));
                                            p pVar4 = new p(g.b);
                                            aVar5.l(pVar4);
                                            pVar3 = pVar4;
                                        }
                                        i27 += dip2px6 + dip2px8 + dip2px7;
                                        i10 = i;
                                        str4 = str18;
                                        str12 = str15;
                                        str13 = str16;
                                        str14 = str17;
                                        i11 = i31;
                                        i12 = i30;
                                        z2 = true;
                                    }
                                } else {
                                    sb2 = sb5;
                                    String str19 = str12;
                                    str5 = str11;
                                    list2 = list4;
                                    i13 = i23;
                                    aVar4 = aVar6;
                                    i14 = i22;
                                    g.a aVar11 = aVar7;
                                    i9 = length;
                                    aVar5 = aVar11;
                                    int length7 = sb2.length();
                                    sb2.append("#");
                                    int length8 = sb2.length();
                                    com.xunmeng.pinduoduo.app_base_ui.widget.f s = com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(e(middleModuleItem2.getIconColor(), 0)).o(ScreenUtil.dip2px(middleModuleItem2.getIconSize())).n(((IPxqIconService) Router.build("app_social_library_rich_icon_service").getModuleService(IPxqIconService.class)).getIconFontBasePathTypeface(textView.getContext())).q().r().s(c(middleModuleItem2.getIconFont()), 0);
                                    int dip2px9 = ScreenUtil.dip2px(middleModuleItem2.getIconSize());
                                    s.setBounds(0, ScreenUtil.dip2px(1.0f), dip2px9, dip2px9);
                                    com.xunmeng.pinduoduo.rich.span.f fVar = new com.xunmeng.pinduoduo.rich.span.f(s);
                                    int dip2px10 = ScreenUtil.dip2px(middleModuleItem2.getLeftMargin());
                                    int dip2px11 = ScreenUtil.dip2px(middleModuleItem2.getRightMargin());
                                    fVar.a(dip2px10, dip2px11);
                                    aVar5.n(length7, length8, fVar);
                                    i27 += dip2px10 + dip2px9 + dip2px11;
                                    i10 = i;
                                    str4 = str10;
                                    str12 = str19;
                                }
                                i11 = i13;
                                i12 = i14;
                            } else {
                                sb2 = sb5;
                                String str20 = str11;
                                List list5 = list4;
                                int i32 = i23;
                                aVar4 = aVar6;
                                String str21 = str10;
                                int i33 = i22;
                                g.a aVar12 = aVar7;
                                i9 = length;
                                aVar5 = aVar12;
                                int textSize2 = middleModuleItem2.getTextSize();
                                TextPaint textPaint = new TextPaint();
                                float f2 = textSize2;
                                textPaint.setTextSize(ScreenUtil.dip2px(f2));
                                textPaint.setFakeBoldText(middleModuleItem2.isTextBold());
                                int length9 = sb2.length();
                                if (middleModuleItem2.getLeftMargin() > 0) {
                                    sb2.append("#");
                                    int length10 = sb2.length();
                                    int dip2px12 = ScreenUtil.dip2px(middleModuleItem2.getLeftMargin());
                                    aVar5.n(length9, length10, new o(dip2px12));
                                    i27 += dip2px12;
                                }
                                String str22 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(middleModuleItem2.getText()).j(str20);
                                if (!middleModuleItem2.isName() || TextUtils.isEmpty(str2)) {
                                    i10 = i;
                                    str4 = str21;
                                    list = list5;
                                    i11 = i32;
                                } else {
                                    int max = Math.max(f19936a, (((i2 - i32) - middleModuleItem2.getLeftMargin()) - middleModuleItem2.getRightMargin()) - (ScreenUtil.dip2px(f2) * 2));
                                    i10 = i;
                                    list = list5;
                                    i11 = i32;
                                    if (b.e()) {
                                        max = s(list, i10, i11);
                                    }
                                    str4 = str21;
                                    PLog.logI("RichTextViewUtils", "lineWidth = " + i10 + ", currentSectionPositionStart = " + i11 + ", textMaxWidth = " + max, str4);
                                    CharSequence ellipsize = TextUtils.ellipsize(str2, textPaint, (float) max, TextUtils.TruncateAt.END);
                                    str22 = TextUtils.isEmpty(ellipsize) ? str20 : ellipsize.toString();
                                }
                                int length11 = sb2.length();
                                sb2.append(str22);
                                int length12 = sb2.length();
                                i27 += (int) i(textPaint, str22);
                                int e = e(middleModuleItem2.getTextColor(), 0);
                                i12 = i33;
                                if (textSize2 != i12) {
                                    str5 = str20;
                                    StringBuilder sb8 = new StringBuilder();
                                    list2 = list;
                                    sb8.append("setContent Different text size: contextTextSize = ");
                                    sb8.append(textSize2);
                                    sb8.append(", mainTextSize = ");
                                    sb8.append(i12);
                                    PLog.logI("RichTextViewUtils", sb8.toString(), str4);
                                    aVar5.n(length11, length12, new com.xunmeng.pinduoduo.rich.span.d(ScreenUtil.dip2px(f2), e, middleModuleItem2.isTextBold()));
                                } else {
                                    str5 = str20;
                                    list2 = list;
                                    aVar5.f(length11, length12, e);
                                    if (middleModuleItem2.isTextBold()) {
                                        aVar5.n(length11, length12, new com.xunmeng.pinduoduo.rich.span.k());
                                    }
                                }
                                if (middleModuleItem2.getRightMargin() > 0) {
                                    int length13 = sb2.length();
                                    sb2.append("#");
                                    int length14 = sb2.length();
                                    int dip2px13 = ScreenUtil.dip2px(middleModuleItem2.getRightMargin());
                                    aVar5.n(length13, length14, new o(dip2px13));
                                    i27 += dip2px13;
                                }
                                String textColor = middleModuleItem2.getTextColor();
                                i26 = textSize2;
                                i25 = e;
                                str13 = middleModuleItem2.getTextHighlightColor();
                                str14 = middleModuleItem2.getJumpUrl();
                                str12 = textColor;
                            }
                            i22 = i12;
                            sb5 = sb2;
                            i16 = i10;
                            i23 = i11;
                            str10 = str4;
                            str11 = str5;
                            list4 = list2;
                            aVar6 = aVar4;
                            int i34 = i9;
                            aVar7 = aVar5;
                            length = i34;
                        }
                        g.a aVar13 = aVar7;
                        i9 = length;
                        aVar5 = aVar13;
                        i16 = i;
                        aVar6 = aVar;
                        str10 = str10;
                        str12 = str12;
                        str13 = str13;
                        str14 = str14;
                        sb5 = sb5;
                        str11 = str11;
                        list4 = list4;
                        i23 = i23;
                        i22 = i22;
                        int i342 = i9;
                        aVar7 = aVar5;
                        length = i342;
                    }
                    String str23 = str12;
                    String str24 = str13;
                    final String str25 = str14;
                    aVar3 = aVar6;
                    str3 = str10;
                    i7 = i22;
                    i8 = i16;
                    sb = sb5;
                    g.a aVar14 = aVar7;
                    int i35 = length;
                    aVar2 = aVar14;
                    i18 = i23 + i27;
                    int length15 = sb.length();
                    if (TextUtils.isEmpty(str25) || TextUtils.isEmpty(str24) || TextUtils.isEmpty(str23)) {
                        z = z2;
                        i6 = i26;
                        color = i25;
                        pVar = pVar3;
                    } else {
                        aVar2.n(i35, length15, new r(e(str23, 0), e(str24, 0), 0, new View.OnClickListener(aVar3, str25) { // from class: com.xunmeng.pinduoduo.rich.d.h

                            /* renamed from: a  reason: collision with root package name */
                            private final com.xunmeng.pinduoduo.rich.c.a f19939a;
                            private final String b;

                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.f19939a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(view, this.b) { // from class: com.xunmeng.pinduoduo.rich.d.j
                                    private final View b;
                                    private final String c;

                                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                                    public void a(Object obj) {
                                        ((com.xunmeng.pinduoduo.rich.c.a) obj).a(this.b, this.c);
                                    }

                                    /* JADX INFO: Access modifiers changed from: package-private */
                                    {
                                        this.b = view;
                                        this.c = r2;
                                    }
                                });
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f19939a = aVar3;
                                this.b = str25;
                            }
                        }));
                        p pVar5 = new p(i.b);
                        aVar2.l(pVar5);
                        pVar = pVar5;
                        z = z2;
                        i6 = i26;
                        color = i25;
                    }
                }
            }
            i19 = i5 + 1;
            content2 = content;
            i17 = i7;
            d = aVar2;
            sb4 = sb;
            i16 = i8;
            str10 = str3;
            sparseArray2 = sparseArray;
            aVar6 = aVar3;
            i20 = i6;
        }
        p pVar6 = pVar;
        g.a aVar15 = d;
        int i36 = i16;
        int i37 = color;
        StringBuilder sb9 = sb4;
        content2.setTextSize(i20);
        if (TextUtils.isEmpty(sb9.toString())) {
            i3 = 8;
            textView2 = textView;
            f = 1.0f;
        } else {
            textView2 = textView;
            f = 1.0f;
            i3 = 0;
        }
        textView2.setVisibility(i3);
        textView2.setMaxLines(content.getMaxLine());
        textView2.setEllipsize(TextUtils.TruncateAt.END);
        textView2.setTextSize(1, content.getTextSize());
        textView2.setTextColor(i37);
        int dip2px14 = ScreenUtil.dip2px(content.getBorderWidth());
        int dip2px15 = ScreenUtil.dip2px(content.getBorderCornerRadius());
        int e2 = e(content.getBorderColor(), 0);
        int e3 = e(content.getBgColor(), 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(e3);
        gradientDrawable.setCornerRadius(dip2px15);
        gradientDrawable.setStroke(dip2px14, e2);
        textView2.setBackgroundDrawable(gradientDrawable);
        float paddingTop = content.getPaddingTop();
        if (z && paddingTop == 0.0f && AbTest.isTrue("ab_rich_text_image_default_padding_top", true)) {
            paddingTop = 0.5f;
        }
        textView2.setPadding(ScreenUtil.dip2px(content.getPaddingLeft()), ScreenUtil.dip2px(paddingTop), ScreenUtil.dip2px(content.getPaddingRight()), ScreenUtil.dip2px(content.getPaddingBottom()));
        textView2.setIncludeFontPadding(false);
        if (Build.VERSION.SDK_INT >= 28) {
            i4 = 1;
            textView2.setFallbackLineSpacing(!b.f());
        } else {
            i4 = 1;
        }
        textView2.setLineSpacing(Math.max(ScreenUtil.dip2px(content.getLineSpace() + i4), f), f);
        try {
            SpannableStringBuilder r = aVar15.d(sb9.toString()).c().r();
            textView2.setMovementMethod(pVar6);
            CharSequence g = g(textView2, r, i36, content.getMaxLine());
            textView2.setText(g);
            return g;
        } catch (Exception e4) {
            ThrowableExtension.printStackTrace(e4);
            SpannableStringBuilder r2 = aVar15.d(sb9.toString()).c().r();
            aVar15.d(sb9.toString()).c().q(textView2);
            return r2;
        }
    }

    public static float i(Paint paint, String str) {
        if (paint != null && !TextUtils.isEmpty(str)) {
            return com.xunmeng.pinduoduo.aop_defensor.h.b(paint, str);
        }
        return 0.0f;
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        try {
            return String.valueOf((char) Integer.parseInt(str, 16));
        } catch (Exception unused) {
            return com.pushsdk.a.d;
        }
    }

    public static boolean d(List<MiddleModuleItem> list) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 3) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        while (V.hasNext()) {
            MiddleModuleItem middleModuleItem = (MiddleModuleItem) V.next();
            if (middleModuleItem == null) {
                return false;
            }
            int type = middleModuleItem.getType();
            if (type != 1) {
                if (type != 3) {
                    if (type != 4) {
                        return false;
                    }
                    z3 = true;
                } else {
                    z2 = true;
                }
            } else {
                z = true;
            }
        }
        if (!z || !z2 || !z3) {
            return false;
        }
        return true;
    }

    public static int e(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return i;
        }
        try {
            return Color.parseColor(str);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return i;
        }
    }

    private static int s(List<MiddleModuleItem> list, int i, int i2) {
        int dip2px;
        int i3;
        List<String> avatarList;
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        int i4 = 0;
        while (V.hasNext()) {
            MiddleModuleItem middleModuleItem = (MiddleModuleItem) V.next();
            if (middleModuleItem != null) {
                int dip2px2 = ScreenUtil.dip2px(middleModuleItem.getLeftMargin());
                int dip2px3 = ScreenUtil.dip2px(middleModuleItem.getRightMargin());
                int type = middleModuleItem.getType();
                if (type != 1) {
                    if (type != 2) {
                        if (type != 3) {
                            if (type == 5 && (avatarList = middleModuleItem.getAvatarList()) != null && !avatarList.isEmpty()) {
                                int dip2px4 = ScreenUtil.dip2px(middleModuleItem.getImageWidth());
                                ScreenUtil.dip2px(middleModuleItem.getImageHeight());
                                i3 = dip2px2 + ((com.xunmeng.pinduoduo.aop_defensor.l.u(avatarList) * dip2px4) - ((com.xunmeng.pinduoduo.aop_defensor.l.u(avatarList) - 1) * ScreenUtil.dip2px(middleModuleItem.getImageOffset())));
                                i4 += i3 + dip2px3;
                            }
                        } else {
                            dip2px = ScreenUtil.dip2px(middleModuleItem.getImageWidth());
                        }
                    } else {
                        dip2px = ScreenUtil.dip2px(middleModuleItem.getIconSize());
                    }
                    i3 = dip2px2 + dip2px;
                    i4 += i3 + dip2px3;
                } else if (middleModuleItem.isName()) {
                    i4 += dip2px2 + dip2px3;
                    ScreenUtil.dip2px(middleModuleItem.getTextSize());
                } else {
                    TextPaint textPaint = new TextPaint();
                    textPaint.setTextSize(ScreenUtil.dip2px(middleModuleItem.getTextSize()));
                    i4 += ((int) i(textPaint, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(middleModuleItem.getText()).j(com.pushsdk.a.d))) + dip2px2 + dip2px3;
                }
            }
        }
        return Math.max(f19936a, (i - i2) - i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void p(boolean z) {
    }
}
