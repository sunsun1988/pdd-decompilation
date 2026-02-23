package com.xunmeng.pinduoduo.sku.m;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.sku.m.g;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f implements g.a {

    /* renamed from: a  reason: collision with root package name */
    public Context f20943a;
    public g b;
    public i e;
    private View j;
    private ScrollingWrapperVerticalView k;
    private RecyclerView l;
    private TextView m;
    private ImageView n;
    private String p;
    private Double q;
    private Double r;
    private String s;
    private String t;
    private String u;
    private String v;
    private aa w;
    private SkuEntity x;
    public int c = 1;
    public boolean d = true;
    private r o = new r();

    private void A(String str, Double d, Double d2, String str2, String str3, String str4) {
        this.o.a(this.w, str, d, d2, this.s, this.x, str2, str3, str4, this.c, 10, new CMTCallback<h>() { // from class: com.xunmeng.pinduoduo.sku.m.f.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, h hVar) {
                boolean z;
                if (com.xunmeng.pinduoduo.util.x.a(f.this.f20943a) && hVar != null && f.this.b != null) {
                    List<i> a2 = hVar.a();
                    boolean z2 = false;
                    if (a2 != null && !a2.isEmpty()) {
                        if (f.this.e != null) {
                            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(a2);
                            while (V.hasNext()) {
                                i iVar = (i) V.next();
                                if (iVar != null && TextUtils.equals(f.this.e.b, iVar.b)) {
                                    iVar.k = true;
                                }
                            }
                        }
                        f fVar = f.this;
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(a2) == 10) {
                            z = true;
                        } else {
                            z = false;
                        }
                        fVar.d = z;
                        g gVar = f.this.b;
                        if (f.this.c != 1) {
                            z2 = true;
                        }
                        gVar.f(a2, z2);
                        f.this.f(1);
                        f.i(f.this);
                    } else if (f.this.c == 1) {
                        f.this.f(2);
                    } else {
                        f.this.d = false;
                    }
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                if (!com.xunmeng.pinduoduo.util.x.a(f.this.f20943a)) {
                    return;
                }
                if (f.this.c == 1) {
                    f.this.f(2);
                } else {
                    f.this.d = false;
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                if (!com.xunmeng.pinduoduo.util.x.a(f.this.f20943a)) {
                    return;
                }
                if (f.this.c == 1) {
                    f.this.f(2);
                } else {
                    f.this.d = false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g(aa aaVar, String str, Double d, Double d2, String str2, String str3, String str4, String str5, i iVar, SkuEntity skuEntity) {
        this.p = str;
        this.q = d;
        this.r = d2;
        this.s = str2;
        this.t = str3;
        this.u = str4;
        this.v = str5;
        this.e = iVar;
        this.w = aaVar;
        this.x = skuEntity;
        A(str, d, d2, str3, str4, str5);
    }

    static /* synthetic */ int i(f fVar) {
        int i = fVar.c;
        fVar.c = i + 1;
        return i;
    }

    private void y(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
        Animation animation = imageView.getAnimation();
        if (animation == null) {
            animation = AnimationUtils.loadAnimation(imageView.getContext(), R.anim.pdd_res_0x7f01002c);
        }
        if (animation != null) {
            imageView.startAnimation(animation);
        }
    }

    private void z(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        Animation animation = imageView.getAnimation();
        if (animation != null) {
            animation.cancel();
            imageView.clearAnimation();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
    }

    public void f(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.k.setVisibility(8);
                    this.l.setVisibility(8);
                    this.m.setVisibility(0);
                    z(this.n);
                    return;
                }
                return;
            }
            this.k.setVisibility(0);
            this.l.setVisibility(0);
            this.m.setVisibility(8);
            z(this.n);
            return;
        }
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        this.m.setVisibility(8);
        y(this.n);
    }

    @Override // com.xunmeng.pinduoduo.sku.m.g.a
    public void h() {
        if (!this.d) {
            return;
        }
        A(this.p, this.q, this.r, this.t, this.u, this.v);
    }

    public f(View view, g.b bVar) {
        this.f20943a = view.getContext();
        this.j = view;
        this.k = (ScrollingWrapperVerticalView) view.findViewById(R.id.pdd_res_0x7f0915d5);
        this.l = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091328);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f091838);
        this.n = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b19);
        g gVar = new g(this.f20943a);
        this.b = gVar;
        gVar.b = this;
        this.b.c = bVar;
        this.l.setAdapter(this.b);
        this.l.setLayoutManager(new LinearLayoutManager(this.f20943a));
        f(0);
    }
}
