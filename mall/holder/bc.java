package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.android_ui.dialog.DialogHelper;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bc extends dh {
    private TextView h;
    private TextView i;
    private View j;
    private View k;
    private IconView l;
    private RelativeLayout m;
    private Context n;
    private boolean o;
    private boolean p;

    public void a(List<com.xunmeng.pinduoduo.mall.entity.ba> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            int i = 0;
            final com.xunmeng.pinduoduo.mall.entity.ba baVar = (com.xunmeng.pinduoduo.mall.entity.ba) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
            if (baVar != null && !TextUtils.isEmpty(baVar.a())) {
                TextView textView = this.i;
                if (textView != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, baVar.a().replace("\n", com.pushsdk.a.d));
                }
                this.j.setOnClickListener(new View.OnClickListener(this, baVar) { // from class: com.xunmeng.pinduoduo.mall.holder.be

                    /* renamed from: a  reason: collision with root package name */
                    private final bc f17672a;
                    private final com.xunmeng.pinduoduo.mall.entity.ba b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f17672a.f(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17672a = this;
                        this.b = baVar;
                    }
                });
            }
            this.p = z;
            NewEventTrackerUtils.with(this.n).pageElSn(792446).impr().track();
            View view = this.k;
            if (!z) {
                i = 8;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        }
    }

    public void b(String str) {
        NewEventTrackerUtils.with(this.n).pageElSn(792446).click().track();
        NewEventTrackerUtils.with(this.n).pageElSn(5225952).impr().track();
        Context context = this.n;
        if (context instanceof FragmentActivity) {
            DialogHelper.showTitleContentWithBottomBtn((FragmentActivity) context, true, ImString.get(R.string.app_mall_announcement_title), str, ImString.get(R.string.app_mall_dialog_confirm), new IDialog.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.bf

                /* renamed from: a  reason: collision with root package name */
                private final bc f17673a;

                @Override // com.xunmeng.android_ui.dialog.IDialog.OnClickListener
                public void onClick(IDialog iDialog, View view) {
                    this.f17673a.e(iDialog, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17673a = this;
                }
            }, null, new DialogInterface.OnDismissListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.bg

                /* renamed from: a  reason: collision with root package name */
                private final bc f17674a;

                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    this.f17674a.c(dialogInterface);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17674a = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(DialogInterface dialogInterface) {
        NewEventTrackerUtils.with(this.n).pageElSn(5225952).click().track();
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.bb
    public void d(boolean z) {
        int i;
        int i2;
        String str;
        int i3;
        this.o = z;
        View view = this.j;
        int i4 = 0;
        int i5 = -1;
        if (z) {
            i = 0;
        } else {
            i = -1;
        }
        view.setBackgroundColor(i);
        RelativeLayout relativeLayout = this.m;
        if (z) {
            i2 = 0;
        } else {
            i2 = -1;
        }
        relativeLayout.setBackgroundColor(i2);
        IconView iconView = this.l;
        String str2 = "#99ffffff";
        if (z) {
            str = "#99ffffff";
        } else {
            str = "#9c9c9c";
        }
        iconView.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b(str));
        TextView textView = this.h;
        if (textView != null) {
            if (!z) {
                str2 = "#9c9c9c";
            }
            textView.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b(str2));
        }
        TextView textView2 = this.i;
        if (textView2 != null) {
            if (!z) {
                i5 = com.xunmeng.pinduoduo.mall.c.ac.b("#58595b");
            }
            textView2.setTextColor(i5);
        }
        View view2 = this.k;
        Resources resources = this.n.getResources();
        if (z) {
            i3 = R.color.pdd_res_0x7f06016f;
        } else {
            i3 = R.color.pdd_res_0x7f06016e;
        }
        view2.setBackgroundColor(resources.getColor(i3));
        View view3 = this.k;
        if (!z && !this.p) {
            i4 = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view3, i4);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(IDialog iDialog, View view) {
        NewEventTrackerUtils.with(this.n).pageElSn(5225952).click().track();
    }

    public bc(Context context, View view) {
        super(view);
        this.p = false;
        this.n = context;
        this.j = view;
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f09087b);
        this.h = textView;
        com.xunmeng.pinduoduo.mall.c.o.a(textView, 0);
        this.k = view.findViewById(R.id.pdd_res_0x7f09087a);
        this.m = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f090879);
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f091036);
        this.l = (IconView) view.findViewById(R.id.pdd_res_0x7f090251);
        view.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.bd

            /* renamed from: a  reason: collision with root package name */
            private final bc f17671a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f17671a.g(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17671a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(com.xunmeng.pinduoduo.mall.entity.ba baVar, View view) {
        b(baVar.a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean g(View view, MotionEvent motionEvent) {
        int i;
        int i2;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                if (this.o) {
                    i2 = 0;
                } else {
                    i2 = -1;
                }
                this.m.setBackgroundColor(i2);
            }
        } else {
            RelativeLayout relativeLayout = this.m;
            if (this.o) {
                i = com.xunmeng.pinduoduo.mall.c.af.i;
            } else {
                i = com.xunmeng.pinduoduo.mall.c.af.h;
            }
            relativeLayout.setBackgroundColor(i);
        }
        return false;
    }
}
