package com.xunmeng.pinduoduo.timeline.panelview;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.gson.annotations.SerializedName;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.popup.highlayer.model.PopupDataModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.entity.UgcEntity;
import com.xunmeng.pinduoduo.timeline.entity.UgcEntranceTrackInfo;
import com.xunmeng.pinduoduo.timeline.entity.UgcSubEntity;
import com.xunmeng.pinduoduo.timeline.entity.UgcSubLayer;
import com.xunmeng.pinduoduo.timeline.panelview.TimelineSendMomentsHighLayerFragment;
import com.xunmeng.pinduoduo.timeline.panelview.sharegoods.GoodsShareCellView;
import com.xunmeng.pinduoduo.timeline.widget.AbstractHighLayerFadePopup;
import com.xunmeng.pinduoduo.util.x;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TimelineSendMomentsHighLayerFragment extends AbstractHighLayerFadePopup {
    private IconView A;
    private LinearLayout B;
    private TextView C;
    private int D;
    private final List<BasePanelCellView> E = new ArrayList();
    private List<UgcSubEntity> m;
    private UgcSubLayer n;
    private FlexibleConstraintLayout x;
    private TextView y;
    private LinearLayout z;

    private void G(SendMomentEntity sendMomentEntity) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075lf", "0");
        if (sendMomentEntity != null && sendMomentEntity.getUgcEntity() != null) {
            this.m = sendMomentEntity.getUgcEntity().getMorePlayWays();
            this.n = sendMomentEntity.getUgcEntity().getSubLayer();
            this.D = sendMomentEntity.getUgcSource();
            if (q()) {
                registerEvent("moments_ugc_publish_popup_dismiss");
                H();
                I();
                EventTrackSafetyUtils.with(getContext()).pageElSn(4710688).impr().track();
                J();
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075lg", "0");
    }

    private void H() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ln", "0");
        if (this.n == null) {
            this.n = new UgcSubLayer();
        }
        this.y.getPaint().setFakeBoldText(true);
        l.O(this.y, this.n.getTitle());
        if (!TextUtils.isEmpty(this.n.getSubTitle())) {
            this.B.setVisibility(0);
            l.O(this.C, this.n.getSubTitle());
            return;
        }
        this.B.setVisibility(8);
    }

    private void I() {
        BasePanelCellView goodsShareCellView;
        this.z.removeAllViews();
        if (this.m == null) {
            return;
        }
        this.E.clear();
        for (int i = 0; i < l.u(this.m); i++) {
            UgcSubEntity ugcSubEntity = (UgcSubEntity) l.y(this.m, i);
            if (ugcSubEntity != null) {
                if (ugcSubEntity.getType() != 47) {
                    goodsShareCellView = BasePanelCellView.w(getContext());
                } else {
                    goodsShareCellView = new GoodsShareCellView(getContext());
                }
                goodsShareCellView.setTag(ugcSubEntity);
                goodsShareCellView.setHighLayerPopup(this);
                this.z.addView(goodsShareCellView, goodsShareCellView.getPanelLayoutParams());
                goodsShareCellView.y(this, ugcSubEntity, this.D);
                goodsShareCellView.A();
                this.E.add(goodsShareCellView);
            }
        }
    }

    private void J() {
        UgcEntranceTrackInfo ugcEntranceTrackInfo;
        int pageElSn;
        List<UgcSubEntity> list = this.m;
        if (list != null && !list.isEmpty()) {
            for (int i = 0; i < l.u(this.m); i++) {
                UgcSubEntity ugcSubEntity = (UgcSubEntity) l.y(this.m, i);
                if (ugcSubEntity != null && ugcSubEntity.getType() != 47 && (ugcEntranceTrackInfo = ugcSubEntity.getUgcEntranceTrackInfo()) != null && (pageElSn = ugcEntranceTrackInfo.getPageElSn()) != 0) {
                    EventTrackSafetyUtils.with(getContext()).pageElSn(pageElSn).append(com.xunmeng.pinduoduo.timeline.b.f.b(ugcEntranceTrackInfo.getParams())).append("guide_text", !TextUtils.isEmpty(ugcSubEntity.getHint())).impr().track();
                }
            }
        }
    }

    private void K() {
        if (this.n != null) {
            EventTrackSafetyUtils.with(getContext()).pageElSn(7022834).click().track();
            RouterService.getInstance().builder(getContext(), this.n.getJumpUrl()).r();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(PopupDataModel popupDataModel) {
        final SendMomentEntity sendMomentEntity = (SendMomentEntity) JSONFormatUtils.fromJson(popupDataModel.data, SendMomentEntity.class);
        ThreadPool.getInstance().getMainHandler(ThreadBiz.PXQ).post("TimelineSendMomentsHighLayerFragment#handleGuideInfo", new Runnable(this, sendMomentEntity) { // from class: com.xunmeng.pinduoduo.timeline.panelview.f

            /* renamed from: a  reason: collision with root package name */
            private final TimelineSendMomentsHighLayerFragment f24383a;
            private final TimelineSendMomentsHighLayerFragment.SendMomentEntity b;

            @Override // java.lang.Runnable
            public void run() {
                this.f24383a.i(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24383a = this;
                this.b = sendMomentEntity;
            }
        });
    }

    private void F(View view) {
        this.x = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f091dc2);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f091b3f);
        this.z = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f9c);
        this.A = (IconView) view.findViewById(R.id.pdd_res_0x7f090bfc);
        this.B = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f57);
        this.C = (TextView) view.findViewById(R.id.pdd_res_0x7f091b40);
        this.A.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.panelview.b

            /* renamed from: a  reason: collision with root package name */
            private final TimelineSendMomentsHighLayerFragment f24379a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24379a.l(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24379a = this;
            }
        });
        this.B.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.panelview.c

            /* renamed from: a  reason: collision with root package name */
            private final TimelineSendMomentsHighLayerFragment f24380a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24380a.k(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24380a = this;
            }
        });
        view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.panelview.d

            /* renamed from: a  reason: collision with root package name */
            private final TimelineSendMomentsHighLayerFragment f24381a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f24381a.j(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24381a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(SendMomentEntity sendMomentEntity) {
        if (x.a(getContext())) {
            G(sendMomentEntity);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c06ae, viewGroup, false);
        F(inflate);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        super.onReceive(message0);
        String str = message0.name;
        PLog.logI("TimelineSendMomentsHighLayerFragment", "onReceive " + str, "0");
        if (!TextUtils.isEmpty(str) && l.R(str, "moments_ugc_publish_popup_dismiss")) {
            s();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        final PopupDataModel d = this.d.d();
        ThreadPool.getInstance().computeTask(ThreadBiz.PXQ, "TimelineSendMomentsHighLayerFragment#onViewCreated", new Runnable(this, d) { // from class: com.xunmeng.pinduoduo.timeline.panelview.e

            /* renamed from: a  reason: collision with root package name */
            private final TimelineSendMomentsHighLayerFragment f24382a;
            private final PopupDataModel b;

            @Override // java.lang.Runnable
            public void run() {
                this.f24382a.h(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24382a = this;
                this.b = d;
            }
        });
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class SendMomentEntity {
        @SerializedName("ugc_entity")
        private UgcEntity ugcEntity;
        @SerializedName("ugc_source")
        private int ugcSource;

        public void setUgcEntity(UgcEntity ugcEntity) {
            this.ugcEntity = ugcEntity;
        }

        public void setUgcSource(int i) {
            this.ugcSource = i;
        }

        public UgcEntity getUgcEntity() {
            return this.ugcEntity;
        }

        public int getUgcSource() {
            return this.ugcSource;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view) {
        r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        K();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(View view) {
        r();
    }

    @Override // com.xunmeng.pinduoduo.timeline.widget.AbstractHighLayerFadePopup
    protected View f() {
        return this.x;
    }

    @Override // com.xunmeng.pinduoduo.timeline.widget.AbstractHighLayerFadePopup
    protected View g() {
        return this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }
}
