package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;

/* loaded from: classes2.dex */
public final class aib extends gr8 {
    public static volatile aib[] f;
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public float d = 0.0f;
    public yhb[] e;

    public aib() {
        if (yhb.c == null) {
            synchronized (tz6.b) {
                try {
                    if (yhb.c == null) {
                        yhb.c = new yhb[0];
                    }
                } finally {
                }
            }
        }
        this.e = yhb.c;
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        int i = this.a;
        int i2 = 0;
        int iF = i != 0 ? o13.f(1, i) : 0;
        int i3 = this.b;
        if (i3 != 0) {
            iF += o13.f(2, i3);
        }
        int i4 = this.c;
        if (i4 != 0) {
            iF += o13.f(3, i4);
        }
        if (Float.floatToIntBits(this.d) != Float.floatToIntBits(0.0f)) {
            iF += o13.e(4);
        }
        yhb[] yhbVarArr = this.e;
        if (yhbVarArr != null && yhbVarArr.length > 0) {
            while (true) {
                yhb[] yhbVarArr2 = this.e;
                if (i2 >= yhbVarArr2.length) {
                    break;
                }
                yhb yhbVar = yhbVarArr2[i2];
                if (yhbVar != null) {
                    iF = o13.i(5, yhbVar) + iF;
                }
                i2++;
            }
        }
        return iF;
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
                int iP = n13Var.p();
                if (iP == 0) {
                    this.b = iP;
                }
            } else if (iS == 24) {
                this.c = n13Var.p();
            } else if (iS == 37) {
                this.d = n13Var.i();
            } else if (iS == 42) {
                int iZ = iu7.z(n13Var, 42);
                yhb[] yhbVarArr = this.e;
                int length = yhbVarArr == null ? 0 : yhbVarArr.length;
                int i = iZ + length;
                yhb[] yhbVarArr2 = new yhb[i];
                if (length != 0) {
                    System.arraycopy(yhbVarArr, 0, yhbVarArr2, 0, length);
                }
                while (length < i - 1) {
                    yhb yhbVar = new yhb();
                    yhbVarArr2[length] = yhbVar;
                    n13Var.j(yhbVar);
                    n13Var.s();
                    length++;
                }
                yhb yhbVar2 = new yhb();
                yhbVarArr2[length] = yhbVar2;
                n13Var.j(yhbVar2);
                this.e = yhbVarArr2;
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
        if (Float.floatToIntBits(this.d) != Float.floatToIntBits(0.0f)) {
            o13Var.v(4, this.d);
        }
        yhb[] yhbVarArr = this.e;
        if (yhbVarArr == null || yhbVarArr.length <= 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            yhb[] yhbVarArr2 = this.e;
            if (i4 >= yhbVarArr2.length) {
                return;
            }
            yhb yhbVar = yhbVarArr2[i4];
            if (yhbVar != null) {
                o13Var.y(5, yhbVar);
            }
            i4++;
        }
    }
}
