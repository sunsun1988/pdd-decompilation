package com.xunmeng.pinduoduo.favbase;

import com.aimi.android.common.interfaces.TagFactory;
import com.xunmeng.android_ui.dialog.IDialog;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.favbase.model.FavViewModel;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface ao extends TagFactory, com.xunmeng.pinduoduo.favbase.c.a {
    void S(boolean z);

    void T(com.xunmeng.pinduoduo.favbase.entity.l lVar);

    void dismissErrorStateView();

    void l(String str);

    void m(com.xunmeng.pinduoduo.favbase.entity.r rVar);

    void n(int i, IDialog.OnClickListener onClickListener);

    void o();

    void p();

    void q(int i);

    FavListModel r();

    FavViewModel s();

    void showErrorStateView(int i);

    boolean t();

    void u();

    int v();

    String y();
}
