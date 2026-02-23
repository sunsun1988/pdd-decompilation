package com.xunmeng.pinduoduo.fastjs.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: Pdd */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface JsInterface {
    boolean interruptWhenDestroyed() default false;

    JsThreadMode threadMode() default JsThreadMode.DEFAULT;
}
