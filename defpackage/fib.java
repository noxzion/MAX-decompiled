package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;

/* loaded from: classes2.dex */
public final class fib extends gr8 {
    public static volatile fib[] e;
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public gt5 d = null;

    public fib() {
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        int i = this.a;
        int iF = i != 0 ? o13.f(1, i) : 0;
        int i2 = this.b;
        if (i2 != 0) {
            iF += o13.f(2, i2);
        }
        int i3 = this.c;
        if (i3 != 0) {
            iF += o13.f(3, i3);
        }
        gt5 gt5Var = this.d;
        return gt5Var != null ? iF + o13.i(4, gt5Var) : iF;
    }

    @Override // defpackage.gr8
    public final gr8 mergeFrom(n13 n13Var) throws InvalidProtocolBufferNanoException {
        while (true) {
            int iS = n13Var.s();
            if (iS == 0) {
                break;
            }
            if (iS == 8) {
                this.a = n13Var.p();
            } else if (iS == 16) {
                this.b = n13Var.p();
            } else if (iS == 24) {
                this.c = n13Var.p();
            } else if (iS == 34) {
                if (this.d == null) {
                    this.d = new gt5(3);
                }
                n13Var.j(this.d);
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
            o13Var.w(2, i2);
        }
        int i3 = this.c;
        if (i3 != 0) {
            o13Var.w(3, i3);
        }
        gt5 gt5Var = this.d;
        if (gt5Var != null) {
            o13Var.y(4, gt5Var);
        }
    }
}
