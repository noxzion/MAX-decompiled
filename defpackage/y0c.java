package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class y0c implements Cloneable {
    public boolean A0;
    public volatile boolean B0;
    public volatile pd C0;
    public volatile c1c D0;
    public final qw9 E0;
    public final lac F0;
    public final boolean G0;
    public Object X;
    public n15 Y;
    public c1c Z;
    public final d1c a;
    public final j06 b;
    public final ml6 c;
    public final AtomicBoolean o;
    public boolean w0;
    public pd x0;
    public boolean y0;
    public boolean z0;

    public y0c(qw9 qw9Var, lac lacVar, boolean z) {
        this.E0 = qw9Var;
        this.F0 = lacVar;
        this.G0 = z;
        this.a = (d1c) qw9Var.b.b;
        this.b = (j06) qw9Var.X.a;
        ml6 ml6Var = new ml6(1, this);
        ml6Var.g(qw9Var.L0, TimeUnit.MILLISECONDS);
        this.c = ml6Var;
        this.o = new AtomicBoolean();
        this.A0 = true;
    }

    public static final String a(y0c y0cVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(y0cVar.B0 ? "canceled " : "");
        sb.append(y0cVar.G0 ? "web socket" : "call");
        sb.append(" to ");
        sb.append(y0cVar.F0.b.g());
        return sb.toString();
    }

    public final void b(c1c c1cVar) {
        byte[] bArr = nze.a;
        if (this.Z != null) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.Z = c1cVar;
        c1cVar.o.add(new x0c(this, this.X));
    }

    public final IOException c(IOException iOException) throws IOException {
        IOException interruptedIOException;
        Socket socketK;
        byte[] bArr = nze.a;
        c1c c1cVar = this.Z;
        if (c1cVar != null) {
            synchronized (c1cVar) {
                socketK = k();
            }
            if (this.Z == null) {
                if (socketK != null) {
                    nze.d(socketK);
                }
                this.b.getClass();
            } else if (socketK != null) {
                throw new IllegalStateException("Check failed.".toString());
            }
        }
        if (!this.w0 && this.c.j()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            this.b.getClass();
        } else {
            this.b.getClass();
        }
        return interruptedIOException;
    }

    public final Object clone() {
        return new y0c(this.E0, this.F0, this.G0);
    }

    public final void d() {
        Socket socket;
        if (this.B0) {
            return;
        }
        this.B0 = true;
        pd pdVar = this.C0;
        if (pdVar != null) {
            ((m15) pdVar.Y).cancel();
        }
        c1c c1cVar = this.D0;
        if (c1cVar != null && (socket = c1cVar.b) != null) {
            nze.d(socket);
        }
        this.b.getClass();
    }

    public final void e(nn1 nn1Var) {
        w0c w0cVar;
        if (!this.o.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        kxa kxaVar = kxa.a;
        this.X = kxa.a.g();
        this.b.getClass();
        stf stfVar = this.E0.a;
        w0c w0cVar2 = new w0c(this, nn1Var);
        synchronized (stfVar) {
            ((ArrayDeque) stfVar.b).add(w0cVar2);
            if (!this.G0) {
                String str = this.F0.b.e;
                Iterator it = ((ArrayDeque) stfVar.c).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        Iterator it2 = ((ArrayDeque) stfVar.b).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                w0cVar = null;
                                break;
                            } else {
                                w0cVar = (w0c) it2.next();
                                if (hhd.f(w0cVar.c.F0.b.e, str)) {
                                    break;
                                }
                            }
                        }
                    } else {
                        w0cVar = (w0c) it.next();
                        if (hhd.f(w0cVar.c.F0.b.e, str)) {
                            break;
                        }
                    }
                }
                if (w0cVar != null) {
                    w0cVar2.a = w0cVar.a;
                }
            }
        }
        stfVar.H();
    }

    public final xbc f() {
        if (!this.o.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        this.c.i();
        kxa kxaVar = kxa.a;
        this.X = kxa.a.g();
        this.b.getClass();
        try {
            stf stfVar = this.E0.a;
            synchronized (stfVar) {
                ((ArrayDeque) stfVar.o).add(this);
            }
            return h();
        } finally {
            stf stfVar2 = this.E0.a;
            stfVar2.o((ArrayDeque) stfVar2.o, this);
        }
    }

    public final void g(boolean z) {
        pd pdVar;
        synchronized (this) {
            if (!this.A0) {
                throw new IllegalStateException("released".toString());
            }
        }
        if (z && (pdVar = this.C0) != null) {
            ((m15) pdVar.Y).cancel();
            ((y0c) pdVar.c).i(pdVar, true, true, null);
        }
        this.x0 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.xbc h() throws java.lang.Throwable {
        /*
            r12 = this;
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            qw9 r0 = r12.E0
            java.util.List r0 = r0.c
            defpackage.u23.K(r0, r2)
            qq0 r0 = new qq0
            qw9 r1 = r12.E0
            r3 = 2
            r0.<init>(r3, r1)
            r2.add(r0)
            qq0 r0 = new qq0
            qw9 r1 = r12.E0
            oa2 r1 = r1.y0
            r3 = 0
            r0.<init>(r3, r1)
            r2.add(r0)
            nv0 r0 = new nv0
            qw9 r1 = r12.E0
            r1.getClass()
            r1 = 0
            r0.<init>(r1)
            r2.add(r0)
            nv0 r0 = defpackage.nv0.b
            r2.add(r0)
            boolean r0 = r12.G0
            if (r0 != 0) goto L42
            qw9 r0 = r12.E0
            java.util.List r0 = r0.o
            defpackage.u23.K(r0, r2)
        L42:
            bj1 r0 = new bj1
            boolean r1 = r12.G0
            r0.<init>(r1)
            r2.add(r0)
            e1c r9 = new e1c
            lac r10 = r12.F0
            qw9 r0 = r12.E0
            int r6 = r0.M0
            int r7 = r0.N0
            int r8 = r0.O0
            r3 = 0
            r4 = 0
            r0 = r9
            r1 = r12
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 0
            r1 = 0
            xbc r2 = r9.d(r10)     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7b
            boolean r3 = r12.B0     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7b
            if (r3 != 0) goto L6e
            r12.j(r0)
            return r2
        L6e:
            defpackage.nze.c(r2)     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7b
            java.io.IOException r2 = new java.io.IOException     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7b
            java.lang.String r3 = "Canceled"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7b
            throw r2     // Catch: java.lang.Throwable -> L79 java.io.IOException -> L7b
        L79:
            r2 = move-exception
            goto L91
        L7b:
            r1 = move-exception
            r2 = 1
            java.io.IOException r1 = r12.j(r1)     // Catch: java.lang.Throwable -> L8b
            if (r1 != 0) goto L90
            java.lang.NullPointerException r1 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L8b
            java.lang.String r3 = "null cannot be cast to non-null type kotlin.Throwable"
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L8b
            throw r1     // Catch: java.lang.Throwable -> L8b
        L8b:
            r1 = move-exception
            r11 = r2
            r2 = r1
            r1 = r11
            goto L91
        L90:
            throw r1     // Catch: java.lang.Throwable -> L8b
        L91:
            if (r1 != 0) goto L96
            r12.j(r0)
        L96:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y0c.h():xbc");
    }

    public final IOException i(pd pdVar, boolean z, boolean z2, IOException iOException) {
        boolean z3;
        boolean z4;
        if (!pdVar.equals(this.C0)) {
            return iOException;
        }
        synchronized (this) {
            z3 = false;
            if (z) {
                try {
                    if (!this.y0) {
                        if (z2 || !this.z0) {
                            z4 = false;
                        }
                    }
                    if (z) {
                        this.y0 = false;
                    }
                    if (z2) {
                        this.z0 = false;
                    }
                    boolean z5 = this.y0;
                    boolean z6 = (z5 || this.z0) ? false : true;
                    if (!z5 && !this.z0) {
                        if (!this.A0) {
                            z3 = true;
                        }
                    }
                    z4 = z3;
                    z3 = z6;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (z2) {
                }
                z4 = false;
            }
        }
        if (z3) {
            this.C0 = null;
            c1c c1cVar = this.Z;
            if (c1cVar != null) {
                synchronized (c1cVar) {
                    c1cVar.l++;
                }
            }
        }
        return z4 ? c(iOException) : iOException;
    }

    public final IOException j(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.A0) {
                this.A0 = false;
                if (!this.y0) {
                    if (!this.z0) {
                        z = true;
                    }
                }
            }
        }
        return z ? c(iOException) : iOException;
    }

    public final Socket k() {
        c1c c1cVar = this.Z;
        byte[] bArr = nze.a;
        ArrayList arrayList = c1cVar.o;
        Iterator it = arrayList.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (hhd.f((y0c) ((Reference) it.next()).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            throw new IllegalStateException("Check failed.".toString());
        }
        arrayList.remove(i);
        this.Z = null;
        if (arrayList.isEmpty()) {
            c1cVar.p = System.nanoTime();
            d1c d1cVar = this.a;
            d1cVar.getClass();
            byte[] bArr2 = nze.a;
            boolean z = c1cVar.i;
            hee heeVar = (hee) d1cVar.c;
            if (z || d1cVar.b == 0) {
                c1cVar.i = true;
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) d1cVar.e;
                concurrentLinkedQueue.remove(c1cVar);
                if (concurrentLinkedQueue.isEmpty()) {
                    heeVar.a();
                }
                return c1cVar.c;
            }
            heeVar.c((el6) d1cVar.d, 0L);
        }
        return null;
    }
}
