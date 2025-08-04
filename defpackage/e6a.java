package defpackage;

/* loaded from: classes2.dex */
public final class e6a {
    public final String a;
    public final p7c b;
    public final p7c c;
    public final int d;
    public final int e;

    public e6a(String str, p7c p7cVar, p7c p7cVar2, int i, int i2) {
        p7cVar = (i2 & 2) != 0 ? null : p7cVar;
        p7cVar2 = (i2 & 4) != 0 ? null : p7cVar2;
        i = (i2 & 16) != 0 ? 8192 : i;
        this.a = str;
        this.b = p7cVar;
        this.c = p7cVar2;
        this.d = 50;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e6a)) {
            return false;
        }
        e6a e6aVar = (e6a) obj;
        return hhd.f(this.a, e6aVar.a) && hhd.f(this.b, e6aVar.b) && hhd.f(this.c, e6aVar.c) && this.d == e6aVar.d && this.e == e6aVar.e;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        p7c p7cVar = this.b;
        int iHashCode2 = (iHashCode + (p7cVar == null ? 0 : p7cVar.hashCode())) * 31;
        p7c p7cVar2 = this.c;
        return Integer.hashCode(this.e) + c3d.d(this.d, (iHashCode2 + (p7cVar2 != null ? p7cVar2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Target(logName=");
        sb.append(this.a);
        sb.append(", includedTags=");
        sb.append(this.b);
        sb.append(", excludedTags=");
        sb.append(this.c);
        sb.append(", maxBufferEntriesCount=");
        sb.append(this.d);
        sb.append(", sizeLimitKb=");
        return wn6.j(sb, this.e, ")");
    }
}
