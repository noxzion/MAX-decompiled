package defpackage;

import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public final class fid implements e75 {
    public int X;
    public i75 Y;
    public bpe Z;
    public final int a;
    public final int b;
    public final String c;
    public int o;

    public fid(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        this.Y = i75Var;
        bpe bpeVarMo130B = i75Var.mo130B(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, 4);
        this.Z = bpeVarMo130B;
        uu5 uu5Var = new uu5();
        uu5Var.m = c49.l(this.c);
        bpeVarMo130B.e(new xu5(uu5Var));
        this.Y.w();
        this.Y.M(new mid());
        this.X = 1;
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        if (j == 0 || this.X == 1) {
            this.X = 1;
            this.o = 0;
        }
    }

    @Override // defpackage.e75
    public final int g(g75 g75Var, le4 le4Var) {
        int i = this.X;
        if (i != 1) {
            if (i == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        bpe bpeVar = this.Z;
        bpeVar.getClass();
        int iC = bpeVar.c(g75Var, LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY, true);
        if (iC == -1) {
            this.X = 2;
            this.Z.a(0L, 1, this.o, 0, null);
            this.o = 0;
        } else {
            this.o += iC;
        }
        return 0;
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) {
        int i = this.b;
        int i2 = this.a;
        oyb.k((i2 == -1 || i == -1) ? false : true);
        ija ijaVar = new ija(i);
        ((r74) g75Var).r(ijaVar.a, 0, i, false);
        return ijaVar.A() == i2;
    }

    @Override // defpackage.e75
    public final void release() {
    }
}
