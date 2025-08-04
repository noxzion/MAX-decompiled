package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;

/* loaded from: classes2.dex */
public final class yhb extends gr8 {
    public static volatile yhb[] c;
    public int a = 0;
    public float[] b = iu7.m;

    public yhb() {
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        int i = this.a;
        int iF = i != 0 ? o13.f(1, i) : 0;
        float[] fArr = this.b;
        return (fArr == null || fArr.length <= 0) ? iF : (fArr.length * 4) + iF + fArr.length;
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
                if (iP == 0 || iP == 1) {
                    this.a = iP;
                }
            } else if (iS == 18) {
                int iP2 = n13Var.p();
                int iE = n13Var.e(iP2);
                int i = iP2 / 4;
                float[] fArr = this.b;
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
                this.b = fArr2;
                n13Var.d(iE);
            } else if (iS == 21) {
                int iZ = iu7.z(n13Var, 21);
                float[] fArr3 = this.b;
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
                this.b = fArr4;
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
        float[] fArr = this.b;
        if (fArr == null || fArr.length <= 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            float[] fArr2 = this.b;
            if (i2 >= fArr2.length) {
                return;
            }
            o13Var.v(2, fArr2[i2]);
            i2++;
        }
    }
}
