package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;

/* loaded from: classes.dex */
public final class nw6 extends gr8 {
    public int a = 0;

    public nw6() {
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        int i = this.a;
        if (i != 0) {
            return o13.n(1, i);
        }
        return 0;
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
    }
}
