package defpackage;

/* loaded from: classes2.dex */
public final class xbb extends ncb {
    public final int a;
    public final u16 b;
    public final nge c;
    public final int o;

    public xbb(int i, nge ngeVar, int i2) {
        qq9 qq9Var = new qq9(21);
        ngeVar = (i2 & 4) != 0 ? nte.t : ngeVar;
        this.a = i;
        this.b = qq9Var;
        this.c = ngeVar;
        this.o = 4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xbb)) {
            return false;
        }
        xbb xbbVar = (xbb) obj;
        return this.a == xbbVar.a && hhd.f(this.b, xbbVar.b) && hhd.f(this.c, xbbVar.c);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 4;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.o;
    }

    public final String toString() {
        return "Section(title=" + this.a + ", textColor=" + this.b + ", typography=" + this.c + ")";
    }
}
