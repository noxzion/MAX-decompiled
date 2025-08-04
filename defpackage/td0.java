package defpackage;

/* loaded from: classes2.dex */
public final class td0 {
    public final int a;
    public final int b;
    public final int c;

    public td0(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof td0)) {
            return false;
        }
        td0 td0Var = (td0) obj;
        return this.a == td0Var.a && this.b == td0Var.b && this.c == td0Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + c3d.d(this.b, c3d.d(-592138, c3d.d(-16745729, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackgroundLocalColors(tabBarPrimary=");
        sb.append(this.a);
        sb.append(", chipsActive=-16745729, chipsDefault=-592138, topBarPrimary=");
        sb.append(this.b);
        sb.append(", topBarSecondary=");
        return wn6.j(sb, this.c, ")");
    }
}
