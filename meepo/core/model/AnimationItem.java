package com.xunmeng.pinduoduo.meepo.core.model;

import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class AnimationItem {
    public static final String INTERPOLATOR_EASE_IN = "ease-in";
    public static final String INTERPOLATOR_EASE_OUT = "ease-out";
    public static final String TYPE_ALPHA = "alpha";
    private int delay;
    private int duration;
    private float from;
    private String timing;
    private float to;
    private String value;

    public Interpolator getInterpolator() {
        if (l.R(INTERPOLATOR_EASE_OUT, this.timing)) {
            return new DecelerateInterpolator();
        }
        if (l.R(INTERPOLATOR_EASE_IN, this.timing)) {
            return new AccelerateInterpolator();
        }
        return new LinearInterpolator();
    }

    public boolean isValid() {
        if (this.duration > 0 && this.delay >= 0) {
            float f = this.from;
            if (f >= 0.0f && f <= 1.0f) {
                float f2 = this.to;
                if (f2 >= 0.0f && f2 <= 1.0f && l.R(TYPE_ALPHA, this.value)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void setDelay(int i) {
        this.delay = i;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setFrom(float f) {
        this.from = f;
    }

    public void setTiming(String str) {
        this.timing = str;
    }

    public void setTo(float f) {
        this.to = f;
    }

    public void setValue(String str) {
        this.value = str;
    }

    public int getDelay() {
        return this.delay;
    }

    public int getDuration() {
        return this.duration;
    }

    public float getFrom() {
        return this.from;
    }

    public String getTiming() {
        return this.timing;
    }

    public float getTo() {
        return this.to;
    }

    public String getValue() {
        return this.value;
    }
}
