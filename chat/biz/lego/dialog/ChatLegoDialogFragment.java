package com.xunmeng.pinduoduo.chat.biz.lego.dialog;

import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentManager;
import android.support.v7.app.AppCompatDialogFragment;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.BaseProps;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.Event;
import com.xunmeng.pinduoduo.chat.foundation.baseComponent.component.IComponent;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class ChatLegoDialogFragment extends AppCompatDialogFragment {
    private ChatLegoDialogComponent h;
    private com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a i;
    private boolean g = false;

    /* renamed from: a  reason: collision with root package name */
    public BaseProps f9312a = new BaseProps();

    public void b(FragmentManager fragmentManager, String str) {
        if (fragmentManager != null && !fragmentManager.isStateSaved()) {
            show(fragmentManager, str);
        }
    }

    public void c() {
        if (this.g) {
            return;
        }
        this.g = true;
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean f(Event event) {
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("common_dialog_close_click", event.name)) {
            c();
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean e(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1 && i == 4) {
            if (!j().dispatchEvent(Event.obtain("popup_container_back_press", null))) {
                c();
            }
            return true;
        }
        return false;
    }

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.pdd_res_0x7f110223);
    }

    @Override // android.support.v7.app.AppCompatDialogFragment, android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog onCreateDialog = super.onCreateDialog(bundle);
        onCreateDialog.getWindow().setSoftInputMode(16);
        return onCreateDialog;
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (getContext() == null) {
            return null;
        }
        this.f9312a.parseBundle(getArguments());
        com.xunmeng.pinduoduo.aop_defensor.l.I(this.f9312a.getMap(), "fragment", this);
        ChatLegoDialogComponent chatLegoDialogComponent = new ChatLegoDialogComponent();
        chatLegoDialogComponent.clickActionContext = this.i;
        this.h = chatLegoDialogComponent;
        chatLegoDialogComponent.onComponentCreate(getContext(), viewGroup, this.f9312a);
        this.h.addComponentEventListener(new com.xunmeng.pinduoduo.chat.foundation.baseComponent.e(this) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.dialog.b

            /* renamed from: a  reason: collision with root package name */
            private final ChatLegoDialogFragment f9338a;

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.e
            public boolean handleEvent(Event event) {
                return this.f9338a.f(event);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9338a = this;
            }
        });
        return this.h.getUIView();
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (getDialog() != null) {
            if (Build.VERSION.SDK_INT >= 21) {
                getDialog().getWindow().addFlags(Integer.MIN_VALUE);
                getDialog().getWindow().clearFlags(67108864);
                getDialog().getWindow().setStatusBarColor(16777215);
            }
            getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(com.xunmeng.pinduoduo.chat.foundation.utils.j.a("#cd000000")));
        }
        View view = getView();
        if (view != null) {
            view.setFocusableInTouchMode(true);
            view.requestFocus();
            view.setOnKeyListener(new View.OnKeyListener(this) { // from class: com.xunmeng.pinduoduo.chat.biz.lego.dialog.c

                /* renamed from: a  reason: collision with root package name */
                private final ChatLegoDialogFragment f9345a;

                @Override // android.view.View.OnKeyListener
                public boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    return this.f9345a.e(view2, i, keyEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9345a = this;
                }
            });
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        getLifecycle().a(j());
    }

    public void d(com.xunmeng.pinduoduo.chat.chatBiz.chatDetail.clickAction.a.a aVar) {
        this.i = aVar;
    }

    private IComponent j() {
        return this.h;
    }
}
