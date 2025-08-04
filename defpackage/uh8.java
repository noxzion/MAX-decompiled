package defpackage;

/* loaded from: classes.dex */
public final class uh8 implements cw9 {
    public final yh7 a;
    public final cw9 b;
    public int c = -1;

    public uh8(yh7 yh7Var, cw9 cw9Var) {
        this.a = yh7Var;
        this.b = cw9Var;
    }

    @Override // defpackage.cw9
    public final void a(Object obj) {
        int i = this.c;
        int i2 = this.a.g;
        if (i != i2) {
            this.c = i2;
            this.b.a(obj);
        }
    }

    public final void b() {
        this.a.f(this);
    }
}
