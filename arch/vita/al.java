package com.xunmeng.pinduoduo.arch.vita;

import android.util.Pair;
import com.xunmeng.pinduoduo.arch.vita.client.UpdateComp;
import com.xunmeng.pinduoduo.arch.vita.fs.manifest.ManifestReader;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.p.b;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface al {
    File a();

    void b();

    String c(String str);

    LocalComponentInfo d(String str);

    List<LocalComponentInfo> e();

    List<UpdateComp> f();

    void g();

    LocalComponentInfo h(String str);

    void i(String str, String str2, String str3, String str4);

    String j(String str);

    long k(String str, String str2);

    HashMap<String, Float> l(b.a aVar);

    com.xunmeng.pinduoduo.arch.vita.p.a m();

    void n(String str);

    Pair<Boolean, String> o(String str, LocalComponentInfo localComponentInfo, String str2);

    void p(String str);

    Set<String> q(String str);

    File r(String str, String str2);

    Set<String> s(String str, String str2, String str3) throws IOException, ManifestReader.ManifestParseException;

    String t(String str, String str2);

    void u(List<LocalComponentInfo> list);

    void v(Set<String> set, a aVar, Pair<Long, Long> pair);

    void w();

    Pair<Boolean, String> x(String str, LocalComponentInfo localComponentInfo);

    void y(String str, String str2);
}
