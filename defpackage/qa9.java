package defpackage;

/* loaded from: classes2.dex */
public final class qa9 {
    public final pa9 b;
    public o10 c;
    public long d;
    public boolean e;
    public boolean f;
    public final h30 a = (h30) ((o2a) vl.b()).getAccessor().c(h30.class);
    public boolean g = true;

    public qa9(pa9 pa9Var) {
        this.b = pa9Var;
    }

    public final void a() {
        o10 o10Var;
        if (this.g) {
            long j = this.d;
            if (j == 0 || (o10Var = this.c) == null) {
                return;
            }
            if (o10Var.c()) {
                o10Var.j.getClass();
            }
            this.c = o10Var;
            this.d = j;
            boolean z = false;
            this.g = false;
            h30 h30Var = this.a;
            if (h30Var.c.p(j)) {
                boolean z2 = this.f;
                nb9 nb9Var = h30Var.c;
                if (!z2 && nb9Var.p(0L) && nb9Var.y) {
                    this.b.g();
                    return;
                }
                if (nb9Var.p(0L) && nb9Var.x) {
                    z = true;
                }
                if (z) {
                    this.f = true;
                    if (this.e) {
                        return;
                    }
                    nb9Var.o();
                    return;
                }
                if ((nb9Var.p(this.d) && nb9Var.w) || (nb9Var.p(0L) && nb9Var.y)) {
                    this.f = true;
                }
            }
        }
    }
}
