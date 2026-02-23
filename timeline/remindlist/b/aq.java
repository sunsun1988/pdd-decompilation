package com.xunmeng.pinduoduo.timeline.remindlist.b;

import android.content.Context;
import android.text.TextPaint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.timeline.remindlist.RemindListFragment;
import com.xunmeng.pinduoduo.timeline.remindlist.entity.Remind;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class aq extends com.xunmeng.pinduoduo.timeline.h.be {

    /* renamed from: a  reason: collision with root package name */
    private RemindListFragment f24534a;
    protected final ViewStub f;
    protected View g;
    private final TextView o;
    private final ImageView p;
    private final TextView q;
    private final TextView r;
    private final View.OnClickListener s;

    public static aq h(ViewGroup viewGroup, WeakReference<RemindListFragment> weakReference, com.xunmeng.pinduoduo.timeline.remindlist.service.a<Remind> aVar) {
        return new aq(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0672, viewGroup, false), weakReference, aVar);
    }

    public void i(Remind remind) {
        if (remind == null) {
            return;
        }
        PLog.logI("remind_list.InteractionViewHolder", "old remind: " + remind.getInteractionType(), "0");
        if (remind.isHasSection()) {
            ViewStub viewStub = this.f;
            if (viewStub != null) {
                viewStub.setVisibility(0);
            }
            View view = this.g;
            if (view != null) {
                com.xunmeng.pinduoduo.social.common.util.as.k(view);
            }
            e();
        } else {
            ViewStub viewStub2 = this.f;
            if (viewStub2 != null) {
                viewStub2.setVisibility(8);
            }
        }
        com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(com.xunmeng.pinduoduo.arch.foundation.b.f.c(remind.getFromUser()).h(av.f24539a).j(com.pushsdk.a.d)).centerCrop().into(this.p);
        TextPaint paint = this.o.getPaint();
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.o, ImString.get(R.string.app_timeline_unknown_text));
        if (paint != null) {
            paint.setFakeBoldText(false);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.r, ImString.get(R.string.app_timeline_interaction_upgrade_btn_text));
        this.r.setOnClickListener(this.s);
        if (remind.getInteractionTime() <= 0) {
            this.q.setVisibility(8);
            return;
        }
        this.q.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.q, com.xunmeng.pinduoduo.social.topic.b.a.a(remind.getInteractionTime(), com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view) {
        Context context = this.itemView.getContext();
        if (com.xunmeng.pinduoduo.util.x.c(this.f24534a) && com.xunmeng.pinduoduo.util.x.a(context)) {
            Context applicationContext = context.getApplicationContext();
            if (com.xunmeng.pinduoduo.util.x.a(applicationContext)) {
                com.xunmeng.pinduoduo.volantis.a.g(applicationContext).o(this.f24534a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(final View view, final com.xunmeng.pinduoduo.timeline.remindlist.service.a aVar, ViewStub viewStub, final View view2) {
        final com.xunmeng.pinduoduo.timeline.remindlist.d.a aVar2;
        RemindListFragment remindListFragment = this.f24534a;
        if (remindListFragment != null && remindListFragment.i()) {
            aVar2 = this.f24534a.G();
        } else {
            aVar2 = null;
        }
        if (aVar2 != null) {
            view.setOnLongClickListener(new View.OnLongClickListener(aVar2, view, view2, aVar) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.aw

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.timeline.remindlist.d.a f24540a;
                private final View b;
                private final View c;
                private final com.xunmeng.pinduoduo.timeline.remindlist.service.a d;

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view3) {
                    boolean onLongClick;
                    com.xunmeng.pinduoduo.timeline.remindlist.d.a aVar3 = this.f24540a;
                    View view4 = this.b;
                    onLongClick = aVar3.j(view4).k(this.c).l(this.d).onLongClick(view3);
                    return onLongClick;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24540a = aVar2;
                    this.b = view;
                    this.c = view2;
                    this.d = aVar;
                }
            });
        } else {
            view.setOnLongClickListener(com.xunmeng.pinduoduo.timeline.remindlist.d.d.b(view, view2, this.f24534a, aVar));
        }
        this.g = view2;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public aq(final View view, WeakReference<RemindListFragment> weakReference, final com.xunmeng.pinduoduo.timeline.remindlist.service.a<Remind> aVar) {
        super(view);
        final com.xunmeng.pinduoduo.timeline.remindlist.d.a aVar2;
        this.s = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.ar

            /* renamed from: a  reason: collision with root package name */
            private final aq f24535a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24535a.j(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24535a = this;
            }
        };
        if ((view.getContext() instanceof BaseActivity) && weakReference != null && weakReference.get() != null) {
            this.f24534a = weakReference.get();
        }
        com.xunmeng.pinduoduo.social.common.util.al.a(view.getContext()).g(R.color.pdd_res_0x7f060086).h(R.color.pdd_res_0x7f0602b7).p(view);
        this.o = (TextView) view.findViewById(R.id.pdd_res_0x7f091c4c);
        this.p = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f091be2);
        view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.as

            /* renamed from: a  reason: collision with root package name */
            private final aq f24536a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24536a.n(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24536a = this;
            }
        });
        ViewStub viewStub = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e87);
        this.f = viewStub;
        if (viewStub != null) {
            viewStub.setOnInflateListener(new ViewStub.OnInflateListener(this, view, aVar) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.at

                /* renamed from: a  reason: collision with root package name */
                private final aq f24537a;
                private final View b;
                private final com.xunmeng.pinduoduo.timeline.remindlist.service.a c;

                @Override // android.view.ViewStub.OnInflateListener
                public void onInflate(ViewStub viewStub2, View view2) {
                    this.f24537a.l(this.b, this.c, viewStub2, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24537a = this;
                    this.b = view;
                    this.c = aVar;
                }
            });
        }
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091af3);
        this.r = textView;
        com.xunmeng.pinduoduo.social.common.util.al.a(view.getContext()).r().q(textView);
        RemindListFragment remindListFragment = this.f24534a;
        if (remindListFragment != null && remindListFragment.i()) {
            aVar2 = this.f24534a.G();
        } else {
            aVar2 = null;
        }
        if (aVar2 != null) {
            view.setOnLongClickListener(new View.OnLongClickListener(aVar2, view, aVar) { // from class: com.xunmeng.pinduoduo.timeline.remindlist.b.au

                /* renamed from: a  reason: collision with root package name */
                private final com.xunmeng.pinduoduo.timeline.remindlist.d.a f24538a;
                private final View b;
                private final com.xunmeng.pinduoduo.timeline.remindlist.service.a c;

                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View view2) {
                    boolean onLongClick;
                    onLongClick = this.f24538a.j(this.b).k(null).l(this.c).onLongClick(view2);
                    return onLongClick;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24538a = aVar2;
                    this.b = view;
                    this.c = aVar;
                }
            });
        } else {
            view.setOnLongClickListener(com.xunmeng.pinduoduo.timeline.remindlist.d.d.b(view, null, this.f24534a, aVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t */
    public void n(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        Context context = this.itemView.getContext();
        if (com.xunmeng.pinduoduo.util.x.c(this.f24534a) && com.xunmeng.pinduoduo.util.x.a(context)) {
            Context applicationContext = context.getApplicationContext();
            if (com.xunmeng.pinduoduo.util.x.a(applicationContext)) {
                com.xunmeng.pinduoduo.volantis.a.g(applicationContext).o(this.f24534a);
            }
        }
    }

    protected void e() {
    }
}
