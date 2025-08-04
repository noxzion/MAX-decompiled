package defpackage;

/* loaded from: classes.dex */
public final class e9e {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;

    public e9e(int i, int i2, int i3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e9e)) {
            return false;
        }
        e9e e9eVar = (e9e) obj;
        return this.a == e9eVar.a && this.b == e9eVar.b && this.c == e9eVar.c && this.d == e9eVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + c3d.d(this.c, c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StateConfig(startIconColor=");
        sb.append(this.a);
        sb.append(", titleTextColor=");
        sb.append(this.b);
        sb.append(", endIconColor=");
        sb.append(this.c);
        sb.append(", isEndIconVisible=");
        return hr1.j(sb, this.d, ")");
    }
}
