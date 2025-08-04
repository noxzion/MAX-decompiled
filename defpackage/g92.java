package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class g92 extends kh0 {
    public final long X;
    public final int Y;
    public final md4 Z;
    public final long b;
    public final long c;
    public final long o;
    public final List w0;

    public g92(long j, long j2, long j3, long j4, int i, md4 md4Var, List list) {
        super(j);
        this.b = j;
        this.c = j2;
        this.o = j3;
        this.X = j4;
        this.Y = i;
        this.Z = md4Var;
        this.w0 = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g92)) {
            return false;
        }
        g92 g92Var = (g92) obj;
        return this.b == g92Var.b && this.c == g92Var.c && this.o == g92Var.o && this.X == g92Var.X && this.Y == g92Var.Y && this.Z == g92Var.Z && hhd.f(this.w0, g92Var.w0);
    }

    public final int hashCode() {
        return this.w0.hashCode() + ((this.Z.hashCode() + c3d.d(this.Y, sxe.m(sxe.m(sxe.m(Long.hashCode(this.b) * 31, 31, this.c), 31, this.o), 31, this.X), 31)) * 31);
    }

    @Override // defpackage.kh0
    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatHistoryEvent(requestId=");
        sb.append(this.b);
        sb.append(", chatId=");
        sb.append(this.c);
        sb.append(", startTime=");
        sb.append(this.o);
        sb.append(", endTime=");
        sb.append(this.X);
        sb.append(", count=");
        sb.append(this.Y);
        sb.append(", itemType=");
        sb.append(this.Z);
        sb.append(", messageIds=");
        return hr1.i(sb, this.w0, ")");
    }
}
