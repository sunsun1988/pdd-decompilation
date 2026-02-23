package com.xunmeng.pinduoduo.chat.chatBiz.view.utils;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private b c;
    private List<b> d = new ArrayList();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.chatBiz.view.utils.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    class C0527a extends b {

        /* renamed from: a  reason: collision with root package name */
        public float f10471a;

        public C0527a(float f, float f2, float f3) {
            super(f, f2);
            this.f10471a = f3;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x01b9  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x01bb  */
        @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.utils.a.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void c(android.graphics.Path r27, com.xunmeng.pinduoduo.chat.chatBiz.view.utils.a.b r28, com.xunmeng.pinduoduo.chat.chatBiz.view.utils.a.b r29) {
            /*
                Method dump skipped, instructions count: 591
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.chat.chatBiz.view.utils.a.C0527a.c(android.graphics.Path, com.xunmeng.pinduoduo.chat.chatBiz.view.utils.a$b, com.xunmeng.pinduoduo.chat.chatBiz.view.utils.a$b):void");
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    abstract class b {
        public float d;
        public float e;

        abstract void c(Path path, b bVar, b bVar2);

        public b(float f, float f2) {
            this.d = f;
            this.e = f2;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    class c extends b {
        public c(float f, float f2) {
            super(f, f2);
        }

        @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.utils.a.b
        public void c(Path path, b bVar, b bVar2) {
            path.lineTo(this.d, this.e);
        }
    }

    public a a(float f, float f2, float f3) {
        this.d.add(new C0527a(f, f2, f3));
        return this;
    }

    public Path b(Path path) {
        b bVar;
        b bVar2;
        path.moveTo(this.c.d, this.c.e);
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.d); i++) {
            b bVar3 = (b) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i);
            if (bVar3 != null) {
                if (i == 0) {
                    bVar = this.c;
                } else {
                    bVar = (b) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i - 1);
                }
                if (i == com.xunmeng.pinduoduo.aop_defensor.l.u(this.d) - 1) {
                    bVar2 = this.c;
                } else {
                    bVar2 = (b) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i + 1);
                }
                bVar3.c(path, bVar, bVar2);
            }
        }
        path.close();
        return path;
    }

    public a(float f, float f2) {
        this.c = new c(f, f2);
    }
}
