package defpackage;

/* loaded from: classes.dex */
public final class urc implements yrc {
    public static final urc e = new urc(0, 0, false, false);
    public final int a;
    public final int b;
    public final boolean c;
    public final boolean d;

    public urc(int i, int i2, boolean z, boolean z2) {
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof urc)) {
            return false;
        }
        urc urcVar = (urc) obj;
        return this.a == urcVar.a && this.b == urcVar.b && this.c == urcVar.c && this.d == urcVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + th2.f(c3d.d(this.b, Integer.hashCode(this.a) * 31, 31), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Active(totalMessages=");
        sb.append(this.a);
        sb.append(", selectMessagePosition=");
        sb.append(this.b);
        sb.append(", hasPrev=");
        sb.append(this.c);
        sb.append(", hasAfter=");
        return hr1.j(sb, this.d, ")");
    }
}
