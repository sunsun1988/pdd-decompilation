package com.xunmeng.pinduoduo.arch.vita.fs.b;

import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import java.util.Collection;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.vita.fs.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0470a {
        void b(LocalComponentInfo localComponentInfo, boolean z);

        void d(LocalComponentInfo localComponentInfo, boolean z);

        void e(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z);

        void f(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z);

        void g(LocalComponentInfo localComponentInfo, LocalComponentInfo localComponentInfo2, boolean z);

        void h(LocalComponentInfo localComponentInfo, boolean z);
    }

    Collection<LocalComponentInfo> a();

    LocalComponentInfo b(String str);

    boolean c(LocalComponentInfo localComponentInfo);

    LocalComponentInfo d(String str);

    LocalComponentInfo e(String str, String str2);

    boolean f(String str, String str2, String str3);

    boolean g(LocalComponentInfo localComponentInfo);

    boolean h(Collection<LocalComponentInfo> collection);

    void i(String str, boolean z, Boolean bool);

    void j(InterfaceC0470a interfaceC0470a);
}
