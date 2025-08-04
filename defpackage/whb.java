package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;

/* loaded from: classes2.dex */
public final class whb extends gr8 {
    public static volatile whb[] c;
    public int a = 0;
    public int b = 0;

    public whb() {
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        int i = this.a;
        int iF = i != 0 ? o13.f(1, i) : 0;
        int i2 = this.b;
        return i2 != 0 ? iF + o13.f(2, i2) : iF;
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
                if (iP == 0) {
                    this.a = iP;
                }
            } else if (iS == 16) {
                this.b = n13Var.p();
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
    }
}
