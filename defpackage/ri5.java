package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class ri5 extends lzd {
    public ti5 o;
    public tx p;

    @Override // defpackage.lzd
    public final long b(ija ijaVar) {
        byte[] bArr = ijaVar.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            ijaVar.H(4);
            ijaVar.B();
        }
        int iE = ct0.E(i, ijaVar);
        ijaVar.G(0);
        return iE;
    }

    @Override // defpackage.lzd
    public final boolean d(ija ijaVar, long j, j1c j1cVar) {
        byte[] bArr = ijaVar.a;
        ti5 ti5Var = this.o;
        if (ti5Var == null) {
            ti5 ti5Var2 = new ti5(bArr, 17, 1);
            this.o = ti5Var2;
            j1cVar.b = ti5Var2.e(Arrays.copyOfRange(bArr, 9, ijaVar.c), null);
            return true;
        }
        byte b = bArr[0];
        if ((b & Byte.MAX_VALUE) != 3) {
            if (b != -1) {
                return true;
            }
            tx txVar = this.p;
            if (txVar != null) {
                txVar.b = j;
                j1cVar.c = txVar;
            }
            ((xu5) j1cVar.b).getClass();
            return false;
        }
        afc afcVarY = mt0.y(ijaVar);
        ti5 ti5Var3 = new ti5(ti5Var.b, ti5Var.c, ti5Var.d, ti5Var.e, ti5Var.f, ti5Var.h, ti5Var.i, ti5Var.k, afcVarY, (a39) ti5Var.m);
        this.o = ti5Var3;
        tx txVar2 = new tx(3);
        txVar2.o = ti5Var3;
        txVar2.X = afcVarY;
        txVar2.b = -1L;
        txVar2.c = -1L;
        this.p = txVar2;
        return true;
    }

    @Override // defpackage.lzd
    public final void f(boolean z) {
        super.f(z);
        if (z) {
            this.o = null;
            this.p = null;
        }
    }
}
