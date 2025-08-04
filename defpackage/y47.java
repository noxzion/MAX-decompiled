package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class y47 implements e75 {
    public int X;
    public p69 Z;
    public i75 b;
    public int c;
    public int o;
    public g75 w0;
    public xw2 x0;
    public q79 y0;
    public final ija a = new ija(6);
    public long Y = -1;

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.b = i75Var;
    }

    public final void a() {
        i75 i75Var = this.b;
        i75Var.getClass();
        i75Var.w();
        this.b.M(new wc0(-9223372036854775807L));
        this.c = 6;
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        if (j == 0) {
            this.c = 0;
            this.y0 = null;
        } else if (this.c == 5) {
            q79 q79Var = this.y0;
            q79Var.getClass();
            q79Var.d(j, j2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0188  */
    @Override // defpackage.e75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g(defpackage.g75 r26, defpackage.le4 r27) throws androidx.media3.common.ParserException, java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instructions count: 485
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y47.g(g75, le4):int");
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) throws EOFException, InterruptedIOException {
        r74 r74Var = (r74) g75Var;
        ija ijaVar = this.a;
        ijaVar.D(2);
        r74Var.r(ijaVar.a, 0, 2, false);
        if (ijaVar.A() != 65496) {
            return false;
        }
        ijaVar.D(2);
        r74Var.r(ijaVar.a, 0, 2, false);
        int iA = ijaVar.A();
        this.o = iA;
        if (iA == 65504) {
            ijaVar.D(2);
            r74Var.r(ijaVar.a, 0, 2, false);
            r74 r74Var2 = (r74) g75Var;
            r74Var2.b(ijaVar.A() - 2, false);
            ijaVar.D(2);
            r74Var2.r(ijaVar.a, 0, 2, false);
            this.o = ijaVar.A();
        }
        if (this.o != 65505) {
            return false;
        }
        r74Var.b(2, false);
        ijaVar.D(6);
        ((r74) g75Var).r(ijaVar.a, 0, 6, false);
        return ijaVar.w() == 1165519206 && ijaVar.A() == 0;
    }

    @Override // defpackage.e75
    public final void release() {
        q79 q79Var = this.y0;
        if (q79Var != null) {
            q79Var.getClass();
        }
    }
}
