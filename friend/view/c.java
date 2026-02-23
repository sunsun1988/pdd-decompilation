package com.xunmeng.pinduoduo.friend.view;

import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15518a = true;
    private List<String> d = new ArrayList();

    public void c(List<String> list) {
        if (this.d == null) {
            this.d = new ArrayList(0);
        }
        this.d.addAll(list);
    }

    public List<String> b() {
        return this.d;
    }
}
