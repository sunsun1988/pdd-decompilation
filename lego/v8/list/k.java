package com.xunmeng.pinduoduo.lego.v8.list;

import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.node.Node;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    protected Node f16919a;
    private String r;
    private Parser.Node s;
    private Parser.Node t;
    private String u;
    private String v;
    private Parser.Node w;
    private com.xunmeng.el.v8.core.k x;
    private int y = 1;

    public void o(int i) {
        if (i > 1) {
            this.y = i;
        }
    }

    public void c(String str) {
        this.r = str;
    }

    public void e(Node node) {
        this.f16919a = node;
    }

    public void g(String str) {
        this.u = str;
    }

    public void k(Parser.Node node) {
        this.s = node;
    }

    public void m(Parser.Node node) {
        this.t = node;
    }

    public void q(String str) {
        this.v = str;
    }

    public String b() {
        return this.r;
    }

    public Node d() {
        return this.f16919a;
    }

    public String f() {
        return this.u;
    }

    public Parser.Node h() {
        return this.w;
    }

    public com.xunmeng.el.v8.core.k i() {
        return this.x;
    }

    public Parser.Node j() {
        return this.s;
    }

    public Parser.Node l() {
        return this.t;
    }

    public int n() {
        return this.y;
    }

    public String p() {
        return this.v;
    }
}
