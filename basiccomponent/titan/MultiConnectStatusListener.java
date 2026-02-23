package com.xunmeng.pinduoduo.basiccomponent.titan;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface MultiConnectStatusListener extends IInterface {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static abstract class Stub extends Binder implements MultiConnectStatusListener {
        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i != 1) {
                if (i != 1598968902) {
                    return super.onTransact(i, parcel, parcel2, i2);
                }
                parcel2.writeString("com.xunmeng.pinduoduo.basiccomponent.titan.MultiConnectStatusListener");
                return true;
            }
            parcel.enforceInterface("com.xunmeng.pinduoduo.basiccomponent.titan.MultiConnectStatusListener");
            onConnectionChange(parcel.readInt(), parcel.readInt(), parcel.readString());
            parcel2.writeNoException();
            return true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: Pdd */
        /* loaded from: classes3.dex */
        public static class Proxy implements MultiConnectStatusListener {
            public static MultiConnectStatusListener sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // com.xunmeng.pinduoduo.basiccomponent.titan.MultiConnectStatusListener
            public void onConnectionChange(int i, int i2, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.xunmeng.pinduoduo.basiccomponent.titan.MultiConnectStatusListener");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    if (!this.mRemote.transact(1, obtain, obtain2, 0) && Stub.getDefaultImpl() != null) {
                        Stub.getDefaultImpl().onConnectionChange(i, i2, str);
                    } else {
                        obtain2.readException();
                    }
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return "com.xunmeng.pinduoduo.basiccomponent.titan.MultiConnectStatusListener";
            }
        }

        public static MultiConnectStatusListener asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.xunmeng.pinduoduo.basiccomponent.titan.MultiConnectStatusListener");
            if (queryLocalInterface != null && (queryLocalInterface instanceof MultiConnectStatusListener)) {
                return (MultiConnectStatusListener) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static boolean setDefaultImpl(MultiConnectStatusListener multiConnectStatusListener) {
            if (Proxy.sDefaultImpl == null) {
                if (multiConnectStatusListener != null) {
                    Proxy.sDefaultImpl = multiConnectStatusListener;
                    return true;
                }
                return false;
            }
            throw new IllegalStateException("setDefaultImpl() called twice");
        }

        public Stub() {
            attachInterface(this, "com.xunmeng.pinduoduo.basiccomponent.titan.MultiConnectStatusListener");
        }

        public static MultiConnectStatusListener getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }

    void onConnectionChange(int i, int i2, String str) throws RemoteException;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class Default implements MultiConnectStatusListener {
        @Override // com.xunmeng.pinduoduo.basiccomponent.titan.MultiConnectStatusListener
        public void onConnectionChange(int i, int i2, String str) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }
}
