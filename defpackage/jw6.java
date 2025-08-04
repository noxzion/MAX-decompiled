package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;

/* loaded from: classes.dex */
public final class jw6 extends gr8 {
    public iw6[] a;

    public jw6() {
        if (iw6.u == null) {
            synchronized (tz6.b) {
                try {
                    if (iw6.u == null) {
                        iw6.u = new iw6[0];
                    }
                } finally {
                }
            }
        }
        this.a = iw6.u;
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        iw6[] iw6VarArr = this.a;
        int i = 0;
        if (iw6VarArr == null || iw6VarArr.length <= 0) {
            return 0;
        }
        int i2 = 0;
        while (true) {
            iw6[] iw6VarArr2 = this.a;
            if (i >= iw6VarArr2.length) {
                return i2;
            }
            iw6 iw6Var = iw6VarArr2[i];
            if (iw6Var != null) {
                i2 = o13.i(1, iw6Var) + i2;
            }
            i++;
        }
    }

    @Override // defpackage.gr8
    public final gr8 mergeFrom(n13 n13Var) throws InvalidProtocolBufferNanoException {
        while (true) {
            int iS = n13Var.s();
            if (iS == 0) {
                break;
            }
            if (iS == 10) {
                int iZ = iu7.z(n13Var, 10);
                iw6[] iw6VarArr = this.a;
                int length = iw6VarArr == null ? 0 : iw6VarArr.length;
                int i = iZ + length;
                iw6[] iw6VarArr2 = new iw6[i];
                if (length != 0) {
                    System.arraycopy(iw6VarArr, 0, iw6VarArr2, 0, length);
                }
                while (length < i - 1) {
                    iw6 iw6Var = new iw6();
                    iw6VarArr2[length] = iw6Var;
                    n13Var.j(iw6Var);
                    n13Var.s();
                    length++;
                }
                iw6 iw6Var2 = new iw6();
                iw6VarArr2[length] = iw6Var2;
                n13Var.j(iw6Var2);
                this.a = iw6VarArr2;
            } else if (!n13Var.u(iS)) {
                break;
            }
        }
        return this;
    }

    @Override // defpackage.gr8
    public final void writeTo(o13 o13Var) throws CodedOutputByteBufferNano$OutOfSpaceException {
        iw6[] iw6VarArr = this.a;
        if (iw6VarArr == null || iw6VarArr.length <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            iw6[] iw6VarArr2 = this.a;
            if (i >= iw6VarArr2.length) {
                return;
            }
            iw6 iw6Var = iw6VarArr2[i];
            if (iw6Var != null) {
                o13Var.y(1, iw6Var);
            }
            i++;
        }
    }
}
