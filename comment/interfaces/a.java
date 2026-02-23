package com.xunmeng.pinduoduo.comment.interfaces;

import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.comment_base.extension.CommentGoodsEntity;
import com.xunmeng.pinduoduo.upload_base.entity.UploadMessage;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface a {
    void B(ArrayList<String> arrayList, int i);

    void C(int i);

    void D(String str, int i);

    void E();

    void F();

    void G(UploadMessage uploadMessage);

    void H(UploadMessage uploadMessage);

    void K(String str);

    void L(String str, boolean z);

    void M(String str, CommentGoodsEntity.c cVar, int i);

    void N(List<JsonObject> list);

    void O();

    void P(boolean z);

    void Q(UploadMessage uploadMessage);

    void R(int i, List<UploadMessage> list);

    void U();
}
