package com.xunmeng.pinduoduo.notificationbox.g;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.notificationbox.entity.KeyWord;
import com.xunmeng.pinduoduo.notificationbox.entity.NotificationTemplate;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class an extends RecyclerView.Adapter {
    private List<NotificationTemplate> c = new ArrayList(8);
    private com.xunmeng.pinduoduo.notificationbox.f.a<Boolean> d;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        TextView f18483a;
        TextView b;
        TextView c;

        public a(View view) {
            super(view);
            this.f18483a = (TextView) view.findViewById(R.id.tv_title);
            this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091bbd);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f09181b);
        }

        public void d(NotificationTemplate notificationTemplate) {
            KeyWord title = notificationTemplate.getTitle();
            KeyWord first = notificationTemplate.getFirst();
            if (notificationTemplate.pushEntity != null) {
                this.itemView.setTag(notificationTemplate.pushEntity);
            }
            if (title != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f18483a, title.getValue());
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f18483a, null);
            }
            if (first != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, first.getValue() + "  " + ImString.getString((int) R.string.app_notification_box_go_check));
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, null);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, DateUtil.getDescriptionTimeFromTimestamp(notificationTemplate.timeStamp, com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()), new com.xunmeng.pinduoduo.notificationbox.utils.d()));
        }
    }

    public void a(List<NotificationTemplate> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            this.c.clear();
            this.c.addAll(list);
            notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(NotificationTemplate notificationTemplate, int i, RecyclerView.ViewHolder viewHolder, View view) {
        com.xunmeng.pinduoduo.notificationbox.f.a<Boolean> aVar = this.d;
        if (aVar != null) {
            aVar.a(true);
        }
        new ad(notificationTemplate.pushEntity, i + 1).onClick(viewHolder.itemView);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.c);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(final RecyclerView.ViewHolder viewHolder, final int i) {
        if (viewHolder instanceof a) {
            final NotificationTemplate notificationTemplate = (NotificationTemplate) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, i);
            ((a) viewHolder).d(notificationTemplate);
            viewHolder.itemView.setOnClickListener(new View.OnClickListener(this, notificationTemplate, i, viewHolder) { // from class: com.xunmeng.pinduoduo.notificationbox.g.ao

                /* renamed from: a  reason: collision with root package name */
                private final an f18484a;
                private final NotificationTemplate b;
                private final int c;
                private final RecyclerView.ViewHolder d;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f18484a.b(this.b, this.c, this.d, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18484a = this;
                    this.b = notificationTemplate;
                    this.c = i;
                    this.d = viewHolder;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public an(com.xunmeng.pinduoduo.notificationbox.f.a<Boolean> aVar) {
        this.d = aVar;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c039b, viewGroup, false));
    }
}
