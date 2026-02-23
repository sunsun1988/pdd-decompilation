package com.xunmeng.pinduoduo.chat.biz.selectFile;

import java.util.Comparator;

/* loaded from: classes3.dex */
public final /* synthetic */ class i implements Comparator {

    /* renamed from: a  reason: collision with root package name */
    static final Comparator f9698a = new i();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return FileModel.l((a) obj, (a) obj2);
    }

    private i() {
    }
}
