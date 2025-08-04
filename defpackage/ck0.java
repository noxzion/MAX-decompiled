package defpackage;

/* loaded from: classes.dex */
public final class ck0 implements yg7 {
    public final yg7 a;
    public int b = 0;
    public int c = -1;
    public int o = -1;
    public Object X = null;

    public ck0(yg7 yg7Var) {
        this.a = yg7Var;
    }

    @Override // defpackage.yg7
    public final void a(int i, int i2) {
        b();
        this.a.a(i, i2);
    }

    public final void b() {
        int i = this.b;
        if (i == 0) {
            return;
        }
        yg7 yg7Var = this.a;
        if (i == 1) {
            yg7Var.d(this.c, this.o);
        } else if (i == 2) {
            yg7Var.e(this.c, this.o);
        } else if (i == 3) {
            yg7Var.f(this.c, this.o, this.X);
        }
        this.X = null;
        this.b = 0;
    }

    @Override // defpackage.yg7
    public final void d(int i, int i2) {
        int i3;
        if (this.b == 1 && i >= (i3 = this.c)) {
            int i4 = this.o;
            if (i <= i3 + i4) {
                this.o = i4 + i2;
                this.c = Math.min(i, i3);
                return;
            }
        }
        b();
        this.c = i;
        this.o = i2;
        this.b = 1;
    }

    @Override // defpackage.yg7
    public final void e(int i, int i2) {
        int i3;
        if (this.b == 2 && (i3 = this.c) >= i && i3 <= i + i2) {
            this.o += i2;
            this.c = i;
        } else {
            b();
            this.c = i;
            this.o = i2;
            this.b = 2;
        }
    }

    @Override // defpackage.yg7
    public final void f(int i, int i2, Object obj) {
        int i3;
        if (this.b == 3) {
            int i4 = this.c;
            int i5 = this.o;
            if (i <= i4 + i5 && (i3 = i + i2) >= i4 && this.X == obj) {
                this.c = Math.min(i, i4);
                this.o = Math.max(i5 + i4, i3) - this.c;
                return;
            }
        }
        b();
        this.c = i;
        this.o = i2;
        this.X = obj;
        this.b = 3;
    }
}
