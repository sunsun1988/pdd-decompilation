package com.xunmeng.pinduoduo.mall.holder;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.mall.widget.MallTagCloudLayout;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class cl extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public MallTagCloudLayout f17706a;
    public TextView b;
    public final com.xunmeng.pinduoduo.mall.b.as c;
    public com.xunmeng.pinduoduo.mall.a.a d;
    public boolean e;
    private ICommentTrack j;

    public void f() {
        this.f17706a.setItemClickListener(new TagCloudLayout.TagItemClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.cm

            /* renamed from: a  reason: collision with root package name */
            private final cl f17708a;

            @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout.TagItemClickListener
            public void onItemClick(int i) {
                this.f17708a.i(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17708a = this;
            }
        });
        if (this.f17706a.getLineCount() >= 3) {
            this.b.setVisibility(0);
        }
        com.xunmeng.pinduoduo.mall.bg.a().c("MallCommentLabelsHolder#onBind", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.holder.cn

            /* renamed from: a  reason: collision with root package name */
            private final cl f17709a;

            @Override // java.lang.Runnable
            public void run() {
                this.f17709a.h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17709a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        String extraParams;
        if (this.f17706a.getLayoutChildCount() == this.f17706a.getChildCount() && this.f17706a.getLineCount() < 3) {
            this.b.setVisibility(8);
            this.f17706a.setPadding(ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f), ScreenUtil.dip2px(12.0f));
            return;
        }
        EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(1204071).impr().track();
        int layoutChildCount = this.f17706a.getLayoutChildCount();
        for (int i = 0; i < layoutChildCount; i++) {
            MallCommentInfoEntity.LabelsEntity labelsEntity = (MallCommentInfoEntity.LabelsEntity) this.c.getItem(i);
            if (labelsEntity != null) {
                EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(1204070);
                ICommentTrack iCommentTrack = this.j;
                if (iCommentTrack == null) {
                    extraParams = com.pushsdk.a.d;
                } else {
                    extraParams = iCommentTrack.getExtraParams();
                }
                pageElSn.append("exps", extraParams).append("tag_id", labelsEntity.getId()).impr().track();
            }
        }
        if (this.f17706a.b()) {
            this.e = false;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.b, "\ue61a");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(int i) {
        String extraParams;
        MallCommentInfoEntity.LabelsEntity c = this.c.c(i);
        if (c != null) {
            EventTrackSafetyUtils.Builder pageElSn = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(1204070);
            ICommentTrack iCommentTrack = this.j;
            if (iCommentTrack == null) {
                extraParams = com.pushsdk.a.d;
            } else {
                extraParams = iCommentTrack.getExtraParams();
            }
            pageElSn.append("exps", extraParams).append("tag_id", c.getId()).click().track();
            com.xunmeng.pinduoduo.mall.a.a aVar = this.d;
            if (aVar != null) {
                aVar.a(c);
            }
        }
    }

    private cl(final View view, List<MallCommentInfoEntity.LabelsEntity> list, String str, com.xunmeng.pinduoduo.mall.a.a aVar, ICommentTrack iCommentTrack) {
        super(view);
        this.e = true;
        this.d = aVar;
        this.j = iCommentTrack;
        this.f17706a = (MallTagCloudLayout) view.findViewById(R.id.pdd_res_0x7f09162e);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f0908df);
        com.xunmeng.pinduoduo.mall.b.as asVar = new com.xunmeng.pinduoduo.mall.b.as(view.getContext());
        this.c = asVar;
        asVar.b(list);
        asVar.e(str);
        this.f17706a.setAdapter(asVar);
        this.f17706a.setCurrentPos(asVar.d());
        this.b.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.mall.holder.cl.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EventTrackSafetyUtils.with(view.getContext()).pageElSn(1204071).click().track();
                cl.this.f17706a.a();
                cl clVar = cl.this;
                clVar.e = !clVar.e;
                if (cl.this.e) {
                    cl.this.f17706a.setMaxLines(2);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(cl.this.b, "\ue616");
                } else {
                    cl.this.f17706a.setMaxLines(Integer.MAX_VALUE);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(cl.this.b, "\ue61a");
                }
                cl.this.c.notifyDataSetChanged();
                if (cl.this.d != null) {
                    cl.this.d.c();
                }
            }
        });
    }

    public static cl g(ViewGroup viewGroup, List<MallCommentInfoEntity.LabelsEntity> list, String str, com.xunmeng.pinduoduo.mall.a.a aVar, ICommentTrack iCommentTrack) {
        return new cl(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c02eb, viewGroup, false), list, str, aVar, iCommentTrack);
    }
}
