package defpackage;

/* loaded from: classes2.dex */
public final class rjb {
    public static final xb4 g = new xb4(14);
    public final qjb a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;
    public final boolean f;

    public rjb(qjb qjbVar, int i, int i2, int i3, long j, boolean z) {
        this.a = qjbVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = j;
        this.f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rjb)) {
            return false;
        }
        rjb rjbVar = (rjb) obj;
        return this.a == rjbVar.a && this.b == rjbVar.b && this.c == rjbVar.c && this.d == rjbVar.d && this.e == rjbVar.e && this.f == rjbVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + sxe.m(c3d.d(this.d, c3d.d(this.c, c3d.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Quality(quality=");
        sb.append(this.a);
        sb.append(", width=");
        sb.append(this.b);
        sb.append(", height=");
        sb.append(this.c);
        sb.append(", bitrate=");
        sb.append(this.d);
        sb.append(", size=");
        sb.append(this.e);
        sb.append(", isOriginal=");
        return hr1.j(sb, this.f, ")");
    }
}
