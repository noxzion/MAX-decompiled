package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class qi5 extends lzd {
    public ti5 o;
    public tx p;

    @Override // defpackage.lzd
    public final long c(yze yzeVar) {
        byte[] bArr = yzeVar.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            yzeVar.I(4);
            yzeVar.D();
        }
        int iK = z3d.K(i, yzeVar);
        yzeVar.H(0);
        return iK;
    }

    @Override // defpackage.lzd
    public final boolean e(yze yzeVar, long j, v2b v2bVar) {
        byte[] bArr = yzeVar.a;
        ti5 ti5Var = this.o;
        if (ti5Var == null) {
            ti5 ti5Var2 = new ti5(bArr, 17, 0);
            this.o = ti5Var2;
            v2bVar.b = ti5Var2.d(Arrays.copyOfRange(bArr, 9, yzeVar.c), null);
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
                v2bVar.c = txVar;
            }
            ((vu5) v2bVar.b).getClass();
            return false;
        }
        b2b b2bVarG = gt0.G(yzeVar);
        ti5 ti5Var3 = new ti5(ti5Var.b, ti5Var.c, ti5Var.d, ti5Var.e, ti5Var.f, ti5Var.h, ti5Var.i, ti5Var.k, b2bVarG, (y29) ti5Var.m);
        this.o = ti5Var3;
        tx txVar2 = new tx(2);
        txVar2.o = ti5Var3;
        txVar2.X = b2bVarG;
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
