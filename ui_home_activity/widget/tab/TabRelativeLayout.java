package com.xunmeng.pinduoduo.ui_home_activity.widget.tab;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.auth.b;
import com.bumptech.glide.load.resource.c.c;
import com.pushsdk.a;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.home.base.util.d;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.ui_home_activity.widget.tab.TabRelativeLayout;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TabRelativeLayout extends RelativeLayout {
    public static final int INVALID_NUMBER = -1;
    private TextView digitalFlagView;
    private ImageView dotView;
    private int mBadgeNum;
    private int marginDigital;
    private int marginDot;
    private View.OnLayoutChangeListener onLayoutChangeListener;
    private ImageView tabImageView;
    private TextView tabTitleView;
    private TextWatcher textWatcher;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.TabRelativeLayout$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements View.OnLayoutChangeListener {
        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            int i9 = i3 - i;
            if (i9 == i7 - i5) {
                return;
            }
            int i10 = i9 / 2;
            int i11 = TabRelativeLayout.this.marginDot + i10;
            int i12 = i10 + TabRelativeLayout.this.marginDigital;
            ((ViewGroup.MarginLayoutParams) TabRelativeLayout.this.dotView.getLayoutParams()).leftMargin = i11;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TabRelativeLayout.this.digitalFlagView.getLayoutParams();
            CharSequence text = TabRelativeLayout.this.digitalFlagView.getText();
            if (!TextUtils.isEmpty(text)) {
                int measureText = (int) (TabRelativeLayout.this.digitalFlagView.getPaint().measureText(text.toString()) + TabRelativeLayout.this.digitalFlagView.getPaddingLeft() + TabRelativeLayout.this.digitalFlagView.getPaddingRight() + 0.5f);
                if (measureText + i12 > i9) {
                    i12 = i9 - measureText;
                }
            }
            marginLayoutParams.leftMargin = i12;
            ThreadPool.getInstance().uiTaskWithView(TabRelativeLayout.this, ThreadBiz.Home, "TabRelativeLayout#onLayoutChange", new Runnable(this) { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.TabRelativeLayout$1$$Lambda$0
                private final TabRelativeLayout.AnonymousClass1 arg$1;

                @Override // java.lang.Runnable
                public void run() {
                    this.arg$1.lambda$onLayoutChange$0$TabRelativeLayout$1();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.arg$1 = this;
                }
            });
        }

        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void lambda$onLayoutChange$0$TabRelativeLayout$1() {
            TabRelativeLayout.this.requestLayout();
        }
    }

    private boolean hasBadge() {
        ImageView imageView = this.dotView;
        if (imageView != null && this.digitalFlagView != null && (imageView.getVisibility() == 0 || this.digitalFlagView.getVisibility() == 0)) {
            return true;
        }
        return false;
    }

    private boolean isShowingGif() {
        ImageView imageView = this.tabImageView;
        if (imageView != null && (imageView.getDrawable() instanceof c)) {
            return true;
        }
        return false;
    }

    public String getBadgeNum() {
        if (this.mBadgeNum < 0) {
            return a.d;
        }
        return this.mBadgeNum + a.d;
    }

    public Rect getImageRect() {
        Rect rect = new Rect();
        ImageView imageView = this.tabImageView;
        if (imageView != null) {
            rect.left = imageView.getLeft();
            rect.top = this.tabImageView.getTop();
            rect.right = rect.left + this.tabImageView.getWidth();
            rect.bottom = rect.top + this.tabImageView.getHeight();
        }
        return rect;
    }

    public Map<String, String> getTrackInfo() {
        Object obj;
        HashMap hashMap = new HashMap(3);
        boolean hasBadge = hasBadge();
        String str = "1";
        if (hasBadge) {
            obj = "1";
        } else {
            obj = "0";
        }
        l.I(hashMap, "has_badge", obj);
        if (hasBadge) {
            l.I(hashMap, "badge_num", getBadgeNum());
        }
        if (!isShowingGif()) {
            str = "0";
        }
        l.I(hashMap, "is_gif", str);
        return hashMap;
    }

    public TabRelativeLayout(Context context) {
        super(context);
        this.marginDot = ScreenUtil.dip2px(7.0f);
        this.marginDigital = ScreenUtil.dip2px(2.0f);
        this.mBadgeNum = -1;
        this.onLayoutChangeListener = new AnonymousClass1();
        this.textWatcher = new TextWatcher() { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.TabRelativeLayout.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                int width = TabRelativeLayout.this.getWidth();
                int i = (width / 2) + TabRelativeLayout.this.marginDigital;
                CharSequence text = TabRelativeLayout.this.digitalFlagView.getText();
                if (!TextUtils.isEmpty(text) && l.t(text) > 0) {
                    int measureText = (int) (TabRelativeLayout.this.digitalFlagView.getPaint().measureText(text.toString()) + TabRelativeLayout.this.digitalFlagView.getPaddingLeft() + TabRelativeLayout.this.digitalFlagView.getPaddingRight() + 0.5f);
                    if (measureText + i > TabRelativeLayout.this.getWidth()) {
                        i = width - measureText;
                    }
                    ((ViewGroup.MarginLayoutParams) TabRelativeLayout.this.digitalFlagView.getLayoutParams()).leftMargin = i;
                    TabRelativeLayout.this.digitalFlagView.requestLayout();
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        };
        initView();
    }

    public TabRelativeLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.marginDot = ScreenUtil.dip2px(7.0f);
        this.marginDigital = ScreenUtil.dip2px(2.0f);
        this.mBadgeNum = -1;
        this.onLayoutChangeListener = new AnonymousClass1();
        this.textWatcher = new TextWatcher() { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.TabRelativeLayout.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                int width = TabRelativeLayout.this.getWidth();
                int i = (width / 2) + TabRelativeLayout.this.marginDigital;
                CharSequence text = TabRelativeLayout.this.digitalFlagView.getText();
                if (!TextUtils.isEmpty(text) && l.t(text) > 0) {
                    int measureText = (int) (TabRelativeLayout.this.digitalFlagView.getPaint().measureText(text.toString()) + TabRelativeLayout.this.digitalFlagView.getPaddingLeft() + TabRelativeLayout.this.digitalFlagView.getPaddingRight() + 0.5f);
                    if (measureText + i > TabRelativeLayout.this.getWidth()) {
                        i = width - measureText;
                    }
                    ((ViewGroup.MarginLayoutParams) TabRelativeLayout.this.digitalFlagView.getLayoutParams()).leftMargin = i;
                    TabRelativeLayout.this.digitalFlagView.requestLayout();
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        };
        initView();
    }

    public TabRelativeLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.marginDot = ScreenUtil.dip2px(7.0f);
        this.marginDigital = ScreenUtil.dip2px(2.0f);
        this.mBadgeNum = -1;
        this.onLayoutChangeListener = new AnonymousClass1();
        this.textWatcher = new TextWatcher() { // from class: com.xunmeng.pinduoduo.ui_home_activity.widget.tab.TabRelativeLayout.2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                int width = TabRelativeLayout.this.getWidth();
                int i2 = (width / 2) + TabRelativeLayout.this.marginDigital;
                CharSequence text = TabRelativeLayout.this.digitalFlagView.getText();
                if (!TextUtils.isEmpty(text) && l.t(text) > 0) {
                    int measureText = (int) (TabRelativeLayout.this.digitalFlagView.getPaint().measureText(text.toString()) + TabRelativeLayout.this.digitalFlagView.getPaddingLeft() + TabRelativeLayout.this.digitalFlagView.getPaddingRight() + 0.5f);
                    if (measureText + i2 > TabRelativeLayout.this.getWidth()) {
                        i2 = width - measureText;
                    }
                    ((ViewGroup.MarginLayoutParams) TabRelativeLayout.this.digitalFlagView.getLayoutParams()).leftMargin = i2;
                    TabRelativeLayout.this.digitalFlagView.requestLayout();
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i2, int i22, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i2, int i22, int i3) {
            }
        };
        initView();
    }

    private void initView() {
        int applyDimension;
        float f;
        Resources resources = getResources();
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(14);
        if (b.S()) {
            applyDimension = 0;
        } else {
            applyDimension = (int) (TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()) + 0.5f);
        }
        layoutParams.bottomMargin = applyDimension;
        TextView textView = new TextView(getContext());
        this.tabTitleView = textView;
        textView.setIncludeFontPadding(false);
        this.tabTitleView.setTextColor(R.drawable.pdd_res_0x7f0706f6);
        TextView textView2 = this.tabTitleView;
        if (b.S()) {
            f = 17.0f;
        } else {
            f = 10.0f;
        }
        textView2.setTextSize(1, f);
        this.tabTitleView.setId(R.id.pdd_res_0x7f090233);
        addView(this.tabTitleView, layoutParams);
        int i = d.f16367a;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i, i);
        layoutParams2.addRule(14);
        layoutParams2.addRule(2, R.id.pdd_res_0x7f090233);
        layoutParams2.bottomMargin = (int) (TypedValue.applyDimension(1, 4.0f, resources.getDisplayMetrics()) + 0.5f);
        ImageView imageView = new ImageView(getContext());
        this.tabImageView = imageView;
        imageView.setId(R.id.pdd_res_0x7f09022d);
        addView(this.tabImageView, layoutParams2);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(9);
        layoutParams3.addRule(12);
        layoutParams3.bottomMargin = (int) (TypedValue.applyDimension(1, 36.0f, resources.getDisplayMetrics()) + 0.5f);
        layoutParams3.leftMargin = (int) (TypedValue.applyDimension(1, 43.0f, resources.getDisplayMetrics()) + 0.5f);
        ImageView imageView2 = new ImageView(getContext());
        this.dotView = imageView2;
        imageView2.setId(R.id.pdd_res_0x7f09022e);
        this.dotView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        l.U(this.dotView, 8);
        addView(this.dotView, layoutParams3);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, (int) (TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()) + 0.5f));
        layoutParams4.addRule(9);
        layoutParams4.addRule(12);
        layoutParams4.bottomMargin = (int) (TypedValue.applyDimension(1, 27.0f, resources.getDisplayMetrics()) + 0.5f);
        layoutParams4.leftMargin = (int) (TypedValue.applyDimension(1, 40.0f, resources.getDisplayMetrics()) + 0.5f);
        if (com.xunmeng.pinduoduo.util_home_activity.b.c()) {
            HomeTextView homeTextView = new HomeTextView(getContext());
            this.digitalFlagView = homeTextView;
            homeTextView.a(this, this.marginDigital);
        } else {
            this.digitalFlagView = new TextView(getContext());
        }
        this.digitalFlagView.setId(R.id.pdd_res_0x7f090232);
        this.digitalFlagView.setLines(1);
        this.digitalFlagView.setMinWidth((int) (TypedValue.applyDimension(1, 20.0f, resources.getDisplayMetrics()) + 0.5f));
        this.digitalFlagView.setPadding((int) (TypedValue.applyDimension(1, 5.5f, resources.getDisplayMetrics()) + 0.5f), 0, (int) (TypedValue.applyDimension(1, 5.5f, resources.getDisplayMetrics()) + 0.5f), (int) (TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()) + 0.5f));
        this.digitalFlagView.setGravity(17);
        this.digitalFlagView.setTextSize(1, 11.0f);
        this.digitalFlagView.setTextColor(-1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(h.a("#e02e24"));
        gradientDrawable.setStroke((int) (TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()) + 0.5f), -1);
        gradientDrawable.setCornerRadius((int) (TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()) + 0.5f));
        gradientDrawable.setSize(-2, (int) (TypedValue.applyDimension(1, 18.0f, resources.getDisplayMetrics()) + 0.5f));
        this.digitalFlagView.setBackgroundDrawable(gradientDrawable);
        this.digitalFlagView.setVisibility(8);
        addView(this.digitalFlagView, layoutParams4);
        if (!com.xunmeng.pinduoduo.util_home_activity.b.c()) {
            this.digitalFlagView.addTextChangedListener(this.textWatcher);
        }
        addOnLayoutChangeListener(this.onLayoutChangeListener);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public void setBadgeNum(int i) {
        this.mBadgeNum = i;
    }
}
