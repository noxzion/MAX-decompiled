package defpackage;

/* loaded from: classes2.dex */
public final class szb {
    public final long a;
    public final String b;
    public final ryb c;

    public szb(long j, ryb rybVar, String str) {
        this.a = j;
        this.b = str;
        this.c = rybVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof szb)) {
            return false;
        }
        szb szbVar = (szb) obj;
        return this.a == szbVar.a && hhd.f(this.b, szbVar.b) && hhd.f(this.c, szbVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + me4.d(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "PlayingState(msgId=" + this.a + ", url=" + this.b + ", reaction=" + ((Object) this.c) + ")";
    }
}
