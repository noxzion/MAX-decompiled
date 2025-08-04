package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;

/* loaded from: classes.dex */
public final class kl6 implements fjd {
    public final wr0 a = new wr0();
    public boolean b;
    public final boolean c;
    public final /* synthetic */ nl6 o;

    public kl6(nl6 nl6Var, boolean z) {
        this.o = nl6Var;
        this.c = z;
    }

    @Override // defpackage.fjd
    public final void N(wr0 wr0Var, long j) {
        byte[] bArr = nze.a;
        wr0 wr0Var2 = this.a;
        wr0Var2.N(wr0Var, j);
        while (wr0Var2.b >= PlaybackStateCompat.ACTION_PREPARE) {
            a(false);
        }
    }

    public final void a(boolean z) {
        long jMin;
        boolean z2;
        synchronized (this.o) {
            this.o.j.i();
            while (true) {
                try {
                    nl6 nl6Var = this.o;
                    if (nl6Var.c < nl6Var.d || this.c || this.b || nl6Var.f() != 0) {
                        break;
                    } else {
                        this.o.k();
                    }
                } finally {
                }
            }
            this.o.j.m();
            this.o.b();
            nl6 nl6Var2 = this.o;
            jMin = Math.min(nl6Var2.d - nl6Var2.c, this.a.b);
            nl6 nl6Var3 = this.o;
            nl6Var3.c += jMin;
            z2 = z && jMin == this.a.b && nl6Var3.f() == 0;
        }
        this.o.j.i();
        try {
            nl6 nl6Var4 = this.o;
            nl6Var4.n.S(nl6Var4.m, z2, this.a, jMin);
        } finally {
        }
    }

    @Override // defpackage.fjd, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        nl6 nl6Var = this.o;
        byte[] bArr = nze.a;
        synchronized (nl6Var) {
            if (this.b) {
                return;
            }
            boolean z = this.o.f() == 0;
            nl6 nl6Var2 = this.o;
            if (!nl6Var2.h.c) {
                if (this.a.b > 0) {
                    while (this.a.b > 0) {
                        a(true);
                    }
                } else if (z) {
                    nl6Var2.n.S(nl6Var2.m, true, null, 0L);
                }
            }
            synchronized (this.o) {
                this.b = true;
            }
            this.o.n.flush();
            this.o.a();
        }
    }

    @Override // defpackage.fjd, java.io.Flushable
    public final void flush() {
        nl6 nl6Var = this.o;
        byte[] bArr = nze.a;
        synchronized (nl6Var) {
            this.o.b();
        }
        while (this.a.b > 0) {
            a(false);
            this.o.n.flush();
        }
    }

    @Override // defpackage.fjd
    public final xje p() {
        return this.o.j;
    }
}
