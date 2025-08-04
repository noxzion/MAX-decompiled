package defpackage;

/* loaded from: classes.dex */
public final class m0a {
    public final int a;
    public final l0a b;
    public final int c;
    public final String d;
    public final int e;

    public m0a(int i, l0a l0aVar, int i2, String str, int i3) {
        this.a = i;
        this.b = l0aVar;
        this.c = i2;
        this.d = str;
        this.e = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0a)) {
            return false;
        }
        m0a m0aVar = (m0a) obj;
        return this.a == m0aVar.a && hhd.f(this.b, m0aVar.b) && this.c == m0aVar.c && hhd.f(this.d, m0aVar.d) && this.e == m0aVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + me4.d(c3d.d(this.c, (this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31, 31), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Item(title=");
        sb.append(this.a);
        sb.append(", icon=");
        sb.append(this.b);
        sb.append(", screenId=");
        sb.append(this.c);
        sb.append(", tag=");
        sb.append(this.d);
        sb.append(", bottomBarItemId=");
        return wn6.j(sb, this.e, ")");
    }
}
