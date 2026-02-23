package com.xunmeng.pinduoduo.social.common.view.template;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleRelativeLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.amui.flexibleview.a.a;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.rich.span.j;
import com.xunmeng.pinduoduo.social.common.entity.ImgBriefEntity;
import com.xunmeng.pinduoduo.social.common.entity.UniversalTemplateTrackInfo;
import com.xunmeng.pinduoduo.social.common.entity.template.ComplexElementDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalElementDef;
import com.xunmeng.pinduoduo.social.common.util.bj;
import com.xunmeng.pinduoduo.social.common.util.by;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class HorizontalCardTypeView extends FlexibleRelativeLayout {
    private ImageView A;
    private FlexibleView B;
    private FlexibleRelativeLayout C;
    private DynamicTagsView D;
    private TextAreaTypeView E;
    private TextAreaTypeView F;
    private RelativeLayout G;
    private DynamicTagsView H;
    private DynamicTagsView I;
    private RelativeLayout J;
    private TextView K;
    private TextAreaTypeView L;
    private ComplexElementDef M;
    private ComplexElementDef N;
    private ComplexElementDef O;
    private Boolean P;

    /* renamed from: a  reason: collision with root package name */
    protected com.xunmeng.pinduoduo.social.common.view.template.a.a f22210a;
    protected int b;
    protected String c;
    protected String d;
    protected boolean e;
    protected String f;
    protected int g;
    protected String h;
    protected String i;
    protected UniversalTemplateTrackInfo j;
    private FlexibleView x;
    private FrameLayout y;
    private RoundedImageView z;

    public HorizontalCardTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void ab() {
        this.b = 0;
        this.c = com.pushsdk.a.d;
        this.d = com.pushsdk.a.d;
        this.e = false;
        this.f = null;
        this.g = -1;
        this.h = null;
        this.i = null;
        this.j = null;
        this.M = null;
        this.N = null;
        this.O = null;
    }

    protected abstract boolean l();

    protected abstract int m();

    protected abstract int n();

    protected abstract Map<String, String> o();

    protected abstract EventTrackSafetyUtils.Builder p();

    protected abstract void q();

    private void R(ComplexElementDef complexElementDef, int i) {
        this.D.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.D.getLayoutParams();
        layoutParams.topMargin = 0;
        int marginTop = complexElementDef.getMarginTop();
        if (marginTop > 0) {
            layoutParams.topMargin = ScreenUtil.dip2px(marginTop);
        }
        this.D.setLayoutParams(layoutParams);
        this.D.a(complexElementDef, i, l(), -1);
    }

    private void S(TextAreaTypeView textAreaTypeView, ComplexElementDef complexElementDef, int i) {
        if (textAreaTypeView == null) {
            return;
        }
        textAreaTypeView.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textAreaTypeView.getLayoutParams();
        layoutParams.topMargin = 0;
        int marginTop = complexElementDef.getMarginTop();
        if (marginTop > 0) {
            layoutParams.topMargin = ScreenUtil.dip2px(marginTop);
        }
        textAreaTypeView.setLayoutParams(layoutParams);
        int clipStrategy = complexElementDef.getClipStrategy();
        int lineLimit = complexElementDef.getLineLimit();
        if (lineLimit <= 0) {
            lineLimit = 1;
        }
        textAreaTypeView.setMaxLines(lineLimit);
        com.xunmeng.pinduoduo.social.common.view.template.b.a textViewRender = textAreaTypeView.getTextViewRender();
        textViewRender.d(complexElementDef).e(p());
        TextUtils.TruncateAt truncateAt = null;
        if (clipStrategy == 1) {
            textViewRender.h(i).g(1);
            if (1 == lineLimit) {
                truncateAt = TextUtils.TruncateAt.END;
            }
            textAreaTypeView.setEllipsize(truncateAt);
        } else if (clipStrategy == 2) {
            textAreaTypeView.setEllipsize(null);
        } else if (clipStrategy == 3) {
            textAreaTypeView.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            textViewRender.h(Integer.MAX_VALUE).g(0);
            if (1 == lineLimit) {
                truncateAt = TextUtils.TruncateAt.END;
            }
            textAreaTypeView.setEllipsize(truncateAt);
        }
        textViewRender.j();
    }

    private void V(ComplexElementDef complexElementDef, TextView textView) {
        if (complexElementDef == null) {
            textView.setVisibility(8);
            return;
        }
        List<UniversalElementDef> content = complexElementDef.getContent();
        int lineLimit = complexElementDef.getLineLimit();
        int marginTop = complexElementDef.getMarginTop();
        if (content != null && !content.isEmpty()) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(content);
            while (V.hasNext()) {
                UniversalElementDef universalElementDef = (UniversalElementDef) V.next();
                if (universalElementDef != null) {
                    String type = universalElementDef.getType();
                    if (!TextUtils.isEmpty(type)) {
                        if (TextUtils.equals(type, PayChannel.IconContentVO.TYPE_TEXT)) {
                            String text = universalElementDef.getText();
                            int fontSize = universalElementDef.getFontSize();
                            String fontColor = universalElementDef.getFontColor();
                            String fontWeight = universalElementDef.getFontWeight();
                            if (!TextUtils.isEmpty(text) && fontSize != 0) {
                                SpannableString spannableString = new SpannableString(text);
                                spannableString.setSpan(new AbsoluteSizeSpan(fontSize, true), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(text), 33);
                                spannableString.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.social.common.util.c.m(fontColor, -15395562)), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(text), 33);
                                if (ac()) {
                                    if (TextUtils.equals(fontWeight, "bold")) {
                                        spannableString.setSpan(new StyleSpan(1), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(text), 33);
                                    } else if (TextUtils.equals(fontWeight, "medium")) {
                                        spannableString.setSpan(new com.xunmeng.pinduoduo.social.common.s.c(), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(text), 33);
                                    }
                                }
                                spannableStringBuilder.append((CharSequence) spannableString);
                            }
                        } else if (TextUtils.equals(type, "space")) {
                            int width = universalElementDef.getWidth();
                            if (width > 0) {
                                SpannableString spannableString2 = new SpannableString(" ");
                                spannableString2.setSpan(new com.xunmeng.pinduoduo.widget.o(ScreenUtil.dip2px(width)), 0, spannableString2.length(), 33);
                                spannableStringBuilder.append((CharSequence) spannableString2);
                            }
                        } else if (TextUtils.equals(type, "image")) {
                            String imgUrl = universalElementDef.getImgUrl();
                            int imgWidth = universalElementDef.getImgWidth();
                            int imgHeight = universalElementDef.getImgHeight();
                            if (!TextUtils.isEmpty(imgUrl) && imgWidth > 0 && imgHeight > 0) {
                                j.a d = new j.a().c(imgUrl).e(ScreenUtil.dip2px(imgHeight)).d(ScreenUtil.dip2px(imgWidth));
                                d.i(new com.bumptech.glide.load.resource.bitmap.i(getContext()));
                                com.xunmeng.pinduoduo.rich.span.e eVar = new com.xunmeng.pinduoduo.rich.span.e(textView, d.o());
                                SpannableString spannableString3 = new SpannableString(" ");
                                spannableString3.setSpan(eVar, 0, spannableString3.length(), 33);
                                spannableStringBuilder.append((CharSequence) spannableString3);
                            }
                        } else if (TextUtils.equals(type, "iconfont")) {
                            String iconValue = universalElementDef.getIconValue();
                            int fontSize2 = universalElementDef.getFontSize();
                            int m = com.xunmeng.pinduoduo.social.common.util.c.m(universalElementDef.getFontColor(), -15395562);
                            if (!TextUtils.isEmpty(iconValue) && fontSize2 != 0) {
                                float f = fontSize2;
                                com.xunmeng.pinduoduo.app_base_ui.widget.f s = com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(m).o(ScreenUtil.dip2px(f)).n(by.a(getContext())).q().r().s(iconValue, 0);
                                int dip2px = ScreenUtil.dip2px(1.0f);
                                int dip2px2 = ScreenUtil.dip2px(f);
                                s.setBounds(0, 0, dip2px2, dip2px2);
                                com.xunmeng.pinduoduo.rich.span.f fVar = new com.xunmeng.pinduoduo.rich.span.f(s);
                                fVar.a(0, dip2px);
                                SpannableString spannableString4 = new SpannableString(" ");
                                spannableString4.setSpan(fVar, 0, spannableString4.length(), 33);
                                spannableStringBuilder.append((CharSequence) spannableString4);
                            }
                        }
                    }
                }
            }
            if (!spannableStringBuilder.toString().isEmpty()) {
                textView.setVisibility(0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) textView.getLayoutParams();
                layoutParams.topMargin = ScreenUtil.dip2px(marginTop);
                textView.setLayoutParams(layoutParams);
                if (lineLimit <= 0) {
                    lineLimit = 1;
                }
                textView.setMaxLines(lineLimit);
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, spannableStringBuilder);
                return;
            }
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(8);
    }

    private void aa() {
        this.y.setVisibility(8);
        this.z.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.A, 8);
        this.B.setVisibility(8);
        this.C.setVisibility(8);
        this.D.setVisibility(8);
        TextAreaTypeView textAreaTypeView = this.E;
        if (textAreaTypeView != null) {
            textAreaTypeView.setVisibility(8);
        }
        TextAreaTypeView textAreaTypeView2 = this.F;
        if (textAreaTypeView2 != null) {
            textAreaTypeView2.setVisibility(8);
        }
        this.G.setVisibility(8);
        this.H.setVisibility(8);
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        this.K.setVisibility(8);
        this.L.setVisibility(8);
    }

    private boolean ac() {
        boolean z;
        if (this.P == null) {
            if (com.xunmeng.pinduoduo.social.common.util.y.C() && com.xunmeng.pinduoduo.social.common.view.a.a.a()) {
                z = true;
            } else {
                z = false;
            }
            this.P = Boolean.valueOf(z);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.P);
    }

    public void k(UniversalDetailConDef universalDetailConDef) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        aa();
        ab();
        if (universalDetailConDef == null) {
            setVisibility(8);
            return;
        }
        this.b = com.xunmeng.pinduoduo.social.common.util.c.m(universalDetailConDef.getBgColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#f8f8f8"));
        this.c = universalDetailConDef.getLinkUrl();
        this.d = universalDetailConDef.getClickToast();
        this.e = universalDetailConDef.isCanFav();
        this.f = universalDetailConDef.getGoodsId();
        this.g = universalDetailConDef.getGoodsStatus();
        this.h = universalDetailConDef.getMallId();
        this.i = universalDetailConDef.getBrandId();
        this.j = com.xunmeng.pinduoduo.social.common.util.ae.b(universalDetailConDef);
        ImgBriefEntity image = universalDetailConDef.getImage();
        List<ComplexElementDef> complexContent = universalDetailConDef.getComplexContent();
        if (image == null && com.xunmeng.pinduoduo.social.common.util.a.c(complexContent)) {
            setVisibility(8);
            return;
        }
        a.C0344a as = getRender().as();
        String outerBgColor = universalDetailConDef.getOuterBgColor();
        if (!TextUtils.isEmpty(outerBgColor)) {
            i = com.xunmeng.pinduoduo.social.common.util.c.m(outerBgColor, -1);
        } else {
            i = -1;
        }
        as.f(i);
        as.b(ScreenUtil.dip2px(universalDetailConDef.getRadiusTopLeft())).c(ScreenUtil.dip2px(universalDetailConDef.getRadiusTopRight())).d(ScreenUtil.dip2px(universalDetailConDef.getRadiusBottomLeft())).e(ScreenUtil.dip2px(universalDetailConDef.getRadiusBottomRight())).o();
        int dip2px = ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingLeft());
        int dip2px2 = ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingRight());
        int dip2px3 = ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingTop());
        int dip2px4 = ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingBottom());
        int m = m();
        if (1 == m) {
            setPadding(dip2px, dip2px3, dip2px2, dip2px4);
        } else {
            setPadding(0, 0, 0, 0);
        }
        this.C.getRender().as().f(this.b).o();
        this.y.setBackgroundColor(this.b);
        int dip2px5 = ScreenUtil.dip2px(8.0f);
        if (this.b == i && dip2px > 0 && dip2px2 > 0) {
            dip2px5 = 0;
        }
        this.C.setPadding(ScreenUtil.dip2px(8.0f), 0, dip2px5, 0);
        if (image != null) {
            boolean isMask = image.isMask();
            String imgUrl = image.getImgUrl();
            String subImgUrl = image.getSubImgUrl();
            i2 = image.getFinalImgWidth();
            int finalImgHeight = image.getFinalImgHeight();
            this.y.setVisibility(0);
            this.C.setVisibility(0);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.y.getLayoutParams();
            float f = i2;
            layoutParams.width = ScreenUtil.dip2px(f);
            float f2 = finalImgHeight;
            layoutParams.height = ScreenUtil.dip2px(f2);
            if (1 == m) {
                dip2px = 0;
            }
            layoutParams.leftMargin = dip2px;
            if (1 == m) {
                i3 = 0;
            } else {
                i3 = dip2px3;
            }
            layoutParams.topMargin = i3;
            if (1 == m) {
                i4 = 0;
            } else {
                i4 = dip2px4;
            }
            layoutParams.bottomMargin = i4;
            this.y.setLayoutParams(layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.C.getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = ScreenUtil.dip2px(f2);
            if (1 == m) {
                dip2px2 = 0;
            }
            layoutParams2.rightMargin = dip2px2;
            if (1 == m) {
                i5 = 0;
            } else {
                i5 = dip2px3;
            }
            layoutParams2.topMargin = i5;
            if (1 == m) {
                i6 = 0;
            } else {
                i6 = dip2px4;
            }
            layoutParams2.bottomMargin = i6;
            this.C.setLayoutParams(layoutParams2);
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.x.getLayoutParams();
            layoutParams3.width = -1;
            int dip2px6 = ScreenUtil.dip2px(f2);
            if (1 == m) {
                i7 = 0;
            } else {
                i7 = dip2px3 + dip2px4;
            }
            layoutParams3.height = dip2px6 + i7;
            this.x.setLayoutParams(layoutParams3);
            this.z.setVisibility(0);
            GlideUtils.Builder centerCrop = com.xunmeng.pinduoduo.social.common.util.e.c(getContext()).load(imgUrl).centerCrop();
            centerCrop.imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN);
            centerCrop.build().into(this.z);
            FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams4.width = ScreenUtil.dip2px(f);
            layoutParams4.height = ScreenUtil.dip2px(f2);
            this.z.setLayoutParams(layoutParams4);
            this.B.setLayoutParams(layoutParams4);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.A, 0);
            GlideUtils.Builder centerCrop2 = com.xunmeng.pinduoduo.social.common.util.e.d(getContext(), R.color.pdd_res_0x7f060089).load(subImgUrl).centerCrop();
            centerCrop2.imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN);
            centerCrop2.build().into(this.A);
            this.A.setLayoutParams(layoutParams4);
            FlexibleView flexibleView = this.B;
            if (isMask) {
                i8 = 0;
            } else {
                i8 = 8;
            }
            flexibleView.setVisibility(i8);
        } else {
            i2 = 0;
        }
        if (com.xunmeng.pinduoduo.social.common.util.a.c(complexContent)) {
            return;
        }
        int i9 = 0;
        int max = Math.max(ScreenUtil.getDisplayWidth(getContext()) - ScreenUtil.dip2px((i2 + 74.0f) + 16.0f), 0);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < com.xunmeng.pinduoduo.aop_defensor.l.u(complexContent); i10++) {
            ComplexElementDef complexElementDef = (ComplexElementDef) com.xunmeng.pinduoduo.aop_defensor.l.y(complexContent, i10);
            if (complexElementDef != null) {
                String position = complexElementDef.getPosition();
                if (!TextUtils.isEmpty(position)) {
                    if (TextUtils.equals(position, "top")) {
                        if (i9 == 0) {
                            R(complexElementDef, max);
                        } else if (i9 == 1) {
                            this.M = complexElementDef;
                            S(this.E, complexElementDef, max);
                        } else if (i9 == 2) {
                            this.N = complexElementDef;
                            S(this.F, complexElementDef, max);
                        }
                        i9++;
                    } else if (TextUtils.equals(position, "middle")) {
                        arrayList.add(complexElementDef);
                    } else if (TextUtils.equals(position, "bottom")) {
                        arrayList2.add(complexElementDef);
                    }
                }
            }
        }
        T(arrayList, max);
        U(arrayList2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(int i, Intent intent) {
        com.xunmeng.pinduoduo.social.common.view.template.a.a aVar = this.f22210a;
        if (aVar != null) {
            aVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(String str, int i, boolean z, Map map) {
        W(this.L, this.O, str, i, z, map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void v(String str, int i, boolean z, Map map) {
        W(this.F, this.N, str, i, z, map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(String str, int i, boolean z, Map map) {
        W(this.E, this.M, str, i, z, map);
    }

    public HorizontalCardTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.g = -1;
        Q(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c0573, (ViewGroup) this, true));
    }

    private void Q(View view) {
        this.x = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091ed2);
        this.y = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090684);
        this.z = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909a7);
        this.A = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909a8);
        this.B = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091ed3);
        this.C = (FlexibleRelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913a3);
        this.D = (DynamicTagsView) view.findViewById(R.id.pdd_res_0x7f090dc6);
        TextAreaTypeView textAreaTypeView = (TextAreaTypeView) view.findViewById(R.id.pdd_res_0x7f0916fb);
        this.E = textAreaTypeView;
        if (textAreaTypeView != null) {
            textAreaTypeView.setTextAreaTypeCallback(new TextAreaTypeView.a(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.b
                private final HorizontalCardTypeView d;

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void a(String str, int i, boolean z, Map map) {
                    this.d.w(str, i, z, map);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.d = this;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void b(int i) {
                    s.a(this, i);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void c(TextView textView, String str) {
                    s.b(this, textView, str);
                }
            });
        }
        TextAreaTypeView textAreaTypeView2 = (TextAreaTypeView) view.findViewById(R.id.pdd_res_0x7f0916fc);
        this.F = textAreaTypeView2;
        if (this.E != null) {
            textAreaTypeView2.setTextAreaTypeCallback(new TextAreaTypeView.a(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.c
                private final HorizontalCardTypeView d;

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void a(String str, int i, boolean z, Map map) {
                    this.d.v(str, i, z, map);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.d = this;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void b(int i) {
                    s.a(this, i);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void c(TextView textView, String str) {
                    s.b(this, textView, str);
                }
            });
        }
        this.G = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913a2);
        this.H = (DynamicTagsView) view.findViewById(R.id.pdd_res_0x7f090dc4);
        this.I = (DynamicTagsView) view.findViewById(R.id.pdd_res_0x7f090dc5);
        this.J = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913a1);
        this.K = (TextView) view.findViewById(R.id.pdd_res_0x7f0916f9);
        TextAreaTypeView textAreaTypeView3 = (TextAreaTypeView) view.findViewById(R.id.pdd_res_0x7f0916fa);
        this.L = textAreaTypeView3;
        if (textAreaTypeView3 != null) {
            textAreaTypeView3.setTextAreaTypeCallback(new TextAreaTypeView.a(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.d
                private final HorizontalCardTypeView d;

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void a(String str, int i, boolean z, Map map) {
                    this.d.u(str, i, z, map);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.d = this;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void b(int i) {
                    s.a(this, i);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void c(TextView textView, String str) {
                    s.b(this, textView, str);
                }
            });
        }
        setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.e

            /* renamed from: a  reason: collision with root package name */
            private final HorizontalCardTypeView f22234a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f22234a.s(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22234a = this;
            }
        });
        setOnLongClickListener(new View.OnLongClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.f

            /* renamed from: a  reason: collision with root package name */
            private final HorizontalCardTypeView f22235a;

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view2) {
                return this.f22235a.r(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22235a = this;
            }
        });
        setContentDescription(ImString.getStringForAop(getResources(), R.string.app_social_common_horizontal_card_content_desc));
    }

    private void T(List<ComplexElementDef> list, int i) {
        if (list.isEmpty()) {
            this.G.setVisibility(8);
            this.H.setVisibility(8);
            this.I.setVisibility(8);
            return;
        }
        this.G.setVisibility(0);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 1) {
            this.H.setVisibility(0);
            this.I.setVisibility(0);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.H.getLayoutParams();
            layoutParams.topMargin = 0;
            int marginTop = ((ComplexElementDef) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getMarginTop();
            if (marginTop > 0) {
                layoutParams.topMargin = ScreenUtil.dip2px(marginTop);
            }
            this.H.setLayoutParams(layoutParams);
            this.H.a((ComplexElementDef) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0), i, l(), n());
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams2.topMargin = 0;
            int marginTop2 = ((ComplexElementDef) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1)).getMarginTop();
            if (marginTop2 > 0) {
                layoutParams2.topMargin = ScreenUtil.dip2px(marginTop2);
            }
            this.I.setLayoutParams(layoutParams2);
            this.I.a((ComplexElementDef) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1), i, l(), n());
            return;
        }
        this.H.setVisibility(0);
        this.I.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.H.getLayoutParams();
        layoutParams3.topMargin = 0;
        int marginTop3 = ((ComplexElementDef) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getMarginTop();
        if (marginTop3 > 0) {
            layoutParams3.topMargin = ScreenUtil.dip2px(marginTop3);
        }
        this.H.setLayoutParams(layoutParams3);
        this.H.a((ComplexElementDef) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0), i, l(), n());
    }

    private void U(List<ComplexElementDef> list) {
        if (list.isEmpty()) {
            this.J.setVisibility(8);
            return;
        }
        this.J.setVisibility(0);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            ComplexElementDef complexElementDef = (ComplexElementDef) V.next();
            if (complexElementDef != null) {
                String align = complexElementDef.getAlign();
                if (!TextUtils.isEmpty(align)) {
                    if (TextUtils.equals(align, "left")) {
                        V(complexElementDef, this.K);
                    } else if (TextUtils.equals(align, "right")) {
                        this.O = complexElementDef;
                        S(this.L, complexElementDef, Integer.MAX_VALUE);
                    }
                }
            }
        }
    }

    private void W(TextAreaTypeView textAreaTypeView, ComplexElementDef complexElementDef, String str, int i, boolean z, Map<String, String> map) {
        Activity a2;
        boolean z2;
        EventTrackSafetyUtils.Builder with;
        Activity a3;
        if (TextUtils.isEmpty(str)) {
            if (complexElementDef == null) {
                return;
            }
            if (textAreaTypeView != null && textAreaTypeView.d()) {
                z2 = true;
            } else {
                z2 = false;
            }
            String linkUrl = complexElementDef.getLinkUrl();
            if ((!z2 || z) && !TextUtils.isEmpty(linkUrl)) {
                Map<String, String> map2 = null;
                UniversalTemplateTrackInfo c = com.xunmeng.pinduoduo.social.common.util.ae.c(complexElementDef);
                int jumpType = complexElementDef.getJumpType();
                if (ci.aX()) {
                    with = p();
                } else {
                    with = EventTrackSafetyUtils.with(getContext());
                }
                if (with != null && c != null && c.clickTrackRequired()) {
                    map2 = with.pageElSn(c.getPageElSn()).append(com.xunmeng.pinduoduo.social.common.util.ae.e(c.getParams())).click().track();
                }
                if (1 != jumpType && 4 != jumpType) {
                    if (2 == jumpType) {
                        RouterService.getInstance().go(getContext(), linkUrl, map2);
                        return;
                    }
                    return;
                }
                Context context = getContext();
                if (com.xunmeng.pinduoduo.util.x.a(context) && (a3 = com.xunmeng.pinduoduo.social.common.util.au.a(context)) != null) {
                    bj.a(a3, linkUrl, "HorizontalCardTypeView");
                }
            }
        } else if (1 != i && 4 != i) {
            if (2 == i) {
                RouterService.getInstance().go(getContext(), str, map);
            }
        } else {
            Context context2 = getContext();
            if (com.xunmeng.pinduoduo.util.x.a(context2) && (a2 = com.xunmeng.pinduoduo.social.common.util.au.a(context2)) != null) {
                bj.a(a2, str, "HorizontalCardTypeView");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean r(View view) {
        int i;
        if (com.xunmeng.pinduoduo.util.aa.a() || this.f22210a == null || TextUtils.isEmpty(this.f) || -1 == (i = this.g) || !this.e) {
            return false;
        }
        this.f22210a.a(this.x, this.f, i);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (!TextUtils.isEmpty(this.d)) {
            ToastUtil.showCustomToast(this.d);
            return;
        }
        com.xunmeng.pinduoduo.api_router.interfaces.d t = new com.xunmeng.pinduoduo.api_router.interfaces.d(getContext(), this.c).t(o());
        t.y(new RouterService.a(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.g
            private final HorizontalCardTypeView b;

            @Override // com.xunmeng.pinduoduo.api_router.interfaces.RouterService.a
            public void a(int i, Intent intent) {
                this.b.t(i, intent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        RouterService.getInstance().go(t);
        com.xunmeng.pinduoduo.social.common.view.template.a.a aVar = this.f22210a;
        if (aVar != null) {
            aVar.b(getContext(), this.f);
        }
        q();
    }

    public void setCardTemplateCallback(com.xunmeng.pinduoduo.social.common.view.template.a.a aVar) {
        this.f22210a = aVar;
    }
}
