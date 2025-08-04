package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class sg6 implements wg6 {
    public final long a;
    public final long b;
    public final boolean c;
    public final List d;
    public final String e;

    public sg6(long j, long j2, boolean z, ArrayList arrayList, String str) {
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = arrayList;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sg6)) {
            return false;
        }
        sg6 sg6Var = (sg6) obj;
        return this.a == sg6Var.a && this.b == sg6Var.b && this.c == sg6Var.c && hhd.f(this.d, sg6Var.d) && hhd.f(this.e, sg6Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + c3d.f(this.d, th2.f(sxe.m(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Group(chatServerId=");
        sb.append(this.a);
        sb.append(", chatLocalId=");
        sb.append(this.b);
        sb.append(", isGroupCallAvailable=");
        sb.append(this.c);
        sb.append(", messagesIds=");
        sb.append(this.d);
        sb.append(", link=");
        return wn6.l(sb, this.e, ")");
    }
}
