package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class uo5 implements e75 {
    public int A0;
    public long B0;
    public boolean C0;
    public i60 D0;
    public v8f E0;
    public final poc X;
    public i75 Y;
    public int Z;
    public final ija a = new ija(4);
    public final ija b = new ija(9);
    public final ija c = new ija(11);
    public final ija o = new ija();
    public boolean w0;
    public long x0;
    public int y0;
    public int z0;

    public uo5() {
        poc pocVar = new poc(11, new qh4());
        pocVar.c = -9223372036854775807L;
        pocVar.o = new long[0];
        pocVar.X = new long[0];
        this.X = pocVar;
        this.Z = 1;
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.Y = i75Var;
    }

    public final ija a(r74 r74Var) throws EOFException, InterruptedIOException {
        int i = this.A0;
        ija ijaVar = this.o;
        byte[] bArr = ijaVar.a;
        if (i > bArr.length) {
            ijaVar.E(0, new byte[Math.max(bArr.length * 2, i)]);
        } else {
            ijaVar.G(0);
        }
        ijaVar.F(this.A0);
        r74Var.i(ijaVar.a, 0, this.A0, false);
        return ijaVar;
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        if (j == 0) {
            this.Z = 1;
            this.w0 = false;
        } else {
            this.Z = 3;
        }
        this.y0 = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0006 A[SYNTHETIC] */
    @Override // defpackage.e75
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int g(defpackage.g75 r16, defpackage.le4 r17) throws java.io.EOFException, java.io.InterruptedIOException {
        /*
            Method dump skipped, instructions count: 405
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uo5.g(g75, le4):int");
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) throws EOFException, InterruptedIOException {
        ija ijaVar = this.a;
        ((r74) g75Var).r(ijaVar.a, 0, 3, false);
        ijaVar.G(0);
        if (ijaVar.x() != 4607062) {
            return false;
        }
        r74 r74Var = (r74) g75Var;
        r74Var.r(ijaVar.a, 0, 2, false);
        ijaVar.G(0);
        if ((ijaVar.A() & 250) != 0) {
            return false;
        }
        r74Var.r(ijaVar.a, 0, 4, false);
        ijaVar.G(0);
        int iG = ijaVar.g();
        r74Var.Y = 0;
        r74Var.b(iG, false);
        r74Var.r(ijaVar.a, 0, 4, false);
        ijaVar.G(0);
        return ijaVar.g() == 0;
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
