package defpackage;

/* loaded from: classes2.dex */
public final class ep0 {
    public final long a;
    public final String b;
    public final String c;
    public final String d;

    public ep0(String str, long j, String str2, String str3) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ep0)) {
            return false;
        }
        ep0 ep0Var = (ep0) obj;
        return this.a == ep0Var.a && hhd.f(this.b, ep0Var.b) && hhd.f(this.c, ep0Var.c) && hhd.f(this.d, ep0Var.d);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        String str = this.b;
        int iD = me4.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c);
        String str2 = this.d;
        return iD + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BotItem(botId=");
        sb.append(this.a);
        sb.append(", botTag=");
        sb.append(this.b);
        sb.append(", commandName=");
        sb.append(this.c);
        sb.append(", commandDescription=");
        return wn6.l(sb, this.d, ")");
    }
}
