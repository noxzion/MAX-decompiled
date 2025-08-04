package defpackage;

/* loaded from: classes.dex */
public final class x94 {
    public final String a;
    public int b;
    public long c;
    public final se8 d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ y94 g;

    public x94(y94 y94Var, String str, int i, se8 se8Var) {
        this.g = y94Var;
        this.a = str;
        this.b = i;
        this.c = se8Var == null ? -1L : se8Var.d;
        if (se8Var == null || !se8Var.b()) {
            return;
        }
        this.d = se8Var;
    }

    public final boolean a(gd gdVar) {
        se8 se8Var = gdVar.d;
        if (se8Var == null) {
            return this.b != gdVar.c;
        }
        long j = this.c;
        if (j == -1) {
            return false;
        }
        if (se8Var.d > j) {
            return true;
        }
        se8 se8Var2 = this.d;
        if (se8Var2 == null) {
            return false;
        }
        vje vjeVar = gdVar.b;
        int iB = vjeVar.b(se8Var.a);
        int iB2 = vjeVar.b(se8Var2.a);
        if (se8Var.d < se8Var2.d || iB < iB2) {
            return false;
        }
        if (iB > iB2) {
            return true;
        }
        boolean zB = se8Var.b();
        int i = se8Var2.b;
        if (!zB) {
            int i2 = se8Var.e;
            return i2 == -1 || i2 > i;
        }
        int i3 = se8Var.b;
        if (i3 > i) {
            return true;
        }
        if (i3 == i) {
            if (se8Var.c > se8Var2.c) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(vje vjeVar, vje vjeVar2) {
        int i = this.b;
        if (i < vjeVar.p()) {
            y94 y94Var = this.g;
            vjeVar.o(i, y94Var.a);
            tje tjeVar = y94Var.a;
            for (int i2 = tjeVar.n; i2 <= tjeVar.o; i2++) {
                int iB = vjeVar2.b(vjeVar.m(i2));
                if (iB != -1) {
                    i = vjeVar2.g(iB, y94Var.b, false).c;
                    break;
                }
            }
            i = -1;
        } else if (i >= vjeVar2.p()) {
            i = -1;
        }
        this.b = i;
        if (i == -1) {
            return false;
        }
        se8 se8Var = this.d;
        return se8Var == null || vjeVar2.b(se8Var.a) != -1;
    }
}
