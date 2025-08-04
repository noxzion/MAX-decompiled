package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.io.EOFException;

/* loaded from: classes.dex */
public final class jw9 {
    public int a;
    public long b;
    public int c;
    public int d;
    public int e;
    public final int[] f;
    public final Object g;

    public jw9(int i) {
        switch (i) {
            case 1:
                this.f = new int[255];
                this.g = new ija(255);
                break;
            default:
                this.f = new int[255];
                this.g = new yze(255);
                break;
        }
    }

    public boolean a(q74 q74Var, boolean z) throws ParserException, EOFException {
        boolean zR;
        boolean zR2;
        this.a = 0;
        this.b = 0L;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        yze yzeVar = (yze) this.g;
        yzeVar.E(27);
        try {
            zR = q74Var.r(yzeVar.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            zR = false;
        }
        if (!zR || yzeVar.w() != 1332176723) {
            return false;
        }
        if (yzeVar.v() != 0) {
            if (z) {
                return false;
            }
            throw ParserException.c("unsupported bit stream revision");
        }
        this.a = yzeVar.v();
        this.b = yzeVar.k();
        yzeVar.m();
        yzeVar.m();
        yzeVar.m();
        int iV = yzeVar.v();
        this.c = iV;
        this.d = iV + 27;
        yzeVar.E(iV);
        try {
            zR2 = q74Var.r(yzeVar.a, 0, this.c, z);
        } catch (EOFException e2) {
            if (!z) {
                throw e2;
            }
            zR2 = false;
        }
        if (!zR2) {
            return false;
        }
        for (int i = 0; i < this.c; i++) {
            int iV2 = yzeVar.v();
            this.f[i] = iV2;
            this.e += iV2;
        }
        return true;
    }

    public boolean b(r74 r74Var, boolean z) throws androidx.media3.common.ParserException, EOFException {
        boolean zR;
        boolean zR2;
        this.a = 0;
        this.b = 0L;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        ija ijaVar = (ija) this.g;
        ijaVar.D(27);
        try {
            zR = r74Var.r(ijaVar.a, 0, 27, z);
        } catch (EOFException e) {
            if (!z) {
                throw e;
            }
            zR = false;
        }
        if (!zR || ijaVar.w() != 1332176723) {
            return false;
        }
        if (ijaVar.u() != 0) {
            if (z) {
                return false;
            }
            throw androidx.media3.common.ParserException.c("unsupported bit stream revision");
        }
        this.a = ijaVar.u();
        this.b = ijaVar.j();
        ijaVar.l();
        ijaVar.l();
        ijaVar.l();
        int iU = ijaVar.u();
        this.c = iU;
        this.d = iU + 27;
        ijaVar.D(iU);
        try {
            zR2 = r74Var.r(ijaVar.a, 0, this.c, z);
        } catch (EOFException e2) {
            if (!z) {
                throw e2;
            }
            zR2 = false;
        }
        if (!zR2) {
            return false;
        }
        for (int i = 0; i < this.c; i++) {
            int iU2 = ijaVar.u();
            this.f[i] = iU2;
            this.e += iU2;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if (r10 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
    
        if (r9.o >= r10) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
    
        if (r9.f() == (-1)) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean c(defpackage.q74 r9, long r10) {
        /*
            r8 = this;
            long r0 = r9.o
            long r2 = r9.s()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 != 0) goto Le
            r0 = r2
            goto Lf
        Le:
            r0 = r1
        Lf:
            defpackage.swb.e(r0)
            java.lang.Object r8 = r8.g
            yze r8 = (defpackage.yze) r8
            r0 = 4
            r8.E(r0)
        L1a:
            r3 = -1
            int r3 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r3 == 0) goto L29
            long r4 = r9.o
            r6 = 4
            long r4 = r4 + r6
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 >= 0) goto L48
        L29:
            byte[] r4 = r8.a
            boolean r4 = r9.r(r4, r1, r0, r2)     // Catch: java.io.EOFException -> L30
            goto L31
        L30:
            r4 = r1
        L31:
            if (r4 == 0) goto L48
            r8.H(r1)
            long r3 = r8.w()
            r5 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L44
            r9.Y = r1
            return r2
        L44:
            r9.z(r2)
            goto L1a
        L48:
            if (r3 == 0) goto L50
            long r4 = r9.o
            int r8 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r8 >= 0) goto L58
        L50:
            int r8 = r9.f()
            r0 = -1
            if (r8 == r0) goto L58
            goto L48
        L58:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw9.c(q74, long):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if (r10 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004e, code lost:
    
        if (r9.o >= r10) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
    
        if (r9.f(1) == (-1)) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0058, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(defpackage.r74 r9, long r10) {
        /*
            r8 = this;
            long r0 = r9.o
            long r2 = r9.s()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r1 = 0
            r2 = 1
            if (r0 != 0) goto Le
            r0 = r2
            goto Lf
        Le:
            r0 = r1
        Lf:
            defpackage.oyb.d(r0)
            java.lang.Object r8 = r8.g
            ija r8 = (defpackage.ija) r8
            r0 = 4
            r8.D(r0)
        L1a:
            r3 = -1
            int r3 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r3 == 0) goto L29
            long r4 = r9.o
            r6 = 4
            long r4 = r4 + r6
            int r4 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r4 >= 0) goto L48
        L29:
            byte[] r4 = r8.a
            boolean r4 = r9.r(r4, r1, r0, r2)     // Catch: java.io.EOFException -> L30
            goto L31
        L30:
            r4 = r1
        L31:
            if (r4 == 0) goto L48
            r8.G(r1)
            long r3 = r8.w()
            r5 = 1332176723(0x4f676753, double:6.58182753E-315)
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L44
            r9.Y = r1
            return r2
        L44:
            r9.z(r2)
            goto L1a
        L48:
            if (r3 == 0) goto L50
            long r4 = r9.o
            int r8 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r8 >= 0) goto L58
        L50:
            int r8 = r9.f(r2)
            r0 = -1
            if (r8 == r0) goto L58
            goto L48
        L58:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jw9.d(r74, long):boolean");
    }
}
