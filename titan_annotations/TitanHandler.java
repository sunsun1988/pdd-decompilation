package com.xunmeng.pinduoduo.titan_annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* compiled from: Pdd */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
/* loaded from: classes.dex */
public @interface TitanHandler {
    int[] biztypes() default {};

    TitanPushProcess[] pushMsgReceiveProc() default {TitanPushProcess.MAIN};

    boolean pushProcBackUp() default true;
}
