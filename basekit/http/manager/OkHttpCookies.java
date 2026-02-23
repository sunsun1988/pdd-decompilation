package com.xunmeng.pinduoduo.basekit.http.manager;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import okhttp3.m;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class OkHttpCookies implements Serializable {
    private static final long serialVersionUID = 7015419691852439949L;
    private transient m clientCookies;
    private final transient m cookies;

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeObject(this.cookies.a());
        objectOutputStream.writeObject(this.cookies.b());
        objectOutputStream.writeLong(this.cookies.d());
        objectOutputStream.writeObject(this.cookies.f());
        objectOutputStream.writeObject(this.cookies.g());
        objectOutputStream.writeBoolean(this.cookies.i());
        objectOutputStream.writeBoolean(this.cookies.h());
        objectOutputStream.writeBoolean(this.cookies.e());
        objectOutputStream.writeBoolean(this.cookies.c());
    }

    public m getCookies() {
        m mVar = this.cookies;
        m mVar2 = this.clientCookies;
        if (mVar2 != null) {
            return mVar2;
        }
        return mVar;
    }

    public OkHttpCookies(m mVar) {
        this.cookies = mVar;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        m.a m;
        long readLong = objectInputStream.readLong();
        String str = (String) objectInputStream.readObject();
        String str2 = (String) objectInputStream.readObject();
        boolean readBoolean = objectInputStream.readBoolean();
        boolean readBoolean2 = objectInputStream.readBoolean();
        boolean readBoolean3 = objectInputStream.readBoolean();
        objectInputStream.readBoolean();
        m.a l = new m.a().j((String) objectInputStream.readObject()).k((String) objectInputStream.readObject()).l(readLong);
        if (readBoolean3) {
            m = l.n(str);
        } else {
            m = l.m(str);
        }
        m.a o = m.o(str2);
        if (readBoolean) {
            o = o.p();
        }
        if (readBoolean2) {
            o = o.q();
        }
        this.clientCookies = o.r();
    }
}
