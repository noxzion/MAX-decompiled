package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class gw6 extends gr8 {
    public byte[] a = iu7.o;

    public gw6() {
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        if (Arrays.equals(this.a, iu7.o)) {
            return 0;
        }
        return o13.b(1, this.a);
    }

    @Override // defpackage.gr8
    public final gr8 mergeFrom(n13 n13Var) throws InvalidProtocolBufferNanoException {
        while (true) {
            int iS = n13Var.s();
            if (iS == 0) {
                break;
            }
            if (iS == 10) {
                this.a = n13Var.g();
            } else if (!n13Var.u(iS)) {
                break;
            }
        }
        return this;
    }

    @Override // defpackage.gr8
    public final void writeTo(o13 o13Var) throws CodedOutputByteBufferNano$OutOfSpaceException {
        if (Arrays.equals(this.a, iu7.o)) {
            return;
        }
        o13Var.s(1, this.a);
    }
}
