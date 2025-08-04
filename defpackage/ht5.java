package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;

/* loaded from: classes2.dex */
public final class ht5 extends gr8 {
    public static volatile ht5[] i;
    public long a = 0;
    public String b = "";
    public String c = "";
    public String d = "";
    public long e = 0;
    public String f = "";
    public String g = "";
    public String h = "";

    public ht5() {
        this.cachedSize = -1;
    }

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        long j = this.a;
        int iH = j != 0 ? o13.h(1, j) : 0;
        if (!this.b.equals("")) {
            iH += o13.l(2, this.b);
        }
        if (!this.c.equals("")) {
            iH += o13.l(3, this.c);
        }
        if (!this.d.equals("")) {
            iH += o13.l(4, this.d);
        }
        long j2 = this.e;
        if (j2 != 0) {
            iH += o13.h(5, j2);
        }
        if (!this.f.equals("")) {
            iH += o13.l(6, this.f);
        }
        if (!this.g.equals("")) {
            iH += o13.l(7, this.g);
        }
        return !this.h.equals("") ? iH + o13.l(8, this.h) : iH;
    }

    @Override // defpackage.gr8
    public final gr8 mergeFrom(n13 n13Var) throws InvalidProtocolBufferNanoException {
        while (true) {
            int iS = n13Var.s();
            if (iS == 0) {
                break;
            }
            if (iS == 8) {
                this.a = n13Var.q();
            } else if (iS == 18) {
                this.b = n13Var.r();
            } else if (iS == 26) {
                this.c = n13Var.r();
            } else if (iS == 34) {
                this.d = n13Var.r();
            } else if (iS == 40) {
                this.e = n13Var.q();
            } else if (iS == 50) {
                this.f = n13Var.r();
            } else if (iS == 58) {
                this.g = n13Var.r();
            } else if (iS == 66) {
                this.h = n13Var.r();
            } else if (!n13Var.u(iS)) {
                break;
            }
        }
        return this;
    }

    @Override // defpackage.gr8
    public final void writeTo(o13 o13Var) throws CodedOutputByteBufferNano$OutOfSpaceException {
        long j = this.a;
        if (j != 0) {
            o13Var.x(1, j);
        }
        if (!this.b.equals("")) {
            o13Var.E(2, this.b);
        }
        if (!this.c.equals("")) {
            o13Var.E(3, this.c);
        }
        if (!this.d.equals("")) {
            o13Var.E(4, this.d);
        }
        long j2 = this.e;
        if (j2 != 0) {
            o13Var.x(5, j2);
        }
        if (!this.f.equals("")) {
            o13Var.E(6, this.f);
        }
        if (!this.g.equals("")) {
            o13Var.E(7, this.g);
        }
        if (this.h.equals("")) {
            return;
        }
        o13Var.E(8, this.h);
    }
}
