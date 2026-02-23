package com.xunmeng.pinduoduo.arch.vita.d;

import android.util.Pair;
import com.xunmeng.pinduoduo.arch.vita.al;
import com.xunmeng.pinduoduo.arch.vita.client.UpdateComp;
import com.xunmeng.pinduoduo.arch.vita.fs.manifest.ManifestReader;
import com.xunmeng.pinduoduo.arch.vita.model.LocalComponentInfo;
import com.xunmeng.pinduoduo.arch.vita.p.b;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class g implements al {
    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public File a() {
        return new File(".");
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public List<LocalComponentInfo> e() {
        return new ArrayList();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public HashMap<String, Float> l(b.a aVar) {
        return new HashMap<>();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public com.xunmeng.pinduoduo.arch.vita.p.a m() {
        return new h();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public Pair<Boolean, String> o(String str, LocalComponentInfo localComponentInfo, String str2) {
        return new Pair<>(false, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public Set<String> q(String str) {
        return new HashSet();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public File r(String str, String str2) {
        return new File(com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public Set<String> s(String str, String str2, String str3) throws IOException, ManifestReader.ManifestParseException {
        return new HashSet();
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public Pair<Boolean, String> x(String str, LocalComponentInfo localComponentInfo) {
        return new Pair<>(false, com.pushsdk.a.d);
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void v(Set<String> set, com.xunmeng.pinduoduo.arch.vita.a aVar, Pair<Long, Long> pair) {
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void i(String str, String str2, String str3, String str4) {
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public long k(String str, String str2) {
        return 0L;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public String t(String str, String str2) {
        return com.pushsdk.a.d;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void y(String str, String str2) {
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void b() {
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public List<UpdateComp> f() {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void g() {
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void w() {
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public String c(String str) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public LocalComponentInfo d(String str) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public LocalComponentInfo h(String str) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public String j(String str) {
        return null;
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void n(String str) {
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void p(String str) {
    }

    @Override // com.xunmeng.pinduoduo.arch.vita.al
    public void u(List<LocalComponentInfo> list) {
    }
}
