package com.xunmeng.pinduoduo.infostat.impl;

import com.xunmeng.pinduoduo.infostat.g;
import com.xunmeng.pinduoduo.stat.interfaces.IInfoStat;
import com.xunmeng.pinduoduo.stat.interfaces.a;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class InfoStatImpl implements IInfoStat {
    @Override // com.xunmeng.pinduoduo.stat.interfaces.IInfoStat
    public String getContactsMd5() {
        return g.b();
    }

    @Override // com.xunmeng.pinduoduo.stat.interfaces.IInfoStat
    public Map<String, List<String>> getNameMaps(List<String> list) {
        return g.f(list);
    }

    @Override // com.xunmeng.pinduoduo.stat.interfaces.IInfoStat
    public boolean isSupportStatContacts() {
        return true;
    }

    @Override // com.xunmeng.pinduoduo.stat.interfaces.IInfoStat
    public void statInfo(int i, Map<String, String> map) {
        g.g(i, map);
    }

    @Override // com.xunmeng.pinduoduo.stat.interfaces.IInfoStat
    public void statInfo(int i, JSONObject jSONObject) {
        g.i(i, jSONObject);
    }

    @Override // com.xunmeng.pinduoduo.stat.interfaces.IInfoStat
    public void statContacts(a aVar, String str, String str2, String str3) {
        g.c(aVar, str, str2, str3);
    }

    @Override // com.xunmeng.pinduoduo.stat.interfaces.IInfoStat
    public void statInfo(int i, String str, String str2) {
        g.h(i, str, str2);
    }
}
