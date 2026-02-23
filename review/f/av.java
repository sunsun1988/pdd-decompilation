package com.xunmeng.pinduoduo.review.f;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class av extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public a f19802a;
    private TextView e;
    private TextView f;
    private RelativeLayout g;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void y();
    }

    public void b(String str) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        a aVar = this.f19802a;
        if (aVar != null) {
            aVar.y();
        }
    }

    public av(View view) {
        super(view);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091b8d);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0903d7);
        this.f = textView;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.review.f.aw

            /* renamed from: a  reason: collision with root package name */
            private final av f19803a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f19803a.d(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19803a = this;
            }
        });
        this.g = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091417);
    }

    public static av c(ViewGroup viewGroup) {
        return new av(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c044d, viewGroup, false));
    }
}
