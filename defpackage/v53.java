package defpackage;

/* loaded from: classes2.dex */
public final class v53 {
    public final int a;
    public final int b;
    public final int c;

    public v53(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v53)) {
            return false;
        }
        v53 v53Var = (v53) obj;
        return this.a == v53Var.a && this.b == v53Var.b && this.c == v53Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + c3d.d(-1, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CommonStrokeColors(glass=");
        sb.append(this.a);
        sb.append(", contrast=");
        sb.append(this.b);
        sb.append(", contrastStatic=-1, separatorPrimary=");
        return wn6.j(sb, this.c, ")");
    }
}
