package com.xunmeng.pinduoduo.chat.base.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.base.widget.b;
import java.lang.ref.WeakReference;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.base.widget.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0516b {
        void a();
    }

    private int[] h(View view, View view2, int i) {
        int[] iArr = new int[2];
        view2.getLocationInWindow(iArr);
        int b = (l.b(iArr, 0) + (view2.getWidth() / 2)) - (view.getMeasuredWidth() / 2);
        int b2 = (l.b(iArr, 1) - view.getMeasuredHeight()) + ScreenUtil.dip2px(5.0f);
        if (b <= 0) {
            b = 16;
        }
        if (view.getMeasuredWidth() + b + 16 >= ScreenUtil.getDisplayWidth(view2.getContext())) {
            b = (ScreenUtil.getDisplayWidth(view2.getContext()) - view.getMeasuredWidth()) - 16;
        }
        if (b2 >= i) {
            i = b2;
        }
        return new int[]{b, i};
    }

    public void a(Context context, List<a> list, View view, View view2, InterfaceC0516b interfaceC0516b) {
        int[] iArr = new int[2];
        if (view2 != null) {
            view2.getLocationInWindow(iArr);
        }
        b(context, list, view, l.b(iArr, 0), interfaceC0516b);
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f9059a;
        public View.OnClickListener b;

        public a(String str, View.OnClickListener onClickListener) {
            this.f9059a = str;
            this.b = onClickListener;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(a aVar, PopupWindow popupWindow, View view) {
        if (aVar.b != null) {
            aVar.b.onClick(view);
        }
        popupWindow.dismiss();
    }

    private TextView f(Context context) {
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        textView.setTextColor(-1);
        textView.setLines(1);
        textView.setPadding(ScreenUtil.dip2px(16.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(16.0f), ScreenUtil.dip2px(12.0f));
        textView.setIncludeFontPadding(false);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return textView;
    }

    private View g(Context context) {
        View view = new View(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(1, -1);
        layoutParams.leftMargin = ScreenUtil.dip2px(2.0f);
        view.setBackgroundColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#ff676769"));
        view.setLayoutParams(layoutParams);
        return view;
    }

    public void b(Context context, List<a> list, final View view, int i, final InterfaceC0516b interfaceC0516b) {
        if (context != null && list != null && l.u(list) > 0 && view != null) {
            ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c00cc, (ViewGroup) null);
            final PopupWindow popupWindow = new PopupWindow((View) viewGroup, -2, -2, false);
            com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
            viewGroup.removeAllViews();
            int[] iArr = new int[l.u(list) - 1];
            int paddingLeft = viewGroup.getPaddingLeft();
            for (int i2 = 0; i2 < l.u(list); i2++) {
                final a aVar = (a) l.y(list, i2);
                TextView f = f(context);
                l.O(f, aVar.f9059a);
                f.setOnClickListener(new View.OnClickListener(aVar, popupWindow) { // from class: com.xunmeng.pinduoduo.chat.base.widget.c

                    /* renamed from: a  reason: collision with root package name */
                    private final b.a f9060a;
                    private final PopupWindow b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        b.e(this.f9060a, this.b, view2);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9060a = aVar;
                        this.b = popupWindow;
                    }
                });
                paddingLeft = (int) (paddingLeft + f.getPaint().measureText(aVar.f9059a) + f.getPaddingLeft() + f.getPaddingRight());
                viewGroup.addView(f);
                if (i2 != l.u(list) - 1) {
                    View g = g(context);
                    viewGroup.addView(g);
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) g.getLayoutParams();
                    iArr[i2] = layoutParams.leftMargin + paddingLeft;
                    paddingLeft += layoutParams.width + layoutParams.leftMargin + layoutParams.rightMargin;
                }
            }
            BubbleLayout bubbleLayout = (BubbleLayout) viewGroup.findViewById(R.id.pdd_res_0x7f090de8);
            viewGroup.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int[] h = h(viewGroup, view, i);
            if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_context_menu_direct_top_5780", true)) {
                int b = l.b(h, 1);
                int[] iArr2 = new int[2];
                view.getLocationInWindow(iArr2);
                if (b + bubbleLayout.getMeasuredHeight() > (l.b(iArr2, 1) + view.getMeasuredHeight()) - bubbleLayout.getMeasuredHeight()) {
                    bubbleLayout.setDirection(2);
                    bubbleLayout.setPadding(bubbleLayout.getPaddingLeft(), ScreenUtil.dip2px(12.0f), bubbleLayout.getPaddingRight(), 0);
                    h[1] = (l.b(iArr2, 1) + view.getMeasuredHeight()) - ScreenUtil.dip2px(5.0f);
                }
            }
            h[0] = l.b(h, 0) - i(view, iArr, bubbleLayout, l.b(h, 0));
            if (Build.VERSION.SDK_INT >= 21) {
                popupWindow.setElevation(8.0f);
            }
            popupWindow.setWidth(viewGroup.getMeasuredWidth());
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
            popupWindow.setOutsideTouchable(true);
            popupWindow.setFocusable(true);
            final WeakReference weakReference = new WeakReference(popupWindow);
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.xunmeng.pinduoduo.chat.base.widget.b.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                    if (weakReference.get() != null) {
                        ((PopupWindow) weakReference.get()).dismiss();
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                }
            });
            final ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener(weakReference) { // from class: com.xunmeng.pinduoduo.chat.base.widget.d

                /* renamed from: a  reason: collision with root package name */
                private final WeakReference f9061a;

                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public void onScrollChanged() {
                    b.d(this.f9061a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9061a = weakReference;
                }
            };
            view.getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
            popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener(view, onScrollChangedListener, interfaceC0516b) { // from class: com.xunmeng.pinduoduo.chat.base.widget.e

                /* renamed from: a  reason: collision with root package name */
                private final View f9062a;
                private final ViewTreeObserver.OnScrollChangedListener b;
                private final b.InterfaceC0516b c;

                @Override // android.widget.PopupWindow.OnDismissListener
                public void onDismiss() {
                    b.c(this.f9062a, this.b, this.c);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9062a = view;
                    this.b = onScrollChangedListener;
                    this.c = interfaceC0516b;
                }
            });
            popupWindow.showAtLocation(view, 0, l.b(h, 0), l.b(h, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void c(View view, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener, InterfaceC0516b interfaceC0516b) {
        view.getViewTreeObserver().removeOnScrollChangedListener(onScrollChangedListener);
        if (interfaceC0516b != null) {
            interfaceC0516b.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d(WeakReference weakReference) {
        if (weakReference.get() != null) {
            ((PopupWindow) weakReference.get()).dismiss();
        }
    }

    private int i(View view, int[] iArr, BubbleLayout bubbleLayout, int i) {
        int paddingTop;
        if (bubbleLayout.getDirection() == 4) {
            paddingTop = bubbleLayout.getPaddingBottom();
        } else {
            paddingTop = bubbleLayout.getPaddingTop();
        }
        int measuredWidth = ((bubbleLayout.getMeasuredWidth() / 2) - (paddingTop / 2)) + bubbleLayout.getTriangleOffset();
        int paddingBottom = bubbleLayout.getPaddingBottom() + measuredWidth;
        int[] iArr2 = new int[2];
        view.getLocationInWindow(iArr2);
        int i2 = 0;
        int b = (int) ((l.b(iArr2, 0) + (view.getWidth() / 2.0f)) - (((i + measuredWidth) + (i + paddingBottom)) / 2.0f));
        int i3 = measuredWidth + b;
        int i4 = paddingBottom + b;
        int length = iArr.length;
        int i5 = 0;
        while (true) {
            if (i5 < length) {
                int b2 = l.b(iArr, i5);
                if (i3 <= b2 && i4 >= b2) {
                    i2 = b2 - i3;
                    b += i2;
                    break;
                }
                i5++;
            } else {
                break;
            }
        }
        bubbleLayout.setTriangleOffset(b);
        return i2;
    }
}
