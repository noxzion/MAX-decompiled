package defpackage;

/* loaded from: classes2.dex */
public final class ozb {
    public final ryb a;
    public final long b;
    public final long c;
    public final String d;
    public final boolean e;

    public ozb(ryb rybVar, long j, long j2, String str, boolean z) {
        this.a = rybVar;
        this.b = j;
        this.c = j2;
        this.d = str;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ozb)) {
            return false;
        }
        ozb ozbVar = (ozb) obj;
        return hhd.f(this.a, ozbVar.a) && this.b == ozbVar.b && this.c == ozbVar.c && hhd.f(this.d, ozbVar.d) && this.e == ozbVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + me4.d(sxe.m(sxe.m(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AddReaction(selfReaction=");
        sb.append((Object) this.a);
        sb.append(", msgLocalId=");
        sb.append(this.b);
        sb.append(", msgTime=");
        sb.append(this.c);
        sb.append(", effectLottieUrl=");
        sb.append(this.d);
        sb.append(", checkIsVisibleInWindow=");
        return hr1.j(sb, this.e, ")");
    }
}
