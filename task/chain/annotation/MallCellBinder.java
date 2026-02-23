package com.xunmeng.pinduoduo.task.chain.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: Pdd */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.CLASS)
/* loaded from: classes.dex */
public @interface MallCellBinder {
    String layoutName();

    Class<?>[] onAttachAdapters();

    String pkgName();

    int viewType();
}
