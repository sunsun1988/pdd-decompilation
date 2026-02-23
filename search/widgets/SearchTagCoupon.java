package com.xunmeng.pinduoduo.search.widgets;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.search.entity.c;
import com.xunmeng.pinduoduo.search.g.e;
import com.xunmeng.pinduoduo.search.s.u;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.CountDownListener;
import com.xunmeng.pinduoduo.widget.CountDownTextView;
import java.util.Locale;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SearchTagCoupon extends LinearLayout {

    /* renamed from: a  reason: collision with root package name */
    protected ImageView f20499a;
    protected TextView b;
    protected CountDownTextView c;
    private c i;
    private CountDownListener j;

    private void k() {
        ImageView imageView = new ImageView(getContext());
        this.f20499a = imageView;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = com.xunmeng.pinduoduo.search.d.b.d;
        }
        l.U(this.f20499a, 8);
        TextView textView = new TextView(getContext());
        this.b = textView;
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        this.b.setTextSize(1, 12.0f);
        this.b.setIncludeFontPadding(false);
        this.c = new CountDownTextView(getContext());
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        marginLayoutParams.leftMargin = com.xunmeng.pinduoduo.search.d.b.e;
        this.c.setLayoutParams(marginLayoutParams);
        this.c.setTextColor(h.a("#E02E24"));
        this.c.setTextSize(1, 12.0f);
        this.c.setIncludeFontPadding(false);
        addView(this.f20499a);
        addView(this.b);
        addView(this.c);
    }

    public void d(c cVar, int i) {
        int i2;
        if (this.f20499a == null || this.b == null || this.c == null) {
            removeAllViews();
            k();
        }
        this.i = cVar;
        if (f(cVar)) {
            final boolean z = false;
            setVisibility(0);
            c.a c = this.i.c();
            if (this.f20499a != null && c != null && !TextUtils.isEmpty(c.a())) {
                l.U(this.f20499a, 0);
                int i3 = com.xunmeng.pinduoduo.search.d.b.p;
                if (c.c() > 0 && c.b() > 0) {
                    i2 = (c.c() * i3) / c.b();
                } else {
                    i2 = com.xunmeng.pinduoduo.search.d.b.p;
                }
                ViewGroup.LayoutParams layoutParams = this.f20499a.getLayoutParams();
                layoutParams.width = i2;
                layoutParams.height = i3;
                GlideUtils.with(getContext()).load(c.a()).into(this.f20499a);
                i -= i2;
            }
            if (this.b != null) {
                l.O(this.b, cVar.d().a());
                this.b.setTextColor(r.b(cVar.d().b(), -2085340));
                i -= e.b(this.b);
            }
            CountDownTextView countDownTextView = this.c;
            if (countDownTextView != null) {
                z = (i - e.c(countDownTextView, l(this.i.e().a() - p.c(TimeStamp.getRealLocalTime()))) < 0 || this.i.e().a() > p.c(TimeStamp.getRealLocalTime()) + 86400000) ? true : true;
                this.c.setTextColor(r.b(this.i.e().b(), -2085340));
                this.c.setCountDownListener(new CountDownListener() { // from class: com.xunmeng.pinduoduo.search.widgets.SearchTagCoupon.1
                    @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                    public void onFinish() {
                        SearchTagCoupon.this.setVisibility(4);
                        if (SearchTagCoupon.this.c != null) {
                            SearchTagCoupon.this.c.stopResetInterval();
                        }
                        if (SearchTagCoupon.this.j != null) {
                            SearchTagCoupon.this.j.onFinish();
                        }
                    }

                    @Override // com.xunmeng.pinduoduo.widget.CountDownListener
                    public void onTick(long j, long j2) {
                        if (SearchTagCoupon.this.c != null) {
                            if (z) {
                                SearchTagCoupon.this.c.setVisibility(8);
                            }
                            SearchTagCoupon.this.c.setText(SearchTagCoupon.this.l(j - j2));
                        }
                    }
                });
                this.c.stopResetInterval();
                this.c.start(this.i.e().a(), 1000L);
                if (z) {
                    this.c.setVisibility(8);
                    return;
                }
                return;
            }
            return;
        }
        e();
    }

    public void e() {
        setVisibility(8);
        CountDownTextView countDownTextView = this.c;
        if (countDownTextView != null) {
            countDownTextView.stopResetInterval();
        }
        this.j = null;
    }

    public SearchTagCoupon(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackgroundColor(-1);
    }

    public SearchTagCoupon(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setBackgroundColor(-1);
    }

    public static boolean f(c cVar) {
        if (u.z() && cVar != null) {
            c.b d = cVar.d();
            c.C0827c e = cVar.e();
            if (d != null && !TextUtils.isEmpty(d.a()) && e != null && p.c(TimeStamp.getRealLocalTime()) < e.a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String l(long j) {
        long j2 = j / 3600000;
        long j3 = j % 3600000;
        return h.i(Locale.getDefault(), "%02d:%02d:%02d", Long.valueOf(j2), Long.valueOf(j3 / 60000), Long.valueOf((j3 % 60000) / 1000));
    }

    public void setFinishCallback(CountDownListener countDownListener) {
        this.j = countDownListener;
    }
}
