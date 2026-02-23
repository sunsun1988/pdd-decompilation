package com.xunmeng.pinduoduo.appstartup.components.startupcomplete;

import com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    public static StartupStage f8119a = StartupStage.DEFAULT;

    public static void c(final i iVar) {
        com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.Stage", "注册监听启动STAGE状态[%s]", iVar.getClass().getName());
        f.c(new f.a() { // from class: com.xunmeng.pinduoduo.appstartup.components.startupcomplete.g.1
            @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f.a
            public void a(boolean z) {
                i.this.a(z);
            }

            @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f.a
            public void b(boolean z) {
                i.this.b(z);
            }

            @Override // com.xunmeng.pinduoduo.appstartup.components.startupcomplete.f.a
            public void c(boolean z) {
                i.this.c(z);
            }
        });
    }

    public static void b(h hVar) {
        com.xunmeng.pinduoduo.appstartup.components.a.c("StartupComponent.Stage", "进程启动，初始化StartupStageComponent: " + hVar, new Object[0]);
        e.b(hVar.f8120a);
        e.a(hVar.b);
        f.b(hVar.d, hVar.e, hVar.f);
        c.d(hVar.c);
    }
}
