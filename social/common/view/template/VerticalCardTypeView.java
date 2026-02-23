package com.xunmeng.pinduoduo.social.common.view.template;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.support.constraint.ConstraintLayout;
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
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class VerticalCardTypeView extends FlexibleConstraintLayout {
    private FlexibleView H;
    private FrameLayout I;
    private RoundedImageView J;
    private ImageView K;
    private FlexibleView L;
    private FlexibleLinearLayout M;
    private DynamicTagsView N;
    private TextAreaTypeView O;
    private RelativeLayout P;
    private TextView Q;
    private TextAreaTypeView R;
    private ComplexElementDef S;
    private ComplexElementDef T;
    private Boolean U;
    protected com.xunmeng.pinduoduo.social.common.view.template.a.a n;
    protected int o;
    protected String p;
    protected String q;
    protected boolean r;
    protected String s;
    protected int t;
    protected String u;
    protected String v;
    protected UniversalTemplateTrackInfo w;

    public VerticalCardTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void af() {
        this.o = 0;
        this.p = com.pushsdk.a.d;
        this.q = com.pushsdk.a.d;
        this.r = false;
        this.s = null;
        this.t = -1;
        this.u = null;
        this.v = null;
        this.w = null;
        this.S = null;
        this.T = null;
    }

    protected abstract EventTrackSafetyUtils.Builder A();

    protected abstract void B();

    protected abstract boolean y();

    protected abstract Map<String, String> z();

    private void W(ComplexElementDef complexElementDef, int i) {
        this.N.setVisibility(0);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.N.getLayoutParams();
        layoutParams.topMargin = 0;
        int marginTop = complexElementDef.getMarginTop();
        if (marginTop > 0) {
            layoutParams.topMargin = ScreenUtil.dip2px(marginTop);
        }
        this.N.setLayoutParams(layoutParams);
        this.N.a(complexElementDef, i, y(), -1);
    }

    private void aa(TextAreaTypeView textAreaTypeView, ComplexElementDef complexElementDef, int i) {
        TextUtils.TruncateAt truncateAt;
        if (textAreaTypeView == null) {
            return;
        }
        textAreaTypeView.setVisibility(0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textAreaTypeView.getLayoutParams();
        marginLayoutParams.topMargin = 0;
        int marginTop = complexElementDef.getMarginTop();
        if (marginTop > 0) {
            marginLayoutParams.topMargin = ScreenUtil.dip2px(marginTop);
        }
        textAreaTypeView.setLayoutParams(marginLayoutParams);
        int lineLimit = complexElementDef.getLineLimit();
        if (lineLimit <= 0) {
            lineLimit = 1;
        }
        textAreaTypeView.setMaxLines(lineLimit);
        if (1 == lineLimit) {
            truncateAt = TextUtils.TruncateAt.END;
        } else {
            truncateAt = null;
        }
        textAreaTypeView.setEllipsize(truncateAt);
        int clipStrategy = complexElementDef.getClipStrategy();
        com.xunmeng.pinduoduo.social.common.view.template.b.a textViewRender = textAreaTypeView.getTextViewRender();
        textViewRender.d(complexElementDef).e(A());
        if (clipStrategy == 1) {
            textViewRender.h(i).g(1);
        } else {
            textViewRender.h(Integer.MAX_VALUE).g(0);
        }
        textViewRender.j();
    }

    private void ac(ComplexElementDef complexElementDef, TextView textView) {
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
                                if (ag()) {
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

    private void ae() {
        this.I.setVisibility(8);
        this.J.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.K, 8);
        this.L.setVisibility(8);
        this.N.setVisibility(8);
        TextAreaTypeView textAreaTypeView = this.O;
        if (textAreaTypeView != null) {
            textAreaTypeView.setVisibility(8);
        }
        this.P.setVisibility(8);
        this.Q.setVisibility(8);
        this.R.setVisibility(8);
    }

    private boolean ag() {
        boolean z;
        if (this.U == null) {
            if (com.xunmeng.pinduoduo.social.common.util.y.C() && com.xunmeng.pinduoduo.social.common.view.a.a.a()) {
                z = true;
            } else {
                z = false;
            }
            this.U = Boolean.valueOf(z);
        }
        return com.xunmeng.pinduoduo.aop_defensor.p.g(this.U);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(int i, Intent intent) {
        com.xunmeng.pinduoduo.social.common.view.template.a.a aVar = this.n;
        if (aVar != null) {
            aVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(String str, int i, boolean z, Map map) {
        ad(this.R, this.T, str, i, z, map);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(String str, int i, boolean z, Map map) {
        ad(this.O, this.S, str, i, z, map);
    }

    public VerticalCardTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.t = -1;
        V(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c057e, (ViewGroup) this, true));
    }

    private void V(View view) {
        this.H = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091ed6);
        this.I = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090687);
        this.J = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909ab);
        this.K = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909ac);
        this.L = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091ed7);
        this.M = (FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f090dcb);
        this.N = (DynamicTagsView) view.findViewById(R.id.pdd_res_0x7f090dcc);
        TextAreaTypeView textAreaTypeView = (TextAreaTypeView) view.findViewById(R.id.pdd_res_0x7f091705);
        this.O = textAreaTypeView;
        if (textAreaTypeView != null) {
            textAreaTypeView.setTextAreaTypeCallback(new TextAreaTypeView.a(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.aj
                private final VerticalCardTypeView d;

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void a(String str, int i, boolean z, Map map) {
                    this.d.G(str, i, z, map);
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
        this.P = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913a8);
        this.Q = (TextView) view.findViewById(R.id.pdd_res_0x7f091703);
        TextAreaTypeView textAreaTypeView2 = (TextAreaTypeView) view.findViewById(R.id.pdd_res_0x7f091704);
        this.R = textAreaTypeView2;
        if (textAreaTypeView2 != null) {
            textAreaTypeView2.setTextAreaTypeCallback(new TextAreaTypeView.a(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.ak
                private final VerticalCardTypeView d;

                @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
                public void a(String str, int i, boolean z, Map map) {
                    this.d.F(str, i, z, map);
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
        setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.al

            /* renamed from: a  reason: collision with root package name */
            private final VerticalCardTypeView f22222a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f22222a.D(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22222a = this;
            }
        });
        setOnLongClickListener(new View.OnLongClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.am

            /* renamed from: a  reason: collision with root package name */
            private final VerticalCardTypeView f22223a;

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view2) {
                return this.f22223a.C(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22223a = this;
            }
        });
    }

    private void ab(List<ComplexElementDef> list) {
        if (list.isEmpty()) {
            this.P.setVisibility(8);
            return;
        }
        this.P.setVisibility(0);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            ComplexElementDef complexElementDef = (ComplexElementDef) V.next();
            if (complexElementDef != null) {
                String align = complexElementDef.getAlign();
                if (!TextUtils.isEmpty(align)) {
                    if (TextUtils.equals(align, "left")) {
                        ac(complexElementDef, this.Q);
                    } else if (TextUtils.equals(align, "right")) {
                        this.T = complexElementDef;
                        aa(this.R, complexElementDef, Integer.MAX_VALUE);
                    }
                }
            }
        }
    }

    private void ad(TextAreaTypeView textAreaTypeView, ComplexElementDef complexElementDef, String str, int i, boolean z, Map<String, String> map) {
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
                    with = A();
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
                    bj.a(a3, linkUrl, "VerticalCardTypeView");
                }
            }
        } else if (1 != i && 4 != i) {
            if (2 == i) {
                RouterService.getInstance().go(getContext(), str, map);
            }
        } else {
            Context context2 = getContext();
            if (com.xunmeng.pinduoduo.util.x.a(context2) && (a2 = com.xunmeng.pinduoduo.social.common.util.au.a(context2)) != null) {
                bj.a(a2, str, "VerticalCardTypeView");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean C(View view) {
        int i;
        if (com.xunmeng.pinduoduo.util.aa.a() || this.n == null || TextUtils.isEmpty(this.s) || -1 == (i = this.t) || !this.r) {
            return false;
        }
        this.n.a(this.H, this.s, i);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        if (!TextUtils.isEmpty(this.q)) {
            ToastUtil.showCustomToast(this.q);
            return;
        }
        com.xunmeng.pinduoduo.api_router.interfaces.d t = new com.xunmeng.pinduoduo.api_router.interfaces.d(getContext(), this.p).t(z());
        t.y(new RouterService.a(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.an
            private final VerticalCardTypeView b;

            @Override // com.xunmeng.pinduoduo.api_router.interfaces.RouterService.a
            public void a(int i, Intent intent) {
                this.b.E(i, intent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        RouterService.getInstance().go(t);
        com.xunmeng.pinduoduo.social.common.view.template.a.a aVar = this.n;
        if (aVar != null) {
            aVar.b(getContext(), this.s);
        }
        B();
    }

    public void x(UniversalDetailConDef universalDetailConDef, float f) {
        ae();
        af();
        int i = 8;
        if (universalDetailConDef == null) {
            setVisibility(8);
            return;
        }
        this.o = com.xunmeng.pinduoduo.social.common.util.c.m(universalDetailConDef.getBgColor(), com.xunmeng.pinduoduo.aop_defensor.h.a("#f8f8f8"));
        this.p = universalDetailConDef.getLinkUrl();
        this.q = universalDetailConDef.getClickToast();
        this.r = universalDetailConDef.isCanFav();
        this.s = universalDetailConDef.getGoodsId();
        this.t = universalDetailConDef.getGoodsStatus();
        this.u = universalDetailConDef.getMallId();
        this.v = universalDetailConDef.getBrandId();
        this.w = com.xunmeng.pinduoduo.social.common.util.ae.b(universalDetailConDef);
        ImgBriefEntity image = universalDetailConDef.getImage();
        List<ComplexElementDef> complexContent = universalDetailConDef.getComplexContent();
        if (image == null && com.xunmeng.pinduoduo.social.common.util.a.c(complexContent)) {
            setVisibility(8);
            return;
        }
        a.C0344a as = getRender().as();
        String outerBgColor = universalDetailConDef.getOuterBgColor();
        int i2 = -1;
        if (!TextUtils.isEmpty(outerBgColor)) {
            i2 = com.xunmeng.pinduoduo.social.common.util.c.m(outerBgColor, -1);
        }
        as.f(i2);
        as.b(ScreenUtil.dip2px(universalDetailConDef.getRadiusTopLeft())).c(ScreenUtil.dip2px(universalDetailConDef.getRadiusTopRight())).d(ScreenUtil.dip2px(universalDetailConDef.getRadiusBottomLeft())).e(ScreenUtil.dip2px(universalDetailConDef.getRadiusBottomRight())).o();
        setPadding(ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingLeft()), ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingTop()), ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingRight()), ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingBottom()));
        this.M.getRender().as().f(this.o).o();
        this.I.setBackgroundColor(this.o);
        int displayWidth = (int) (ScreenUtil.getDisplayWidth(getContext()) * f);
        if (image != null) {
            boolean isMask = image.isMask();
            String imgUrl = image.getImgUrl();
            String subImgUrl = image.getSubImgUrl();
            this.I.setVisibility(0);
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.I.getLayoutParams();
            layoutParams.width = displayWidth;
            layoutParams.height = displayWidth;
            layoutParams.topMargin = 0;
            layoutParams.topToTop = R.id.pdd_res_0x7f090573;
            layoutParams.leftToLeft = R.id.pdd_res_0x7f090573;
            layoutParams.rightToRight = R.id.pdd_res_0x7f090573;
            this.I.setLayoutParams(layoutParams);
            this.J.setVisibility(0);
            com.xunmeng.pinduoduo.social.common.util.e.c(getContext()).load(imgUrl).centerCrop().build().into(this.J);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.K, 0);
            GlideUtils.Builder centerCrop = com.xunmeng.pinduoduo.social.common.util.e.d(getContext(), R.color.pdd_res_0x7f060089).load(subImgUrl).centerCrop();
            centerCrop.imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN);
            centerCrop.build().into(this.K);
            FlexibleView flexibleView = this.L;
            if (isMask) {
                i = 0;
            }
            flexibleView.setVisibility(i);
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(displayWidth, -2);
        } else {
            layoutParams2.width = displayWidth;
            layoutParams2.height = -2;
        }
        setLayoutParams(layoutParams2);
        if (com.xunmeng.pinduoduo.social.common.util.a.c(complexContent)) {
            return;
        }
        int max = Math.max(displayWidth - (ScreenUtil.dip2px(8.0f) * 2), 0);
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(complexContent); i4++) {
            ComplexElementDef complexElementDef = (ComplexElementDef) com.xunmeng.pinduoduo.aop_defensor.l.y(complexContent, i4);
            if (complexElementDef != null) {
                String position = complexElementDef.getPosition();
                if (!TextUtils.isEmpty(position)) {
                    if (TextUtils.equals(position, "top")) {
                        int i5 = i3 + 1;
                        if (i3 == 0) {
                            W(complexElementDef, max);
                        } else {
                            this.S = complexElementDef;
                            aa(this.O, complexElementDef, max);
                        }
                        i3 = i5;
                    } else if (TextUtils.equals(position, "bottom")) {
                        arrayList.add(complexElementDef);
                    }
                }
            }
        }
        ab(arrayList);
    }

    public void setCardTemplateCallback(com.xunmeng.pinduoduo.social.common.view.template.a.a aVar) {
        this.n = aVar;
    }
}
