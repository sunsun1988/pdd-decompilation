package com.xunmeng.pinduoduo.network_diagnose;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class DiagnoseConfig {
    private List<String> host;

    public static DiagnoseConfig newDefault() {
        DiagnoseConfig diagnoseConfig = new DiagnoseConfig();
        LinkedList linkedList = new LinkedList();
        diagnoseConfig.host = linkedList;
        linkedList.addAll(Arrays.asList("api.pinduoduo.com", "img.pddpic.com", "avatar.pddpic.com"));
        return diagnoseConfig;
    }

    public DiagnoseConfig(List<String> list) {
        this.host = list;
    }

    public void setHost(List<String> list) {
        this.host = list;
    }

    public DiagnoseConfig() {
    }

    public List<String> getHost() {
        return this.host;
    }
}
