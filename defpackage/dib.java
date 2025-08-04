package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;

/* loaded from: classes2.dex */
public final class dib extends gr8 {
    public float a;
    public float b;
    public int c;
    public boolean d;

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        int iE = Float.floatToIntBits(this.a) != Float.floatToIntBits(0.0f) ? o13.e(1) : 0;
        if (Float.floatToIntBits(this.b) != Float.floatToIntBits(0.0f)) {
            iE += o13.e(2);
        }
        int i = this.c;
        if (i != 0) {
            iE += o13.f(3, i);
        }
        return this.d ? iE + o13.a(4) : iE;
    }

    @Override // defpackage.gr8
    public final gr8 mergeFrom(n13 n13Var) throws InvalidProtocolBufferNanoException {
        while (true) {
            int iS = n13Var.s();
            if (iS == 0) {
                break;
            }
            if (iS == 13) {
                this.a = n13Var.i();
            } else if (iS == 21) {
                this.b = n13Var.i();
            } else if (iS == 24) {
                this.c = n13Var.p();
            } else if (iS == 32) {
                this.d = n13Var.f();
            } else if (!n13Var.u(iS)) {
                break;
            }
        }
        return this;
    }

    @Override // defpackage.gr8
    public final void writeTo(o13 o13Var) throws CodedOutputByteBufferNano$OutOfSpaceException {
        if (Float.floatToIntBits(this.a) != Float.floatToIntBits(0.0f)) {
            o13Var.v(1, this.a);
        }
        if (Float.floatToIntBits(this.b) != Float.floatToIntBits(0.0f)) {
            o13Var.v(2, this.b);
        }
        int i = this.c;
        if (i != 0) {
            o13Var.w(3, i);
        }
        boolean z = this.d;
        if (z) {
            o13Var.r(4, z);
        }
    }
}
