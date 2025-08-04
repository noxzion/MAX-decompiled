package defpackage;

/* loaded from: classes.dex */
public abstract class xh7 {
    public final cw9 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ yh7 o;

    public xh7(yh7 yh7Var, cw9 cw9Var) {
        this.o = yh7Var;
        this.a = cw9Var;
    }

    public final void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        int i = z ? 1 : -1;
        yh7 yh7Var = this.o;
        int i2 = yh7Var.c;
        yh7Var.c = i + i2;
        if (!yh7Var.d) {
            yh7Var.d = true;
            while (true) {
                try {
                    int i3 = yh7Var.c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        yh7Var.g();
                    } else if (z3) {
                        yh7Var.h();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    yh7Var.d = false;
                    throw th;
                }
            }
            yh7Var.d = false;
        }
        if (this.b) {
            yh7Var.c(this);
        }
    }

    public void b() {
    }

    public boolean c(nc7 nc7Var) {
        return false;
    }

    public abstract boolean d();
}
