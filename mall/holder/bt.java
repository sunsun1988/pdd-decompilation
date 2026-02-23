package com.xunmeng.pinduoduo.mall.holder;

import android.net.Uri;
import android.support.v4.app.DialogFragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.dialog.BottomDialog;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class bt implements BottomDialog.a {
    private MallCommentInfoEntity.CommentEntity f;
    private View.OnClickListener g;
    private TextView h;
    private TextView i;
    private View j;

    private void k(DialogFragment dialogFragment) {
        PLog.logI("MallCommentBottomDialogViewHolder", "initSpecOperate() getReviewOperateStatus " + this.f.getReviewOperateStatus(), "0");
        int reviewOperateStatus = this.f.getReviewOperateStatus();
        if (reviewOperateStatus != 0) {
            if (reviewOperateStatus != 1 && reviewOperateStatus != 2) {
                if (reviewOperateStatus != 3) {
                    m();
                    return;
                } else {
                    o(dialogFragment);
                    return;
                }
            }
            n(dialogFragment);
            return;
        }
        l();
    }

    private void l() {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, ImString.getString((int) R.string.app_mall_comment_no_support_operate));
        this.h.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b("#9C9C9C"));
        this.h.setBackgroundColor(com.xunmeng.pinduoduo.mall.c.ac.b("#FFFFFF"));
    }

    private void m() {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.j, 8);
        this.h.setVisibility(8);
    }

    private void n(final DialogFragment dialogFragment) {
        int i;
        TextView textView = this.h;
        if (1 == this.f.getReviewOperateStatus()) {
            i = R.string.app_mall_comment_anonymous_set;
        } else {
            i = R.string.app_mall_comment_anonymous_cancel;
        }
        textView.setText(i);
        this.h.setOnClickListener(new View.OnClickListener(this, dialogFragment) { // from class: com.xunmeng.pinduoduo.mall.holder.bv

            /* renamed from: a  reason: collision with root package name */
            private final bt f17683a;
            private final DialogFragment b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17683a.d(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17683a = this;
                this.b = dialogFragment;
            }
        });
    }

    private void o(final DialogFragment dialogFragment) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.h, ImString.getString((int) R.string.app_mall_comment_report_title));
        this.h.setOnClickListener(new View.OnClickListener(this, dialogFragment) { // from class: com.xunmeng.pinduoduo.mall.holder.bw

            /* renamed from: a  reason: collision with root package name */
            private final bt f17684a;
            private final DialogFragment b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17684a.c(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17684a = this;
                this.b = dialogFragment;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(DialogFragment dialogFragment, View view) {
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        NewEventTrackerUtils.with(view.getContext()).pageElSn(5305741).click().track();
        RouterService.getInstance().go(view.getContext(), new Uri.Builder().appendPath("mall_quality_assurance.html").appendQueryParameter("review_id", com.xunmeng.pinduoduo.mall.c.a.b(this.f)).appendQueryParameter("_t_timestamp", "comm_comment_report").build().toString(), null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(DialogFragment dialogFragment, View view) {
        if (dialogFragment != null) {
            dialogFragment.dismiss();
        }
        View.OnClickListener onClickListener = this.g;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public bt(MallCommentInfoEntity.CommentEntity commentEntity) {
        this.f = commentEntity;
    }

    @Override // com.xunmeng.pinduoduo.dialog.BottomDialog.a
    public void a(View view, final DialogFragment dialogFragment) {
        this.i = (TextView) view.findViewById(R.id.pdd_res_0x7f09180a);
        MallCommentInfoEntity.CommentEntity commentEntity = this.f;
        if (commentEntity != null) {
            String time = commentEntity.getTime();
            if (this.i != null) {
                if (!TextUtils.isEmpty(time)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, ImString.getString(R.string.app_mall_comment_time, this.f.getTime()));
                    this.i.setVisibility(0);
                } else {
                    this.i.setVisibility(8);
                }
            }
        }
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f09159c);
        this.j = view.findViewById(R.id.pdd_res_0x7f0905ce);
        k(dialogFragment);
        view.findViewById(R.id.pdd_res_0x7f090382).setOnClickListener(new View.OnClickListener(dialogFragment) { // from class: com.xunmeng.pinduoduo.mall.holder.bu

            /* renamed from: a  reason: collision with root package name */
            private final DialogFragment f17682a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f17682a.dismiss();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17682a = dialogFragment;
            }
        });
        NewEventTrackerUtils.with(view.getContext()).pageElSn(5305741).impr().track();
    }

    public void b(View.OnClickListener onClickListener) {
        this.g = onClickListener;
    }
}
