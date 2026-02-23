package com.xunmeng.pinduoduo.common.upload.entity;

import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    private String f13831a;
    private List<String> b;

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f13832a;
        public List<String> b;

        public i e() {
            return new i(this);
        }

        public a c(String str) {
            this.f13832a = str;
            return this;
        }

        public a d(List<String> list) {
            this.b = list;
            return this;
        }
    }

    private i(a aVar) {
        this.f13831a = aVar.f13832a;
        this.b = aVar.b;
    }
}
