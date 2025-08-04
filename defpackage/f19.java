package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class f19 {
    public final long a;
    public final long b;
    public final long c;
    public final List d;
    public final boolean e;
    public final boolean f;

    public f19(long j, long j2, long j3, List list, boolean z, boolean z2) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = list;
        this.e = z;
        this.f = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f19)) {
            return false;
        }
        f19 f19Var = (f19) obj;
        return this.a == f19Var.a && this.b == f19Var.b && this.c == f19Var.c && hhd.f(this.d, f19Var.d) && this.e == f19Var.e && this.f == f19Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + th2.f(c3d.f(this.d, sxe.m(sxe.m(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31), 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MessagesListWidgetArgs(chatId=");
        sb.append(this.a);
        sb.append(", loadMark=");
        sb.append(this.b);
        sb.append(", loadMessageId=");
        sb.append(this.c);
        sb.append(", highlights=");
        sb.append(this.d);
        sb.append(", shouldHighlightMessage=");
        sb.append(this.e);
        sb.append(", shouldSkipUnreadDecoration=");
        return hr1.j(sb, this.f, ")");
    }
}
