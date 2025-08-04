package defpackage;

/* loaded from: classes.dex */
public final class h71 {
    public final int a;
    public final int b;
    public final g71 c;

    public h71(int i, int i2, g71 g71Var) {
        this.a = i;
        this.b = i2;
        this.c = g71Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h71)) {
            return false;
        }
        h71 h71Var = (h71) obj;
        return this.a == h71Var.a && this.b == h71Var.b && this.c == h71Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + c3d.d(0, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "CallHistoryTabState(id=" + this.a + ", nameRes=" + this.b + ", count=0, type=" + this.c + ")";
    }
}
