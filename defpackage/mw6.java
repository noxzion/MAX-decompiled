package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class mw6 extends gr8 {
    public static volatile mw6[] e;
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public byte[] d = iu7.o;

    public mw6() {
        this.cachedSize = -1;
    }

    public static mw6[] a() {
        if (e == null) {
            synchronized (tz6.b) {
                try {
                    if (e == null) {
                        e = new mw6[0];
                    }
                } finally {
                }
            }
        }
        return e;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        int i = this.a;
        int iF = i != 0 ? o13.f(1, i) : 0;
        int i2 = this.b;
        if (i2 != 0) {
            iF += o13.n(2, i2);
        }
        int i3 = this.c;
        if (i3 != 0) {
            iF += o13.n(3, i3);
        }
        return !Arrays.equals(this.d, iu7.o) ? iF + o13.b(4, this.d) : iF;
    }

    @Override // defpackage.gr8
    public final gr8 mergeFrom(n13 n13Var) throws InvalidProtocolBufferNanoException {
        while (true) {
            int iS = n13Var.s();
            if (iS == 0) {
                break;
            }
            if (iS == 8) {
                int iP = n13Var.p();
                if (iP == 0 || iP == 1 || iP == 2 || iP == 3 || iP == 4) {
                    this.a = iP;
                }
            } else if (iS == 16) {
                this.b = n13Var.p();
            } else if (iS == 24) {
                this.c = n13Var.p();
            } else if (iS == 34) {
                this.d = n13Var.g();
            } else if (!n13Var.u(iS)) {
                break;
            }
        }
        return this;
    }

    @Override // defpackage.gr8
    public final void writeTo(o13 o13Var) throws CodedOutputByteBufferNano$OutOfSpaceException {
        int i = this.a;
        if (i != 0) {
            o13Var.w(1, i);
        }
        int i2 = this.b;
        if (i2 != 0) {
            o13Var.G(2, i2);
        }
        int i3 = this.c;
        if (i3 != 0) {
            o13Var.G(3, i3);
        }
        if (Arrays.equals(this.d, iu7.o)) {
            return;
        }
        o13Var.s(4, this.d);
    }
}
