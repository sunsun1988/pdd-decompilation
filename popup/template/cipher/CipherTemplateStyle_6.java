package com.xunmeng.pinduoduo.popup.template.cipher;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CipherTemplateStyle_6 extends a {
    private ImageView avatarView;
    private TextView cipherJumpButton;
    private TextView descTextView;
    private TextView nickNameView;

    @Override // com.xunmeng.pinduoduo.popup.template.cipher.a
    protected View createCipherView(FrameLayout frameLayout) {
        View inflate = LayoutInflater.from(this.hostActivity).inflate(R.layout.pdd_res_0x7f0c0416, (ViewGroup) frameLayout, false);
        this.avatarView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f09043e);
        this.nickNameView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09044a);
        this.descTextView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f090445);
        this.cipherJumpButton = (TextView) inflate.findViewById(R.id.pdd_res_0x7f090448);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.descTextView, this.cipherEntity.getTitle());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.nickNameView, this.cipherEntity.getNickName());
        if (!TextUtils.isEmpty(this.cipherEntity.getAfwButton())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.cipherJumpButton, this.cipherEntity.getAfwButton());
        }
        GlideUtils.with(this.avatarView.getContext()).isWebp(true).load(this.cipherEntity.getAvatar()).error(R.drawable.pdd_res_0x7f0704a5).build().into(this.avatarView);
        inflate.findViewById(R.id.pdd_res_0x7f09043f).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.popup.template.cipher.r

            /* renamed from: a  reason: collision with root package name */
            private final CipherTemplateStyle_6 f19497a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19497a.lambda$createCipherView$0$CipherTemplateStyle_6(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19497a = this;
            }
        });
        inflate.findViewById(R.id.pdd_res_0x7f090448).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.popup.template.cipher.s

            /* renamed from: a  reason: collision with root package name */
            private final CipherTemplateStyle_6 f19498a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19498a.lambda$createCipherView$1$CipherTemplateStyle_6(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19498a = this;
            }
        });
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$createCipherView$1$CipherTemplateStyle_6(View view) {
        if (!TextUtils.isEmpty(this.cipherEntity.getUrl())) {
            dismissAndForward(this.cipherEntity.getUrl());
        } else {
            dismiss(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.template.cipher.a
    protected View getReportButton() {
        return getCipherView().findViewById(R.id.pdd_res_0x7f09044b);
    }

    public CipherTemplateStyle_6(PopupEntity popupEntity) {
        super(popupEntity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$createCipherView$0$CipherTemplateStyle_6(View view) {
        dismiss();
    }
}
