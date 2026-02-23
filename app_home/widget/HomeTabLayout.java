package com.xunmeng.pinduoduo.app_home.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.support.v4.view.ViewPager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.tablayout.TabLayout;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_default_home.e.i;
import com.xunmeng.pinduoduo.app_default_home.e.j;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.home.base.util.f;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.af;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HomeTabLayout extends TabLayout implements i {
    private static final String DEFAULT_NORMAL_COLOR = "#151516";
    private static final String DEFAULT_SELECTED_COLOR = "#e02e24";
    private static final String TAG = "HomeTabLayout";
    private boolean grayMode;

    public HomeTabLayout(Context context) {
        this(context, null);
    }

    public HomeTabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void initTabLayout(TabLayout.b bVar, ViewPager viewPager, boolean z) {
        setTitleUseIconFirst(true);
        setIndicatorWidthWrapContent(true);
        setTabFakeBold(true);
        addOnTabSelectedListener(bVar);
        setupWithViewPager(viewPager);
        setVisibility(0);
        setGrayMode(z);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.e.i
    public void drawCanvas(Canvas canvas) {
        int i;
        if (this.mTabStrip.getChildAt(0) == null) {
            return;
        }
        canvas.save();
        boolean z = true;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setTextSize(ScreenUtil.dip2px(15.0f));
        paint.setTextAlign(Paint.Align.CENTER);
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        float f = 2.0f;
        float height = (getHeight() / 2.0f) + (((fontMetrics.bottom - fontMetrics.top) / 2.0f) - fontMetrics.bottom);
        int a2 = h.a(DEFAULT_NORMAL_COLOR);
        int a3 = h.a(DEFAULT_SELECTED_COLOR);
        ColorStateList tabTextColors = getTabTextColors();
        if (tabTextColors != null) {
            a2 = tabTextColors.getColorForState(EMPTY_STATE_SET, h.a(DEFAULT_NORMAL_COLOR));
            a3 = tabTextColors.getColorForState(SELECTED_STATE_SET, h.a(DEFAULT_SELECTED_COLOR));
        }
        canvas.translate(this.mTabStrip.getPaddingLeft(), 0.0f);
        int paddingLeft = this.mTabStrip.getPaddingLeft();
        int tabCount = getTabCount();
        int i2 = 0;
        while (paddingLeft < getWidth() && i2 < tabCount) {
            View childAt = this.mTabStrip.getChildAt(i2);
            int width = childAt.getWidth();
            TabLayout.d tabAt = getTabAt(i2);
            if (tabAt != null) {
                if (!(tabAt.i() instanceof com.xunmeng.pinduoduo.home.base.entity.a) && tabAt.l() == null) {
                    throw new RuntimeException("home top tab has no data");
                }
                if (tabAt.i() instanceof com.xunmeng.pinduoduo.home.base.entity.a) {
                    com.xunmeng.pinduoduo.home.base.entity.a aVar = (com.xunmeng.pinduoduo.home.base.entity.a) tabAt.i();
                    Drawable a4 = aVar.a();
                    if (a4 != null) {
                        canvas.save();
                        canvas.translate((width - aVar.getBounds().right) / f, (childAt.getHeight() - aVar.getBounds().bottom) / f);
                        a4.draw(canvas);
                        canvas.restore();
                    } else {
                        throw new RuntimeException("home top tab has no default drawable");
                    }
                } else {
                    String valueOf = String.valueOf(tabAt.l());
                    String str = ImString.get(R.string.app_home_base_default_home_tab_title);
                    if (TextUtils.equals(valueOf, str)) {
                        paint.setColor(a3);
                        paint.setFakeBoldText(z);
                        i = 0;
                    } else {
                        paint.setColor(a2);
                        i = 0;
                        paint.setFakeBoldText(false);
                    }
                    Rect rect = new Rect();
                    paint.getTextBounds(valueOf, i, l.m(valueOf), rect);
                    canvas.drawText(valueOf, width / f, height, paint);
                    if (TextUtils.equals(valueOf, str)) {
                        Paint paint2 = new Paint();
                        paint2.setStyle(Paint.Style.FILL);
                        paint2.setColor(this.mTabStrip.getSelectedIndicatorColor());
                        int i3 = rect.right - rect.left;
                        canvas.drawRect(new Rect((width - i3) / 2, getHeight() - this.mTabStrip.getSelectedIndicatorHeight(), (i3 + width) / 2, getHeight()), paint2);
                    }
                }
                canvas.translate(width, 0.0f);
                i2++;
                paddingLeft += width;
                z = true;
                f = 2.0f;
            } else {
                throw new RuntimeException("home top tab is null");
            }
        }
        canvas.restore();
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.e.i
    public Rect getRect() {
        Rect rect = new Rect();
        rect.left = getLeft();
        rect.top = getTop() + af.g(getContext());
        rect.right = rect.left + getWidth();
        rect.bottom = rect.top + getHeight();
        return rect;
    }

    public HomeTabLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        PLog.logI(TAG, "HomeTabLayout context = " + context, "0");
        initView();
    }

    private void initView() {
        float f;
        Resources resources = getResources();
        PLog.logI(com.pushsdk.a.d, "\u0005\u000725Q", "0");
        setPadding(0, 0, 0, 0);
        setupTabRedDot(ScreenUtil.dip2px(43.0f), ScreenUtil.dip2px(10.0f), ScreenUtil.dip2px(3.5f));
        setLayoutParams(new ViewGroup.LayoutParams(-1, ((int) (resources.getDimension(R.dimen.pdd_res_0x7f0800fe) + 0.5f)) - ((int) (TypedValue.applyDimension(1, 6.0f, resources.getDisplayMetrics()) + 0.5f))));
        setBackgroundColor(-1);
        setContentInsetStart((int) (TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()) + 0.5f));
        setTabMinWidth(0);
        setTabTextAppearance(R.style.pdd_res_0x7f11021c);
        if (com.aimi.android.common.auth.b.S()) {
            f = 18.0f;
        } else {
            f = 16.0f;
        }
        setTabTextSize(TypedValue.applyDimension(1, f, resources.getDisplayMetrics()));
        setSelectedTabIndicatorColor(h.a(DEFAULT_SELECTED_COLOR));
        setTabPadding(0, (int) (TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()) + 0.5f), (int) (TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()) + 0.5f), (int) (TypedValue.applyDimension(1, 1.0f, resources.getDisplayMetrics()) + 0.5f));
        setTabTextColors(h.a(DEFAULT_NORMAL_COLOR), h.a(DEFAULT_SELECTED_COLOR));
        setSelectedTabIndicatorHeight((int) (TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics()) + 0.5f));
        setTabMode(0);
        PLog.logI(com.pushsdk.a.d, "\u0005\u000726o", "0");
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.e.i
    public Rect getSnapshotRect() {
        return j.b(this);
    }

    public void onSkinChanged(int i, int i2, int i3, int i4, int i5) {
        setBackgroundColor(i);
        if (i2 != 0) {
            setBackgroundColor(i2);
        }
        setTabTextColors(i3, i4);
        setSelectedTabIndicatorColor(i4);
        updateTabRedDot(i5);
    }

    public void setGrayMode(boolean z) {
        if (!com.xunmeng.pinduoduo.app_default_home.c.c.g()) {
            if (this.grayMode) {
                this.grayMode = false;
                f.d(this, false);
            }
        } else if (z != this.grayMode) {
            this.grayMode = z;
            f.d(this, z);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.e.i
    public void setSnapshotRect(Rect rect) {
        j.a(this, rect);
    }

    @Override // com.xunmeng.android_ui.tablayout.TabLayout
    public boolean isCreateViewLightweight() {
        return true;
    }
}
