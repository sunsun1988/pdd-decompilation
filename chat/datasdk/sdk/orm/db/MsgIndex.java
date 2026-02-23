package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: Pdd */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface MsgIndex {
    String columns();

    String name() default "";

    boolean unique() default false;
}
