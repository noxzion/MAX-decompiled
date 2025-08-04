package defpackage;

/* loaded from: classes2.dex */
public final class ybb extends mcb {
    public final int a;
    public final int b;
    public final int c;

    public ybb(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ybb)) {
            return false;
        }
        ybb ybbVar = (ybb) obj;
        return this.a == ybbVar.a && kjd.p(this.b, ybbVar.b);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 64;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return this.c;
    }

    public final String toString() {
        return "Admins(count=" + this.a + ", itemViewType=" + kjd.P(this.b) + ")";
    }
}
