package com.xunmeng.pinduoduo.settings;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.settings.entity.LogoutSuggestionData;
import com.xunmeng.pinduoduo.util.aa;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SettingLogoutGlobalDialogStyleZero extends com.xunmeng.pinduoduo.popup.template.app.a implements View.OnClickListener {
    private LogoutSuggestionData logoutSuggestionData;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onCreateView$0$SettingLogoutGlobalDialogStyleZero(View view) {
        complete(0, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onCreateView$1$SettingLogoutGlobalDialogStyleZero(View view) {
        complete(1, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onCreateView$2$SettingLogoutGlobalDialogStyleZero(View view) {
        complete(2, null);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == null || aa.a()) {
        }
    }

    public SettingLogoutGlobalDialogStyleZero(PopupEntity popupEntity) {
        super(popupEntity);
        this.logoutSuggestionData = (LogoutSuggestionData) JSONFormatUtils.fromJson(popupEntity.getData(), LogoutSuggestionData.class);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    protected View onCreateView(ViewGroup viewGroup) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c04f3, viewGroup, false);
        inflate.findViewById(R.id.pdd_res_0x7f090032).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.settings.j

            /* renamed from: a  reason: collision with root package name */
            private final SettingLogoutGlobalDialogStyleZero f20647a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f20647a.lambda$onCreateView$0$SettingLogoutGlobalDialogStyleZero(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20647a = this;
            }
        });
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate.findViewById(R.id.desc_text), this.logoutSuggestionData.getTitle());
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate.findViewById(R.id.pdd_res_0x7f0919f2), this.logoutSuggestionData.getRightChoice().b());
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) inflate.findViewById(R.id.pdd_res_0x7f091784), this.logoutSuggestionData.getLeftChoice().b());
        inflate.findViewById(R.id.pdd_res_0x7f0919f2).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.settings.k

            /* renamed from: a  reason: collision with root package name */
            private final SettingLogoutGlobalDialogStyleZero f20648a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f20648a.lambda$onCreateView$1$SettingLogoutGlobalDialogStyleZero(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20648a = this;
            }
        });
        inflate.findViewById(R.id.pdd_res_0x7f091784).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.settings.l

            /* renamed from: a  reason: collision with root package name */
            private final SettingLogoutGlobalDialogStyleZero f20649a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f20649a.lambda$onCreateView$2$SettingLogoutGlobalDialogStyleZero(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20649a = this;
            }
        });
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public Class<? extends com.xunmeng.pinduoduo.interfaces.n> getSupportDataEntityClazz() {
        return null;
    }
}
