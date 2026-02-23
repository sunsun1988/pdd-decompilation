package com.xunmeng.pinduoduo.mall.red_envelop;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.popup.highlayer.f;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class BrowseRedPacketView extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    f f17830a;
    private boolean c;
    private Bitmap d;

    public void b() {
        f fVar = new f();
        fVar.b = true;
        fVar.f19431a = true;
        setHighLayerOptions(fVar);
    }

    public int getAlphaThresholdHex() {
        int i = (int) (this.f17830a.c * 255.0f);
        if (i > 255) {
            return 255;
        }
        return i;
    }

    public void setHighLayerOptions(f fVar) {
        if (fVar == null) {
            fVar = new f();
        }
        this.f17830a = fVar;
    }

    public BrowseRedPacketView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = false;
        this.f17830a = new f();
        b();
    }

    public BrowseRedPacketView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.c = false;
        this.f17830a = new f();
        b();
    }

    private boolean e(View view, int i, int i2) {
        int i3;
        if (getAlphaThresholdHex() >= 255) {
            return true;
        }
        if (getAlphaThresholdHex() < 0) {
            return false;
        }
        try {
            Bitmap bitmap = this.d;
            if (bitmap == null) {
                if (Build.VERSION.SDK_INT >= 23) {
                    this.d = Bitmap.createBitmap(1, 1, Bitmap.Config.ALPHA_8);
                } else {
                    this.d = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                }
            } else {
                bitmap.eraseColor(0);
            }
            Canvas canvas = new Canvas(this.d);
            canvas.translate(-i, -i2);
            view.draw(canvas);
            Bitmap bitmap2 = this.d;
            if (bitmap2 != null) {
                i3 = bitmap2.getPixel(0, 0);
            } else {
                i3 = 0;
            }
            if (Color.alpha(i3) <= getAlphaThresholdHex()) {
                return true;
            }
            return false;
        } catch (Exception e) {
            PLog.logE("BrowseRedPacketView", l.s(e), "0");
            return true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0 || action == 4) {
            this.c = e(this, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.c;
    }
}
