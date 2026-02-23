package com.xunmeng.pinduoduo.timeline.guidance.base;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: Pdd */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface TipConfig {
    boolean isOnList() default true;

    int priority();

    boolean showOnResume() default true;

    boolean showOnceOnPage() default true;
}
