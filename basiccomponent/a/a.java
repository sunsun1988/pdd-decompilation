package com.xunmeng.pinduoduo.basiccomponent.a;

import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.f;
import com.google.protobuf.h;
import com.google.protobuf.l;
import com.google.protobuf.q;
import com.google.protobuf.u;
import com.xunmeng.pinduoduo.basiccomponent.a.c;
import java.io.IOException;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public final class a {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0494a extends GeneratedMessageLite<C0494a, C0496a> implements com.xunmeng.pinduoduo.basiccomponent.a.b {
        public static final C0494a H;
        private static volatile u<C0494a> T;
        private MapFieldLite<String, String> Q = MapFieldLite.emptyMapField();
        private MapFieldLite<String, Float> R = MapFieldLite.emptyMapField();
        private MapFieldLite<String, String> S = MapFieldLite.emptyMapField();
        private l.e<c.a> P = z();

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0496a extends GeneratedMessageLite.a<C0494a, C0496a> implements com.xunmeng.pinduoduo.basiccomponent.a.b {
            private C0496a() {
                super(C0494a.H);
            }

            public int z() {
                return ((C0494a) this.m).K();
            }

            public C0496a A(c.a aVar) {
                p();
                ((C0494a) this.m).L(aVar);
                return this;
            }

            public C0496a B(Map<String, String> map) {
                p();
                ((C0494a) this.m).M().putAll(map);
                return this;
            }

            public C0496a C(String str, String str2) {
                str.getClass();
                str2.getClass();
                p();
                com.xunmeng.pinduoduo.aop_defensor.l.I(((C0494a) this.m).N(), str, str2);
                return this;
            }

            public C0496a D(Map<String, String> map) {
                p();
                ((C0494a) this.m).N().putAll(map);
                return this;
            }

            /* synthetic */ C0496a(AnonymousClass1 anonymousClass1) {
                this();
            }
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a$a$b */
        /* loaded from: classes3.dex */
        private static final class b {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, String> f8811a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.STRING, com.pushsdk.a.d);
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a$a$c */
        /* loaded from: classes3.dex */
        private static final class c {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, Float> f8812a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.FLOAT, Float.valueOf(0.0f));
        }

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a$a$d */
        /* loaded from: classes3.dex */
        private static final class d {

            /* renamed from: a  reason: collision with root package name */
            static final q<String, String> f8813a = q.a(WireFormat.FieldType.STRING, com.pushsdk.a.d, WireFormat.FieldType.STRING, com.pushsdk.a.d);
        }

        @Override // com.google.protobuf.r
        public void I(CodedOutputStream codedOutputStream) throws IOException {
            for (int i = 0; i < this.P.size(); i++) {
                codedOutputStream.r(1, this.P.get(i));
            }
            for (Map.Entry<String, String> entry : V().entrySet()) {
                d.f8813a.e(codedOutputStream, 2, entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, Float> entry2 : X().entrySet()) {
                c.f8812a.e(codedOutputStream, 3, entry2.getKey(), entry2.getValue());
            }
            for (Map.Entry<String, String> entry3 : Y().entrySet()) {
                b.f8811a.e(codedOutputStream, 4, entry3.getKey(), entry3.getValue());
            }
        }

        static {
            C0494a c0494a = new C0494a();
            H = c0494a;
            c0494a.m();
        }

        public static C0496a O() {
            return H.E();
        }

        private void U() {
            if (!this.P.a()) {
                this.P = GeneratedMessageLite.A(this.P);
            }
        }

        private MapFieldLite<String, String> W() {
            if (!this.Q.isMutable()) {
                this.Q = this.Q.mutableCopy();
            }
            return this.Q;
        }

        private MapFieldLite<String, String> Z() {
            if (!this.S.isMutable()) {
                this.S = this.S.mutableCopy();
            }
            return this.S;
        }

        @Override // com.google.protobuf.r
        public int J() {
            int i = this.g;
            if (i != -1) {
                return i;
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.P.size(); i3++) {
                i2 += CodedOutputStream.T(1, this.P.get(i3));
            }
            for (Map.Entry<String, String> entry : V().entrySet()) {
                i2 += d.f8813a.f(2, entry.getKey(), entry.getValue());
            }
            for (Map.Entry<String, Float> entry2 : X().entrySet()) {
                i2 += c.f8812a.f(3, entry2.getKey(), entry2.getValue());
            }
            for (Map.Entry<String, String> entry3 : Y().entrySet()) {
                i2 += b.f8811a.f(4, entry3.getKey(), entry3.getValue());
            }
            this.g = i2;
            return i2;
        }

        public int K() {
            return this.P.size();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // com.google.protobuf.GeneratedMessageLite
        protected final Object p(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
            switch (com.xunmeng.pinduoduo.aop_defensor.l.b(AnonymousClass1.f8805a, methodToInvoke.ordinal())) {
                case 1:
                    return new C0494a();
                case 2:
                    return H;
                case 3:
                    this.P.b();
                    this.Q.makeImmutable();
                    this.R.makeImmutable();
                    this.S.makeImmutable();
                    return null;
                case 4:
                    return new C0496a(null);
                case 5:
                    GeneratedMessageLite.g gVar = (GeneratedMessageLite.g) obj;
                    C0494a c0494a = (C0494a) obj2;
                    this.P = gVar.k(this.P, c0494a.P);
                    this.Q = gVar.o(this.Q, c0494a.V());
                    this.R = gVar.o(this.R, c0494a.X());
                    this.S = gVar.o(this.S, c0494a.Y());
                    GeneratedMessageLite.f fVar = GeneratedMessageLite.f.f1645a;
                    return this;
                case 6:
                    f fVar2 = (f) obj;
                    h hVar = (h) obj2;
                    boolean z = false;
                    while (!z) {
                        try {
                            try {
                                int i = fVar2.i();
                                if (i != 0) {
                                    if (i != 10) {
                                        if (i != 18) {
                                            if (i != 26) {
                                                if (i != 34) {
                                                    if (!fVar2.k(i)) {
                                                    }
                                                } else {
                                                    if (!this.S.isMutable()) {
                                                        this.S = this.S.mutableCopy();
                                                    }
                                                    b.f8811a.g(this.S, fVar2, hVar);
                                                }
                                            } else {
                                                if (!this.R.isMutable()) {
                                                    this.R = this.R.mutableCopy();
                                                }
                                                c.f8812a.g(this.R, fVar2, hVar);
                                            }
                                        } else {
                                            if (!this.Q.isMutable()) {
                                                this.Q = this.Q.mutableCopy();
                                            }
                                            d.f8813a.g(this.Q, fVar2, hVar);
                                        }
                                    } else {
                                        if (!this.P.a()) {
                                            this.P = GeneratedMessageLite.A(this.P);
                                        }
                                        this.P.add((c.a) fVar2.x(c.a.V(), hVar));
                                    }
                                }
                                z = true;
                            } catch (IOException e) {
                                throw new RuntimeException(new InvalidProtocolBufferException(e.getMessage()).setUnfinishedMessage(this));
                            }
                        } catch (InvalidProtocolBufferException e2) {
                            throw new RuntimeException(e2.setUnfinishedMessage(this));
                        }
                    }
                    break;
                case 7:
                    break;
                case 8:
                    if (T == null) {
                        synchronized (C0494a.class) {
                            if (T == null) {
                                T = new GeneratedMessageLite.b(H);
                            }
                        }
                    }
                    return T;
                default:
                    throw new UnsupportedOperationException();
            }
            return H;
        }

        private C0494a() {
        }

        public void L(c.a aVar) {
            aVar.getClass();
            U();
            this.P.add(aVar);
        }

        public Map<String, String> M() {
            return W();
        }

        public Map<String, String> N() {
            return Z();
        }

        private MapFieldLite<String, String> V() {
            return this.Q;
        }

        private MapFieldLite<String, Float> X() {
            return this.R;
        }

        private MapFieldLite<String, String> Y() {
            return this.S;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.basiccomponent.a.a$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8805a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            f8805a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8805a[GeneratedMessageLite.MethodToInvoke.IS_INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8805a[GeneratedMessageLite.MethodToInvoke.MAKE_IMMUTABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8805a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8805a[GeneratedMessageLite.MethodToInvoke.VISIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8805a[GeneratedMessageLite.MethodToInvoke.MERGE_FROM_STREAM.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8805a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8805a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }
}
