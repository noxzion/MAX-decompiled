package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* loaded from: classes.dex */
public final class ad0 implements e75 {
    public final /* synthetic */ int a;
    public final ija b;
    public final fid c;

    public ad0(int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = new ija(4);
                this.c = new fid(-1, -1, "image/heif");
                break;
            case 2:
                this.b = new ija(4);
                this.c = new fid(-1, -1, "image/webp");
                break;
            default:
                this.b = new ija(4);
                this.c = new fid(-1, -1, "image/avif");
                break;
        }
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    @Override // defpackage.e75
    public final void S(i75 i75Var) {
        switch (this.a) {
            case 0:
                this.c.S(i75Var);
                break;
            case 1:
                this.c.S(i75Var);
                break;
            default:
                this.c.S(i75Var);
                break;
        }
    }

    @Override // defpackage.e75
    public final void d(long j, long j2) {
        switch (this.a) {
            case 0:
                this.c.d(j, j2);
                break;
            case 1:
                this.c.d(j, j2);
                break;
            default:
                this.c.d(j, j2);
                break;
        }
    }

    @Override // defpackage.e75
    public final int g(g75 g75Var, le4 le4Var) {
        switch (this.a) {
        }
        return this.c.g(g75Var, le4Var);
    }

    @Override // defpackage.e75
    public final boolean n(g75 g75Var) throws EOFException, InterruptedIOException {
        switch (this.a) {
            case 0:
                ((r74) g75Var).b(4, false);
                r74 r74Var = (r74) g75Var;
                ija ijaVar = this.b;
                ijaVar.D(4);
                r74Var.r(ijaVar.a, 0, 4, false);
                if (ijaVar.w() == 1718909296) {
                    ijaVar.D(4);
                    r74Var.r(ijaVar.a, 0, 4, false);
                    if (ijaVar.w() == 1635150182) {
                    }
                }
                break;
            case 1:
                ((r74) g75Var).b(4, false);
                r74 r74Var2 = (r74) g75Var;
                ija ijaVar2 = this.b;
                ijaVar2.D(4);
                r74Var2.r(ijaVar2.a, 0, 4, false);
                if (ijaVar2.w() == 1718909296) {
                    ijaVar2.D(4);
                    r74Var2.r(ijaVar2.a, 0, 4, false);
                    if (ijaVar2.w() == 1751476579) {
                    }
                }
                break;
            default:
                ija ijaVar3 = this.b;
                ijaVar3.D(4);
                ((r74) g75Var).r(ijaVar3.a, 0, 4, false);
                if (ijaVar3.w() == 1380533830) {
                    r74 r74Var3 = (r74) g75Var;
                    r74Var3.b(4, false);
                    ijaVar3.D(4);
                    r74Var3.r(ijaVar3.a, 0, 4, false);
                    if (ijaVar3.w() == 1464156752) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // defpackage.e75
    public final void release() {
        int i = this.a;
    }
}
