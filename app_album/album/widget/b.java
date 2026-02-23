package com.xunmeng.pinduoduo.app_album.album.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends o {
    private a f;
    private Context g;
    private TextView h;
    private TextView i;
    private LinearLayout j;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void c();

        void d();
    }

    public void a(Context context, int i) {
        this.g = context;
        setContentView(LayoutInflater.from(context).inflate(i, (ViewGroup) null));
        this.h = (TextView) findViewById(R.id.pdd_res_0x7f091781);
        this.i = (TextView) findViewById(R.id.pdd_res_0x7f0916cb);
        this.j = (LinearLayout) findViewById(R.id.pdd_res_0x7f090def);
        this.h.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_album.album.widget.c

            /* renamed from: a  reason: collision with root package name */
            private final b f6907a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f6907a.e(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6907a = this;
            }
        });
        this.i.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_album.album.widget.d

            /* renamed from: a  reason: collision with root package name */
            private final b f6908a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f6908a.d(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6908a = this;
            }
        });
        this.j.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_album.album.widget.e

            /* renamed from: a  reason: collision with root package name */
            private final b f6909a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f6909a.c(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6909a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        this.f.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        this.f.c();
    }

    public b(Context context) {
        super(context, R.style.pdd_res_0x7f110214);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        a(context, R.layout.pdd_res_0x7f0c0098);
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        if (!x.a(getContext())) {
            return;
        }
        super.show();
    }

    public void b(a aVar) {
        this.f = aVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view) {
        dismiss();
    }
}
