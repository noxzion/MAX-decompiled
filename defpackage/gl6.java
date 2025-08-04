package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class gl6 implements Closeable {
    public static final y5d Q0;
    public final gk9 A0;
    public long B0;
    public long C0;
    public long D0;
    public long E0;
    public long F0;
    public final y5d G0;
    public y5d H0;
    public long I0;
    public long J0;
    public long K0;
    public long L0;
    public final Socket M0;
    public final ol6 N0;
    public final na1 O0;
    public final LinkedHashSet P0;
    public int X;
    public int Y;
    public boolean Z;
    public final yk6 b;
    public final String o;
    public final kee w0;
    public final hee x0;
    public final hee y0;
    public final hee z0;
    public final boolean a = true;
    public final LinkedHashMap c = new LinkedHashMap();

    static {
        y5d y5dVar = new y5d();
        y5dVar.b(7, 65535);
        y5dVar.b(5, 16384);
        Q0 = y5dVar;
    }

    public gl6(ga0 ga0Var) {
        this.b = (yk6) ga0Var.f;
        String str = (String) ga0Var.a;
        this.o = str;
        this.Y = 3;
        kee keeVar = (kee) ga0Var.g;
        this.w0 = keeVar;
        hee heeVarF = keeVar.f();
        this.x0 = heeVarF;
        this.y0 = keeVar.f();
        this.z0 = keeVar.f();
        this.A0 = gk9.X;
        y5d y5dVar = new y5d();
        y5dVar.b(7, 16777216);
        this.G0 = y5dVar;
        this.H0 = Q0;
        this.L0 = r2.a();
        this.M0 = (Socket) ga0Var.c;
        this.N0 = new ol6((zs0) ga0Var.e, true);
        this.O0 = new na1(this, new jl6((at0) ga0Var.d, true));
        this.P0 = new LinkedHashSet();
        int i = ga0Var.b;
        if (i != 0) {
            long nanos = TimeUnit.MILLISECONDS.toNanos(i);
            heeVarF.c(new wk6(hr1.g(str, " ping"), this, nanos), nanos);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.N0.b);
        r6 = r2;
        r8.K0 += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void S(int r9, boolean r10, defpackage.wr0 r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            ol6 r8 = r8.N0
            r8.d(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L68
            monitor-enter(r8)
        L12:
            long r4 = r8.K0     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            long r6 = r8.L0     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L34
            java.util.LinkedHashMap r2 = r8.c     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            if (r2 == 0) goto L2c
            r8.wait()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            goto L12
        L2a:
            r9 = move-exception
            goto L66
        L2c:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            throw r9     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
        L34:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2a
            ol6 r4 = r8.N0     // Catch: java.lang.Throwable -> L2a
            int r4 = r4.b     // Catch: java.lang.Throwable -> L2a
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2a
            long r4 = r8.K0     // Catch: java.lang.Throwable -> L2a
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = r4 + r6
            r8.K0 = r4     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            long r12 = r12 - r6
            ol6 r4 = r8.N0
            if (r10 == 0) goto L54
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L54
            r5 = 1
            goto L55
        L54:
            r5 = r3
        L55:
            r4.d(r5, r9, r11, r2)
            goto Ld
        L59:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            r9.interrupt()     // Catch: java.lang.Throwable -> L2a
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2a
            r9.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L66:
            monitor-exit(r8)
            throw r9
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gl6.S(int, boolean, wr0, long):void");
    }

    public final void U(int i, int i2) {
        this.x0.c(new al6(this.o + '[' + i + "] writeSynReset", this, i, i2, 1), 0L);
    }

    public final void a(int i, int i2, IOException iOException) throws IOException {
        int i3;
        nl6[] nl6VarArr;
        byte[] bArr = nze.a;
        try {
            n(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (!this.c.isEmpty()) {
                    Object[] array = this.c.values().toArray(new nl6[0]);
                    if (array == null) {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    nl6VarArr = (nl6[]) array;
                    this.c.clear();
                } else {
                    nl6VarArr = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (nl6VarArr != null) {
            for (nl6 nl6Var : nl6VarArr) {
                try {
                    nl6Var.c(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.N0.close();
        } catch (IOException unused3) {
        }
        try {
            this.M0.close();
        } catch (IOException unused4) {
        }
        this.x0.e();
        this.y0.e();
        this.z0.e();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        a(1, 9, null);
    }

    public final void d(IOException iOException) throws IOException {
        a(2, 2, iOException);
    }

    public final void e0(int i, long j) {
        this.x0.c(new fl6(this.o + '[' + i + "] windowUpdate", this, i, j), 0L);
    }

    public final void flush() {
        this.N0.flush();
    }

    public final synchronized nl6 g(int i) {
        return (nl6) this.c.get(Integer.valueOf(i));
    }

    public final synchronized nl6 m(int i) {
        nl6 nl6Var;
        nl6Var = (nl6) this.c.remove(Integer.valueOf(i));
        notifyAll();
        return nl6Var;
    }

    public final void n(int i) {
        synchronized (this.N0) {
            synchronized (this) {
                if (this.Z) {
                    return;
                }
                this.Z = true;
                this.N0.m(this.X, nze.a, i);
            }
        }
    }

    public final synchronized void o(long j) {
        long j2 = this.I0 + j;
        this.I0 = j2;
        long j3 = j2 - this.J0;
        if (j3 >= this.G0.a() / 2) {
            e0(0, j3);
            this.J0 += j3;
        }
    }
}
