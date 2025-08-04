package defpackage;

/* loaded from: classes2.dex */
public final class gv6 extends kh0 {
    public final md4 X;
    public final boolean Y;
    public final long Z;
    public final long b;
    public final long c;
    public final boolean o;

    public gv6(long j, long j2, boolean z, md4 md4Var, boolean z2, long j3) {
        this.b = j;
        this.c = j2;
        this.o = z;
        this.X = md4Var;
        this.Y = z2;
        this.Z = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gv6)) {
            return false;
        }
        gv6 gv6Var = (gv6) obj;
        return this.b == gv6Var.b && this.c == gv6Var.c && this.o == gv6Var.o && this.X == gv6Var.X && this.Y == gv6Var.Y && this.Z == gv6Var.Z;
    }

    public final int hashCode() {
        return Long.hashCode(this.Z) + th2.f((this.X.hashCode() + th2.f(sxe.m(Long.hashCode(this.b) * 31, 31, this.c), 31, this.o)) * 31, 31, this.Y);
    }

    @Override // defpackage.kh0
    public final String toString() {
        StringBuilder sb = new StringBuilder("IncomingMessageEvent(chatId=");
        sb.append(this.b);
        sb.append(", messageId=");
        sb.append(this.c);
        sb.append(", isInvisiblePush=");
        sb.append(this.o);
        sb.append(", itemType=");
        sb.append(this.X);
        sb.append(", isControl=");
        sb.append(this.Y);
        sb.append(", sender=");
        return wn6.k(sb, this.Z, ")");
    }
}
