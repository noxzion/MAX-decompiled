package defpackage;

/* loaded from: classes.dex */
public final class xc0 implements e75 {
    public int A0;
    public long B0;
    public long C0;
    public int D0;
    public boolean E0;
    public int X;
    public i75 Y;
    public yc0 Z;
    public final ija a;
    public final x3 b;
    public final boolean c;
    public final s1e o;
    public long w0;
    public dy2[] x0;
    public long y0;
    public dy2 z0;

    public xc0(int i, s1e s1eVar) {
        this.o = s1eVar;
        this.c = (i & 1) == 0;
        this.a = new ija(12);
        this.b = new x3();
        this.Y = new om3();
        this.x0 = new dy2[0];
        this.B0 = -1L;
        this.C0 = -1L;
        this.A0 = -1;
        this.w0 = -9223372036854775807L;
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.X = 0;
        if (this.c) {
            i75Var = new it4(i75Var, this.o);
        }
        this.Y = i75Var;
        this.y0 = -1L;
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        this.y0 = -1L;
        this.z0 = null;
        for (dy2 dy2Var : this.x0) {
            if (dy2Var.j == 0) {
                dy2Var.h = 0;
            } else {
                dy2Var.h = dy2Var.l[oze.f(dy2Var.k, j, true)];
            }
        }
        if (j != 0) {
            this.X = 6;
        } else if (this.x0.length == 0) {
            this.X = 0;
        } else {
            this.X = 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0108  */
    @Override // defpackage.e75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g(defpackage.g75 r29, defpackage.le4 r30) throws androidx.media3.common.ParserException, java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instructions count: 1078
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xc0.g(g75, le4):int");
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) {
        ija ijaVar = this.a;
        ((r74) g75Var).r(ijaVar.a, 0, 12, false);
        ijaVar.G(0);
        if (ijaVar.i() != 1179011410) {
            return false;
        }
        ijaVar.H(4);
        return ijaVar.i() == 541677121;
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
