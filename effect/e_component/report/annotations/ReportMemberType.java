package com.xunmeng.pinduoduo.effect.e_component.report.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: Pdd */
@Target({ElementType.FIELD, ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface ReportMemberType {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public enum MemberType {
        AUTO,
        TAG,
        STRING,
        FLOAT,
        CHILD
    }

    MemberType value();
}
