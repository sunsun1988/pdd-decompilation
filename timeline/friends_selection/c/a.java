package com.xunmeng.pinduoduo.timeline.friends_selection.c;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.social.common.entity.FriendInfo;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f23178a;
    public final int b;
    public String c;
    public String d;
    public int e;
    public boolean f;
    private final List<FriendInfo> j;

    public void h(int i) {
        boolean z;
        this.e = i;
        if (i > 0 && i < l.u(this.j)) {
            z = true;
        } else {
            z = false;
        }
        this.f = z;
    }

    public a(String str, int i, List<FriendInfo> list) {
        this.f23178a = str;
        this.b = i;
        this.j = list;
    }

    public List<FriendInfo> g() {
        return this.j;
    }

    public boolean i() {
        return this.f;
    }
}
