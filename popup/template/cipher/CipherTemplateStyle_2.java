package com.xunmeng.pinduoduo.popup.template.cipher;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Priority;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class CipherTemplateStyle_2 extends a {
    private ImageView avatarView;
    private View cipherFromInfo;
    private TextView cipherJumpButton;
    private ImageView descImageView;
    private TextView descTextView;
    private TextView nickNameView;

    @Override // com.xunmeng.pinduoduo.popup.template.cipher.a
    protected View createCipherView(FrameLayout frameLayout) {
        View inflate = LayoutInflater.from(this.hostActivity).inflate(R.layout.pdd_res_0x7f0c0414, (ViewGroup) frameLayout, false);
        this.cipherFromInfo = inflate.findViewById(R.id.pdd_res_0x7f090446);
        this.avatarView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f09043e);
        this.nickNameView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f09044a);
        this.cipherJumpButton = (TextView) inflate.findViewById(R.id.pdd_res_0x7f090448);
        if (!TextUtils.isEmpty(this.cipherEntity.getAfwButton())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.cipherJumpButton, this.cipherEntity.getAfwButton());
        }
        this.descTextView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f090445);
        this.descImageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090444);
        TextView textView = this.descTextView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, "“" + this.cipherEntity.getTitle() + "”");
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.nickNameView, this.cipherEntity.getNickName());
        GlideUtils.with(this.hostActivity).isWebp(true).load(this.cipherEntity.getAvatar()).error(R.drawable.pdd_res_0x7f0704a5).build().into(this.avatarView);
        GlideUtils.with(this.hostActivity).load(this.cipherEntity.getPicUrl()).isWebp(true).priority(Priority.IMMEDIATE).into(this.descImageView);
        inflate.findViewById(R.id.pdd_res_0x7f09043f).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.popup.template.cipher.j

            /* renamed from: a  reason: collision with root package name */
            private final CipherTemplateStyle_2 f19489a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19489a.lambda$createCipherView$0$CipherTemplateStyle_2(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19489a = this;
            }
        });
        inflate.findViewById(R.id.pdd_res_0x7f090448).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.popup.template.cipher.k

            /* renamed from: a  reason: collision with root package name */
            private final CipherTemplateStyle_2 f19490a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f19490a.lambda$createCipherView$1$CipherTemplateStyle_2(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19490a = this;
            }
        });
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$createCipherView$1$CipherTemplateStyle_2(View view) {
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

    public CipherTemplateStyle_2(PopupEntity popupEntity) {
        super(popupEntity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$createCipherView$0$CipherTemplateStyle_2(View view) {
        dismiss();
    }
}
