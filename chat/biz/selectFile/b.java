package com.xunmeng.pinduoduo.chat.biz.selectFile;

import android.app.Activity;
import android.arch.lifecycle.ViewModelProviders;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends RecyclerView.ViewHolder {
    private ImageView g;
    private TextView h;
    private TextView i;
    private ImageView j;
    private View k;
    private p l;
    private FileModel m;
    private SimpleDateFormat n;

    private String p(long j) {
        float f = (float) j;
        if (f < 1024.0f) {
            return com.xunmeng.pinduoduo.aop_defensor.h.h("%sB", Long.valueOf(j));
        }
        if (f < 1048576.0f) {
            return com.xunmeng.pinduoduo.aop_defensor.h.h("%.1fKB", Float.valueOf(f / 1024.0f));
        }
        if (f < 1.07374182E9f) {
            return com.xunmeng.pinduoduo.aop_defensor.h.h("%.1fMB", Float.valueOf(f / 1048576.0f));
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%.1fG", Float.valueOf(f / 1.07374182E9f));
    }

    public static b a(ViewGroup viewGroup) {
        return new b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0161, viewGroup, false));
    }

    private String o(a aVar) {
        if (aVar.d) {
            return "文件: " + aVar.b;
        }
        long g = aVar.g();
        return p(g) + " " + q(aVar.e());
    }

    private String q(long j) {
        return this.n.format(new Date(j));
    }

    private Drawable r() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#F2F2F2"));
        gradientDrawable.setShape(1);
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setStroke(4, com.xunmeng.pinduoduo.aop_defensor.h.a("#0A000000"));
        return new LayerDrawable(new Drawable[]{gradientDrawable, gradientDrawable2});
    }

    public void b(final a aVar, final com.xunmeng.pinduoduo.chat.api.foundation.c<a> cVar) {
        int i;
        int i2;
        if (aVar == null) {
            return;
        }
        this.h.setTextColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#151516"));
        this.i.setTextColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#9C9C9C"));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, aVar.c);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, o(aVar));
        boolean z = aVar.d;
        ImageView imageView = this.j;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i);
        if (!z) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.k, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.j, 0);
            ImageView imageView2 = this.j;
            if (this.m.f(aVar)) {
                i2 = R.drawable.pdd_res_0x7f07016b;
            } else {
                i2 = R.drawable.pdd_res_0x7f07016c;
            }
            imageView2.setImageResource(i2);
            if (!this.l.d(aVar.c)) {
                this.j.setImageDrawable(r());
                this.j.setOnClickListener(c.f9693a);
                this.h.setTextColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#CCCCCC"));
                this.i.setTextColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#CCCCCC"));
            } else {
                this.j.setOnClickListener(new View.OnClickListener(this, aVar) { // from class: com.xunmeng.pinduoduo.chat.biz.selectFile.d

                    /* renamed from: a  reason: collision with root package name */
                    private final b f9694a;
                    private final a b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f9694a.e(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9694a = this;
                        this.b = aVar;
                    }
                });
            }
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.k, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.j, 8);
            this.j.setOnClickListener(null);
        }
        this.itemView.setOnClickListener(new View.OnClickListener(cVar, aVar) { // from class: com.xunmeng.pinduoduo.chat.biz.selectFile.e

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.chat.api.foundation.c f9695a;
            private final a b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.xunmeng.pinduoduo.chat.api.foundation.m.a(this.f9695a, new com.xunmeng.pinduoduo.chat.api.foundation.c(this.b) { // from class: com.xunmeng.pinduoduo.chat.biz.selectFile.f

                    /* renamed from: a  reason: collision with root package name */
                    private final a f9696a;

                    @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                    public void accept(Object obj) {
                        ((com.xunmeng.pinduoduo.chat.api.foundation.c) obj).accept(this.f9696a);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f9696a = r1;
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9695a = cVar;
                this.b = aVar;
            }
        });
        GlideUtils.with(this.itemView.getContext()).load(this.l.c(aVar.c, z)).into(this.g);
    }

    public b(View view) {
        super(view);
        this.n = new SimpleDateFormat("yyyy年 MM月dd日");
        this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a83);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091875);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091874);
        this.j = (ImageView) view.findViewById(R.id.pdd_res_0x7f090bf0);
        this.k = view.findViewById(R.id.pdd_res_0x7f091cd2);
        this.l = p.b();
        this.m = (FileModel) ViewModelProviders.of((FragmentActivity) view.getContext()).get(FileModel.class);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(a aVar, View view) {
        if (aVar.g() <= 0) {
            ActivityToastUtil.showActivityToast((Activity) view.getContext(), "文件大小为0, 不可发送");
        } else if (this.l.e(aVar.g())) {
            ActivityToastUtil.showActivityToast((Activity) view.getContext(), this.l.f());
        } else if (this.m.e(aVar)) {
            this.j.setImageResource(R.drawable.pdd_res_0x7f07016b);
        } else {
            this.j.setImageResource(R.drawable.pdd_res_0x7f07016c);
        }
    }
}
