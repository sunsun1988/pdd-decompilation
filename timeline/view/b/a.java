package com.xunmeng.pinduoduo.timeline.view.b;

import android.content.Context;
import android.os.Bundle;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends o {
    private final Context e;
    private final Moment f;
    private final InterfaceC0919a g;
    private boolean h;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.view.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface InterfaceC0919a {
        void a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(IconView iconView, View view) {
        boolean z = !this.h;
        this.h = z;
        if (z) {
            iconView.setText(ImString.get(R.string.app_timeline_del_dialog_checked));
            iconView.setTextColor(-2085340);
            return;
        }
        iconView.setText(ImString.get(R.string.app_timeline_del_dialog_unchecked));
        iconView.setTextColor(-6513508);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        this.g.a(this.h);
        if (this.f.getType() == 501 && this.f.getStorageType() == 203) {
            com.xunmeng.pinduoduo.social.common.util.h.c(this.e, this.f).pageElSn(8545424).append("tick_or_not", this.h ? 1 : 0).click().track();
        }
        dismiss();
    }

    public a(Context context, Moment moment, InterfaceC0919a interfaceC0919a) {
        super(context, R.style.pdd_res_0x7f110288);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.h = false;
        this.e = context;
        this.f = moment;
        this.g = interfaceC0919a;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        int i;
        TextPaint paint;
        super.onCreate(bundle);
        if (this.f.getType() == 501 && this.f.getStorageType() == 203) {
            i = R.layout.pdd_res_0x7f0c0631;
        } else {
            i = R.layout.pdd_res_0x7f0c069e;
        }
        setContentView((ViewGroup) LayoutInflater.from(this.e).inflate(i, (ViewGroup) null));
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f090386);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.view.b.b

            /* renamed from: a  reason: collision with root package name */
            private final a f24989a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f24989a.d(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24989a = this;
            }
        });
        findViewById(R.id.pdd_res_0x7f0903a8).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.view.b.c

            /* renamed from: a  reason: collision with root package name */
            private final a f24990a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f24990a.c(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24990a = this;
            }
        });
        findViewById(R.id.pdd_res_0x7f0904e8).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.view.b.d

            /* renamed from: a  reason: collision with root package name */
            private final a f24991a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f24991a.b(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24991a = this;
            }
        });
        if (this.f.getType() == 501 && this.f.getStorageType() == 203) {
            TextView textView2 = (TextView) findViewById(R.id.tv_title);
            if (textView2 != null && (paint = textView2.getPaint()) != null) {
                paint.setFakeBoldText(true);
            }
            TextPaint paint2 = textView.getPaint();
            if (paint2 != null) {
                paint2.setFakeBoldText(true);
            }
            final IconView iconView = (IconView) findViewById(R.id.pdd_res_0x7f090a0d);
            iconView.setOnClickListener(new q(this, iconView) { // from class: com.xunmeng.pinduoduo.timeline.view.b.e
                private final a b;
                private final IconView c;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view) {
                    this.b.a(this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = iconView;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view) {
                    r.a(this, view);
                }
            });
        }
        if (this.f.getType() == 501 && this.f.getStorageType() == 203) {
            com.xunmeng.pinduoduo.social.common.util.h.a(this.e, this.f).pageElSn(8545424).impr().track();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view) {
        dismiss();
    }
}
