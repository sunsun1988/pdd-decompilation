package com.xunmeng.pinduoduo.app_favorite_mall.c;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class u extends RecyclerView.ViewHolder {
    private TextView d;
    private TextView e;
    private TextView f;
    private ImageView g;
    private FrameLayout h;
    private PDDFragment i;
    private View j;
    private com.xunmeng.pinduoduo.app_favorite_mall.entity.p k;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [java.lang.Integer] */
    public void a(com.xunmeng.pinduoduo.app_favorite_mall.entity.p pVar) {
        if (pVar == null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        } else if (pVar.equals(this.k)) {
        } else {
            this.k = pVar;
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, pVar.c());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, pVar.d());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, pVar.e());
            String b = pVar.b();
            if (b != null) {
                GlideUtils.Builder with = GlideUtils.with(this.itemView.getContext());
                boolean isEmpty = TextUtils.isEmpty(b);
                String str = b;
                if (isEmpty) {
                    str = Integer.valueOf((int) R.drawable.pdd_res_0x7f070213);
                }
                with.load(str).build().into(this.g);
            }
            String a2 = pVar.a();
            com.xunmeng.pinduoduo.api_login.interfaces.j jVar = null;
            if (!TextUtils.isEmpty(a2)) {
                jVar = com.xunmeng.pinduoduo.api_login.b.a.a().b().q().d(this.i, this.h, a2);
            }
            if (jVar != null && jVar.shouldShow()) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.j, 8);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.g, 8);
                this.f.setVisibility(8);
                jVar.show();
                this.h.setVisibility(0);
                return;
            }
            if (jVar != null) {
                jVar.hide();
            }
            this.h.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.j, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.g, 0);
            this.f.setVisibility(0);
        }
    }

    private u(final View view, PDDFragment pDDFragment) {
        super(view);
        this.i = pDDFragment;
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f091968);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f0918a5);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091967);
        this.g = (ImageView) view.findViewById(R.id.icon);
        this.h = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f090fd2);
        this.j = view.findViewById(R.id.pdd_res_0x7f091d10);
        this.f.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.app_favorite_mall.c.v

            /* renamed from: a  reason: collision with root package name */
            private final u f7374a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f7374a.c(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7374a = this;
                this.b = view;
            }
        });
    }

    public static u b(LayoutInflater layoutInflater, ViewGroup viewGroup, PDDFragment pDDFragment) {
        return new u(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0230, viewGroup, false), pDDFragment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view, View view2) {
        if (!com.xunmeng.pinduoduo.util.aa.a()) {
            RouterService.getInstance().go(view.getContext(), "login.html?login_scene=2", com.xunmeng.pinduoduo.app_favorite_mall.f.o.b(this.itemView.getContext()).click().pageElSn(1935790).track());
        }
    }
}
