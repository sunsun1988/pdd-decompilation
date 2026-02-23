package com.xunmeng.pinduoduo.mall.b.c;

import android.content.Context;
import android.view.View;
import com.xunmeng.pinduoduo.mall.entity.MallCombinationInfo;
import com.xunmeng.pinduoduo.mall.entity.MallDecorationResponse;
import com.xunmeng.pinduoduo.mall.entity.ax;
import com.xunmeng.pinduoduo.mall.holder.ay;
import com.xunmeng.pinduoduo.mall.holder.f;
import com.xunmeng.pinduoduo.mall.holder.new_star_head.g;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends g {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17411a;
    private final b q;
    private final ay r;

    public void c(List<ax> list, List<ax> list2, boolean z) {
        if (com.android.efix.d.c(new Object[]{list, list2, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17411a, false, 9032).f1422a || this.m) {
            return;
        }
        this.q.a(list, list2, z);
    }

    public void d(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17411a, false, 9035).f1422a || this.m) {
            return;
        }
        this.q.b(z);
    }

    public void e(MallCombinationInfo mallCombinationInfo, int i) {
        if (com.android.efix.d.c(new Object[]{mallCombinationInfo, new Integer(i)}, this, f17411a, false, 9039).f1422a || this.m) {
            return;
        }
        this.r.i(mallCombinationInfo, i);
    }

    public void f(String str, MallDecorationResponse.FavoriteInfo favoriteInfo, int i) {
        if (com.android.efix.d.c(new Object[]{str, favoriteInfo, new Integer(i)}, this, f17411a, false, 9043).f1422a || this.m) {
            return;
        }
        this.r.j(str, favoriteInfo, i);
    }

    public void g(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17411a, false, 9048).f1422a) {
            return;
        }
        if (this.m) {
            if (this.n != null && this.n.f17543a != null) {
                o(this.n, z);
                return;
            }
            return;
        }
        this.r.k(z);
    }

    public a(f fVar, View view, Context context) {
        super(view);
        this.q = new b(fVar, view, context);
        this.r = new ay(view);
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.new_star_head.g
    public int b() {
        return i;
    }
}
