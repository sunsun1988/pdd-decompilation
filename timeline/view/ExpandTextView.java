package com.xunmeng.pinduoduo.timeline.view;

import android.content.Context;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.util.by;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.timeline.view.ExpandTextView;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ExpandTextView extends TextView {
    private static final String o = ImString.get(R.string.app_timeline_browser_more_text);
    private static final String p = ImString.get(R.string.app_timeline_browser_retract_text);

    /* renamed from: a  reason: collision with root package name */
    boolean f24956a;
    private final boolean j;
    private int k;
    private int l;
    private SpannableString m;
    private SpannableString n;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(a aVar, View view) {
        if (aVar != null) {
            aVar.a();
        }
    }

    private void q() {
        String str = o;
        this.m = new SpannableString(str);
        this.m.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a("#D2D2D2")), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str), 17);
    }

    private void r() {
        String str = p;
        this.n = new SpannableString(str);
        this.n.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a("#D2D2D2")), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str), 17);
    }

    public void d(CharSequence charSequence, boolean z, final a aVar) {
        if (this.m == null) {
            q();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (this.l != -1) {
            Layout f = f(charSequence);
            int lineCount = f.getLineCount();
            int i = this.l;
            if (lineCount > i) {
                int lineEnd = f.getLineEnd((i - 1) - 1);
                spannableStringBuilder = new SpannableStringBuilder(com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, 0, lineEnd));
                PLog.logI("ExpandTextView", "workingText: " + ((Object) spannableStringBuilder), "0");
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append((CharSequence) "...").append((CharSequence) this.m);
                float lineWidth = f(spannableStringBuilder2).getLineWidth(0);
                PLog.logI("ExpandTextView", "spanCloseWidth: " + lineWidth, "0");
                CharSequence ellipsize = TextUtils.ellipsize(new SpannableStringBuilder(com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, lineEnd, com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence))), getPaint(), ((float) ((this.k - getPaddingLeft()) - getPaddingRight())) - lineWidth, TextUtils.TruncateAt.END);
                if (com.xunmeng.pinduoduo.aop_defensor.l.t(ellipsize) > 0) {
                    ellipsize = com.xunmeng.pinduoduo.aop_defensor.i.c(ellipsize, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(ellipsize) - 1);
                }
                spannableStringBuilder.append(com.xunmeng.pinduoduo.social.common.util.ar.d(ellipsize));
                spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                this.f24956a = true;
            } else {
                this.f24956a = false;
                if (z) {
                    String str = ImString.get(R.string.app_timeline_psy_jump_text);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    spannableStringBuilder3.append((CharSequence) str);
                    spannableStringBuilder3.setSpan(new com.xunmeng.pinduoduo.rich.span.r(com.xunmeng.pinduoduo.aop_defensor.h.a("#5F7296"), com.xunmeng.pinduoduo.aop_defensor.h.a("#536483"), 0, new View.OnClickListener(aVar) { // from class: com.xunmeng.pinduoduo.timeline.view.ah

                        /* renamed from: a  reason: collision with root package name */
                        private final ExpandTextView.a f24973a;

                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            ExpandTextView.h(this.f24973a, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f24973a = aVar;
                        }
                    }), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str), 17);
                    spannableStringBuilder3.setSpan(new AbsoluteSizeSpan(14, true), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(str), 17);
                    com.xunmeng.pinduoduo.app_base_ui.widget.f s = com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(com.xunmeng.pinduoduo.aop_defensor.h.a("#5F7296")).o(ScreenUtil.dip2px(10.0f)).n(by.a(getContext())).q().r().s(ImString.get(R.string.app_social_common_mood_right_arrow), 0);
                    int dip2px = ScreenUtil.dip2px(1.0f);
                    int dip2px2 = ScreenUtil.dip2px(10.0f);
                    s.setBounds(0, 0, dip2px2, dip2px2);
                    com.xunmeng.pinduoduo.rich.span.f fVar = new com.xunmeng.pinduoduo.rich.span.f(s);
                    fVar.a(0, dip2px);
                    int length = spannableStringBuilder3.length();
                    spannableStringBuilder3.append((CharSequence) "#");
                    spannableStringBuilder3.setSpan(fVar, length, spannableStringBuilder3.length(), 33);
                    if (this.j) {
                        setMovementMethod(new com.xunmeng.pinduoduo.social.common.s.e());
                    } else {
                        setMovementMethod(new com.xunmeng.pinduoduo.rich.span.p(null));
                    }
                    setHighlightColor(0);
                    spannableStringBuilder.append((CharSequence) spannableStringBuilder3);
                }
            }
        }
        PLog.logI("ExpandTextView", "workingText: " + ((Object) spannableStringBuilder), "0");
        setText(spannableStringBuilder);
    }

    public void e(CharSequence charSequence, boolean z) {
        int i;
        if (this.n == null) {
            r();
        }
        if (!this.f24956a) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        Layout f = f(spannableStringBuilder);
        if (z) {
            i = this.l - 1;
        } else {
            i = this.l;
        }
        if (this.l != -1) {
            if (f.getLineCount() > i) {
                spannableStringBuilder = new SpannableStringBuilder(spannableStringBuilder.subSequence(0, f.getLineEnd(i - 1)));
            } else {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.append((CharSequence) this.n);
                if (f(spannableStringBuilder2).getLineCount() > f.getLineCount()) {
                    spannableStringBuilder.append((CharSequence) "\n");
                } else {
                    spannableStringBuilder.append((CharSequence) "  ");
                }
            }
        }
        spannableStringBuilder.append((CharSequence) this.n);
        setText(spannableStringBuilder);
    }

    public Layout f(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 16) {
            return new StaticLayout(charSequence, getPaint(), (this.k - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, getLineSpacingMultiplier(), getLineSpacingExtra(), false);
        }
        return new StaticLayout(charSequence, getPaint(), (this.k - getPaddingLeft()) - getPaddingRight(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(boolean z, SpannableStringBuilder spannableStringBuilder, boolean z2, boolean z3, a aVar) {
        if (z) {
            e(spannableStringBuilder, z2);
        } else {
            d(spannableStringBuilder, z3, aVar);
        }
        setMovementMethod(new com.xunmeng.pinduoduo.rich.span.p(null));
        setHighlightColor(0);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        this.l = i;
        super.setMaxLines(i);
    }

    public ExpandTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = ci.af();
        this.k = 0;
        this.l = 2;
        this.m = null;
        this.n = null;
        this.f24956a = false;
        q();
    }

    public ExpandTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.j = ci.af();
        this.k = 0;
        this.l = 2;
        this.m = null;
        this.n = null;
        this.f24956a = false;
        q();
    }

    public void b(int i, CharSequence charSequence, final boolean z, final boolean z2, final a aVar) {
        final boolean z3;
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        final SpannableStringBuilder r = com.xunmeng.pinduoduo.rich.g.c(new SpannableString(charSequence)).c().r();
        Layout f = f(charSequence);
        if (i != -1 && z && f.getLineCount() > i) {
            i++;
            z3 = true;
        } else {
            z3 = false;
        }
        setMaxLines(i);
        b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, z, r, z3, z2, aVar) { // from class: com.xunmeng.pinduoduo.timeline.view.ag
            private final ExpandTextView b;
            private final boolean c;
            private final SpannableStringBuilder d;
            private final boolean e;
            private final boolean f;
            private final ExpandTextView.a g;

            @Override // com.xunmeng.pinduoduo.amui.a.c
            public void a() {
                this.b.i(this.c, this.d, this.e, this.f, this.g);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = z;
                this.d = r;
                this.e = z3;
                this.f = z2;
                this.g = aVar;
            }
        }).c("ExpandTextView");
    }

    public void c(int i) {
        this.k = i;
    }

    public boolean g() {
        return this.f24956a;
    }
}
