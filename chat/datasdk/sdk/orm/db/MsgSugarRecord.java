package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db;

import android.text.TextUtils;
import com.orm.dsl.Ignore;
import java.util.Collection;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class MsgSugarRecord {
    private Long id = null;
    @Ignore
    private String mIdentifier;

    public boolean delete() {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.a.b(this.mIdentifier).k(getId(), this);
    }

    public <T> int deleteAll(Class<T> cls, String str, String... strArr) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.a.b(this.mIdentifier).a(cls, str, strArr);
    }

    public <T> int deleteInTx(Collection<T> collection) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.a.b(this.mIdentifier).d(collection);
    }

    public <T> List<T> find(Class<T> cls, String str, String... strArr) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.a.b(this.mIdentifier).f(cls, str, strArr, null, null, null);
    }

    public <T> List<T> find(Class<T> cls, String str, String[] strArr, String str2, String str3, String str4) {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.a.b(this.mIdentifier).f(cls, str, strArr, str2, str3, str4);
    }

    public <T> T findById(Class<T> cls, Long l) {
        return (T) com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.a.b(this.mIdentifier).e(cls, l);
    }

    public long save() {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.a.b(this.mIdentifier).m(this);
    }

    public <T> void saveInTx(Collection<T> collection) {
        com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.a.b(this.mIdentifier).b(collection);
    }

    public long update() {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.a.b(this.mIdentifier).n(this);
    }

    public long updateById() {
        return com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.a.b(this.mIdentifier).o(getId(), this);
    }

    public <T> void updateInTx(Collection<T> collection) {
        com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.a.b(this.mIdentifier).c(collection);
    }

    public MsgSugarRecord setIdentifier(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.mIdentifier = str;
        return this;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public Long getId() {
        return this.id;
    }
}
