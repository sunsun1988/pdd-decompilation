package com.xunmeng.pinduoduo.deprecated.chat.adapter;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.chatBiz.view.utils.v;
import com.xunmeng.pinduoduo.deprecated.chat.adapter.b;
import com.xunmeng.pinduoduo.deprecated.chat.entity.TopAction;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends BaseLoadingListAdapter {
    private static final String m = "b";

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a f13909a;
    private boolean o;
    public boolean b = false;
    private int p = -1;
    private List<TopAction> n = new ArrayList(0);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.deprecated.chat.adapter.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0607b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        TextView f13913a;
        IconSVGView b;
        com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a c;

        public void e(final TopAction topAction, boolean z) {
            int i;
            l.O(this.f13913a, topAction.getText());
            IconSVGView iconSVGView = this.b;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            iconSVGView.setVisibility(i);
            this.f13913a.setBackgroundColor(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#EBEBEB"));
            if (z) {
                NewEventTrackerUtils.with(this.b.getContext()).pageElSn(6476502).impr().track();
                this.b.setOnClickListener(new View.OnClickListener(this, topAction) { // from class: com.xunmeng.pinduoduo.deprecated.chat.adapter.j

                    /* renamed from: a  reason: collision with root package name */
                    private final b.C0607b f13922a;
                    private final TopAction b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f13922a.f(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f13922a = this;
                        this.b = topAction;
                    }
                });
                v.d(this.f13913a, com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#EBEBEB"), 0, ScreenUtil.dip2px(12.0f), 1, com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#CCCCCC"), 0);
                return;
            }
            Resources resources = this.itemView.getResources();
            if (topAction.isHighLightStatus()) {
                if (resources != null) {
                    this.f13913a.setTextColor(resources.getColor(R.color.pdd_res_0x7f0602c8));
                }
                this.f13913a.setBackgroundResource(R.drawable.pdd_res_0x7f0704c4);
                return;
            }
            if (resources != null) {
                this.f13913a.setTextColor(resources.getColor(R.color.pdd_res_0x7f0602c7));
            }
            this.f13913a.setBackgroundResource(R.drawable.pdd_res_0x7f0704bf);
        }

        public C0607b(View view, com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a aVar) {
            super(view);
            this.c = aVar;
            this.f13913a = (TextView) view.findViewById(R.id.pdd_res_0x7f0916ad);
            IconSVGView iconSVGView = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090969);
            this.b = iconSVGView;
            v.c(iconSVGView, com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#9C9C9C"), 0, ScreenUtil.dip2px(7.0f));
        }

        public static C0607b d(ViewGroup viewGroup, com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a aVar) {
            return new C0607b(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0122, viewGroup, false), aVar);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void f(TopAction topAction, View view) {
            NewEventTrackerUtils.with(view.getContext()).pageElSn(6476502).click().track();
            b.e(view.getContext(), topAction, this.c);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        TextView f13914a;
        IconView b;
        LinearLayout c;

        public void e(TopAction topAction) {
            l.O(this.f13914a, topAction.getText());
            if (topAction.isHighLightStatus()) {
                this.c.setBackgroundResource(R.drawable.pdd_res_0x7f0704c4);
            } else {
                this.c.setBackgroundResource(R.drawable.pdd_res_0x7f0704bf);
            }
            this.b.setText("\ue846", TextView.BufferType.NORMAL);
            this.b.setTextColor(-6513508);
        }

        public c(View view) {
            super(view);
            this.f13914a = (TextView) view.findViewById(R.id.pdd_res_0x7f0916ad);
            this.b = (IconView) view.findViewById(R.id.pdd_res_0x7f09098e);
            this.c = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090dd8);
        }

        public static c d(ViewGroup viewGroup) {
            return new c(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0813, viewGroup, false));
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        TextView f13912a;

        public a(View view) {
            super(view);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091a6d);
            this.f13912a = textView;
            l.O(textView, ImString.getString((int) R.string.app_chat_i_want));
        }

        public static a b(ViewGroup viewGroup) {
            return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0812, viewGroup, false));
        }
    }

    public static void e(final Context context, final TopAction topAction, final com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a aVar) {
        if (context == null) {
            return;
        }
        NewEventTrackerUtils.with(context).pageElSn(6695077).impr().track();
        AlertDialogHelper.showStandardDialog(context, true, "确认要删除这个常用问题吗", com.pushsdk.a.d, "删除此问题", "关闭此功能", new View.OnClickListener(aVar, topAction, context) { // from class: com.xunmeng.pinduoduo.deprecated.chat.adapter.d

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a f13916a;
            private final TopAction b;
            private final Context c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.j(this.f13916a, this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13916a = aVar;
                this.b = topAction;
                this.c = context;
            }
        }, new View.OnClickListener(aVar, topAction, context) { // from class: com.xunmeng.pinduoduo.deprecated.chat.adapter.e

            /* renamed from: a  reason: collision with root package name */
            private final com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a f13917a;
            private final TopAction b;
            private final Context c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                b.h(this.f13917a, this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13917a = aVar;
                this.b = topAction;
                this.c = context;
            }
        }, f.f13918a, new View.OnClickListener(context) { // from class: com.xunmeng.pinduoduo.deprecated.chat.adapter.g

            /* renamed from: a  reason: collision with root package name */
            private final Context f13919a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                NewEventTrackerUtils.with(this.f13919a).pageElSn(6695080).click().track();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13919a = context;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a aVar, final TopAction topAction, Context context, View view) {
        m.a(aVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(topAction) { // from class: com.xunmeng.pinduoduo.deprecated.chat.adapter.h

            /* renamed from: a  reason: collision with root package name */
            private final TopAction f13920a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a) obj).b(this.f13920a, 1);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13920a = topAction;
            }
        });
        NewEventTrackerUtils.with(context).pageElSn(6695078).click().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a aVar, final TopAction topAction, Context context, View view) {
        m.a(aVar, new com.xunmeng.pinduoduo.chat.api.foundation.c(topAction) { // from class: com.xunmeng.pinduoduo.deprecated.chat.adapter.i

            /* renamed from: a  reason: collision with root package name */
            private final TopAction f13921a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.b.a) obj).b(this.f13921a, 2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f13921a = topAction;
            }
        });
        NewEventTrackerUtils.with(context).pageElSn(6695079).click().track();
    }

    public void c(List<TopAction> list) {
        if (list != null && l.u(list) > 0) {
            this.n.clear();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                TopAction topAction = (TopAction) V.next();
                if (!l.R("dial_rtc", topAction.getClick_action().getName())) {
                    this.n.add(topAction);
                }
            }
            if (this.b) {
                l.C(this.n, 0, new TopAction());
            }
            notifyDataSetChanged();
        }
    }

    public void d(int i) {
        if (!this.o) {
            return;
        }
        int i2 = this.p;
        this.p = i;
        notifyItemChanged(i2);
        notifyItemChanged(this.p);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.n);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (this.b && i == 0) {
            return 918;
        }
        if (l.R("dial_rtc", ((TopAction) l.y(this.n, i)).getClick_action().getName())) {
            return 917;
        }
        return 916;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public void onBindHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        boolean z;
        if (viewHolder instanceof C0607b) {
            C0607b c0607b = (C0607b) viewHolder;
            List<TopAction> list = this.n;
            if (list != null && l.u(list) != 0) {
                final TopAction topAction = (TopAction) l.y(this.n, q(i));
                if (i == this.p) {
                    z = true;
                } else {
                    z = false;
                }
                c0607b.e(topAction, z);
                if (this.f13909a != null) {
                    c0607b.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.deprecated.chat.adapter.b.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            if (!aa.a()) {
                                b.this.f13909a.a(topAction, i);
                                b.this.d(-1);
                            }
                        }
                    });
                    c0607b.itemView.setOnLongClickListener(new View.OnLongClickListener(this, i) { // from class: com.xunmeng.pinduoduo.deprecated.chat.adapter.c

                        /* renamed from: a  reason: collision with root package name */
                        private final b f13915a;
                        private final int b;

                        @Override // android.view.View.OnLongClickListener
                        public boolean onLongClick(View view) {
                            return this.f13915a.l(this.b, view);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f13915a = this;
                            this.b = i;
                        }
                    });
                }
            }
        } else if (viewHolder instanceof c) {
            c cVar = (c) viewHolder;
            final TopAction topAction2 = (TopAction) l.y(this.n, q(i));
            cVar.e(topAction2);
            if (this.f13909a != null) {
                cVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.deprecated.chat.adapter.b.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (!aa.a()) {
                            b.this.f13909a.a(topAction2, i);
                        }
                    }
                });
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i == 916) {
            return C0607b.d(viewGroup, this.f13909a);
        }
        if (i == 917) {
            return c.d(viewGroup);
        }
        if (i == 918) {
            return a.b(viewGroup);
        }
        return null;
    }

    public b(Context context, boolean z) {
        this.o = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean l(int i, View view) {
        d(i);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(DialogInterface dialogInterface) {
    }

    private int q(int i) {
        return i;
    }
}
