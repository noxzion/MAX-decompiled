package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;

/* loaded from: classes.dex */
public final class kw6 extends gr8 {
    public static volatile kw6[] f;
    public String a = "";
    public String b = "";
    public int c = 0;
    public gt5 d = null;
    public mw6[] e = mw6.a();

    public kw6() {
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        int i = 0;
        int iL = !this.a.equals("") ? o13.l(1, this.a) : 0;
        if (!this.b.equals("")) {
            iL += o13.l(2, this.b);
        }
        int i2 = this.c;
        if (i2 != 0) {
            iL += o13.n(3, i2);
        }
        gt5 gt5Var = this.d;
        if (gt5Var != null) {
            iL += o13.i(4, gt5Var);
        }
        mw6[] mw6VarArr = this.e;
        if (mw6VarArr != null && mw6VarArr.length > 0) {
            while (true) {
                mw6[] mw6VarArr2 = this.e;
                if (i >= mw6VarArr2.length) {
                    break;
                }
                mw6 mw6Var = mw6VarArr2[i];
                if (mw6Var != null) {
                    iL = o13.i(17, mw6Var) + iL;
                }
                i++;
            }
        }
        return iL;
    }

    @Override // defpackage.gr8
    public final gr8 mergeFrom(n13 n13Var) throws InvalidProtocolBufferNanoException {
        while (true) {
            int iS = n13Var.s();
            if (iS == 0) {
                break;
            }
            if (iS == 10) {
                this.a = n13Var.r();
            } else if (iS == 18) {
                this.b = n13Var.r();
            } else if (iS == 24) {
                this.c = n13Var.p();
            } else if (iS == 34) {
                if (this.d == null) {
                    this.d = new gt5(1);
                }
                n13Var.j(this.d);
            } else if (iS == 138) {
                int iZ = iu7.z(n13Var, 138);
                mw6[] mw6VarArr = this.e;
                int length = mw6VarArr == null ? 0 : mw6VarArr.length;
                int i = iZ + length;
                mw6[] mw6VarArr2 = new mw6[i];
                if (length != 0) {
                    System.arraycopy(mw6VarArr, 0, mw6VarArr2, 0, length);
                }
                while (length < i - 1) {
                    mw6 mw6Var = new mw6();
                    mw6VarArr2[length] = mw6Var;
                    n13Var.j(mw6Var);
                    n13Var.s();
                    length++;
                }
                mw6 mw6Var2 = new mw6();
                mw6VarArr2[length] = mw6Var2;
                n13Var.j(mw6Var2);
                this.e = mw6VarArr2;
            } else if (!n13Var.u(iS)) {
                break;
            }
        }
        return this;
    }

    @Override // defpackage.gr8
    public final void writeTo(o13 o13Var) throws CodedOutputByteBufferNano$OutOfSpaceException {
        if (!this.a.equals("")) {
            o13Var.E(1, this.a);
        }
        if (!this.b.equals("")) {
            o13Var.E(2, this.b);
        }
        int i = this.c;
        if (i != 0) {
            o13Var.G(3, i);
        }
        gt5 gt5Var = this.d;
        if (gt5Var != null) {
            o13Var.y(4, gt5Var);
        }
        mw6[] mw6VarArr = this.e;
        if (mw6VarArr == null || mw6VarArr.length <= 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            mw6[] mw6VarArr2 = this.e;
            if (i2 >= mw6VarArr2.length) {
                return;
            }
            mw6 mw6Var = mw6VarArr2[i2];
            if (mw6Var != null) {
                o13Var.y(17, mw6Var);
            }
            i2++;
        }
    }
}
