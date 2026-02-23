package com.xunmeng.pinduoduo.comment.manager;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.comment.model.CommentCameraPageParams;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public boolean f13623a;
    public ArrayList<String> b;
    public boolean c;
    public boolean d;
    private int m = 0;
    private int n = 0;
    private CommentCameraPageParams o;
    private com.xunmeng.pinduoduo.comment.model.c p;

    public CommentCameraPageParams e() {
        if (this.o == null) {
            this.o = new CommentCameraPageParams();
        }
        return this.o;
    }

    public com.xunmeng.pinduoduo.comment.model.c f() {
        if (this.p == null) {
            this.p = new com.xunmeng.pinduoduo.comment.model.c();
        }
        return this.p;
    }

    public void h(CommentCameraPageParams commentCameraPageParams) {
        this.o = commentCameraPageParams;
        this.b = (ArrayList) JSONFormatUtils.fromJson2List(e().mSelectPath, String.class);
    }

    public void g(com.xunmeng.pinduoduo.comment.model.c cVar) {
        this.p = cVar;
    }

    public void j(int i) {
        this.m = i;
    }

    public void l(int i) {
        this.n = i;
    }

    public int i() {
        return this.m;
    }

    public int k() {
        return this.n;
    }
}
