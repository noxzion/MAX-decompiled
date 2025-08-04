package defpackage;

/* loaded from: classes2.dex */
public final class qv3 implements pg7 {
    public final int a;
    public final int b;
    public final mge c;

    public qv3(int i, int i2, hge hgeVar) {
        this.a = i;
        this.b = i2;
        this.c = hgeVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qv3)) {
            return false;
        }
        qv3 qv3Var = (qv3) obj;
        return this.a == qv3Var.a && this.b == qv3Var.b && hhd.f(this.c, qv3Var.c);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return this.a;
    }

    public final int hashCode() {
        return this.c.hashCode() + c3d.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return kca.n;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreateButton(id=");
        sb.append(this.a);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", text=");
        return me4.k(sb, this.c, ")");
    }
}
