package defpackage;

import com.google.protobuf.nano.CodedOutputByteBufferNano$OutOfSpaceException;
import com.google.protobuf.nano.InvalidProtocolBufferNanoException;

/* loaded from: classes2.dex */
public final class bib extends gr8 {
    public String a;
    public String b;
    public String c;
    public xhb d;
    public String e;
    public zhb f;

    @Override // defpackage.gr8
    public final int computeSerializedSize() {
        int iL = !this.a.equals("") ? o13.l(1, this.a) : 0;
        if (!this.b.equals("")) {
            iL += o13.l(2, this.b);
        }
        if (!this.c.equals("")) {
            iL += o13.l(3, this.c);
        }
        xhb xhbVar = this.d;
        if (xhbVar != null) {
            iL += o13.i(4, xhbVar);
        }
        if (!this.e.equals("")) {
            iL += o13.l(5, this.e);
        }
        zhb zhbVar = this.f;
        return zhbVar != null ? iL + o13.i(6, zhbVar) : iL;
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
            } else if (iS == 26) {
                this.c = n13Var.r();
            } else if (iS == 34) {
                if (this.d == null) {
                    xhb xhbVar = new xhb();
                    xhbVar.a = null;
                    xhbVar.b = 0.0f;
                    xhbVar.c = iu7.m;
                    xhbVar.cachedSize = -1;
                    this.d = xhbVar;
                }
                n13Var.j(this.d);
            } else if (iS == 42) {
                this.e = n13Var.r();
            } else if (iS == 50) {
                if (this.f == null) {
                    zhb zhbVar = new zhb();
                    if (aib.f == null) {
                        synchronized (tz6.b) {
                            try {
                                if (aib.f == null) {
                                    aib.f = new aib[0];
                                }
                            } finally {
                            }
                        }
                    }
                    zhbVar.a = aib.f;
                    if (whb.c == null) {
                        synchronized (tz6.b) {
                            try {
                                if (whb.c == null) {
                                    whb.c = new whb[0];
                                }
                            } finally {
                            }
                        }
                    }
                    zhbVar.b = whb.c;
                    zhbVar.c = null;
                    zhbVar.d = false;
                    zhbVar.cachedSize = -1;
                    this.f = zhbVar;
                }
                n13Var.j(this.f);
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
        if (!this.c.equals("")) {
            o13Var.E(3, this.c);
        }
        xhb xhbVar = this.d;
        if (xhbVar != null) {
            o13Var.y(4, xhbVar);
        }
        if (!this.e.equals("")) {
            o13Var.E(5, this.e);
        }
        zhb zhbVar = this.f;
        if (zhbVar != null) {
            o13Var.y(6, zhbVar);
        }
    }
}
