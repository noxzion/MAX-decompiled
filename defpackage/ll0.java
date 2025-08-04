package defpackage;

/* loaded from: classes.dex */
public abstract class ll0 {
    public final /* synthetic */ int a = 0;
    public final int b;
    public final Object c;
    public final Object d;
    public Object e;

    public ll0(gl0 gl0Var, jl0 jl0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.d = jl0Var;
        this.b = i;
        this.c = new dl0(gl0Var, j, j2, j3, j4, j5);
    }

    public static int c(q74 q74Var, long j, le4 le4Var) {
        if (j == q74Var.o) {
            return 0;
        }
        le4Var.a = j;
        return 1;
    }

    public static int d(r74 r74Var, long j, le4 le4Var) {
        if (j == r74Var.o) {
            return 0;
        }
        le4Var.a = j;
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d5, code lost:
    
        return c(r28, r8, r29);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int a(defpackage.q74 r28, defpackage.le4 r29) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll0.a(q74, le4):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d5, code lost:
    
        return d(r28, r8, r29);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int b(defpackage.r74 r28, defpackage.le4 r29) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll0.b(r74, le4):int");
    }

    public final void e(long j) {
        switch (this.a) {
            case 0:
                fl0 fl0Var = (fl0) this.e;
                if (fl0Var == null || fl0Var.a != j) {
                    dl0 dl0Var = (dl0) this.c;
                    this.e = new fl0(j, dl0Var.a.a(j), dl0Var.d, dl0Var.e, dl0Var.f, dl0Var.g, 0);
                    break;
                }
                break;
            default:
                fl0 fl0Var2 = (fl0) this.e;
                if (fl0Var2 == null || fl0Var2.a != j) {
                    el0 el0Var = (el0) this.c;
                    this.e = new fl0(j, el0Var.a.a(j), el0Var.o, el0Var.X, el0Var.Y, el0Var.Z, 1);
                    break;
                }
                break;
        }
    }

    public ll0(hl0 hl0Var, kl0 kl0Var, long j, long j2, long j3, long j4, long j5, int i) {
        this.d = kl0Var;
        this.b = i;
        this.c = new el0(hl0Var, j, j2, j3, j4, j5);
    }
}
