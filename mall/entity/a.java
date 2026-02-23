package com.xunmeng.pinduoduo.mall.entity;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public View f17556a;
    public Context b;
    public String c;
    public String d;
    public String e;
    public com.xunmeng.pinduoduo.mall.b.a f;
    public String g;
    public com.xunmeng.pinduoduo.mall.a.a h;
    public ICommentTrack i;
    public RecyclerView j;
    public WeakReference<PDDFragment> k;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.entity.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0723a {
        private View m;
        private Context n;
        private String o;
        private String p;
        private String q;
        private com.xunmeng.pinduoduo.mall.b.a r;
        private String s;
        private com.xunmeng.pinduoduo.mall.a.a t;
        private ICommentTrack u;
        private RecyclerView v;
        private WeakReference<PDDFragment> w;

        public C0723a k(PDDFragment pDDFragment) {
            this.w = new WeakReference<>(pDDFragment);
            return this;
        }

        public a l() {
            a aVar = new a();
            aVar.f17556a = this.m;
            aVar.b = this.n;
            aVar.c = this.o;
            aVar.d = this.p;
            aVar.e = this.q;
            aVar.f = this.r;
            aVar.g = this.s;
            aVar.h = this.t;
            aVar.i = this.u;
            aVar.j = this.v;
            aVar.k = this.w;
            return aVar;
        }

        public C0723a a(View view) {
            this.m = view;
            return this;
        }

        public C0723a b(Context context) {
            this.n = context;
            return this;
        }

        public C0723a c(String str) {
            this.o = str;
            return this;
        }

        public C0723a d(String str) {
            this.p = str;
            return this;
        }

        public C0723a e(String str) {
            this.q = str;
            return this;
        }

        public C0723a f(com.xunmeng.pinduoduo.mall.b.a aVar) {
            this.r = aVar;
            return this;
        }

        public C0723a g(String str) {
            this.s = str;
            return this;
        }

        public C0723a h(com.xunmeng.pinduoduo.mall.a.a aVar) {
            this.t = aVar;
            return this;
        }

        public C0723a i(ICommentTrack iCommentTrack) {
            this.u = iCommentTrack;
            return this;
        }

        public C0723a j(RecyclerView recyclerView) {
            this.v = recyclerView;
            return this;
        }
    }

    private a() {
    }

    public View l() {
        return this.f17556a;
    }

    public Context m() {
        return this.b;
    }

    public String n() {
        return this.c;
    }

    public String o() {
        return this.d;
    }

    public String p() {
        return this.e;
    }

    public com.xunmeng.pinduoduo.mall.b.a q() {
        return this.f;
    }

    public String r() {
        return this.g;
    }

    public com.xunmeng.pinduoduo.mall.a.a s() {
        return this.h;
    }

    public ICommentTrack t() {
        return this.i;
    }

    public RecyclerView u() {
        return this.j;
    }

    public WeakReference<PDDFragment> v() {
        return this.k;
    }
}
