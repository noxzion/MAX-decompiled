package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;

/* loaded from: classes2.dex */
public final class xhb extends gr8 {
    public cib a;
    public float b;
    public float[] c;

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        cib cibVar = this.a;
        int i = cibVar != null ? o13.i(1, cibVar) : 0;
        if (Float.floatToIntBits(this.b) != Float.floatToIntBits(0.0f)) {
            i += o13.e(2);
        }
        float[] fArr = this.c;
        return (fArr == null || fArr.length <= 0) ? i : (fArr.length * 4) + i + fArr.length;
    }

    @Override // defpackage.gr8
    public final gr8 mergeFrom(n13 n13Var) throws InvalidProtocolBufferNanoException {
        while (true) {
            int iS = n13Var.s();
            if (iS == 0) {
                break;
            }
            if (iS == 10) {
                if (this.a == null) {
                    this.a = new cib();
                }
                n13Var.j(this.a);
            } else if (iS == 21) {
                this.b = n13Var.i();
            } else if (iS == 26) {
                int iP = n13Var.p();
                int iE = n13Var.e(iP);
                int i = iP / 4;
                float[] fArr = this.c;
                int length = fArr == null ? 0 : fArr.length;
                int i2 = i + length;
                float[] fArr2 = new float[i2];
                if (length != 0) {
                    System.arraycopy(fArr, 0, fArr2, 0, length);
                }
                while (length < i2) {
                    fArr2[length] = n13Var.i();
                    length++;
                }
                this.c = fArr2;
                n13Var.d(iE);
            } else if (iS == 29) {
                int iZ = iu7.z(n13Var, 29);
                float[] fArr3 = this.c;
                int length2 = fArr3 == null ? 0 : fArr3.length;
                int i3 = iZ + length2;
                float[] fArr4 = new float[i3];
                if (length2 != 0) {
                    System.arraycopy(fArr3, 0, fArr4, 0, length2);
                }
                while (length2 < i3 - 1) {
                    fArr4[length2] = n13Var.i();
                    n13Var.s();
                    length2++;
                }
                fArr4[length2] = n13Var.i();
                this.c = fArr4;
            } else if (!n13Var.u(iS)) {
                break;
            }
        }
        return this;
    }

    @Override // defpackage.gr8
    public final void writeTo(o13 o13Var) throws CodedOutputByteBufferNano$OutOfSpaceException {
        cib cibVar = this.a;
        if (cibVar != null) {
            o13Var.y(1, cibVar);
        }
        if (Float.floatToIntBits(this.b) != Float.floatToIntBits(0.0f)) {
            o13Var.v(2, this.b);
        }
        float[] fArr = this.c;
        if (fArr == null || fArr.length <= 0) {
            return;
        }
        int i = 0;
        while (true) {
            float[] fArr2 = this.c;
            if (i >= fArr2.length) {
                return;
            }
            o13Var.v(3, fArr2[i]);
            i++;
        }
    }
}
