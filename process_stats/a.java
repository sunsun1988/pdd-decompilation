package com.xunmeng.pinduoduo.process_stats;

import android.os.Binder;
import android.os.Debug;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public interface a extends IInterface {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.process_stats.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static abstract class AbstractBinderC0795a extends Binder implements a {
        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i != 2) {
                    if (i != 1598968902) {
                        return super.onTransact(i, parcel, parcel2, i2);
                    }
                    parcel2.writeString("com.xunmeng.pinduoduo.process_stats.IConMainInterface");
                    return true;
                }
                parcel.enforceInterface("com.xunmeng.pinduoduo.process_stats.IConMainInterface");
                Debug.MemoryInfo b = b();
                parcel2.writeNoException();
                if (b != null) {
                    parcel2.writeInt(1);
                    b.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            }
            parcel.enforceInterface("com.xunmeng.pinduoduo.process_stats.IConMainInterface");
            String a2 = a(parcel.readInt());
            parcel2.writeNoException();
            parcel2.writeString(a2);
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.process_stats.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static class C0796a implements a {
            public static a c;
            private IBinder d;

            C0796a(IBinder iBinder) {
                this.d = iBinder;
            }

            @Override // com.xunmeng.pinduoduo.process_stats.a
            public String a(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xunmeng.pinduoduo.process_stats.IConMainInterface");
                    obtain.writeInt(i);
                    if (!this.d.transact(1, obtain, obtain2, 0) && AbstractBinderC0795a.d() != null) {
                        return AbstractBinderC0795a.d().a(i);
                    }
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // com.xunmeng.pinduoduo.process_stats.a
            public Debug.MemoryInfo b() throws RemoteException {
                Debug.MemoryInfo memoryInfo;
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xunmeng.pinduoduo.process_stats.IConMainInterface");
                    if (!this.d.transact(2, obtain, obtain2, 0) && AbstractBinderC0795a.d() != null) {
                        return AbstractBinderC0795a.d().b();
                    }
                    obtain2.readException();
                    if (obtain2.readInt() != 0) {
                        memoryInfo = (Debug.MemoryInfo) Debug.MemoryInfo.CREATOR.createFromParcel(obtain2);
                    } else {
                        memoryInfo = null;
                    }
                    return memoryInfo;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.d;
            }
        }

        public static a c(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.xunmeng.pinduoduo.process_stats.IConMainInterface");
            if (queryLocalInterface != null && (queryLocalInterface instanceof a)) {
                return (a) queryLocalInterface;
            }
            return new C0796a(iBinder);
        }

        public AbstractBinderC0795a() {
            attachInterface(this, "com.xunmeng.pinduoduo.process_stats.IConMainInterface");
        }

        public static a d() {
            return C0796a.c;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    String a(int i) throws RemoteException;

    Debug.MemoryInfo b() throws RemoteException;
}
