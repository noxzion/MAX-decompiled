package defpackage;

/* loaded from: classes2.dex */
public final class kea {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d = false;

    public kea(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kea)) {
            return false;
        }
        kea keaVar = (kea) obj;
        return this.a == keaVar.a && this.b == keaVar.b && this.c == keaVar.c && this.d == keaVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuItem(id=");
        sb.append(this.a);
        sb.append(", titleRes=");
        sb.append(this.b);
        sb.append(", iconRes=");
        sb.append(this.c);
        sb.append(", isDisabled=");
        return hr1.j(sb, this.d, ")");
    }
}
