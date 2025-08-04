package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class hw6 extends gr8 {
    public int a = 0;
    public byte[] b = iu7.o;

    public hw6() {
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        int i = this.a;
        int iN = i != 0 ? o13.n(1, i) : 0;
        return !Arrays.equals(this.b, iu7.o) ? iN + o13.b(2, this.b) : iN;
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
            } else if (iS == 18) {
                this.b = n13Var.g();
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
            o13Var.G(1, i);
        }
        if (Arrays.equals(this.b, iu7.o)) {
            return;
        }
        o13Var.s(2, this.b);
    }
}
