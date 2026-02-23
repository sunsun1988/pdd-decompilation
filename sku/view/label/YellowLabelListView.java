package com.xunmeng.pinduoduo.sku.view.label;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.auth.b;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.sku_service.entity.h;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui.widget.BorderTextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class YellowLabelListView extends LinearLayout {
    private final List<h> c;
    private h d;
    private int e;
    private boolean f;
    private final boolean g;
    private PddHandler h;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    static class a implements PddHandler.b {

        /* renamed from: a  reason: collision with root package name */
        private WeakReference<YellowLabelListView> f21002a;

        @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.b
        public void handleMessage(Message message) {
            YellowLabelListView yellowLabelListView;
            if (message.what == 0 && (yellowLabelListView = this.f21002a.get()) != null) {
                yellowLabelListView.j();
            }
        }

        public a(YellowLabelListView yellowLabelListView) {
            this.f21002a = new WeakReference<>(yellowLabelListView);
        }
    }

    private void i() {
        setBaselineAligned(false);
    }

    private int getLabelHeight() {
        if (this.f) {
            return 22;
        }
        return 19;
    }

    private int getLabelMargin() {
        if (this.f) {
            return 6;
        }
        return 4;
    }

    private int getLabelTextSize() {
        if (this.f) {
            return 16;
        }
        return 13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        int indexOf;
        View childAt;
        h hVar = this.d;
        if (hVar == null || (indexOf = this.c.indexOf(hVar)) < 0 || indexOf >= getChildCount() || (childAt = getChildAt(indexOf)) == null) {
            return;
        }
        long j = hVar.c * 1000;
        long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
        if (j - realLocalTimeV2 >= 0) {
            String a2 = com.xunmeng.pinduoduo.sku.view.label.a.a(hVar.f21750a, j, realLocalTimeV2);
            if (childAt instanceof TextView) {
                l.O((TextView) childAt, a2);
            }
            this.h.sendEmptyMessageDelayed("YellowLabelListView#countDownLabel", 0, m(hVar.f21750a, j, realLocalTimeV2));
            return;
        }
        this.d = null;
        this.c.remove(hVar);
        removeViewAt(indexOf);
        k();
    }

    private void k() {
        int i;
        int i2;
        int i3;
        CharSequence charSequence;
        String str;
        int i4;
        TextView textView;
        int i5;
        CharSequence charSequence2;
        String str2;
        int i6;
        int childCount = getChildCount();
        int u = l.u(this.c);
        if (childCount > u) {
            for (int i7 = childCount - 1; i7 >= u; i7--) {
                removeViewAt(i7);
            }
            childCount = getChildCount();
        }
        int i8 = childCount;
        if (getContext() == null || (i = this.e) <= 0) {
            return;
        }
        float f = 0.0f;
        int i9 = 0;
        while (true) {
            if (i9 >= u) {
                break;
            }
            CharSequence charSequence3 = null;
            if (i9 < i8) {
                View childAt = getChildAt(i9);
                if (childAt instanceof TextView) {
                    TextView textView2 = (TextView) childAt;
                    h hVar = (h) l.y(this.c, i9);
                    float f2 = f;
                    long j = 1000 * hVar.c;
                    if (j == 0) {
                        if (this.g && hVar.d == 300) {
                            charSequence3 = com.xunmeng.pinduoduo.sku.view.label.a.b(textView2, hVar.f21750a, hVar.e, hVar.f, hVar.g);
                        }
                        str2 = hVar.f21750a;
                        textView = textView2;
                        i2 = u;
                        i3 = i8;
                        charSequence2 = charSequence3;
                        i5 = -1;
                    } else {
                        long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
                        String a2 = com.xunmeng.pinduoduo.sku.view.label.a.a(hVar.f21750a, j, realLocalTimeV2);
                        this.d = hVar;
                        i2 = u;
                        textView = textView2;
                        i3 = i8;
                        i5 = -1;
                        this.h.sendEmptyMessageDelayed("YellowLabelListView#countDownLabel", 0, m(hVar.f21750a, j, realLocalTimeV2));
                        charSequence2 = null;
                        str2 = a2;
                    }
                    float measureText = textView.getPaint().measureText(str2) + childAt.getPaddingLeft() + childAt.getPaddingRight() + (ScreenUtil.dip2px(0.5f) * 2);
                    if (charSequence2 != null && hVar.e != null && hVar.f > 0) {
                        measureText += ScreenUtil.dip2px(hVar.f + 3);
                    }
                    if (i9 > 0) {
                        i6 = ScreenUtil.dip2px(getLabelMargin());
                    } else {
                        i6 = 0;
                    }
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
                    layoutParams.width = -2;
                    layoutParams.leftMargin = i6;
                    float f3 = i6;
                    if (f2 + measureText + f3 <= i) {
                        if (charSequence2 != null) {
                            TextView textView3 = textView;
                            l.O(textView3, charSequence2);
                            textView3.setTextColor(i5);
                            textView3.setBackgroundColor(-2085340);
                        } else {
                            TextView textView4 = textView;
                            l.O(textView4, str2);
                            textView4.setTextColor(-2085340);
                            textView4.setBackgroundColor(0);
                        }
                        f = f2 + measureText + f3;
                    } else {
                        removeView(textView);
                        if (!com.xunmeng.pinduoduo.sku_service.util.a.o()) {
                            break;
                        }
                        f = f2;
                    }
                } else {
                    Logger.logE("SkuLabelListView", "adjustViews unsupported view " + childAt, "0");
                    break;
                }
            } else {
                i2 = u;
                i3 = i8;
                float f4 = f;
                float f5 = i;
                if (f4 < f5) {
                    h hVar2 = (h) l.y(this.c, i9);
                    TextView l = l(hVar2, getContext());
                    long j2 = 1000 * hVar2.c;
                    long realLocalTimeV22 = TimeStamp.getRealLocalTimeV2();
                    if (j2 == 0) {
                        if (this.g && hVar2.d == 300) {
                            charSequence3 = com.xunmeng.pinduoduo.sku.view.label.a.b(l, hVar2.f21750a, hVar2.e, hVar2.f, hVar2.g);
                        }
                        str = hVar2.f21750a;
                        charSequence = charSequence3;
                    } else {
                        String a3 = com.xunmeng.pinduoduo.sku.view.label.a.a(hVar2.f21750a, j2, realLocalTimeV22);
                        this.d = hVar2;
                        this.h.sendEmptyMessageDelayed("YellowLabelListView#countDownLabel", 0, m(hVar2.f21750a, j2, realLocalTimeV22));
                        charSequence = null;
                        str = a3;
                    }
                    float measureText2 = l.getPaint().measureText(str) + l.getPaddingLeft() + l.getPaddingRight() + (ScreenUtil.dip2px(0.5f) * 2);
                    if (charSequence != null && hVar2.e != null && hVar2.f > 0) {
                        measureText2 += ScreenUtil.dip2px(hVar2.f + 3);
                    }
                    if (charSequence != null) {
                        l.O(l, charSequence);
                        l.setTextColor(-1);
                        l.setBackgroundColor(-2085340);
                    } else {
                        l.O(l, str);
                        l.setTextColor(-2085340);
                        l.setBackgroundColor(0);
                    }
                    if (i9 > 0) {
                        i4 = ScreenUtil.dip2px(getLabelMargin());
                    } else {
                        i4 = 0;
                    }
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, ScreenUtil.dip2px(getLabelHeight()));
                    layoutParams2.leftMargin = i4;
                    float f6 = i4;
                    if (f4 + measureText2 + f6 <= f5) {
                        addView(l, layoutParams2);
                        f = f4 + measureText2 + f6;
                    }
                }
                f = f4;
            }
            i9++;
            i8 = i3;
            u = i2;
        }
        if (getChildCount() == 0) {
            setVisibility(8);
        }
        requestLayout();
    }

    private TextView l(h hVar, Context context) {
        BorderTextView borderTextView = new BorderTextView(getContext());
        int color = context.getResources().getColor(R.color.pdd_res_0x7f0602b1);
        borderTextView.setTextColor(color);
        borderTextView.setTextSize(1, getLabelTextSize());
        borderTextView.setEllipsize(TextUtils.TruncateAt.END);
        borderTextView.setIncludeFontPadding(false);
        borderTextView.setPadding(ScreenUtil.dip2px(4.0f), 0, ScreenUtil.dip2px(4.0f), 0);
        borderTextView.setGravity(19);
        borderTextView.setLines(1);
        borderTextView.setStrokeWidth(0.5f);
        borderTextView.setStrokeColor(color);
        borderTextView.setCornerRadius(2.0f);
        return borderTextView;
    }

    private long m(String str, long j, long j2) {
        if (str != null && str.contains("#time#")) {
            return 1000L;
        }
        return j - j2;
    }

    public void a(List<h> list, int i) {
        if (this.h.hasMessages(0)) {
            this.h.removeMessages(0);
            this.d = null;
        }
        if (list != null && !list.isEmpty()) {
            this.e = i;
            this.e = i - 1;
            setVisibility(0);
            Iterator V = l.V(list);
            while (V.hasNext()) {
                h hVar = (h) V.next();
                if (hVar == null) {
                    V.remove();
                } else if (TextUtils.isEmpty(hVar.f21750a)) {
                    V.remove();
                } else {
                    long j = hVar.c * 1000;
                    if (j > 0 && j <= TimeStamp.getRealLocalTimeV2()) {
                        V.remove();
                    }
                }
            }
            List<h> list2 = this.c;
            if (list2 != list) {
                list2.clear();
                this.c.addAll(list);
            }
            k();
            return;
        }
        removeAllViews();
        this.c.clear();
        setVisibility(8);
    }

    public YellowLabelListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new ArrayList(4);
        this.e = 0;
        this.f = b.S();
        this.g = com.xunmeng.pinduoduo.sku.a.a.m();
        this.h = ThreadPool.getInstance().newMainHandler(ThreadBiz.Checkout, new a(this));
        i();
    }

    public YellowLabelListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = new ArrayList(4);
        this.e = 0;
        this.f = b.S();
        this.g = com.xunmeng.pinduoduo.sku.a.a.m();
        this.h = ThreadPool.getInstance().newMainHandler(ThreadBiz.Checkout, new a(this));
        i();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.d != null) {
            j();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.h.hasMessages(0)) {
            this.h.removeMessages(0);
        }
    }

    public List<h> getOriginalLabels() {
        return this.c;
    }
}
