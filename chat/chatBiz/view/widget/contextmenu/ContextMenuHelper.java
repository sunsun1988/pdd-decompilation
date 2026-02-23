package com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Build;
import android.support.v7.widget.LinearLayoutManager;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.base.widget.BubbleLayout;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.m;
import com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.bean.LongClickItem;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ChatPrivacyTextView;
import com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper;
import com.xunmeng.pinduoduo.widget.HorizontalRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ContextMenuHelper {
    private Spannable J;
    private int K;
    private com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.a L;
    private ViewTreeObserver.OnPreDrawListener M;

    /* renamed from: a  reason: collision with root package name */
    public CursorHandle f10558a;
    public CursorHandle b;
    public e c;
    public h e;
    public d f;
    public c g;
    public Context h;
    public ChatPrivacyTextView i;
    public int j;
    public int k;
    public boolean l;
    public g n;
    ViewTreeObserver.OnScrollChangedListener o;
    public int p;
    public b q;
    public int r;
    public String s;
    public i d = new i();
    public boolean m = true;
    public boolean t = true;
    private final Runnable N = new Runnable() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.1
        @Override // java.lang.Runnable
        public void run() {
            if (ContextMenuHelper.this.m) {
                return;
            }
            ContextMenuHelper.this.l = true;
        }
    };
    private final Runnable O = new Runnable() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.2
        @Override // java.lang.Runnable
        public void run() {
            if (ContextMenuHelper.this.m) {
                return;
            }
            if (ContextMenuHelper.this.c != null) {
                ContextMenuHelper.this.c.c();
                ContextMenuHelper.this.c.b(!TextUtils.equals(ContextMenuHelper.this.s, ContextMenuHelper.this.d.c));
            }
            if (ContextMenuHelper.this.f10558a != null) {
                ContextMenuHelper contextMenuHelper = ContextMenuHelper.this;
                contextMenuHelper.A(contextMenuHelper.f10558a);
            }
            if (ContextMenuHelper.this.b != null) {
                ContextMenuHelper contextMenuHelper2 = ContextMenuHelper.this;
                contextMenuHelper2.A(contextMenuHelper2.b);
            }
        }
    };
    private final Runnable P = new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.c

        /* renamed from: a  reason: collision with root package name */
        private final ContextMenuHelper f10569a;

        @Override // java.lang.Runnable
        public void run() {
            this.f10569a.C();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f10569a = this;
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class CursorHandle extends View {
        private PopupWindow f;
        private Paint g;
        private int h;
        private int i;
        private int j;
        private int k;
        private boolean l;
        private int m;
        private int n;
        private int o;
        private int p;
        private int[] q;

        public CursorHandle(boolean z) {
            super(ContextMenuHelper.this.h);
            int i = ContextMenuHelper.this.k / 2;
            this.h = i;
            this.i = i * 2;
            this.j = i * 2;
            this.k = 25;
            this.q = new int[2];
            this.l = z;
            Paint paint = new Paint(1);
            this.g = paint;
            paint.setColor(ContextMenuHelper.this.j);
            PopupWindow popupWindow = new PopupWindow(this);
            com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
            this.f = popupWindow;
            popupWindow.setClippingEnabled(false);
            this.f.setWidth(this.i + (this.k * 2));
            this.f.setHeight(this.j + (this.k / 2));
            invalidate();
        }

        private void r() {
            this.l = !this.l;
            invalidate();
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private void s() {
            /*
                r5 = this;
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r0 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ChatPrivacyTextView r0 = r0.i
                int[] r1 = r5.q
                r0.getLocationInWindow(r1)
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r0 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ChatPrivacyTextView r0 = r0.i
                android.text.Layout r0 = r0.getLayout()
                if (r0 != 0) goto L14
                return
            L14:
                boolean r1 = r5.l
                r2 = 16
                if (r1 == 0) goto L5a
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r1 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.i r1 = r1.d
                int r1 = r1.f10572a
                float r1 = r0.getPrimaryHorizontal(r1)
                int r1 = (int) r1
                int r3 = r5.i
                int r1 = r1 - r3
                int r3 = r5.getExtraX()
                int r1 = r1 + r3
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r3 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.i r3 = r3.d
                int r3 = r3.f10572a
                int r3 = r0.getLineForOffset(r3)
                int r3 = r0.getLineBottom(r3)
                int r4 = r5.getExtraY()
                int r3 = r3 + r4
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r4 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.i r4 = r4.d
                int r4 = r4.f10572a
                boolean r0 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.j.h(r0, r4)
                if (r0 == 0) goto L98
                int r0 = android.os.Build.VERSION.SDK_INT
                if (r0 < r2) goto L98
                float r0 = (float) r3
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r2 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ChatPrivacyTextView r2 = r2.i
                float r2 = r2.getLineSpacingExtra()
                goto L96
            L5a:
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r1 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ChatPrivacyTextView r1 = r1.i
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r3 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.i r3 = r3.d
                int r3 = r3.b
                float r1 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.j.e(r1, r3)
                int r1 = (int) r1
                int r3 = r5.getExtraX()
                int r1 = r1 + r3
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r3 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.i r3 = r3.d
                int r3 = r3.b
                int r3 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.j.f(r0, r3)
                int r4 = r5.getExtraY()
                int r3 = r3 + r4
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r4 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.i r4 = r4.d
                int r4 = r4.b
                boolean r0 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.j.g(r0, r4)
                if (r0 == 0) goto L98
                int r0 = android.os.Build.VERSION.SDK_INT
                if (r0 < r2) goto L98
                float r0 = (float) r3
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r2 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ChatPrivacyTextView r2 = r2.i
                float r2 = r2.getLineSpacingExtra()
            L96:
                float r0 = r0 + r2
                int r3 = (int) r0
            L98:
                boolean r0 = r5.t(r3)
                if (r0 != 0) goto La4
                android.widget.PopupWindow r0 = r5.f
                r2 = -1
                r0.update(r1, r3, r2, r2)
            La4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.CursorHandle.s():void");
        }

        private boolean t(int i) {
            if (i >= ContextMenuHelper.this.p && i <= ContextMenuHelper.this.r) {
                return false;
            }
            b();
            return true;
        }

        public void c(int i, int i2) {
            int i3;
            ContextMenuHelper.this.i.getLocationInWindow(this.q);
            if (this.l) {
                i3 = ContextMenuHelper.this.d.f10572a;
            } else {
                i3 = ContextMenuHelper.this.d.b;
            }
            int b = j.b(ContextMenuHelper.this.i, ((((i - this.m) + this.i) + this.k) - l.b(this.q, 0)) - ContextMenuHelper.this.i.getPaddingLeft(), (((i2 - this.n) - this.j) - l.b(this.q, 1)) - ContextMenuHelper.this.i.getPaddingTop(), i3, ContextMenuHelper.this.s);
            if (b != i3) {
                ContextMenuHelper.this.z();
                if (this.l) {
                    if (b > this.p) {
                        CursorHandle F = ContextMenuHelper.this.F(false);
                        r();
                        F.r();
                        int i4 = this.p;
                        this.o = i4;
                        ContextMenuHelper.this.B(i4, b);
                        F.s();
                    } else {
                        ContextMenuHelper.this.B(b, -1);
                    }
                    s();
                    return;
                }
                int i5 = this.o;
                if (b < i5) {
                    CursorHandle F2 = ContextMenuHelper.this.F(true);
                    F2.r();
                    r();
                    int i6 = this.o;
                    this.p = i6;
                    ContextMenuHelper.this.B(b, i6);
                    F2.s();
                } else {
                    ContextMenuHelper.this.B(i5, b);
                }
                s();
            }
        }

        public void d(int i, int i2) {
            int i3;
            ContextMenuHelper.this.i.getLocationInWindow(this.q);
            if (this.l) {
                i3 = this.i;
            } else {
                i3 = 0;
            }
            int extraY = i2 + getExtraY();
            if (!t(extraY)) {
                this.f.showAtLocation(ContextMenuHelper.this.i, 0, (i - i3) + getExtraX(), extraY);
            }
        }

        public int getExtraX() {
            return (l.b(this.q, 0) - this.k) + ContextMenuHelper.this.i.getPaddingLeft();
        }

        public int getExtraY() {
            if (Build.VERSION.SDK_INT >= 16) {
                return (int) ((l.b(this.q, 1) + ContextMenuHelper.this.i.getPaddingTop()) - ContextMenuHelper.this.i.getLineSpacingExtra());
            }
            return l.b(this.q, 1) + ContextMenuHelper.this.i.getPaddingTop();
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            int i = this.h;
            canvas.drawCircle(this.k + i, i, i, this.g);
            if (this.l) {
                int i2 = this.h;
                int i3 = this.k;
                canvas.drawRect(i2 + i3, 0.0f, (i2 * 2) + i3, i2, this.g);
                return;
            }
            int i4 = this.k;
            int i5 = this.h;
            canvas.drawRect(i4, 0.0f, i4 + i5, i5, this.g);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0014, code lost:
            if (r0 != 3) goto L12;
         */
        @Override // android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean onTouchEvent(android.view.MotionEvent r4) {
            /*
                r3 = this;
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r0 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                boolean r0 = r0.t
                r1 = 1
                if (r0 != 0) goto L8
                return r1
            L8:
                int r0 = r4.getAction()
                if (r0 == 0) goto L6f
                if (r0 == r1) goto L33
                r2 = 2
                if (r0 == r2) goto L18
                r4 = 3
                if (r0 == r4) goto L33
                goto L92
            L18:
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r0 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper$e r0 = r0.c
                if (r0 == 0) goto L25
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r0 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper$e r0 = r0.c
                r0.c()
            L25:
                float r0 = r4.getRawX()
                int r0 = (int) r0
                float r4 = r4.getRawY()
                int r4 = (int) r4
                r3.c(r0, r4)
                goto L92
            L33:
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r4 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.i r4 = r4.d
                int r4 = r4.f10572a
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r0 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.i r0 = r0.d
                int r0 = r0.b
                if (r4 != r0) goto L47
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r4 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                r4.C()
                goto L92
            L47:
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r4 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper$e r4 = r4.c
                if (r4 == 0) goto L54
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r4 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper$e r4 = r4.c
                r4.c()
            L54:
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r4 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                java.lang.String r4 = r4.s
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r0 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.i r0 = r0.d
                java.lang.String r0 = r0.c
                boolean r4 = android.text.TextUtils.equals(r4, r0)
                r4 = r4 ^ r1
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r0 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper$e r0 = r0.c
                r0.b(r4)
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r4 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                r4.l = r1
                goto L92
            L6f:
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r0 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                r2 = 0
                r0.l = r2
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r0 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.i r0 = r0.d
                int r0 = r0.f10572a
                r3.o = r0
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper r0 = com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.this
                com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.i r0 = r0.d
                int r0 = r0.b
                r3.p = r0
                float r0 = r4.getX()
                int r0 = (int) r0
                r3.m = r0
                float r4 = r4.getY()
                int r4 = (int) r4
                r3.n = r4
            L92:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.CursorHandle.onTouchEvent(android.view.MotionEvent):boolean");
        }

        public void b() {
            if (!com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.b.c()) {
                ContextMenuHelper.this.i.getViewTreeObserver().removeOnScrollChangedListener(ContextMenuHelper.this.o);
            }
            this.f.dismiss();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public ChatPrivacyTextView f10565a;
        public g d;
        public int b = -15500842;
        public int c = -5250572;
        public float e = 24.0f;

        public ContextMenuHelper i() {
            return new ContextMenuHelper(this);
        }

        public a(ChatPrivacyTextView chatPrivacyTextView) {
            this.f10565a = chatPrivacyTextView;
        }

        public a f(int i) {
            this.b = i;
            return this;
        }

        public a g(float f) {
            this.e = f;
            return this;
        }

        public a h(int i) {
            this.c = i;
            return this;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface b {
        int a();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface c {
        List<LongClickItem> a();
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface d {
        void a(int i, String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public class e {
        private PopupWindow e;
        private int[] f = new int[2];
        private int g;
        private int h;
        private View i;
        private BubbleLayout j;

        public e(Context context) {
            k(false, 4, 0, 0, 0);
        }

        private void k(boolean z, int i, int i2, int i3, int i4) {
            List<LongClickItem> arrayList;
            int i5;
            View inflate = LayoutInflater.from(ContextMenuHelper.this.h).inflate(R.layout.pdd_res_0x7f0c082e, (ViewGroup) null);
            this.i = inflate;
            BubbleLayout bubbleLayout = (BubbleLayout) inflate.findViewById(R.id.pdd_res_0x7f091779);
            this.j = bubbleLayout;
            bubbleLayout.setDirection(i);
            if (i == 2) {
                BubbleLayout bubbleLayout2 = this.j;
                bubbleLayout2.setPadding(bubbleLayout2.getPaddingLeft(), ScreenUtil.dip2px(12.0f), this.j.getPaddingRight(), 0);
            } else {
                BubbleLayout bubbleLayout3 = this.j;
                bubbleLayout3.setPadding(bubbleLayout3.getPaddingLeft(), 0, this.j.getPaddingRight(), ScreenUtil.dip2px(12.0f));
            }
            if (ContextMenuHelper.this.g != null) {
                arrayList = ContextMenuHelper.this.g.a();
            } else {
                arrayList = new ArrayList<>();
            }
            if (l.u(arrayList) == 4) {
                this.j.setTriangleOffset(ScreenUtil.dip2px(-4.0f));
            }
            HorizontalRecyclerView horizontalRecyclerView = (HorizontalRecyclerView) this.j.findViewById(R.id.pdd_res_0x7f09146e);
            m mVar = new m(ContextMenuHelper.this.h);
            if (l.u(arrayList) >= 6) {
                mVar.b = 14;
            }
            if (z && arrayList != null) {
                Iterator V = l.V(arrayList);
                while (V.hasNext()) {
                    LongClickItem longClickItem = (LongClickItem) V.next();
                    if (longClickItem.getType() == 1 || longClickItem.getType() == 2 || longClickItem.getType() == 5) {
                        V.remove();
                    }
                }
            }
            mVar.e(arrayList);
            horizontalRecyclerView.setLayoutManager(new LinearLayoutManager(ContextMenuHelper.this.h, 0, false));
            horizontalRecyclerView.setAdapter(mVar);
            this.j.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            this.g = this.j.getMeasuredWidth();
            this.h = this.j.getMeasuredHeight();
            PopupWindow popupWindow = new PopupWindow((View) this.j, this.g, -2, false);
            com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
            this.e = popupWindow;
            popupWindow.setClippingEnabled(false);
            if (l.u(arrayList) % 2 == 0) {
                this.j.setTriangleOffset(ScreenUtil.dip2px(8.0f));
            } else {
                this.j.setTriangleOffset(0);
            }
            if (i2 > 0 && i3 > 0 && i4 > 0 && (i5 = i2 + (this.g / 2)) < i3) {
                this.j.setTriangleOffset((i3 - i5) + ScreenUtil.dip2px(12.0f));
            }
            mVar.f10034a = new m.b(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.f
                private final ContextMenuHelper.e b;

                @Override // com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.mallChatHelper.a.m.b
                public void a(int i6) {
                    this.b.d(i6);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            };
        }

        public void b(boolean z) {
            int i;
            int i2;
            ContextMenuHelper.this.x(100);
            ContextMenuHelper.this.i.getLocationInWindow(this.f);
            Layout layout = ContextMenuHelper.this.i.getLayout();
            int primaryHorizontal = (((((int) (layout.getPrimaryHorizontal(ContextMenuHelper.this.d.f10572a) + j.e(ContextMenuHelper.this.i, ContextMenuHelper.this.d.b))) / 2) + l.b(this.f, 0)) + ContextMenuHelper.this.i.getPaddingLeft()) - (this.g / 2);
            int lineTop = ((layout.getLineTop(layout.getLineForOffset(ContextMenuHelper.this.d.f10572a)) + l.b(this.f, 1)) - this.h) + ContextMenuHelper.this.i.getPaddingTop();
            if (primaryHorizontal <= 0) {
                primaryHorizontal = 16;
            }
            if (ContextMenuHelper.this.q != null) {
                i = ContextMenuHelper.this.q.a();
            } else {
                i = 0;
            }
            if (lineTop < ContextMenuHelper.this.p + i) {
                lineTop = ContextMenuHelper.this.p + i;
            }
            int[] iArr = new int[2];
            ContextMenuHelper.this.i.getLocationInWindow(iArr);
            if (this.j.getMeasuredHeight() + lineTop > (l.b(iArr, 1) + ContextMenuHelper.this.i.getMeasuredHeight()) - ContextMenuHelper.this.i.getPaddingBottom()) {
                lineTop = (l.b(iArr, 1) + ContextMenuHelper.this.i.getMeasuredHeight()) - ContextMenuHelper.this.i.getPaddingBottom();
                i2 = 2;
            } else {
                i2 = 4;
            }
            if (this.g + primaryHorizontal > j.a(ContextMenuHelper.this.h)) {
                primaryHorizontal = (j.a(ContextMenuHelper.this.h) - this.g) - 16;
            }
            if (primaryHorizontal < 0) {
                primaryHorizontal = 0;
            }
            if (Build.VERSION.SDK_INT >= 21) {
                this.e.setElevation(8.0f);
            }
            k(z, i2, primaryHorizontal, l.b(iArr, 0), l.b(iArr, 0) + ContextMenuHelper.this.i.getMeasuredWidth());
            this.e.showAtLocation(ContextMenuHelper.this.i, 0, primaryHorizontal, lineTop);
        }

        public void c() {
            this.e.dismiss();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(int i) {
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_migrate_context_menu_method_5920", true)) {
                if (ContextMenuHelper.this.f != null) {
                    ContextMenuHelper.this.f.a(i, ContextMenuHelper.this.d.c);
                }
            } else if (i == 0) {
                ContextMenuHelper.G(ContextMenuHelper.this.d.c);
                if (ContextMenuHelper.this.e != null) {
                    ContextMenuHelper.this.e.a(ContextMenuHelper.this.d.c);
                }
            } else if (ContextMenuHelper.this.f != null) {
                ContextMenuHelper.this.f.a(i, ContextMenuHelper.this.d.c);
            }
            ContextMenuHelper.this.z();
            ContextMenuHelper.this.y();
        }
    }

    public void B(int i, int i2) {
        if (i != -1) {
            this.d.f10572a = i;
        }
        if (i2 != -1) {
            this.d.b = i2;
        }
        if (this.d.f10572a > this.d.b) {
            int i3 = this.d.f10572a;
            i iVar = this.d;
            iVar.f10572a = iVar.b;
            this.d.b = i3;
        }
        Layout layout = this.i.getLayout();
        if (this.J != null && layout != null) {
            if (this.L == null) {
                this.L = new com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.a(this.K, this.i.getPaint(), layout);
            }
            this.L.f10567a = this.d;
            this.L.b = layout.getLineForOffset(this.d.f10572a);
            this.L.c = layout.getLineForOffset(this.d.b);
            int m = l.m(this.J.toString());
            if (this.d.b > m) {
                this.d.b = m;
            }
            i iVar2 = this.d;
            iVar2.c = this.J.subSequence(iVar2.f10572a, this.d.b).toString();
            this.J.setSpan(this.L, 0, this.d.b, 18);
            h hVar = this.e;
            if (hVar != null) {
                hVar.a(this.d.c);
            }
        }
    }

    public void y() {
        this.m = true;
        CursorHandle cursorHandle = this.f10558a;
        if (cursorHandle != null) {
            cursorHandle.b();
        }
        CursorHandle cursorHandle2 = this.b;
        if (cursorHandle2 != null) {
            cursorHandle2.b();
        }
        e eVar = this.c;
        if (eVar != null) {
            eVar.c();
        }
    }

    public static void G(String str) {
        com.xunmeng.pinduoduo.clipboard.f.g(str, "com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper");
    }

    private void Q() {
        this.i.removeCallbacks(this.O);
        this.i.postDelayed(this.O, 100L);
    }

    private void R() {
        this.i.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ContextMenuHelper.this.z();
                ContextMenuHelper.this.y();
            }
        });
        this.i.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00072Wn", "0");
                ContextMenuHelper.this.C();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
            }
        });
        g gVar = this.n;
        if (gVar != null) {
            gVar.b(this);
            this.r = this.n.getBottomThreshold();
        } else {
            this.r = ScreenUtil.getDisplayHeight(this.h);
        }
        this.p = ScreenUtil.getStatusBarHeight(this.h) + this.h.getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f0800e1);
        y();
        z();
        this.l = false;
        this.m = false;
        if (this.f10558a == null) {
            this.f10558a = new CursorHandle(true);
        }
        if (this.b == null) {
            this.b = new CursorHandle(false);
        }
        if (this.c == null) {
            this.c = new e(this.h);
        }
        CharSequence a2 = this.i.a(this.s);
        int t = l.t(a2);
        if (a2 instanceof Spannable) {
            this.J = (Spannable) a2;
        }
        if (this.J != null && l.t(a2) > 0) {
            B(0, t);
            if (com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.b.c()) {
                this.M = new ViewTreeObserver.OnPreDrawListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.e

                    /* renamed from: a  reason: collision with root package name */
                    private final ContextMenuHelper f10571a;

                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public boolean onPreDraw() {
                        return this.f10571a.H();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f10571a = this;
                    }
                };
                this.i.getViewTreeObserver().addOnPreDrawListener(this.M);
            } else {
                A(this.f10558a);
                A(this.b);
            }
            this.o = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.ContextMenuHelper.5
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public void onScrollChanged() {
                    if (ContextMenuHelper.this.l && !ContextMenuHelper.this.m) {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00072Wl", "0");
                        ContextMenuHelper.this.l = false;
                        if (com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.b.c()) {
                            if (ContextMenuHelper.this.f10558a != null) {
                                ContextMenuHelper.this.f10558a.b();
                            }
                            if (ContextMenuHelper.this.b != null) {
                                ContextMenuHelper.this.b.b();
                            }
                            if (ContextMenuHelper.this.c != null) {
                                ContextMenuHelper.this.c.c();
                            }
                            ContextMenuHelper.this.E();
                            return;
                        }
                        ContextMenuHelper.this.z();
                        ContextMenuHelper.this.y();
                    }
                }
            };
            this.i.getViewTreeObserver().addOnScrollChangedListener(this.o);
            if (!com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.b.c()) {
                this.c.b(false);
            }
            PLog.logI("ContextMenuHelper", "show", "0");
        }
    }

    public static boolean v() {
        if (Build.VERSION.SDK_INT >= 16) {
            return true;
        }
        return false;
    }

    public void A(CursorHandle cursorHandle) {
        int i;
        Layout layout = this.i.getLayout();
        if (cursorHandle.l) {
            i = this.d.f10572a;
        } else {
            i = this.d.b;
        }
        int i2 = 0;
        if (j.g(layout, i) && Build.VERSION.SDK_INT >= 16) {
            i2 = (int) (0 + this.i.getLineSpacingExtra());
        }
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_set_line_begin_5830", true) && cursorHandle.l) {
            cursorHandle.d((int) layout.getPrimaryHorizontal(i), i2 + layout.getLineBottom(layout.getLineForOffset(this.d.f10572a)));
            return;
        }
        cursorHandle.d((int) j.e(this.i, i), i2 + j.f(layout, i));
    }

    public void C() {
        this.i.getViewTreeObserver().removeOnScrollChangedListener(this.o);
        if (com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.b.c()) {
            this.i.getViewTreeObserver().removeOnPreDrawListener(this.M);
        }
        z();
        y();
        this.f10558a = null;
        this.b = null;
        this.c = null;
    }

    public void D() {
        this.i.removeCallbacks(this.P);
        this.i.postDelayed(this.P, 200L);
    }

    public void E() {
        this.i.removeCallbacks(this.P);
    }

    public CursorHandle F(boolean z) {
        CursorHandle cursorHandle = this.f10558a;
        if (cursorHandle != null && cursorHandle.l == z) {
            return this.f10558a;
        }
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean H() {
        if (!this.l) {
            this.l = true;
            Q();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean I(View view) {
        if (this.t) {
            R();
        }
        view.setHapticFeedbackEnabled(this.t);
        return true;
    }

    public void u() {
        ChatPrivacyTextView chatPrivacyTextView = this.i;
        chatPrivacyTextView.setText(chatPrivacyTextView.a(this.s), TextView.BufferType.SPANNABLE);
        this.i.setOnLongClickListener(new View.OnLongClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.d

            /* renamed from: a  reason: collision with root package name */
            private final ContextMenuHelper f10570a;

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                return this.f10570a.I(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f10570a = this;
            }
        });
    }

    public void x(int i) {
        this.i.removeCallbacks(this.N);
        if (i <= 0) {
            this.N.run();
        } else {
            this.i.postDelayed(this.N, i);
        }
    }

    public void z() {
        com.xunmeng.pinduoduo.chat.chatBiz.view.widget.contextmenu.a aVar;
        this.d.c = null;
        Spannable spannable = this.J;
        if (spannable != null && (aVar = this.L) != null) {
            spannable.removeSpan(aVar);
            this.L = null;
        }
    }

    public ContextMenuHelper(a aVar) {
        ChatPrivacyTextView chatPrivacyTextView = aVar.f10565a;
        this.i = chatPrivacyTextView;
        this.h = chatPrivacyTextView.getContext();
        this.K = aVar.c;
        this.j = aVar.b;
        this.k = j.d(this.h, aVar.e);
        this.n = aVar.d;
        u();
    }

    public TextView w() {
        return this.i;
    }
}
