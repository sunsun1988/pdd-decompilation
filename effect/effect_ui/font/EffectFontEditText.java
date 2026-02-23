package com.xunmeng.pinduoduo.effect.effect_ui.font;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.SystemClock;
import android.support.v7.widget.AppCompatEditText;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.effect_core_api.foundation.u;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.effect.effect_ui.font.d;
import com.xunmeng.pinduoduo.effect.effect_ui.font.listener.TextLengthLimitListener;
import com.xunmeng.pinduoduo.util.r;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class EffectFontEditText extends AppCompatEditText implements TextWatcher {
    private static final String TAG = com.xunmeng.pinduoduo.effect.effect_ui.font.utils.b.a("EffectFontEditText");
    private static final Map<String, Bitmap> templateBitmapCache = new HashMap();
    private final int DEFAULT_IMAGE_DENSITY;
    private int downX;
    private int downY;
    private d fontTemplateModel;
    private boolean isDetached;
    private com.xunmeng.pinduoduo.effect.effect_ui.font.listener.a lineLimitListener;
    private String mBizType;
    private String mTemplatePath;
    private TextLengthLimitListener mTextLengthLimitListener;
    private int maxWidth;
    private OnSizeChangeListener onSizeChangeListener;
    private int originHeight;
    private int originWidth;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface OnSizeChangeListener {
        void onSizeChange(int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(int i, String str, Float f, Float f2);
    }

    private void drawBackground() {
        setBackgroundColor(0);
        d.b firstImageConfig = getFirstImageConfig();
        if (firstImageConfig == null) {
            return;
        }
        String str = this.mTemplatePath + File.separator + firstImageConfig.f14447a;
        if (!com.xunmeng.pinduoduo.basekit.d.a.d(new File(str))) {
            setBackgroundColor(0);
            return;
        }
        Bitmap decodeFile = BitmapFactory.decodeFile(str);
        if (decodeFile == null) {
            setBackgroundColor(0);
            return;
        }
        Bitmap scaleImage = scaleImage(decodeFile, 480);
        if (scaleImage == null) {
            return;
        }
        this.originWidth = scaleImage.getWidth();
        this.originHeight = scaleImage.getHeight();
        if (scaleImage != decodeFile) {
            decodeFile.recycle();
        }
        if (firstImageConfig.b == 1) {
            float[] fArr = firstImageConfig.c;
            if (fArr != null && fArr.length == 4) {
                e eVar = new e(getResources(), scaleImage);
                eVar.e(ScreenUtil.dip2px(l.d(fArr, 0)), Math.max(0, scaleImage.getWidth() - ScreenUtil.dip2px(l.d(fArr, 0) + l.d(fArr, 2))));
                eVar.f(ScreenUtil.dip2px(l.d(fArr, 1)), Math.max(0, scaleImage.getHeight() - ScreenUtil.dip2px(l.d(fArr, 1) + l.d(fArr, 3))));
                setBackgroundDrawable(eVar.i());
                return;
            }
            setBackgroundDrawable(new BitmapDrawable(getResources(), scaleImage));
        } else if (firstImageConfig.b == 0) {
            setBackgroundDrawable(new BitmapDrawable(getResources(), scaleImage));
        } else if (firstImageConfig.b == 2) {
            setBackgroundDrawable(new BitmapDrawable(getResources(), scaleImage));
        } else {
            setBackgroundDrawable(new ColorDrawable(getResources().getColor(17170445)));
        }
    }

    private int findContinuousEmojiCount(String str, int i) {
        int i2 = 0;
        while (i < l.m(str) && Character.isSupplementaryCodePoint(str.codePointAt(i))) {
            i2 += 2;
            i += 2;
        }
        return i2;
    }

    private Pair<String, Layout> getAvailableLayoutInfo() {
        return getAvailableLayoutInfo(false);
    }

    private void initTextParams() {
        float f;
        int i;
        setIncludeFontPadding(false);
        setTextColor(0);
        d.g firstTextConfig = getFirstTextConfig();
        int i2 = 17;
        boolean z = true;
        if (firstTextConfig != null && (i = firstTextConfig.f14452a) != 0) {
            if (i != 1) {
                if (i == 2) {
                    i2 = 5;
                }
            } else {
                i2 = 3;
            }
        }
        setGravity(i2);
        d.c cVar = null;
        if (firstTextConfig != null) {
            getPaint().setFakeBoldText(firstTextConfig.i);
            TextPaint paint = getPaint();
            if (firstTextConfig.n) {
                f = -0.25f;
            } else {
                f = 0.0f;
            }
            paint.setTextSkewX(f);
            if (!TextUtils.isEmpty(firstTextConfig.p)) {
                try {
                    if (com.xunmeng.effect_core_api.foundation.d.a().AB().a("ab_effect_is_use_typeface_interface_68900", false)) {
                        loadTypefaceByFoundation(firstTextConfig.p);
                    } else {
                        getPaint().setTypeface(loadTypefaceBySystem(this.mTemplatePath + File.separator + firstTextConfig.p));
                    }
                } catch (Exception e) {
                    com.xunmeng.pinduoduo.effect.e_component.c.a.e().g(e);
                    getPaint().setTypeface(null);
                }
            } else {
                getPaint().setTypeface(null);
            }
            setTextSize(0, ScreenUtil.dip2px(firstTextConfig.g));
            if (firstTextConfig.j != null && firstTextConfig.j.length == 4) {
                setPadding(ScreenUtil.dip2px(l.d(firstTextConfig.j, 0)), ScreenUtil.dip2px(l.d(firstTextConfig.j, 1)), ScreenUtil.dip2px(l.d(firstTextConfig.j, 2)), ScreenUtil.dip2px(l.d(firstTextConfig.j, 3)));
            } else {
                setPadding(0, 0, 0, 0);
            }
            setTextLengthLimit(firstTextConfig.c);
            if (firstTextConfig.d <= 0) {
                setSingleLine(false);
                setMaxLines(Integer.MAX_VALUE);
            } else {
                if (firstTextConfig.d != 1) {
                    z = false;
                }
                setSingleLine(z);
            }
            setLineSpacing(firstTextConfig.f, firstTextConfig.e);
            if (!TextUtils.isEmpty(firstTextConfig.o) && (getText() == null || TextUtils.isEmpty(getText().toString()))) {
                setText(firstTextConfig.o);
            }
        }
        d dVar = this.fontTemplateModel;
        if (dVar != null) {
            cVar = dVar.e;
        }
        if (cVar != null && cVar.b != null && l.v(cVar.b) > 0) {
            Bitmap decodeFile = BitmapFactory.decodeFile(this.mTemplatePath + File.separator + ((String) l.z(cVar.b, 0)));
            if (decodeFile != null) {
                l.I(templateBitmapCache, (String) l.z(cVar.b, 0), decodeFile);
            }
        }
        d.a hintConfig = getHintConfig();
        if (hintConfig != null) {
            setHintTextColor(r.b(hintConfig.b, 0));
            setHint(StringUtil.ifNullToEmpty(hintConfig.f14446a));
        }
    }

    private Typeface loadTypefaceBySystem(String str) {
        try {
            Typeface a2 = com.xunmeng.pinduoduo.sensitive_api.n.a.a(str, "com.xunmeng.pinduoduo.effect.effect_ui.font.EffectFontEditText");
            com.xunmeng.effect_core_api.foundation.d.a().LOG().f(TAG, "loadTypefaceBySystem success with  path = %s ", str);
            return a2;
        } catch (Exception unused) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().k(TAG, "loadTypefaceBySystem error with  path = %s ", str);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$loadTypefaceByFoundation$1$EffectFontEditText(u.b bVar, String str, long j, String str2) {
        if (this.isDetached) {
            return;
        }
        if (bVar != null && bVar.f2815a != null) {
            getPaint().setTypeface(bVar.f2815a);
            invalidate();
            com.xunmeng.pinduoduo.effect.effect_ui.font.b.a.c(this.mBizType, new File(this.mTemplatePath).getName(), str, true, false, (float) (SystemClock.elapsedRealtime() - j));
            return;
        }
        com.xunmeng.pinduoduo.effect.effect_ui.font.b.a.c(this.mBizType, new File(this.mTemplatePath).getName(), str, false, false, (float) (SystemClock.elapsedRealtime() - j));
        getPaint().setTypeface(loadTypefaceBySystem(this.mTemplatePath + File.separator + str2));
        invalidate();
    }

    private void doOnDraw(final Canvas canvas) {
        if (canvas == null) {
            return;
        }
        final Pair<String, Layout> availableLayoutInfo = getAvailableLayoutInfo();
        if (availableLayoutInfo.second == null) {
            return;
        }
        canvas.save();
        clipPaddingCanvas((Layout) availableLayoutInfo.second, canvas);
        doLayerDraw((String) availableLayoutInfo.first, (Layout) availableLayoutInfo.second, new a(this, canvas, availableLayoutInfo) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.font.a
            private final EffectFontEditText b;
            private final Canvas c;
            private final Pair d;

            @Override // com.xunmeng.pinduoduo.effect.effect_ui.font.EffectFontEditText.a
            public void a(int i, String str, Float f, Float f2) {
                this.b.lambda$doOnDraw$0$EffectFontEditText(this.c, this.d, i, str, f, f2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = canvas;
                this.d = availableLayoutInfo;
            }
        });
        canvas.restore();
    }

    private void drawLineBackground(Canvas canvas, int i, String str, Float f, Float f2, Layout layout) {
        Bitmap bitmap;
        int i2;
        float f3;
        float f4;
        int width;
        d dVar = this.fontTemplateModel;
        if (dVar != null && dVar.e != null) {
            d.c cVar = this.fontTemplateModel.e;
            if (cVar.b != null && l.v(cVar.b) > 0 && l.z(cVar.b, 0) != null) {
                float lineLeft = layout.getLineLeft(i);
                float lineRight = layout.getLineRight(i);
                int lineTop = layout.getLineTop(i);
                int lineBottom = layout.getLineBottom(i);
                float f5 = lineRight - lineLeft;
                if (f5 <= 0.0f || (bitmap = (Bitmap) l.h(templateBitmapCache, l.z(cVar.b, 0))) == null) {
                    return;
                }
                Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
                if (cVar.c.c < 0.0f || cVar.c.d < 0.0f || cVar.c.d < cVar.c.c || cVar.c.c > 1.0f || cVar.c.d > 1.0f) {
                    cVar.c.c = 0.5f;
                    cVar.c.d = 0.5f;
                }
                int width2 = (int) (cVar.c.c * bitmap.getWidth());
                int width3 = (int) (cVar.c.d * bitmap.getWidth());
                if (width3 == width2) {
                    if (width3 + 1 >= bitmap.getWidth()) {
                        width2--;
                    } else {
                        width3 = width2 + 1;
                    }
                }
                Rect rect2 = new Rect(0, 0, width2, bitmap.getHeight());
                Rect rect3 = new Rect(width3, 0, bitmap.getWidth(), bitmap.getHeight());
                Rect rect4 = new Rect(width2, 0, width3, bitmap.getHeight());
                float paddingTop = getPaddingTop() + lineTop;
                float paddingBottom = getPaddingBottom() + lineBottom;
                float height = (lineBottom - lineTop) / bitmap.getHeight();
                float width4 = bitmap.getWidth() * height;
                float f6 = (com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().a().getResources().getDisplayMetrics().densityDpi * 1.0f) / 480.0f;
                float f7 = cVar.c.f14449a * f6 * height;
                float f8 = cVar.c.b * f6 * height;
                d dVar2 = this.fontTemplateModel;
                if (dVar2 != null && dVar2.c != null && l.v(this.fontTemplateModel.c) > 0) {
                    i2 = ((d.g) l.z(this.fontTemplateModel.c, 0)).f14452a;
                } else {
                    i2 = 0;
                }
                if (f5 < (width4 - f7) - f8) {
                    if (i2 == 0) {
                        float f9 = width4 / 2.0f;
                        lineLeft = (getWidth() / 2.0f) - f9;
                        lineRight = (getWidth() / 2.0f) + f9;
                    } else if (i2 == 1) {
                        lineLeft = (lineLeft + getPaddingLeft()) - f7;
                        lineRight = lineLeft + width4;
                    } else if (i2 == 2) {
                        lineLeft = ((getPaddingLeft() + lineRight) + f8) - width4;
                        lineRight = lineRight + getPaddingLeft() + f8;
                    }
                    canvas.drawBitmap(bitmap, rect, new Rect((int) lineLeft, (int) paddingTop, (int) lineRight, (int) paddingBottom), getPaint());
                    return;
                }
                float f10 = f5 / 2.0f;
                float width5 = (int) (((getWidth() / 2) - f10) - f7);
                float width6 = (int) ((rect2.width() * height) + width5);
                float width7 = (int) ((getWidth() / 2) + f10 + f8);
                float width8 = (int) (width7 - (rect3.width() * height));
                if (i2 == 0) {
                    f4 = ((getWidth() / 2.0f) - f10) - f7;
                    width6 = f4 + (rect2.width() * height);
                    width7 = (getWidth() / 2.0f) + f10 + f8;
                    width = rect3.width();
                } else if (i2 != 1) {
                    if (i2 == 2) {
                        width7 = getPaddingLeft() + lineRight + f8;
                        float paddingLeft = ((lineRight + getPaddingLeft()) - f5) - f7;
                        width6 = paddingLeft + (rect2.width() * height);
                        f4 = paddingLeft;
                        f3 = width7 - (rect3.width() * height);
                    } else {
                        f3 = width8;
                        f4 = width5;
                    }
                    int i3 = (int) paddingTop;
                    int i4 = (int) width6;
                    int i5 = (int) paddingBottom;
                    canvas.drawBitmap(bitmap, rect2, new Rect((int) f4, i3, i4, i5), getPaint());
                    int i6 = (int) f3;
                    canvas.drawBitmap(bitmap, rect3, new Rect(i6, i3, (int) width7, i5), getPaint());
                    canvas.drawBitmap(bitmap, rect4, new Rect(i4, i3, i6, i5), getPaint());
                } else {
                    f4 = (getPaddingLeft() + lineLeft) - f7;
                    width6 = f4 + (rect2.width() * height);
                    width7 = lineLeft + getPaddingLeft() + f5 + f8;
                    width = rect3.width();
                }
                f3 = width7 - (width * height);
                int i32 = (int) paddingTop;
                int i42 = (int) width6;
                int i52 = (int) paddingBottom;
                canvas.drawBitmap(bitmap, rect2, new Rect((int) f4, i32, i42, i52), getPaint());
                int i62 = (int) f3;
                canvas.drawBitmap(bitmap, rect3, new Rect(i62, i32, (int) width7, i52), getPaint());
                canvas.drawBitmap(bitmap, rect4, new Rect(i42, i32, i62, i52), getPaint());
            }
        }
    }

    private d.b getFirstImageConfig() {
        d dVar = this.fontTemplateModel;
        if (dVar != null && dVar.b != null && !this.fontTemplateModel.b.isEmpty()) {
            return (d.b) l.z(this.fontTemplateModel.b, 0);
        }
        return null;
    }

    private d.g getFirstTextConfig() {
        d dVar = this.fontTemplateModel;
        if (dVar != null && dVar.c != null && !this.fontTemplateModel.c.isEmpty()) {
            return (d.g) l.z(this.fontTemplateModel.c, 0);
        }
        return null;
    }

    private d.a getHintConfig() {
        d dVar = this.fontTemplateModel;
        if (dVar != null) {
            return dVar.d;
        }
        return null;
    }

    private int getMaxValidContentHeight(View view) {
        boolean equals;
        int i;
        if (Build.VERSION.SDK_INT >= 24) {
            equals = TextUtils.equals(view.getClass().getName(), "com.android.internal.policy.DecorView");
        } else {
            equals = TextUtils.equals(view.getClass().getName(), "com.android.internal.policy.PhoneWindow$DecorView");
        }
        if (equals) {
            i = view.getResources().getDisplayMetrics().heightPixels;
        } else {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i2 = layoutParams.height;
            if (layoutParams.height < 0 && (view.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    i2 = getMaxValidContentHeight(viewGroup);
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        i = (i2 - marginLayoutParams.topMargin) - marginLayoutParams.bottomMargin;
                    }
                } else {
                    i = layoutParams.height;
                }
            }
            i = i2;
        }
        if (i < 0) {
            return i;
        }
        return (i - view.getPaddingTop()) - view.getPaddingBottom();
    }

    private int getMaxValidContentWidth(View view) {
        boolean equals;
        int i;
        if (Build.VERSION.SDK_INT >= 24) {
            equals = TextUtils.equals(view.getClass().getName(), "com.android.internal.policy.DecorView");
        } else {
            equals = TextUtils.equals(view.getClass().getName(), "com.android.internal.policy.PhoneWindow$DecorView");
        }
        if (equals) {
            i = view.getResources().getDisplayMetrics().widthPixels;
        } else {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            int i2 = layoutParams.width;
            if (layoutParams.width < 0 && (view.getParent() instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    i2 = getMaxValidContentWidth(viewGroup);
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        i = (i2 - marginLayoutParams.leftMargin) - marginLayoutParams.rightMargin;
                    }
                } else {
                    i = layoutParams.width;
                }
            }
            i = i2;
        }
        if (i <= 0) {
            return i;
        }
        return (i - view.getPaddingLeft()) - view.getPaddingRight();
    }

    private Layout.Alignment getTextAlign(int i) {
        if (i != 0) {
            if (i != 2) {
                return Layout.Alignment.ALIGN_NORMAL;
            }
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private d loadDataFromTemplateFile(String str) {
        return (d) JSONFormatUtils.fromJson(com.xunmeng.pinduoduo.basekit.d.a.a(str + "/template.json"), d.class);
    }

    private Layout makeMyLayout(int i, String str) {
        int i2;
        d.g firstTextConfig = getFirstTextConfig();
        if (firstTextConfig != null) {
            i2 = firstTextConfig.f14452a;
        } else {
            i2 = 1;
        }
        if (Build.VERSION.SDK_INT > 15) {
            return new StaticLayout(str, getPaint(), i, getTextAlign(i2), getLineSpacingMultiplier(), getLineSpacingExtra(), false);
        }
        return new StaticLayout(str, getPaint(), i, getTextAlign(i2), 1.0f, 0.0f, false);
    }

    private Layout reflectGetHintLayout() {
        try {
            Method declaredMethod = TextView.class.getDeclaredMethod("getHintLayout", new Class[0]);
            declaredMethod.setAccessible(true);
            return (Layout) declaredMethod.invoke(this, new Object[0]);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }

    private void resetTemplateData() {
        for (Bitmap bitmap : templateBitmapCache.values()) {
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        templateBitmapCache.clear();
    }

    public String getTemplatePath() {
        if (TextUtils.isEmpty(this.mTemplatePath)) {
            return com.pushsdk.a.d;
        }
        return this.mTemplatePath;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$doOnDraw$0$EffectFontEditText(Canvas canvas, Pair pair, int i, String str, Float f, Float f2) {
        drawLineBackground(canvas, i, str, f, f2, (Layout) pair.second);
        drawLine(canvas, i, str, f, f2, (Layout) pair.second);
    }

    public boolean setTemplatePath(String str) {
        if (TextUtils.equals(str, this.mTemplatePath)) {
            com.xunmeng.effect_core_api.foundation.d.a().LOG().e(TAG, "set same template");
            return true;
        } else if (!com.xunmeng.pinduoduo.basekit.d.a.d(new File(str))) {
            setDefaultTemplateStyle();
            com.xunmeng.pinduoduo.effect.effect_ui.font.b.a.b(this.mBizType, str, 1);
            com.xunmeng.effect_core_api.foundation.d.a().LOG().k(TAG, "template file with path : %s is not existed .", str);
            return false;
        } else {
            d loadDataFromTemplateFile = loadDataFromTemplateFile(str);
            if (loadDataFromTemplateFile == null) {
                setDefaultTemplateStyle();
                com.xunmeng.pinduoduo.effect.effect_ui.font.b.a.b(this.mBizType, str, 2);
                com.xunmeng.effect_core_api.foundation.d.a().LOG().k(TAG, "template data parser failed with path: %s.", str);
                return false;
            }
            com.xunmeng.pinduoduo.effect.effect_ui.font.b.a.a(this.mBizType, str);
            this.mTemplatePath = str;
            setTemplateModel(loadDataFromTemplateFile);
            return true;
        }
    }

    public void setTextLengthLimit(int i) {
        InputFilter[] filters;
        ArrayList arrayList = new ArrayList();
        for (InputFilter inputFilter : getFilters()) {
            if (!(inputFilter instanceof com.xunmeng.pinduoduo.effect.effect_ui.font.a.a)) {
                arrayList.add(inputFilter);
            }
        }
        if (i > 0) {
            com.xunmeng.pinduoduo.effect.effect_ui.font.a.a aVar = new com.xunmeng.pinduoduo.effect.effect_ui.font.a.a(i);
            TextLengthLimitListener textLengthLimitListener = this.mTextLengthLimitListener;
            if (textLengthLimitListener != null) {
                aVar.a(textLengthLimitListener);
            }
            arrayList.add(aVar);
        }
        setFilters((InputFilter[]) arrayList.toArray(new InputFilter[0]));
    }

    public EffectFontEditText(Context context) {
        super(context);
        this.mTemplatePath = com.pushsdk.a.d;
        this.mTextLengthLimitListener = null;
        this.DEFAULT_IMAGE_DENSITY = 480;
        this.fontTemplateModel = null;
        this.lineLimitListener = null;
        this.isDetached = true;
        this.mBizType = "UNKNOWN##default";
        this.downY = 0;
        this.downX = 0;
        this.onSizeChangeListener = new OnSizeChangeListener() { // from class: com.xunmeng.pinduoduo.effect.effect_ui.font.EffectFontEditText.1
            @Override // com.xunmeng.pinduoduo.effect.effect_ui.font.EffectFontEditText.OnSizeChangeListener
            public void onSizeChange(int i, int i2) {
            }
        };
        initView(null);
    }

    public EffectFontEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mTemplatePath = com.pushsdk.a.d;
        this.mTextLengthLimitListener = null;
        this.DEFAULT_IMAGE_DENSITY = 480;
        this.fontTemplateModel = null;
        this.lineLimitListener = null;
        this.isDetached = true;
        this.mBizType = "UNKNOWN##default";
        this.downY = 0;
        this.downX = 0;
        this.onSizeChangeListener = new OnSizeChangeListener() { // from class: com.xunmeng.pinduoduo.effect.effect_ui.font.EffectFontEditText.1
            @Override // com.xunmeng.pinduoduo.effect.effect_ui.font.EffectFontEditText.OnSizeChangeListener
            public void onSizeChange(int i, int i2) {
            }
        };
        initView(null);
    }

    public EffectFontEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTemplatePath = com.pushsdk.a.d;
        this.mTextLengthLimitListener = null;
        this.DEFAULT_IMAGE_DENSITY = 480;
        this.fontTemplateModel = null;
        this.lineLimitListener = null;
        this.isDetached = true;
        this.mBizType = "UNKNOWN##default";
        this.downY = 0;
        this.downX = 0;
        this.onSizeChangeListener = new OnSizeChangeListener() { // from class: com.xunmeng.pinduoduo.effect.effect_ui.font.EffectFontEditText.1
            @Override // com.xunmeng.pinduoduo.effect.effect_ui.font.EffectFontEditText.OnSizeChangeListener
            public void onSizeChange(int i2, int i22) {
            }
        };
        initView(null);
    }

    private void clipPaddingCanvas(Layout layout, Canvas canvas) {
        float scrollY;
        float f;
        int extendedPaddingTop = getExtendedPaddingTop();
        int extendedPaddingBottom = getExtendedPaddingBottom();
        int height = layout.getHeight() - (((getBottom() - getTop()) - getCompoundPaddingBottom()) - getCompoundPaddingTop());
        int compoundPaddingLeft = getCompoundPaddingLeft() + getScrollX();
        if (getScrollY() == 0) {
            scrollY = 0.0f;
        } else {
            scrollY = extendedPaddingTop + getScrollY();
        }
        float right = ((getRight() - getLeft()) - getCompoundPaddingRight()) + getScrollX();
        if (getScrollY() == height) {
            f = 0.0f;
        } else {
            f = extendedPaddingBottom;
        }
        float bottom = ((getBottom() - getTop()) + getScrollY()) - f;
        if (Build.VERSION.SDK_INT > 15 && getShadowRadius() != 0.0f) {
            compoundPaddingLeft = (int) (compoundPaddingLeft + Math.max(0.0f, getShadowDx() - getShadowRadius()));
            right += Math.max(0.0f, getShadowDx() + getShadowRadius());
            scrollY += Math.max(0.0f, getShadowDy() - getShadowRadius());
            bottom += Math.max(0.0f, getShadowDy() + getShadowRadius());
        }
        float textSkewX = getPaint().getTextSkewX();
        if (textSkewX > 0.0f) {
            compoundPaddingLeft = (int) (compoundPaddingLeft - (textSkewX * getLineHeight()));
        } else if (textSkewX < 0.0f) {
            right -= textSkewX * getLineHeight();
        }
        d dVar = this.fontTemplateModel;
        if (dVar != null && dVar.e != null) {
            if (this.fontTemplateModel.e.c.f14449a > 0.0f) {
                compoundPaddingLeft -= ScreenUtil.dip2px(this.fontTemplateModel.e.c.f14449a);
            }
            if (this.fontTemplateModel.e.c.b > 0.0f) {
                right += ScreenUtil.dip2px(this.fontTemplateModel.e.c.b);
            }
        }
        canvas.clipRect(compoundPaddingLeft, scrollY, right, bottom);
    }

    private void doLayerDraw(String str, Layout layout, a aVar) {
        try {
            if (!TextUtils.isEmpty(str) && layout != null) {
                int lineCount = layout.getLineCount();
                int totalPaddingTop = getTotalPaddingTop();
                for (int i = 0; i < lineCount; i++) {
                    String substring = str.substring(layout.getLineStart(i), layout.getLineEnd(i));
                    float lineLeft = layout.getLineLeft(i) + getPaddingLeft();
                    float lineBaseline = layout.getLineBaseline(i) + totalPaddingTop;
                    if (aVar != null) {
                        aVar.a(i, substring, Float.valueOf(lineLeft), Float.valueOf(lineBaseline));
                    }
                }
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    private void drawLine(Canvas canvas, int i, String str, Float f, Float f2, Layout layout) {
        d.g firstTextConfig = getFirstTextConfig();
        if (firstTextConfig == null) {
            return;
        }
        TextPaint paint = getPaint();
        paint.setTextSize(ScreenUtil.dip2px(firstTextConfig.g));
        if (firstTextConfig.l != null) {
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(r.b(firstTextConfig.l.c, 0));
            drawText(canvas, str, Float.valueOf(p.d(f) + ScreenUtil.dip2px(firstTextConfig.l.f14450a)), Float.valueOf(p.d(f2) + ScreenUtil.dip2px(firstTextConfig.l.b)), paint);
        }
        paint.clearShadowLayer();
        if (firstTextConfig.k != null) {
            Iterator W = l.W(firstTextConfig.k);
            while (W.hasNext()) {
                d.f fVar = (d.f) W.next();
                if (fVar != null) {
                    paint.setStyle(Paint.Style.FILL_AND_STROKE);
                    paint.setStrokeCap(Paint.Cap.ROUND);
                    paint.setStrokeJoin(Paint.Join.ROUND);
                    paint.setColor(r.b(fVar.b, 0));
                    paint.setStrokeWidth(ScreenUtil.dip2px(fVar.f14451a) * 2);
                    drawText(canvas, str, f, f2, paint);
                }
            }
        }
        paint.setShader(null);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(r.b(firstTextConfig.b, -1));
        drawText(canvas, str, f, f2, paint);
    }

    private void drawText(Canvas canvas, String str, Float f, Float f2, TextPaint textPaint) {
        float d = p.d(f);
        int i = 0;
        while (i < l.m(str)) {
            if (Character.isSupplementaryCodePoint(str.codePointAt(i))) {
                findContinuousEmojiCount(str, i);
            }
            int i2 = i + 1;
            String b = i.b(str, i, i2);
            canvas.drawText(b, d, p.d(f2), textPaint);
            d += textPaint.measureText(b);
            i = i2;
        }
    }

    private Pair<String, Layout> getAvailableLayoutInfo(Boolean bool) {
        String obj = getText().toString();
        if (TextUtils.isEmpty(obj)) {
            obj = com.pushsdk.a.d;
        }
        if (!TextUtils.isEmpty(obj)) {
            Layout layout = getLayout();
            if (layout == null || getWidth() <= 0 || getHeight() <= 0) {
                if (Build.VERSION.SDK_INT > 16) {
                    layout = makeMyLayout((getMeasuredWidth() - getTotalPaddingStart()) - getTotalPaddingEnd(), obj);
                } else {
                    layout = makeMyLayout((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), obj);
                }
            }
            return new Pair<>(obj, layout);
        } else if (getHint() != null && !getHint().toString().isEmpty()) {
            return new Pair<>(getHint().toString(), reflectGetHintLayout());
        } else {
            return new Pair<>(null, null);
        }
    }

    private int getMaxValidHeight(View view) {
        int maxValidContentHeight = getMaxValidContentHeight(view);
        if (maxValidContentHeight <= 0) {
            return 0;
        }
        return maxValidContentHeight + getPaddingTop() + getPaddingBottom();
    }

    private int getMaxValidWidth(View view) {
        int maxValidContentWidth = getMaxValidContentWidth(view);
        if (maxValidContentWidth <= 0) {
            return 0;
        }
        return maxValidContentWidth + getPaddingLeft() + getPaddingRight();
    }

    private void initView(AttributeSet attributeSet) {
        addTextChangedListener(this);
        setDefaultTemplateStyle();
    }

    private void loadTypefaceByFoundation(final String str) {
        String str2;
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        int o = l.o(str, "/");
        if (o >= 0) {
            str2 = i.b(str, o + 1, l.m(str));
        } else {
            str2 = str;
        }
        u.b a2 = com.xunmeng.effect_core_api.foundation.d.a().TYPEFACE().a(str2);
        if (a2 != null) {
            getPaint().setTypeface(a2.f2815a);
            com.xunmeng.pinduoduo.effect.effect_ui.font.b.a.c(this.mBizType, new File(this.mTemplatePath).getName(), str2, true, true, (float) (SystemClock.elapsedRealtime() - elapsedRealtime));
            return;
        }
        final String str3 = str2;
        com.xunmeng.effect_core_api.foundation.d.a().TYPEFACE().b(str2, new u.a(this, str3, elapsedRealtime, str) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.font.b

            /* renamed from: a  reason: collision with root package name */
            private final EffectFontEditText f14443a;
            private final String c;
            private final long d;
            private final String e;

            @Override // com.xunmeng.effect_core_api.foundation.u.a
            public void b(u.b bVar) {
                this.f14443a.lambda$loadTypefaceByFoundation$2$EffectFontEditText(this.c, this.d, this.e, bVar);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14443a = this;
                this.c = str3;
                this.d = elapsedRealtime;
                this.e = str;
            }
        });
    }

    public static void release() {
        com.xunmeng.effect_core_api.foundation.d.a().LOG().e(TAG, "release()");
        Map<String, Bitmap> map = templateBitmapCache;
        if (l.M(map) > 0) {
            for (Bitmap bitmap : map.values()) {
                if (bitmap != null && !bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
        }
        templateBitmapCache.clear();
    }

    private Bitmap scaleImage(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f = (com.xunmeng.effect_core_api.foundation.d.a().APP_TOOLS().a().getResources().getDisplayMetrics().densityDpi * 1.0f) / i;
        Matrix matrix = new Matrix();
        matrix.postScale(f, f);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    private void setDefaultTemplateStyle() {
        setBackgroundResource(R.drawable.pdd_res_0x7f0704c7);
        setTemplateModel(d.f());
    }

    private void setTemplateModel(d dVar) {
        resetTemplateData();
        this.fontTemplateModel = dVar;
        initTextParams();
        drawBackground();
        invalidate();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action == 2) {
                int rawX = ((int) motionEvent.getRawX()) - this.downX;
                int rawY = ((int) motionEvent.getRawY()) - this.downY;
                if (Math.abs(rawX) <= ViewConfiguration.get(getContext()).getScaledTouchSlop() && Math.abs(rawY) <= ViewConfiguration.get(getContext()).getScaledTouchSlop()) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    return true;
                }
            }
        } else {
            this.downX = (int) motionEvent.getRawX();
            this.downY = (int) motionEvent.getRawY();
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$loadTypefaceByFoundation$2$EffectFontEditText(final String str, final long j, final String str2, final u.b bVar) {
        com.xunmeng.effect_core_api.foundation.d.a().THREAD_V2().d(TAG, new Runnable(this, bVar, str, j, str2) { // from class: com.xunmeng.pinduoduo.effect.effect_ui.font.c

            /* renamed from: a  reason: collision with root package name */
            private final EffectFontEditText f14444a;
            private final u.b b;
            private final String c;
            private final long d;
            private final String e;

            @Override // java.lang.Runnable
            public void run() {
                this.f14444a.lambda$loadTypefaceByFoundation$1$EffectFontEditText(this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f14444a = this;
                this.b = bVar;
                this.c = str;
                this.d = j;
                this.e = str2;
            }
        });
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.maxWidth = getMaxValidWidth(this);
        this.isDetached = false;
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.isDetached = true;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (TextUtils.isEmpty(getText())) {
            super.onDraw(canvas);
            return;
        }
        TextPaint paint = getPaint();
        paint.setAlpha(255);
        doOnDraw(canvas);
        paint.setAlpha(0);
        paint.clearShadowLayer();
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        String obj;
        int length;
        super.onMeasure(i, i2);
        d.g firstTextConfig = getFirstTextConfig();
        int i6 = 0;
        if (firstTextConfig != null && firstTextConfig.d > 1 && getLineCount() > firstTextConfig.d) {
            int selectionStart = getSelectionStart();
            Layout layout = getLayout();
            Editable text = getText();
            if (text == null) {
                obj = com.pushsdk.a.d;
            } else {
                obj = text.toString();
            }
            if (obj != null && obj != com.pushsdk.a.d) {
                String b = i.b(obj, 0, layout.getLineEnd((getLineCount() - (getLineCount() - firstTextConfig.d)) - 1));
                if (b.charAt(l.m(b) - 1) == '\n') {
                    b = i.b(b, 0, l.m(b) - 1);
                }
                setText(b);
                Editable text2 = getText();
                if (text2 == null) {
                    length = Integer.MAX_VALUE;
                } else {
                    length = text2.length();
                }
                setSelection(Math.min(selectionStart, length));
            }
            super.onMeasure(i, i2);
        }
        d dVar = this.fontTemplateModel;
        if (dVar != null && dVar.b != null && l.v(this.fontTemplateModel.b) > 0 && ((d.b) l.z(this.fontTemplateModel.b, 0)).b == 0) {
            int measuredWidth = (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
            int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
            int i7 = this.originWidth;
            int i8 = this.originHeight;
            d.g firstTextConfig2 = getFirstTextConfig();
            if (firstTextConfig2 != null) {
                i7 -= ScreenUtil.dip2px(l.d(firstTextConfig2.j, 0)) + ScreenUtil.dip2px(l.d(firstTextConfig2.j, 2));
                i8 -= ScreenUtil.dip2px(l.d(firstTextConfig2.j, 1)) + ScreenUtil.dip2px(l.d(firstTextConfig2.j, 3));
            }
            float f = i7;
            float f2 = i8;
            float max = Math.max(measuredWidth / f, measuredHeight / f2);
            int i9 = (int) (f2 * max);
            int i10 = (int) (f * max);
            if (firstTextConfig2 != null) {
                i6 = (int) Math.ceil(ScreenUtil.dip2px(l.d(firstTextConfig2.j, 0)) * max);
                i5 = (int) Math.ceil(ScreenUtil.dip2px(l.d(firstTextConfig2.j, 2)) * max);
                i4 = (int) Math.ceil(ScreenUtil.dip2px(l.d(firstTextConfig2.j, 1)) * max);
                i3 = (int) Math.ceil(ScreenUtil.dip2px(l.d(firstTextConfig2.j, 3)) * max);
            } else {
                i3 = 0;
                i4 = 0;
                i5 = 0;
            }
            int i11 = i6 + i5;
            int i12 = i10 + i11;
            int i13 = i9 + i4 + i3;
            int i14 = this.maxWidth;
            if (i12 >= i14) {
                float f3 = i14 / i12;
                i13 = (int) Math.ceil(i13 * f3);
                int i15 = i14 - measuredWidth;
                i6 = (int) (i6 * ((i15 * 1.0f) / i11));
                i4 = (int) Math.ceil(i4 * f3);
                i3 = (int) Math.ceil(i3 * f3);
                i5 = i15 - i6;
                i12 = i14;
            }
            setPadding(i6, i4, i5, i3);
            setMeasuredDimension(i12, i13);
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        OnSizeChangeListener onSizeChangeListener = this.onSizeChangeListener;
        if (onSizeChangeListener != null) {
            onSizeChangeListener.onSizeChange((int) Math.ceil(i * getScaleX()), (int) Math.ceil(i2 * getScaleY()));
        }
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        OnSizeChangeListener onSizeChangeListener = this.onSizeChangeListener;
        if (onSizeChangeListener != null) {
            onSizeChangeListener.onSizeChange((int) Math.ceil(getWidth() * getScaleX()), (int) Math.ceil(getHeight() * getScaleY()));
        }
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        OnSizeChangeListener onSizeChangeListener = this.onSizeChangeListener;
        if (onSizeChangeListener != null) {
            onSizeChangeListener.onSizeChange((int) Math.ceil(getWidth() * getScaleX()), (int) Math.ceil(getHeight() * getScaleY()));
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    public void setBizType(String str) {
        this.mBizType = str;
    }

    public void setOnSizeChangeListener(OnSizeChangeListener onSizeChangeListener) {
        this.onSizeChangeListener = onSizeChangeListener;
    }

    public void setTextLengthLimitListener(TextLengthLimitListener textLengthLimitListener) {
        this.mTextLengthLimitListener = textLengthLimitListener;
    }

    public void setTextLineLimitListener(com.xunmeng.pinduoduo.effect.effect_ui.font.listener.a aVar) {
        this.lineLimitListener = aVar;
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.widget.TextView, android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
