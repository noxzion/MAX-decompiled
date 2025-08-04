package defpackage;

import java.util.List;

/* loaded from: classes2.dex */
public final class bg3 {
    public final long a;
    public final List b;

    public bg3(long j, List list) {
        this.a = j;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bg3)) {
            return false;
        }
        bg3 bg3Var = (bg3) obj;
        return this.a == bg3Var.a && hhd.f(this.b, bg3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ContactAvatarModel(id=" + this.a + ", urls=" + this.b + ")";
    }
}
