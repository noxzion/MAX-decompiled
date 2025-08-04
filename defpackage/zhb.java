package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;

/* loaded from: classes2.dex */
public final class zhb extends gr8 {
    public aib[] a;
    public whb[] b;
    public cib c;
    public boolean d;

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        int i;
        aib[] aibVarArr = this.a;
        int i2 = 0;
        if (aibVarArr != null && aibVarArr.length > 0) {
            int i3 = 0;
            i = 0;
            while (true) {
                aib[] aibVarArr2 = this.a;
                if (i3 >= aibVarArr2.length) {
                    break;
                }
                aib aibVar = aibVarArr2[i3];
                if (aibVar != null) {
                    i += o13.i(1, aibVar);
                }
                i3++;
            }
        } else {
            i = 0;
        }
        whb[] whbVarArr = this.b;
        if (whbVarArr != null && whbVarArr.length > 0) {
            while (true) {
                whb[] whbVarArr2 = this.b;
                if (i2 >= whbVarArr2.length) {
                    break;
                }
                whb whbVar = whbVarArr2[i2];
                if (whbVar != null) {
                    i = o13.i(2, whbVar) + i;
                }
                i2++;
            }
        }
        cib cibVar = this.c;
        if (cibVar != null) {
            i += o13.i(3, cibVar);
        }
        return this.d ? i + o13.a(4) : i;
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
                aib[] aibVarArr = this.a;
                int length = aibVarArr == null ? 0 : aibVarArr.length;
                int i = iZ + length;
                aib[] aibVarArr2 = new aib[i];
                if (length != 0) {
                    System.arraycopy(aibVarArr, 0, aibVarArr2, 0, length);
                }
                while (length < i - 1) {
                    aib aibVar = new aib();
                    aibVarArr2[length] = aibVar;
                    n13Var.j(aibVar);
                    n13Var.s();
                    length++;
                }
                aib aibVar2 = new aib();
                aibVarArr2[length] = aibVar2;
                n13Var.j(aibVar2);
                this.a = aibVarArr2;
            } else if (iS == 18) {
                int iZ2 = iu7.z(n13Var, 18);
                whb[] whbVarArr = this.b;
                int length2 = whbVarArr == null ? 0 : whbVarArr.length;
                int i2 = iZ2 + length2;
                whb[] whbVarArr2 = new whb[i2];
                if (length2 != 0) {
                    System.arraycopy(whbVarArr, 0, whbVarArr2, 0, length2);
                }
                while (length2 < i2 - 1) {
                    whb whbVar = new whb();
                    whbVarArr2[length2] = whbVar;
                    n13Var.j(whbVar);
                    n13Var.s();
                    length2++;
                }
                whb whbVar2 = new whb();
                whbVarArr2[length2] = whbVar2;
                n13Var.j(whbVar2);
                this.b = whbVarArr2;
            } else if (iS == 26) {
                if (this.c == null) {
                    this.c = new cib();
                }
                n13Var.j(this.c);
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
        aib[] aibVarArr = this.a;
        int i = 0;
        if (aibVarArr != null && aibVarArr.length > 0) {
            int i2 = 0;
            while (true) {
                aib[] aibVarArr2 = this.a;
                if (i2 >= aibVarArr2.length) {
                    break;
                }
                aib aibVar = aibVarArr2[i2];
                if (aibVar != null) {
                    o13Var.y(1, aibVar);
                }
                i2++;
            }
        }
        whb[] whbVarArr = this.b;
        if (whbVarArr != null && whbVarArr.length > 0) {
            while (true) {
                whb[] whbVarArr2 = this.b;
                if (i >= whbVarArr2.length) {
                    break;
                }
                whb whbVar = whbVarArr2[i];
                if (whbVar != null) {
                    o13Var.y(2, whbVar);
                }
                i++;
            }
        }
        cib cibVar = this.c;
        if (cibVar != null) {
            o13Var.y(3, cibVar);
        }
        boolean z = this.d;
        if (z) {
            o13Var.r(4, z);
        }
    }
}
