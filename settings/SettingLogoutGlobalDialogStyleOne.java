package com.xunmeng.pinduoduo.settings;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.settings.entity.LogoutSuggestionData;
import com.xunmeng.pinduoduo.util.aa;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SettingLogoutGlobalDialogStyleOne extends com.xunmeng.pinduoduo.popup.template.app.a implements View.OnClickListener {
    private LogoutSuggestionData logoutSuggestionData;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onCreateView$0$SettingLogoutGlobalDialogStyleOne(View view) {
        complete(0, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onCreateView$1$SettingLogoutGlobalDialogStyleOne(View view) {
        complete(1, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onCreateView$2$SettingLogoutGlobalDialogStyleOne(View view) {
        complete(2, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == null || aa.a()) {
        }
    }

    public SettingLogoutGlobalDialogStyleOne(PopupEntity popupEntity) {
        super(popupEntity);
        this.logoutSuggestionData = (LogoutSuggestionData) JSONFormatUtils.fromJson(popupEntity.getData(), LogoutSuggestionData.class);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    protected View onCreateView(ViewGroup viewGroup) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c04f2, viewGroup, false);
        inflate.findViewById(R.id.pdd_res_0x7f090032).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.settings.g

            /* renamed from: a  reason: collision with root package name */
            private final SettingLogoutGlobalDialogStyleOne f20643a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f20643a.lambda$onCreateView$0$SettingLogoutGlobalDialogStyleOne(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20643a = this;
            }
        });
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate.findViewById(R.id.tv_title), this.logoutSuggestionData.getTitle());
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate.findViewById(R.id.pdd_res_0x7f091bc8), this.logoutSuggestionData.getContent());
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate.findViewById(R.id.pdd_res_0x7f0919f2), this.logoutSuggestionData.getLeftChoice().b());
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate.findViewById(R.id.pdd_res_0x7f091786), this.logoutSuggestionData.getRightChoice().b());
        GlideUtils.with(viewGroup.getContext()).load(com.xunmeng.pinduoduo.settings.b.b.f20636a).into((ImageView) inflate.findViewById(R.id.pdd_res_0x7f0909f5));
        com.xunmeng.pinduoduo.aop_defensor.l.T(inflate.findViewById(R.id.pdd_res_0x7f09030e), 0);
        inflate.findViewById(R.id.pdd_res_0x7f0919f2).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.settings.h

            /* renamed from: a  reason: collision with root package name */
            private final SettingLogoutGlobalDialogStyleOne f20644a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f20644a.lambda$onCreateView$1$SettingLogoutGlobalDialogStyleOne(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20644a = this;
            }
        });
        inflate.findViewById(R.id.pdd_res_0x7f091786).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.settings.i

            /* renamed from: a  reason: collision with root package name */
            private final SettingLogoutGlobalDialogStyleOne f20645a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f20645a.lambda$onCreateView$2$SettingLogoutGlobalDialogStyleOne(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20645a = this;
            }
        });
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public Class<? extends com.xunmeng.pinduoduo.interfaces.n> getSupportDataEntityClazz() {
        return null;
    }
}
