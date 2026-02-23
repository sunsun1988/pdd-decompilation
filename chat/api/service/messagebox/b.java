package com.xunmeng.pinduoduo.chat.api.service.messagebox;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.push.PushEntity;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private a d;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    interface a {
        String a();

        String b();

        String c();
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.api.service.messagebox.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    static class C0511b implements a {
        private PushEntity d;
        private PushEntity.BoxEntity e;

        @Override // com.xunmeng.pinduoduo.chat.api.service.messagebox.b.a
        public String a() {
            PushEntity.BoxEntity boxEntity = this.e;
            if (boxEntity != null && !TextUtils.isEmpty(boxEntity.title)) {
                return this.e.title;
            }
            return this.d.getTitle();
        }

        @Override // com.xunmeng.pinduoduo.chat.api.service.messagebox.b.a
        public String b() {
            PushEntity.BoxEntity boxEntity = this.e;
            if (boxEntity != null && !TextUtils.isEmpty(boxEntity.content)) {
                return this.e.content;
            }
            return this.d.getContent();
        }

        @Override // com.xunmeng.pinduoduo.chat.api.service.messagebox.b.a
        public String c() {
            PushEntity.BoxEntity boxEntity = this.e;
            if (boxEntity != null && !TextUtils.isEmpty(boxEntity.attach_image)) {
                return this.e.attach_image;
            }
            return this.d.getAttach_image();
        }

        public C0511b(PushEntity pushEntity) {
            this.d = pushEntity;
            this.e = pushEntity.getBox();
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    static class c implements a {
        private PushEntity d;
        private PushEntity.GlobalEntity e;

        @Override // com.xunmeng.pinduoduo.chat.api.service.messagebox.b.a
        public String a() {
            PushEntity.GlobalEntity globalEntity = this.e;
            if (globalEntity != null && !TextUtils.isEmpty(globalEntity.title)) {
                return this.e.title;
            }
            return this.d.getTitle();
        }

        @Override // com.xunmeng.pinduoduo.chat.api.service.messagebox.b.a
        public String b() {
            PushEntity.GlobalEntity globalEntity = this.e;
            if (globalEntity != null && !TextUtils.isEmpty(globalEntity.content)) {
                return this.e.content;
            }
            return this.d.getContent();
        }

        @Override // com.xunmeng.pinduoduo.chat.api.service.messagebox.b.a
        public String c() {
            PushEntity.GlobalEntity globalEntity = this.e;
            if (globalEntity != null && !TextUtils.isEmpty(globalEntity.attach_image)) {
                return this.e.attach_image;
            }
            return this.d.getAttach_image();
        }

        public c(PushEntity pushEntity) {
            this.d = pushEntity;
            this.e = pushEntity.getGlobal();
        }
    }

    public String a() {
        return this.d.a();
    }

    public String b() {
        return this.d.b();
    }

    public String c() {
        return this.d.c();
    }

    public b(PushEntity pushEntity, int i) {
        if (i == 2) {
            this.d = new C0511b(pushEntity);
        } else {
            this.d = new c(pushEntity);
        }
    }
}
