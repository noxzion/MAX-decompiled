package defpackage;

/* loaded from: classes2.dex */
public final class sz0 {
    public final /* synthetic */ int a;
    public final int b;
    public final long c;

    public /* synthetic */ sz0(long j, int i, int i2, boolean z) {
        this.a = i2;
        this.b = i;
        this.c = j;
    }

    public static sz0 b(q74 q74Var, yze yzeVar) {
        q74Var.r(yzeVar.a, 0, 8, false);
        yzeVar.H(0);
        return new sz0(yzeVar.m(), yzeVar.h(), 7, false);
    }

    public static sz0 c(r74 r74Var, ija ijaVar) {
        r74Var.r(ijaVar.a, 0, 8, false);
        ijaVar.G(0);
        return new sz0(ijaVar.l(), ijaVar.g(), 8, false);
    }

    public boolean a() {
        switch (this.a) {
            case 4:
                int i = this.b;
                if (i == 0 || i == 1) {
                }
                break;
            default:
                int i2 = this.b;
                if (i2 == 0 || i2 == 1) {
                }
                break;
        }
        return true;
    }

    public sz0(int i, long j, boolean z) {
        this.a = 0;
        this.c = j;
        this.b = i;
    }

    public sz0(int i, int i2, long j) {
        this.a = i2;
        switch (i2) {
            case 3:
                oyb.d(j >= 0);
                this.b = i;
                this.c = j;
                break;
            default:
                swb.e(j >= 0);
                this.b = i;
                this.c = j;
                break;
        }
    }
}
