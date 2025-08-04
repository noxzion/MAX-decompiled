package defpackage;

/* loaded from: classes.dex */
public final class j45 implements jza {
    public j45 a;
    public j45 b;

    @Override // defpackage.jza
    public final void a(int i, Object obj) {
        if (i == 7) {
            this.a = (j45) obj;
        } else if (i == 8) {
            this.b = (j45) obj;
        } else {
            if (i != 10000) {
                return;
            }
            hr1.r(obj);
        }
    }

    public final void b(long j, float[] fArr) {
        j45 j45Var = this.b;
        if (j45Var != null) {
            j45Var.b(j, fArr);
        }
    }

    public final void c() {
        j45 j45Var = this.b;
        if (j45Var != null) {
            j45Var.c();
        }
    }

    public final void d(long j, long j2) {
        j45 j45Var = this.a;
        if (j45Var != null) {
            j45Var.d(j, j2);
        }
    }
}
