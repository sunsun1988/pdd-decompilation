package com.xunmeng.pinduoduo.m2.core;

import com.xunmeng.pinduoduo.m2.core.af;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ak {

    /* renamed from: a  reason: collision with root package name */
    public int f17257a;
    public int b;
    public a c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public ai j;
    public ah k = new ah();
    public boolean l;
    public int m;
    public int n;
    public int o;
    public boolean p;
    public int q;
    public int r;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public af f17258a;
        public List<af.a> b;
        public int d;
        public int f;
        public Object g;
        private ah k;
        public boolean c = false;
        public String e = com.pushsdk.a.d;

        public ah h(com.xunmeng.el.v8.core.f fVar, ah ahVar) {
            if (this.k == null) {
                if (this.c) {
                    return ah.bk();
                }
                this.k = ah.g(this, fVar.i.r());
                ah ahVar2 = new ah();
                ahVar2.aF = 8;
                ahVar2.az = this;
                ahVar2.b = ahVar.f();
                this.k.f().m().put("constructor", ahVar2);
            }
            return this.k;
        }

        public void i(ah ahVar) {
            this.k = ahVar;
            ah ahVar2 = new ah();
            ahVar2.aF = 8;
            ahVar2.az = this;
            ahVar.U("constructor", ahVar2, 2);
        }

        public void j(ah ahVar) {
            this.k = ahVar;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public ak f17259a;
        public ak b;
        public ah[] c;
        public ak[] d;
        public int e;
        public ah f;
        public String g;
        public List<af.a> h = new ArrayList();
        public ah[] i = new ah[64];
    }
}
