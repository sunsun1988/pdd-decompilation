package com.xunmeng.pinduoduo.chat.biz.multiMedia;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.biz.multiMedia.b;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends com.xunmeng.pinduoduo.aop_defensor.o {
    private Context f;
    private TextView g;
    private LinearLayout h;
    private List<C0520b> i;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {
        private final Context c;
        private List<C0520b> d = new ArrayList();

        private b e() {
            b bVar = new b(this.c);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.chat.biz.multiMedia.BottomMenuDialog");
            Window window = bVar.getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.gravity = 80;
                attributes.width = -1;
                window.setAttributes(attributes);
                window.setWindowAnimations(R.style.pdd_res_0x7f110229);
            }
            bVar.b(this.d);
            return bVar;
        }

        public a a(C0520b c0520b) {
            this.d.add(c0520b);
            return this;
        }

        public a(Context context) {
            this.c = context;
        }

        public void b() {
            e().show();
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.multiMedia.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0520b {

        /* renamed from: a  reason: collision with root package name */
        String f9633a;
        String b;
        View.OnClickListener c;
        Object e;
        float g;
        int d = -1;
        int f = 0;

        public C0520b j(String str, int i) {
            this.e = str;
            this.f = i;
            return this;
        }

        public C0520b(String str, View.OnClickListener onClickListener) {
            this.f9633a = str;
            this.c = onClickListener;
        }

        public C0520b h(String str) {
            this.b = str;
            return this;
        }

        public C0520b i(int i) {
            this.d = i;
            return this;
        }

        public C0520b k(float f) {
            this.g = f;
            return this;
        }
    }

    public static a c(Context context) {
        return new a(context);
    }

    private void j() {
        View l;
        this.h.removeAllViews();
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.i); i++) {
            final C0520b c0520b = (C0520b) com.xunmeng.pinduoduo.aop_defensor.l.y(this.i, i);
            if (c0520b.d == 3) {
                l = k(this.h.getContext(), c0520b);
            } else {
                l = l(this.h.getContext(), c0520b);
            }
            l.setOnClickListener(new View.OnClickListener(this, c0520b) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.d

                /* renamed from: a  reason: collision with root package name */
                private final b f9662a;
                private final b.C0520b b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f9662a.d(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9662a = this;
                    this.b = c0520b;
                }
            });
            this.h.addView(l);
            if (i != com.xunmeng.pinduoduo.aop_defensor.l.u(this.i) - 1) {
                View view = new View(getContext());
                view.setBackgroundColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#14000000"));
                this.h.addView(view, new LinearLayout.LayoutParams(-1, 1));
            }
        }
    }

    private View k(Context context, C0520b c0520b) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, ScreenUtil.dip2px(56.0f)));
        IconSVGView iconSVGView = new IconSVGView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = ScreenUtil.dip2px(4.0f);
        iconSVGView.setSVG("\ue7f0", ScreenUtil.dip2px(12.0f), "#151516");
        linearLayout.addView(iconSVGView, layoutParams);
        TextView textView = new TextView(context);
        textView.setGravity(17);
        textView.setTextSize(1, 16.0f);
        textView.setIncludeFontPadding(false);
        textView.setTextColor(getContext().getResources().getColor(R.color.pdd_res_0x7f060361));
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, c0520b.f9633a);
        linearLayout.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        IconSVGView iconSVGView2 = new IconSVGView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = ScreenUtil.dip2px(4.0f);
        iconSVGView2.setSVG("\ue617", ScreenUtil.dip2px(10.0f), "#9C9C9C");
        iconSVGView2.setTextColor(getContext().getResources().getColor(R.color.pdd_res_0x7f060361));
        linearLayout.addView(iconSVGView2, layoutParams2);
        return linearLayout;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x005b, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.p.b((java.lang.Integer) r12.e) <= 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
        if ((r12.e instanceof android.graphics.drawable.Drawable) != false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0073, code lost:
        r3 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0075, code lost:
        r3 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private android.view.View l(android.content.Context r11, com.xunmeng.pinduoduo.chat.biz.multiMedia.b.C0520b r12) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.biz.multiMedia.b.l(android.content.Context, com.xunmeng.pinduoduo.chat.biz.multiMedia.b$b):android.view.View");
    }

    protected void a(Context context, int i) {
        this.f = context;
        View inflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
        setContentView(inflate);
        this.g = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091783);
        this.h = (LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090de7);
        this.g.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.biz.multiMedia.c

            /* renamed from: a  reason: collision with root package name */
            private final b f9654a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f9654a.e(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9654a = this;
            }
        });
    }

    public void b(List<C0520b> list) {
        this.i.clear();
        if (list != null) {
            this.i.addAll(list);
        }
        j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(C0520b c0520b, View view) {
        if (c0520b.c != null) {
            c0520b.c.onClick(view);
        }
        dismiss();
    }

    public b(Context context) {
        super(context, R.style.pdd_res_0x7f110214);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.i = new ArrayList();
        a(context, R.layout.pdd_res_0x7f0c0109);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        dismiss();
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        super.show();
    }
}
