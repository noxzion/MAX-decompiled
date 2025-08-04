package defpackage;

import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class lmd extends rg0 {
    public final Object i;
    public final rcc j;
    public final s7e k;
    public final xx l;
    public final ArrayDeque m;
    public lq7 n;
    public lq7 o;
    public long p;
    public long q;
    public long r;
    public float s;
    public long t;
    public boolean u;

    public lmd(rcc rccVar) {
        this.j = rccVar;
        Object obj = new Object();
        this.i = obj;
        this.k = new s7e(obj);
        this.l = new xx(4, (byte) 0);
        this.m = new ArrayDeque();
        n();
    }

    @Override // defpackage.rg0, defpackage.k50
    public final ByteBuffer a() {
        ByteBuffer byteBufferA = m() ? this.k.a() : super.a();
        synchronized (this.i) {
            try {
                if (!this.m.isEmpty() && (this.l.f() <= this.p || d())) {
                    hr1.r(this.m.remove());
                    l(this.l.h());
                    throw null;
                }
            } finally {
            }
        }
        return byteBufferA;
    }

    @Override // defpackage.k50
    public final void b(ByteBuffer byteBuffer) {
        int iA0;
        long j = this.t;
        h50 h50Var = this.b;
        long jA0 = oze.a0(j, 1000000L, h50Var.a * h50Var.d, RoundingMode.FLOOR);
        float fB = this.j.b(jA0);
        synchronized (this.i) {
            if (fB != this.s) {
                lq7 lq7Var = this.o;
                long jB = lq7Var.b(lq7Var.b - 1);
                lq7 lq7Var2 = this.n;
                long jB2 = jA0 - lq7Var2.b(lq7Var2.b - 1);
                this.n.a(jA0);
                lq7 lq7Var3 = this.o;
                if (m()) {
                    s7e s7eVar = this.k;
                    synchronized (s7eVar.b) {
                        jB2 = s7eVar.c.g(jB2);
                    }
                }
                lq7Var3.a(jB2 + jB);
                this.s = fB;
                if (m()) {
                    s7e s7eVar2 = this.k;
                    synchronized (s7eVar2.b) {
                        qld qldVar = s7eVar2.c;
                        if (qldVar.c != fB) {
                            qldVar.c = fB;
                            qldVar.i = true;
                        }
                    }
                    s7e s7eVar3 = this.k;
                    synchronized (s7eVar3.b) {
                        qld qldVar2 = s7eVar3.c;
                        if (qldVar2.d != fB) {
                            qldVar2.d = fB;
                            qldVar2.i = true;
                        }
                    }
                }
                this.k.flush();
                this.u = false;
                super.a();
            }
        }
        int iLimit = byteBuffer.limit();
        long jA = this.j.a(jA0);
        if (jA != -9223372036854775807L) {
            long j2 = jA - jA0;
            h50 h50Var2 = this.b;
            iA0 = (int) oze.a0(j2, h50Var2.a * h50Var2.d, 1000000L, RoundingMode.CEILING);
            int i = this.b.d;
            int i2 = i - (iA0 % i);
            if (i2 != i) {
                iA0 += i2;
            }
            byteBuffer.limit(Math.min(iLimit, byteBuffer.position() + iA0));
        } else {
            iA0 = -1;
        }
        long jPosition = byteBuffer.position();
        if (m()) {
            this.k.b(byteBuffer);
            if (iA0 != -1 && byteBuffer.position() - jPosition == iA0) {
                this.k.c();
                this.u = true;
            }
        } else {
            ByteBuffer byteBufferK = k(byteBuffer.remaining());
            if (byteBuffer.hasRemaining()) {
                byteBufferK.put(byteBuffer);
            }
            byteBufferK.flip();
        }
        this.t = (byteBuffer.position() - jPosition) + this.t;
        o();
        byteBuffer.limit(iLimit);
    }

    @Override // defpackage.rg0, defpackage.k50
    public final boolean d() {
        return super.d() && this.k.d();
    }

    @Override // defpackage.k50
    public final long f(long j) {
        long j2 = 0;
        double dMin = 0.0d;
        while (j2 < j) {
            long jA = this.j.a(j2);
            if (jA == -9223372036854775807L) {
                jA = Long.MAX_VALUE;
            }
            dMin += (Math.min(jA, j) - j2) / r4.b(j2);
            j2 = jA;
        }
        return Math.round(dMin);
    }

    @Override // defpackage.rg0
    public final h50 g(h50 h50Var) {
        return this.k.e(h50Var);
    }

    @Override // defpackage.rg0
    public final void h() {
        n();
        this.k.flush();
    }

    @Override // defpackage.rg0
    public final void i() {
        if (this.u) {
            return;
        }
        this.k.c();
        this.u = true;
    }

    @Override // defpackage.rg0
    public final void j() {
        n();
        this.k.reset();
    }

    public final void l(long j) {
        long jRound;
        int i = this.n.b - 1;
        while (i > 0 && this.n.b(i) > j) {
            i--;
        }
        lq7 lq7Var = this.n;
        if (i == lq7Var.b - 1) {
            if (this.q < lq7Var.b(i)) {
                this.q = this.n.b(i);
                this.r = this.o.b(i);
            }
            jRound = j - this.q;
            if (m()) {
                s7e s7eVar = this.k;
                synchronized (s7eVar.b) {
                    jRound = s7eVar.c.g(jRound);
                }
            }
        } else {
            int i2 = i + 1;
            jRound = Math.round(((this.o.b(i2) - this.o.b(i)) / (this.n.b(i2) - this.n.b(i))) * (j - this.q));
        }
        this.q = j;
        this.r += jRound;
    }

    public final boolean m() {
        boolean z;
        synchronized (this.i) {
            z = this.s != 1.0f;
        }
        return z;
    }

    public final void n() {
        synchronized (this.i) {
            lq7 lq7Var = new lq7(1);
            this.n = lq7Var;
            this.o = new lq7(1);
            lq7Var.a(0L);
            this.o.a(0L);
            this.p = 0L;
            this.q = 0L;
            this.r = 0L;
            this.s = 1.0f;
        }
        this.t = 0L;
        this.u = false;
    }

    public final void o() {
        long j;
        synchronized (this.i) {
            if (m()) {
                s7e s7eVar = this.k;
                synchronized (s7eVar.b) {
                    qld qldVar = s7eVar.c;
                    long j2 = qldVar.n;
                    qldVar.j.getClass();
                    j = j2 - ((r1.l * r1.c) * 2);
                }
                h50 h50Var = this.b;
                this.p = this.n.b(r3.b - 1) + oze.a0(j, 1000000L, h50Var.a * h50Var.d, RoundingMode.FLOOR);
            } else {
                long j3 = this.t;
                h50 h50Var2 = this.b;
                this.p = oze.a0(j3, 1000000L, h50Var2.a * h50Var2.d, RoundingMode.FLOOR);
            }
        }
    }
}
