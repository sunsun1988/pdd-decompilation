package com.xunmeng.pinduoduo.social.common.view.template;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleFrameLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.amui.flexibleview.a.a;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.entity.TransparentInfo;
import com.xunmeng.pinduoduo.social.common.entity.UniversalTemplateTrackInfo;
import com.xunmeng.pinduoduo.social.common.entity.template.UniversalDetailConDef;
import com.xunmeng.pinduoduo.social.common.util.bj;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView;
import com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TextWrapperView extends FlexibleFrameLayout {

    /* renamed from: a  reason: collision with root package name */
    protected com.xunmeng.pinduoduo.social.common.view.expand.e f22212a;
    private final boolean o;
    private TextAreaTypeView p;
    private EventTrackSafetyUtils.Builder q;
    private boolean r;
    private int s;
    private String t;
    private float u;
    private String v;
    private int w;
    private UniversalTemplateTrackInfo x;
    private TransparentInfo y;
    private a z;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView$2  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass2 implements TextAreaTypeView.a {
        AnonymousClass2() {
        }

        @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
        public void b(int i) {
            if (TextWrapperView.this.q != null && TextWrapperView.this.x != null && TextWrapperView.this.x.clickTrackRequired()) {
                TextWrapperView.this.q.pageElSn(TextWrapperView.this.x.getPageElSn()).append(com.xunmeng.pinduoduo.social.common.util.ae.e(TextWrapperView.this.x.getParams())).click().track();
            }
            if (TextWrapperView.this.z != null) {
                TextWrapperView.this.z.a(i);
            }
        }

        @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
        public void c(TextView textView, String str) {
            if (TextWrapperView.this.z != null) {
                TextWrapperView.this.z.d(textView, str);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(String str, int i, boolean z, Map map) {
            TextWrapperView.this.B(str, i, z, map);
        }

        @Override // com.xunmeng.pinduoduo.social.common.view.template.TextAreaTypeView.a
        public void a(final String str, final int i, final boolean z, final Map<String, String> map) {
            if (ci.av()) {
                if (TextWrapperView.this.p != null) {
                    ThreadPool.getInstance().postTaskWithView(TextWrapperView.this.p, ThreadBiz.PXQ, "TextWrapperView#initViews#onSpecTextClick", new Runnable(this, str, i, z, map) { // from class: com.xunmeng.pinduoduo.social.common.view.template.v

                        /* renamed from: a  reason: collision with root package name */
                        private final TextWrapperView.AnonymousClass2 f22246a;
                        private final String b;
                        private final int c;
                        private final boolean d;
                        private final Map e;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f22246a.e(this.b, this.c, this.d, this.e);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f22246a = this;
                            this.b = str;
                            this.c = i;
                            this.d = z;
                            this.e = map;
                        }
                    });
                    return;
                }
                return;
            }
            TextWrapperView.this.B(str, i, z, map);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(int i);

        void b(Object obj, boolean z);

        void c(Object obj, boolean z);

        void d(TextView textView, String str);

        boolean e(String str, int i, Map<String, String> map);
    }

    public TextWrapperView(Context context) {
        this(context, null);
    }

    public TextWrapperView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void D() {
        this.q = null;
        this.x = null;
        this.w = 2;
        this.r = false;
        this.t = null;
        this.s = -1;
        this.u = -1.0f;
        this.v = null;
    }

    public void b(UniversalDetailConDef universalDetailConDef) {
        c(universalDetailConDef, null);
    }

    public void c(UniversalDetailConDef universalDetailConDef, EventTrackSafetyUtils.Builder builder) {
        d(universalDetailConDef, builder, null);
    }

    private void A(View view, AttributeSet attributeSet) {
        boolean z;
        com.xunmeng.pinduoduo.social.common.view.expand.e eVar;
        if (this.o) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.u);
            z = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        } else {
            z = true;
        }
        setClickable(true);
        setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.t

            /* renamed from: a  reason: collision with root package name */
            private final TextWrapperView f22245a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f22245a.i(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22245a = this;
            }
        });
        if (z) {
            eVar = (com.xunmeng.pinduoduo.social.common.view.expand.e) view.findViewById(R.id.pdd_res_0x7f090dca);
        } else {
            eVar = null;
        }
        this.f22212a = eVar;
        if (eVar != null) {
            eVar.setOnExpandStateChangeListener(new com.xunmeng.pinduoduo.social.common.view.expand.f() { // from class: com.xunmeng.pinduoduo.social.common.view.template.TextWrapperView.1
                @Override // com.xunmeng.pinduoduo.social.common.view.expand.f
                public void a(FlexibleTextView flexibleTextView, boolean z2) {
                    int i;
                    if (z2) {
                        TextWrapperView.this.f22212a.c();
                    }
                    if (TextWrapperView.this.q != null) {
                        if (z2) {
                            i = 8075214;
                        } else {
                            i = 8075215;
                        }
                        TextWrapperView.this.q.pageElSn(i).click().track();
                    }
                    if (TextWrapperView.this.z != null) {
                        TextWrapperView.this.z.b(TextWrapperView.this.f22212a.getWrapperTag(), z2);
                    }
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.expand.f
                public void b(FlexibleTextView flexibleTextView, boolean z2) {
                    if (TextWrapperView.this.z != null) {
                        TextWrapperView.this.z.c(TextWrapperView.this.f22212a.getWrapperTag(), z2);
                    }
                }
            });
        }
        TextAreaTypeView textAreaTypeView = (TextAreaTypeView) view.findViewById(R.id.pdd_res_0x7f0902a0);
        this.p = textAreaTypeView;
        if (textAreaTypeView != null) {
            textAreaTypeView.setTextAreaTypeCallback(new AnonymousClass2());
            this.p.setTextAreaLinkTouchCallback(new com.xunmeng.pinduoduo.rich.span.o(this) { // from class: com.xunmeng.pinduoduo.social.common.view.template.u
                private final TextWrapperView b;

                @Override // com.xunmeng.pinduoduo.rich.span.o
                public void a(boolean z2) {
                    this.b.h(z2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }

    private void C() {
        com.xunmeng.pinduoduo.social.common.view.expand.e eVar = this.f22212a;
        if (eVar != null) {
            eVar.setWrapperVisibility(8);
        }
        TextAreaTypeView textAreaTypeView = this.p;
        if (textAreaTypeView != null) {
            textAreaTypeView.setVisibility(8);
        }
    }

    public void d(UniversalDetailConDef universalDetailConDef, EventTrackSafetyUtils.Builder builder, String str) {
        e(universalDetailConDef, builder, str, 16);
    }

    public boolean f() {
        TextAreaTypeView textAreaTypeView = this.p;
        if (textAreaTypeView != null && textAreaTypeView.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public void g(float f, float f2) {
        TextAreaTypeView textAreaTypeView = this.p;
        if (textAreaTypeView != null) {
            textAreaTypeView.setLineSpacing(f, f2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(boolean z) {
        if (this.r) {
            setSelected(z);
        }
    }

    public TextWrapperView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = ci.aY();
        A(LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c057a, (ViewGroup) this, true), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B(String str, int i, boolean z, Map<String, String> map) {
        Activity a2;
        boolean z2;
        Activity a3;
        a aVar;
        UniversalTemplateTrackInfo universalTemplateTrackInfo;
        if (TextUtils.isEmpty(str)) {
            TextAreaTypeView textAreaTypeView = this.p;
            if (textAreaTypeView != null && textAreaTypeView.d()) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((!z2 || z) && !TextUtils.isEmpty(this.t)) {
                Map<String, String> map2 = null;
                if (this.q != null && (universalTemplateTrackInfo = this.x) != null && universalTemplateTrackInfo.clickTrackRequired()) {
                    map2 = this.q.pageElSn(this.x.getPageElSn()).append(com.xunmeng.pinduoduo.social.common.util.ae.e(this.x.getParams())).click().track();
                }
                a aVar2 = this.z;
                if (aVar2 != null && aVar2.e(this.t, this.w, map2)) {
                    return;
                }
                int i2 = this.w;
                if (1 != i2 && 4 != i2) {
                    if (2 == i2) {
                        RouterService.getInstance().go(getContext(), this.t, map2);
                        return;
                    } else if (7 == i2) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("key_at_friend_transparent_info", JSONFormatUtils.toJson(this.y));
                            jSONObject.put("activity_style_", 1);
                            RouterService.getInstance().builder(getContext(), this.t).s(jSONObject).r();
                            return;
                        } catch (JSONException e) {
                            ThrowableExtension.printStackTrace(e);
                            return;
                        }
                    } else if ((9 == i2 || 11 == i2) && (aVar = this.z) != null) {
                        aVar.a(i2);
                        return;
                    } else {
                        return;
                    }
                }
                Context context = getContext();
                if (com.xunmeng.pinduoduo.util.x.a(context) && (a3 = com.xunmeng.pinduoduo.social.common.util.au.a(context)) != null) {
                    bj.a(a3, this.t, "TextWrapperView");
                }
            }
        } else if (1 != i && 4 != i) {
            if (2 == i) {
                RouterService.getInstance().go(getContext(), str, map);
            }
        } else {
            Context context2 = getContext();
            if (com.xunmeng.pinduoduo.util.x.a(context2) && (a2 = com.xunmeng.pinduoduo.social.common.util.au.a(context2)) != null) {
                bj.a(a2, str, "TextWrapperView");
            }
        }
    }

    public void e(UniversalDetailConDef universalDetailConDef, EventTrackSafetyUtils.Builder builder, String str, int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        C();
        D();
        if (universalDetailConDef == null) {
            setVisibility(8);
        } else if (!universalDetailConDef.getContent().isEmpty() && com.xunmeng.pinduoduo.social.common.util.ag.i(universalDetailConDef)) {
            boolean z = false;
            setVisibility(0);
            com.xunmeng.pinduoduo.social.common.view.expand.e eVar = this.f22212a;
            if (eVar != null) {
                eVar.setWrapperVisibility(0);
            }
            TextAreaTypeView textAreaTypeView = this.p;
            if (textAreaTypeView != null) {
                textAreaTypeView.setVisibility(0);
            }
            if (builder == null) {
                builder = EventTrackSafetyUtils.with(getContext());
            }
            this.q = builder;
            this.t = universalDetailConDef.getLinkUrl();
            this.y = universalDetailConDef.getTransparentInfo();
            this.u = universalDetailConDef.getStrokeWidth();
            this.v = universalDetailConDef.getStrokeColor();
            this.w = universalDetailConDef.getJumpType();
            this.x = com.xunmeng.pinduoduo.social.common.util.ae.b(universalDetailConDef);
            this.r = universalDetailConDef.isDisplayBgColor();
            int lineLimit = universalDetailConDef.getLineLimit();
            if (lineLimit > 0) {
                this.s = lineLimit;
            }
            com.xunmeng.pinduoduo.social.common.view.expand.e eVar2 = this.f22212a;
            if (eVar2 != null) {
                eVar2.setForceCollapsedLines(this.s);
            }
            a.C0344a as = this.p.getRender().as();
            if (this.r) {
                i2 = com.xunmeng.pinduoduo.social.common.util.c.m(universalDetailConDef.getBgColor(), -1);
                if (!TextUtils.isEmpty(universalDetailConDef.getBgPressedColor())) {
                    i3 = com.xunmeng.pinduoduo.social.common.util.c.m(universalDetailConDef.getBgPressedColor(), -1);
                } else {
                    i3 = i2;
                }
            } else {
                i2 = 0;
                i3 = 0;
            }
            as.f(i2).j(i3).m(i3);
            as.a(ScreenUtil.dip2px(universalDetailConDef.getRadius()));
            float f = this.u;
            if (f > 0.0f) {
                i4 = ScreenUtil.dip2px(f);
            } else {
                i4 = 0;
            }
            as.i(i4).l(i4).n(i4);
            if (!TextUtils.isEmpty(this.v)) {
                i5 = com.xunmeng.pinduoduo.social.common.util.c.m(this.v, com.xunmeng.pinduoduo.aop_defensor.h.a("#f8f8f8"));
            } else {
                i5 = 0;
            }
            as.h(i5).k(i5).n(i5);
            as.o();
            this.p.setPadding(ScreenUtil.dip2px(universalDetailConDef.getPaddingLeft()), ScreenUtil.dip2px(universalDetailConDef.getPaddingTop() + 1.5f), ScreenUtil.dip2px(universalDetailConDef.getPaddingRight()), ScreenUtil.dip2px(universalDetailConDef.getPaddingBottom() + 1.0f));
            a.C0344a as2 = getRender().as();
            as2.f(com.xunmeng.pinduoduo.social.common.util.c.m(universalDetailConDef.getOuterBgColor(), 0));
            as2.b(ScreenUtil.dip2px(universalDetailConDef.getRadiusTopLeft())).c(ScreenUtil.dip2px(universalDetailConDef.getRadiusTopRight())).d(ScreenUtil.dip2px(universalDetailConDef.getRadiusBottomLeft())).e(ScreenUtil.dip2px(universalDetailConDef.getRadiusBottomRight())).o();
            setPadding(ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingLeft()), ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingTop()), ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingRight()), ScreenUtil.dip2px(universalDetailConDef.getOuterPaddingBottom()));
            com.xunmeng.pinduoduo.social.common.view.template.b.a textViewRender = this.p.getTextViewRender();
            com.xunmeng.pinduoduo.social.common.view.expand.e eVar3 = this.f22212a;
            if (eVar3 != null) {
                eVar3.setWrapperTag(str);
            } else {
                int clipStrategy = universalDetailConDef.getClipStrategy();
                if (lineLimit <= 0) {
                    lineLimit = 1;
                }
                this.p.setMaxLines(lineLimit);
                if (clipStrategy == 1) {
                    textViewRender.h(Integer.MAX_VALUE).g(1);
                    this.p.setEllipsize(1 == lineLimit ? TextUtils.TruncateAt.END : null);
                } else if (clipStrategy == 2) {
                    this.p.setEllipsize(null);
                } else if (clipStrategy == 3) {
                    this.p.setEllipsize(TextUtils.TruncateAt.END);
                } else {
                    textViewRender.h(Integer.MAX_VALUE).g(0);
                    this.p.setEllipsize(1 == lineLimit ? TextUtils.TruncateAt.END : null);
                    TextAreaTypeView textAreaTypeView2 = this.p;
                    if (1 == lineLimit) {
                        z = true;
                    }
                    textAreaTypeView2.setSingleLine(z);
                }
            }
            textViewRender.b(this.f22212a).c(universalDetailConDef).e(this.q).f(str).i(i).j();
        } else {
            setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view) {
        Activity a2;
        UniversalTemplateTrackInfo universalTemplateTrackInfo;
        if (!com.xunmeng.pinduoduo.util.aa.a() && !TextUtils.isEmpty(this.t)) {
            Map<String, String> map = null;
            if (this.q != null && (universalTemplateTrackInfo = this.x) != null && universalTemplateTrackInfo.clickTrackRequired()) {
                map = this.q.pageElSn(this.x.getPageElSn()).append(com.xunmeng.pinduoduo.social.common.util.ae.e(this.x.getParams())).click().track();
            }
            a aVar = this.z;
            if (aVar != null && aVar.e(this.t, this.w, map)) {
                return;
            }
            int i = this.w;
            if (4 != i && 1 != i) {
                if (2 == i) {
                    RouterService.getInstance().go(view.getContext(), this.t, map);
                    return;
                }
                return;
            }
            Context context = getContext();
            if (com.xunmeng.pinduoduo.util.x.a(context) && (a2 = com.xunmeng.pinduoduo.social.common.util.au.a(context)) != null) {
                bj.a(a2, this.t, "TextWrapperView");
            }
        }
    }

    public void setTextWrapperCallback(a aVar) {
        this.z = aVar;
    }
}
