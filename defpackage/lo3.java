package defpackage;

/* loaded from: classes.dex */
public final class lo3 implements pg7 {
    public final int a;
    public final Integer b;
    public final int c = p2a.o;

    public lo3(int i, int i2, int i3, Integer num) {
        this.a = i3;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lo3)) {
            return false;
        }
        lo3 lo3Var = (lo3) obj;
        lo3Var.getClass();
        int i = phc.a;
        int i2 = q2a.a;
        return this.a == lo3Var.a && hhd.f(this.b, lo3Var.b);
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return pg7Var instanceof lo3;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 0L;
    }

    public final int hashCode() {
        int iD = c3d.d(this.a, c3d.d(q2a.r, Integer.hashCode(phc.J0) * 31, 31), 31);
        Integer num = this.b;
        return iD + (num == null ? 0 : num.hashCode());
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.c;
    }

    @Override // defpackage.pg7
    public final Object n(Object obj) {
        pg7 pg7Var = (pg7) obj;
        lo3 lo3Var = pg7Var instanceof lo3 ? (lo3) pg7Var : null;
        if (lo3Var == null) {
            return null;
        }
        Integer num = this.b;
        Integer num2 = lo3Var.b;
        if (hhd.f(num2, num)) {
            return null;
        }
        return new ko3(num2);
    }

    public final String toString() {
        return "ContactsEmptySearchResultItem(iconRes=" + phc.J0 + ", titleRes=" + q2a.r + ", descriptionRes=" + this.a + ", buttonTitleRes=" + this.b + ")";
    }
}
