package com.xunmeng.pinduoduo.pisces.widget;

import android.arch.lifecycle.Observer;
import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.pisces.c.c;
import com.xunmeng.pinduoduo.pisces.entity.MediaEntity;
import com.xunmeng.pinduoduo.pisces.entity.Selection;
import com.xunmeng.pinduoduo.pisces.model.PiscesViewModel;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SelectBottomContainer extends ConstraintLayout implements View.OnClickListener, c.a {
    private TextView A;
    private PiscesViewModel B;
    private com.xunmeng.pinduoduo.pisces.a.o C;
    private List<MediaEntity> D;
    private RecyclerView v;
    private LinearLayout w;
    private IconSVGView x;
    private TextView y;
    private TextView z;

    public SelectBottomContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(List list) {
        boolean z;
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > this.C.getItemCount()) {
            z = true;
        } else {
            z = false;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            this.v.setVisibility(0);
        } else {
            this.v.setVisibility(8);
        }
        this.C.b(list);
        if (z) {
            this.v.scrollToPosition(com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1);
        }
        PLog.logI("SelectBottomContainer", "getSelectedData needScroll is " + z, "0");
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.A, o(list));
        setupTitle(this.B.l());
    }

    @Override // com.xunmeng.pinduoduo.pisces.c.c.a
    public void a(int i, int i2) {
        List<MediaEntity> value = this.B.e().getValue();
        if (value == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074oS", "0");
            return;
        }
        this.C.notifyItemMoved(i, i2);
        this.C.c(i, i2);
        Collections.swap(value, i, i2);
        this.B.e().setValue(value);
    }

    public void n(Fragment fragment) {
        PiscesViewModel piscesViewModel = this.B;
        if (piscesViewModel != null && fragment != null) {
            piscesViewModel.h().observe(fragment, new Observer(this) { // from class: com.xunmeng.pinduoduo.pisces.widget.j

                /* renamed from: a  reason: collision with root package name */
                private final SelectBottomContainer f19324a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f19324a.u((Selection) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19324a = this;
                }
            });
            this.B.f().observe(fragment, new Observer(this) { // from class: com.xunmeng.pinduoduo.pisces.widget.k

                /* renamed from: a  reason: collision with root package name */
                private final SelectBottomContainer f19325a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f19325a.t((Integer) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19325a = this;
                }
            });
            this.B.e().observe(fragment, new Observer(this) { // from class: com.xunmeng.pinduoduo.pisces.widget.l

                /* renamed from: a  reason: collision with root package name */
                private final SelectBottomContainer f19326a;

                @Override // android.arch.lifecycle.Observer
                public void onChanged(Object obj) {
                    this.f19326a.s((List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19326a = this;
                }
            });
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074oQ", "0");
    }

    public String o(List<MediaEntity> list) {
        String x = this.B.x();
        if (list != null && !list.isEmpty()) {
            return x + "(" + com.xunmeng.pinduoduo.aop_defensor.l.u(list) + ")";
        }
        return x;
    }

    public void setTotalEntities(final List<MediaEntity> list) {
        this.D = list;
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.C).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(list) { // from class: com.xunmeng.pinduoduo.pisces.widget.m
            private final List b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                ((com.xunmeng.pinduoduo.pisces.a.o) obj).a(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = list;
            }
        });
    }

    public void setupSubTitle(String str) {
        if (this.z == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.z.setVisibility(8);
            return;
        }
        this.z.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.z, str);
    }

    public void setupTitle(String str) {
        int u;
        if (this.y == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.y.setVisibility(8);
            this.x.setVisibility(8);
        } else if (TextUtils.equals(this.B.w(), Selection.BUSINESS_TOPIC)) {
            int q = this.B.q();
            List<MediaEntity> value = this.B.e().getValue();
            if (value == null) {
                u = 0;
            } else {
                u = com.xunmeng.pinduoduo.aop_defensor.l.u(value);
            }
            if (u == 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.y, str);
                this.x.setVisibility(0);
                this.w.setOnClickListener(this);
                EventTrackSafetyUtils.with(getContext()).pageElSn(6649634).impr().track();
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.y, ImString.getString(R.string.app_pisces_topic_select_title, Integer.valueOf(q - u)));
                this.x.setVisibility(8);
                this.w.setOnClickListener(null);
            }
            this.y.setVisibility(0);
        } else {
            this.y.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.y, str);
            this.x.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(Integer num) {
        this.C.notifyDataSetChanged();
        List<MediaEntity> value = this.B.e().getValue();
        if (value != null && this.D != null && num != null) {
            if (com.xunmeng.pinduoduo.aop_defensor.p.b(num) < 0) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074ps\u0005\u0007%s", "0", num);
                num = 0;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.p.b(num) >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.D)) {
                PLog.logI("SelectBottomContainer", "currentIndex is overSize currentIndex is " + num + ", totalSize is " + com.xunmeng.pinduoduo.aop_defensor.l.u(this.D), "0");
                return;
            }
            int indexOf = value.indexOf((MediaEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.D, com.xunmeng.pinduoduo.aop_defensor.p.b(num)));
            if (indexOf >= 0) {
                this.v.scrollToPosition(indexOf);
            }
            PLog.logI("SelectBottomContainer", "getCurrentIndex onchange scrollToPosition is " + indexOf, "0");
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074pr", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void u(Selection selection) {
        String l = this.B.l();
        String m = this.B.m();
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.A, o(this.B.e().getValue()));
        PLog.logI("SelectBottomContainer", "on Pisces data changed title is " + l + ", subTitle is " + m, "0");
        setupTitle(l);
        setupSubTitle(m);
    }

    private void E() {
        this.B = PiscesViewModel.p(getContext());
        this.y = (TextView) findViewById(R.id.tv_title);
        this.x = (IconSVGView) findViewById(R.id.pdd_res_0x7f090962);
        this.w = (LinearLayout) findViewById(R.id.pdd_res_0x7f090ec4);
        this.z = (TextView) findViewById(R.id.pdd_res_0x7f091bbe);
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f0917dd);
        this.A = textView;
        textView.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.pdd_res_0x7f091475);
        this.v = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.v.addItemDecoration(new p(ScreenUtil.dip2px(8.0f)));
        RecyclerView recyclerView2 = this.v;
        com.xunmeng.pinduoduo.pisces.a.o oVar = new com.xunmeng.pinduoduo.pisces.a.o();
        this.C = oVar;
        recyclerView2.setAdapter(oVar);
        com.xunmeng.pinduoduo.pisces.c.c cVar = new com.xunmeng.pinduoduo.pisces.c.c();
        cVar.B = this;
        final android.support.v7.widget.a.a aVar = new android.support.v7.widget.a.a(cVar);
        aVar.q(this.v);
        RecyclerView recyclerView3 = this.v;
        recyclerView3.addOnItemTouchListener(new com.xunmeng.pinduoduo.pisces.c.b(recyclerView3) { // from class: com.xunmeng.pinduoduo.pisces.widget.SelectBottomContainer.1
            @Override // com.xunmeng.pinduoduo.pisces.c.b
            public void b(RecyclerView.ViewHolder viewHolder) {
                super.b(viewHolder);
                aVar.A(viewHolder);
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        boolean z;
        int id = view.getId();
        if (aa.a()) {
            return;
        }
        if (id == R.id.pdd_res_0x7f0917dd) {
            PiscesViewModel piscesViewModel = this.B;
            if (piscesViewModel == null) {
                return;
            }
            final List<MediaEntity> value = piscesViewModel.e().getValue();
            if (value == null) {
                value = new ArrayList<>();
            }
            StringBuilder sb = new StringBuilder();
            sb.append("totalEntities is ");
            if (this.D != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            PLog.logI("SelectBottomContainer", sb.toString(), "0");
            if (value.isEmpty() && this.D != null) {
                MediaEntity i = this.B.i();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074pp\u0005\u0007%s", "0", i);
                if (i != null) {
                    if (i.isVideo() && i.duration < 1000) {
                        ToastUtil.showCustomToast(ImString.get(R.string.app_pisces_video_too_short));
                        return;
                    } else if (i.isVideo() && i.duration >= 16000) {
                        ToastUtil.showCustomToast(ImString.get(R.string.app_pisces_video_too_long));
                        return;
                    } else {
                        value.add(i);
                    }
                }
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(value) < this.B.t()) {
                if (getContext() instanceof FragmentActivity) {
                    AlertDialogHelper.build(getContext()).title(this.B.v()).showCloseBtn(true).confirm(ImString.getString((int) R.string.app_pisces_confirm)).show();
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.pisces.d.c.a(getContext())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(value) { // from class: com.xunmeng.pinduoduo.pisces.widget.n
                private final List b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((com.xunmeng.pinduoduo.pisces.c.d) obj).j(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = value;
                }
            });
        } else if (id == R.id.pdd_res_0x7f090ec4) {
            EventTrackSafetyUtils.with(getContext()).pageElSn(6649634).click().track();
            final List<MediaEntity> value2 = this.B.e().getValue();
            if (value2 == null) {
                value2 = new ArrayList<>();
            }
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.pisces.d.c.a(getContext())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(value2) { // from class: com.xunmeng.pinduoduo.pisces.widget.o
                private final List b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((com.xunmeng.pinduoduo.pisces.c.d) obj).j(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = value2;
                }
            });
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        E();
    }

    public SelectBottomContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.xunmeng.pinduoduo.pisces.c.c.a
    public void b(int i) {
    }

    @Override // com.xunmeng.pinduoduo.pisces.c.c.a
    public void c() {
    }

    @Override // android.view.View
    public boolean isInEditMode() {
        return true;
    }
}
