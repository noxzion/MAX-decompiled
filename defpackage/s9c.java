package defpackage;

/* loaded from: classes2.dex */
public final class s9c {
    public final int a;
    public final int b;
    public final String c;
    public final a10 d;
    public final long e;

    public s9c(int i, int i2, String str, a10 a10Var, long j) {
        this.a = i;
        this.b = i2;
        this.c = str;
        this.d = a10Var;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s9c)) {
            return false;
        }
        s9c s9cVar = (s9c) obj;
        return this.a == s9cVar.a && this.b == s9cVar.b && hhd.f(this.c, s9cVar.c) && hhd.f(this.d, s9cVar.d) && this.e == s9cVar.e;
    }

    public final int hashCode() {
        int iD = me4.d(us8.h(this.b, hr1.t(this.a) * 31, 31), 31, this.c);
        a10 a10Var = this.d;
        return Long.hashCode(this.e) + ((iD + (a10Var == null ? 0 : a10Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReplyButton(type=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "UNKNOWN" : "LOCATION" : "CONTACT" : "IMAGE" : "MESSAGE");
        sb.append(", intent=");
        int i2 = this.b;
        sb.append(i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "null" : "UNKNOWN" : "NEGATIVE" : "POSITIVE" : "DEFAULT");
        sb.append(", text=");
        sb.append(this.c);
        sb.append(", image=");
        sb.append(this.d);
        sb.append(", outgoingMessageId=");
        return wn6.k(sb, this.e, ")");
    }
}
