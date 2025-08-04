package defpackage;

/* loaded from: classes.dex */
public final class zi5 {
    public final mv4 a;
    public final yi5 b;

    public zi5(lk9 lk9Var, h0b h0bVar) {
        if (!(h0bVar.d > 0)) {
            throw new IllegalArgumentException();
        }
        this.b = new yi5(lk9Var, h0bVar, mk9.j());
        this.a = new mv4(14, this);
    }

    public final t54 a(int i) {
        return e13.p0((byte[]) this.b.get(i), this.a, e13.Y);
    }
}
