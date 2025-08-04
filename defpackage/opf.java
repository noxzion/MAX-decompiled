package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class opf implements Closeable {
    public final npf A0;
    public final boolean B0;
    public final boolean C0;
    public boolean X;
    public boolean Y;
    public boolean a;
    public int b;
    public long c;
    public boolean o;
    public xo8 x0;
    public final at0 z0;
    public final wr0 Z = new wr0();
    public final wr0 w0 = new wr0();
    public final byte[] y0 = null;

    public opf(v0c v0cVar, k1c k1cVar, boolean z, boolean z2) {
        this.z0 = v0cVar;
        this.A0 = k1cVar;
        this.B0 = z;
        this.C0 = z2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        xo8 xo8Var = this.x0;
        if (xo8Var != null) {
            xo8Var.close();
        }
    }

    public final void m() throws IOException {
        String strP0;
        short s;
        opf opfVar;
        ppf ppfVar;
        long j = this.c;
        if (j > 0) {
            this.z0.Q(this.Z, j);
        }
        switch (this.b) {
            case 8:
                wr0 wr0Var = this.Z;
                long j2 = wr0Var.b;
                if (j2 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                b1c b1cVar = null;
                if (j2 != 0) {
                    s = wr0Var.readShort();
                    strP0 = this.Z.p0();
                    String strH = (s < 1000 || s >= 5000) ? wn6.h(s, "Code must be in range [1000,5000): ") : ((1004 > s || 1006 < s) && (1015 > s || 2999 < s)) ? null : rf0.f(s, "Code ", " is reserved and may not be used.");
                    if (strH != null) {
                        throw new ProtocolException(strH);
                    }
                } else {
                    strP0 = "";
                    s = 1005;
                }
                k1c k1cVar = (k1c) this.A0;
                k1cVar.getClass();
                if (s == -1) {
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                synchronized (k1cVar) {
                    if (k1cVar.m != -1) {
                        throw new IllegalStateException("already closed".toString());
                    }
                    k1cVar.m = s;
                    k1cVar.n = strP0;
                    if (k1cVar.l && k1cVar.j.isEmpty()) {
                        b1c b1cVar2 = k1cVar.h;
                        k1cVar.h = null;
                        opfVar = k1cVar.d;
                        k1cVar.d = null;
                        ppfVar = k1cVar.e;
                        k1cVar.e = null;
                        k1cVar.f.e();
                        b1cVar = b1cVar2;
                    } else {
                        opfVar = null;
                        ppfVar = null;
                    }
                }
                try {
                    k1cVar.s.getClass();
                    if (b1cVar != null) {
                        k1cVar.s.a(strP0);
                    }
                    this.a = true;
                    return;
                } finally {
                    if (b1cVar != null) {
                        nze.c(b1cVar);
                    }
                    if (opfVar != null) {
                        nze.c(opfVar);
                    }
                    if (ppfVar != null) {
                        nze.c(ppfVar);
                    }
                }
            case 9:
                npf npfVar = this.A0;
                wr0 wr0Var2 = this.Z;
                uu0 uu0VarE = wr0Var2.e(wr0Var2.b);
                k1c k1cVar2 = (k1c) npfVar;
                synchronized (k1cVar2) {
                    try {
                        if (!k1cVar2.o && (!k1cVar2.l || !k1cVar2.j.isEmpty())) {
                            k1cVar2.i.add(uu0VarE);
                            k1cVar2.f();
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            case 10:
                npf npfVar2 = this.A0;
                wr0 wr0Var3 = this.Z;
                wr0Var3.e(wr0Var3.b);
                k1c k1cVar3 = (k1c) npfVar2;
                synchronized (k1cVar3) {
                    k1cVar3.q = false;
                }
                return;
            default:
                int i = this.b;
                byte[] bArr = nze.a;
                throw new ProtocolException("Unknown control opcode: ".concat(Integer.toHexString(i)));
        }
    }

    public final void n() throws IOException {
        boolean z;
        if (this.a) {
            throw new IOException("closed");
        }
        at0 at0Var = this.z0;
        long jH = at0Var.p().h();
        at0Var.p().b();
        try {
            byte b = at0Var.readByte();
            byte[] bArr = nze.a;
            at0Var.p().g(jH, TimeUnit.NANOSECONDS);
            int i = b & 15;
            this.b = i;
            boolean z2 = (b & 128) != 0;
            this.o = z2;
            boolean z3 = (b & 8) != 0;
            this.X = z3;
            if (z3 && !z2) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z4 = (b & 64) != 0;
            if (i == 1 || i == 2) {
                if (!z4) {
                    z = false;
                } else {
                    if (!this.B0) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z = true;
                }
                this.Y = z;
            } else if (z4) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((b & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((b & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            byte b2 = at0Var.readByte();
            boolean z5 = (b2 & 128) != 0;
            if (z5) {
                throw new ProtocolException("Server-sent frames must not be masked.");
            }
            long j = b2 & Byte.MAX_VALUE;
            this.c = j;
            if (j == 126) {
                this.c = at0Var.readShort() & 65535;
            } else if (j == 127) {
                long j2 = at0Var.readLong();
                this.c = j2;
                if (j2 < 0) {
                    throw new ProtocolException("Frame length 0x" + Long.toHexString(this.c) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.X && this.c > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z5) {
                at0Var.readFully(this.y0);
            }
        } catch (Throwable th) {
            at0Var.p().g(jH, TimeUnit.NANOSECONDS);
            throw th;
        }
    }
}
