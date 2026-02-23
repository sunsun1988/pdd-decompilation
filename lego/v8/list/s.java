package com.xunmeng.pinduoduo.lego.v8.list;

import com.xunmeng.pinduoduo.lego.v8.node.Node;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface s {

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f16927a = -1;
        public int b = -1;
    }

    List<a> getVisibleCells();

    void i(int i, int i2, boolean z, float f);

    void l(int i, boolean z);

    void m(String str, boolean z, int i);

    void n(a aVar, boolean z, int i);

    void t(Node node);

    void u(int i, Node node);

    void v(int i, Node node);

    void w(int i);

    Node x(int i);
}
