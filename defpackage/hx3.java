package defpackage;

/* loaded from: classes.dex */
public final class hx3 implements q7 {
    public final int a;
    public final mge b;
    public final int c;

    public hx3(int i, int i2, mge mgeVar) {
        this.a = i;
        this.b = mgeVar;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hx3)) {
            return false;
        }
        hx3 hx3Var = (hx3) obj;
        return this.a == hx3Var.a && hhd.f(this.b, hx3Var.b) && this.c == hx3Var.c;
    }

    @Override // defpackage.q7
    public final int getIcon() {
        return this.a;
    }

    @Override // defpackage.q7
    public final int getId() {
        return this.c;
    }

    @Override // defpackage.q7
    public final mge getName() {
        return this.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + c3d.e(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomContextAction(icon=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", id=");
        return wn6.j(sb, this.c, ")");
    }
}
