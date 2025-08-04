package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class eed extends oq2 {
    public final long a;
    public final mge b;
    public final mge c;
    public final List d;

    public eed(long j, mge mgeVar, mge mgeVar2, List list) {
        this.a = j;
        this.b = mgeVar;
        this.c = mgeVar2;
        this.d = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eed)) {
            return false;
        }
        eed eedVar = (eed) obj;
        return this.a == eedVar.a && hhd.f(this.b, eedVar.b) && hhd.f(this.c, eedVar.c) && hhd.f(this.d, eedVar.d);
    }

    public final int hashCode() {
        int iE = c3d.e(Long.hashCode(this.a) * 31, 31, this.b);
        mge mgeVar = this.c;
        return this.d.hashCode() + ((iE + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31);
    }

    public final String toString() {
        return "ShowConfirmation(chatId=" + this.a + ", title=" + this.b + ", description=" + this.c + ", buttons=" + this.d + ")";
    }
}
