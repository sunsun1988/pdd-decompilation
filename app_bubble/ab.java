package com.xunmeng.pinduoduo.app_bubble;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_bubble.j;
import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.span.GlideCenterImageSpan;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ab implements ViewSwitcher.ViewFactory, o {

    /* renamed from: a  reason: collision with root package name */
    private boolean f7052a;
    private final PddHandler.e j;
    protected final n p;
    protected Context q;
    protected ViewSwitcher r;
    protected PddHandler t;
    private boolean i = e.a();
    protected long s = 4500;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public View f7054a;
        public ImageView b;
        public ImageView c;
        public ImageView d;
        public TextView e;
        private View h;
        private int i = 1;
        private int j = 0;

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.app_bubble.ab$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static class C0394a {

            /* renamed from: a  reason: collision with root package name */
            public String f7055a;
            public String b;
            public String c;
            public String d;
            public List<j.a> e;
        }

        private void k(ImageView imageView, String str) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
            GlideUtils.with(imageView.getContext()).load(str).imageCDNParams(60, 120).transform(new com.xunmeng.pinduoduo.glide.a(imageView.getContext())).placeHolder(R.drawable.pdd_res_0x7f07056f).error(R.drawable.pdd_res_0x7f07056f).nonUsePdic().build().into(imageView);
        }

        public SpannableStringBuilder f(List<j.a> list, TextView textView) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (list != null && textView != null) {
                int i = 0;
                for (int i2 = 0; i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i2++) {
                    j.a aVar = (j.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2);
                    if (aVar.f7062a == this.i) {
                        if (!TextUtils.isEmpty(aVar.g)) {
                            spannableStringBuilder.append((CharSequence) "#");
                            spannableStringBuilder.setSpan(new GlideCenterImageSpan(textView, new GlideCenterImageSpan.a().n(aVar.g).l(ScreenUtil.dip2px(aVar.c)).k(ScreenUtil.dip2px(aVar.d)).r(aVar.f).q(aVar.e), null), i, spannableStringBuilder.length(), 33);
                            i = spannableStringBuilder.length();
                        }
                    } else {
                        if (aVar.f7062a == this.j) {
                            String str = aVar.i;
                            if (str != null && !TextUtils.isEmpty(str)) {
                                spannableStringBuilder.append((CharSequence) str);
                                String str2 = aVar.h;
                                if (!TextUtils.isEmpty(str2)) {
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(com.xunmeng.pinduoduo.util.r.b(str2, -16777216)), i, spannableStringBuilder.length(), 33);
                                }
                                int i3 = aVar.b;
                                if (i3 > 0) {
                                    spannableStringBuilder.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(i3)), i, spannableStringBuilder.length(), 33);
                                }
                            }
                        }
                        i = spannableStringBuilder.length();
                    }
                }
            }
            return spannableStringBuilder;
        }

        public void g(C0394a c0394a) {
            View view = this.f7054a;
            if (view != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
            }
            if (this.e != null && c0394a.d != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, c0394a.d);
            } else if (this.e != null && this.h != null && c0394a.e != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.h, 8);
                ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, 0, 0);
                }
                this.e.setIncludeFontPadding(false);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, f(c0394a.e, this.e));
            }
            if (this.b != null && !TextUtils.isEmpty(c0394a.f7055a)) {
                k(this.b, c0394a.f7055a);
            }
            if (this.c != null && !TextUtils.isEmpty(c0394a.b)) {
                k(this.c, c0394a.b);
            }
            if (this.d != null && !TextUtils.isEmpty(c0394a.c)) {
                k(this.d, c0394a.c);
            }
        }

        public a(View view) {
            this.f7054a = view;
            this.b = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909cf);
            this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909d0);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909d1);
            this.e = (TextView) view.findViewById(R.id.tv_content);
            this.h = view.findViewById(R.id.pdd_res_0x7f0909d5);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.o
    public void o() {
        this.f7052a = false;
    }

    private a.C0394a C(l lVar) {
        String str;
        String str2;
        String str3 = null;
        if (lVar instanceof MultiUserBubbleData) {
            a.C0394a c0394a = new a.C0394a();
            MultiUserBubbleData multiUserBubbleData = (MultiUserBubbleData) lVar;
            c0394a.d = multiUserBubbleData.getContent();
            List<String> imgUrlList = multiUserBubbleData.getImgUrlList();
            if (imgUrlList != null && com.xunmeng.pinduoduo.aop_defensor.l.u(imgUrlList) >= 1) {
                str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(imgUrlList, 0);
            } else {
                str = null;
            }
            c0394a.f7055a = str;
            if (imgUrlList != null && com.xunmeng.pinduoduo.aop_defensor.l.u(imgUrlList) >= 2) {
                str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(imgUrlList, 1);
            } else {
                str2 = null;
            }
            c0394a.b = str2;
            if (imgUrlList != null && com.xunmeng.pinduoduo.aop_defensor.l.u(imgUrlList) >= 3) {
                str3 = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(imgUrlList, 2);
            }
            c0394a.c = str3;
            return c0394a;
        } else if (lVar instanceof TitanPlainBubbleData) {
            a.C0394a c0394a2 = new a.C0394a();
            TitanPlainBubbleData titanPlainBubbleData = (TitanPlainBubbleData) lVar;
            c0394a2.d = titanPlainBubbleData.content;
            c0394a2.f7055a = titanPlainBubbleData.getImageUrl();
            return c0394a2;
        } else if (lVar instanceof BubbleData) {
            a.C0394a c0394a3 = new a.C0394a();
            BubbleData bubbleData = (BubbleData) lVar;
            c0394a3.d = bubbleData.content;
            c0394a3.f7055a = bubbleData.image_url;
            return c0394a3;
        } else if (!(lVar instanceof j)) {
            return null;
        } else {
            a.C0394a c0394a4 = new a.C0394a();
            c0394a4.e = ((j) lVar).c();
            return c0394a4;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean A() {
        if (this.i && this.f7052a) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.o
    public void d() {
        if (this.t.hasMessages(1)) {
            this.t.removeMessages(1);
        }
        if (this.t.hasMessages(3)) {
            this.t.removeMessages(3);
        }
        if (this.t.hasMessages(0) && b.a()) {
            this.t.removeMessages(0);
        }
        w();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void e() {
        if (this.q == null) {
            return;
        }
        if (A()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000720o", "0");
            return;
        }
        Context context = this.q;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing()) {
            return;
        }
        l d = this.p.d();
        if (d instanceof MultiUserBubbleData) {
            f(d);
            MultiUserBubbleData multiUserBubbleData = (MultiUserBubbleData) d;
            i.f(this.q, multiUserBubbleData);
            this.f7052a = multiUserBubbleData.isFixed();
        } else if (d instanceof TitanPlainBubbleData) {
            f(d);
            i.f(this.q, (TitanPlainBubbleData) d);
        } else if (d instanceof BubbleData) {
            f(d);
        } else if (d instanceof j) {
            this.f7052a = ((j) d).b;
            f(d);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void f(l lVar) {
        this.t.removeMessages(3);
        if (lVar == null) {
            w();
            return;
        }
        View nextView = this.r.getNextView();
        int i = 0;
        if (nextView.getVisibility() == 8) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(nextView, 0);
        }
        g(nextView, lVar);
        ViewSwitcher viewSwitcher = this.r;
        if (viewSwitcher.getDisplayedChild() == 0) {
            i = 1;
        }
        viewSwitcher.setDisplayedChild(i);
        v();
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.o
    public void l() {
        if (!this.t.hasMessages(1) && !this.t.hasMessages(0)) {
            e();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.o
    public void m(boolean z, VisibleType visibleType) {
        if (z) {
            c();
        } else {
            b();
        }
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        View inflate = LayoutInflater.from(this.q).inflate(R.layout.pdd_res_0x7f0c00c8, (ViewGroup) null);
        inflate.setTag(new a(inflate));
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.o
    public void n(long j) {
        if (j > 0) {
            if (this.r.getVisibility() == 8) {
                this.r.setVisibility(0);
            }
            this.s = j;
            return;
        }
        if (this.r.getVisibility() == 0) {
            this.r.setVisibility(8);
        }
        z();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void u() {
        if (this.t.hasMessages(1)) {
            return;
        }
        this.t.sendEmptyMessageDelayed("SwitcherBubbleViewManagerV2#scheduleShow", 1, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void v() {
        if (this.t.hasMessages(0)) {
            return;
        }
        this.t.sendEmptyMessageDelayed("SwitcherBubbleViewManagerV2#scheduleHide", 0, this.s);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void z() {
        this.t.removeMessages(0);
        this.t.removeMessages(1);
        this.t.removeMessages(3);
    }

    public ab(com.xunmeng.pinduoduo.base.lifecycle.b bVar, Context context, n nVar, ViewSwitcher viewSwitcher) {
        PddHandler.e eVar = new PddHandler.e(this) { // from class: com.xunmeng.pinduoduo.app_bubble.ac

            /* renamed from: a  reason: collision with root package name */
            private final ab f7056a;

            @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.e
            public void handleMessage(Message message) {
                this.f7056a.B(message);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7056a = this;
            }
        };
        this.j = eVar;
        this.t = ThreadPool.getInstance().newMainHandler(ThreadBiz.Home, eVar);
        if (bVar != null) {
            bVar.addFVCListener(nVar);
        }
        this.p = nVar;
        nVar.b(this);
        this.q = context;
        this.r = viewSwitcher;
        k();
    }

    private void k() {
        if (e.b()) {
            if (this.r.getInAnimation() == null) {
                this.r.setInAnimation(this.q, R.anim.pdd_res_0x7f010033);
            }
            if (this.r.getOutAnimation() == null) {
                this.r.setOutAnimation(this.q, R.anim.pdd_res_0x7f010034);
            }
        }
        if (this.r.getOutAnimation() != null) {
            this.r.getOutAnimation().setAnimationListener(new Animation.AnimationListener() { // from class: com.xunmeng.pinduoduo.app_bubble.ab.1
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    ab.this.y(ab.this.r.getNextView());
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
        }
        this.r.setFactory(this);
        for (int i = 0; i < this.r.getChildCount(); i++) {
            View childAt = this.r.getChildAt(i);
            if (childAt != null) {
                childAt.getLayoutParams().height = -1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(Message message) {
        if (A()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000720U", "0");
            return;
        }
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i == 3) {
                    w();
                    return;
                }
                return;
            }
            e();
            return;
        }
        h();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean g(View view, l lVar) {
        return x(view, lVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void h() {
        u();
        this.t.sendEmptyMessageDelayed("SwitcherBubbleViewManagerV2#hideBubble", 3, 2100L);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void w() {
        int i;
        if (A()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000720x", "0");
            return;
        }
        y(this.r.getNextView());
        ViewSwitcher viewSwitcher = this.r;
        if (viewSwitcher.getDisplayedChild() == 0) {
            i = 1;
        } else {
            i = 0;
        }
        viewSwitcher.setDisplayedChild(i);
    }

    protected final boolean x(View view, l lVar) {
        a.C0394a C;
        Object tag = view.getTag();
        if ((tag instanceof a) && (C = C(lVar)) != null) {
            ((a) tag).g(C);
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void y(View view) {
        Object tag = view.getTag();
        if (tag instanceof a) {
            a aVar = (a) tag;
            if (aVar.f7054a != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.f7054a, 8);
            }
            if (aVar.b != null) {
                GlideUtils.clear(aVar.b);
                aVar.b.setImageDrawable(null);
            }
            if (aVar.c != null) {
                GlideUtils.clear(aVar.c);
                aVar.c.setImageDrawable(null);
                com.xunmeng.pinduoduo.aop_defensor.l.U(aVar.c, 8);
            }
            if (aVar.d != null) {
                GlideUtils.clear(aVar.d);
                aVar.d.setImageDrawable(null);
                com.xunmeng.pinduoduo.aop_defensor.l.U(aVar.d, 8);
            }
            if (aVar.e != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(aVar.e, com.pushsdk.a.d);
            }
        }
    }

    protected void b() {
        d();
    }

    protected void c() {
        u();
    }
}
