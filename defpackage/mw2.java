package defpackage;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes2.dex */
public final class mw2 extends kh0 {
    public final md4 X;
    public final jh0 Y;
    public final boolean Z;
    public final Collection b;
    public final boolean c;
    public final boolean o;
    public final Set w0;

    public mw2(List list, boolean z) {
        this(list, z, false, null, null, 124);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mw2)) {
            return false;
        }
        mw2 mw2Var = (mw2) obj;
        return hhd.f(this.b, mw2Var.b) && this.c == mw2Var.c && this.o == mw2Var.o && this.X == mw2Var.X && hhd.f(this.Y, mw2Var.Y) && this.Z == mw2Var.Z && hhd.f(this.w0, mw2Var.w0);
    }

    public final int hashCode() {
        int iHashCode = (this.X.hashCode() + th2.f(th2.f(this.b.hashCode() * 31, 31, this.c), 31, this.o)) * 31;
        jh0 jh0Var = this.Y;
        return this.w0.hashCode() + th2.f((iHashCode + (jh0Var == null ? 0 : jh0Var.hashCode())) * 31, 31, this.Z);
    }

    @Override // defpackage.kh0
    public final String toString() {
        return "ChatsUpdateEvent(chatIds=" + this.b + ", orderChange=" + this.c + ", initialDataLoaded=" + this.o + ", itemType=" + this.X + ", error=" + this.Y + ", replaceDuplicate=" + this.Z + ", chatServerIds=" + this.w0 + ")";
    }

    public /* synthetic */ mw2(Collection collection, boolean z, boolean z2, md4 md4Var, a4b a4bVar, int i) {
        this(collection, z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? md4.REGULAR : md4Var, (i & 16) != 0 ? null : a4bVar, false, qw4.a);
    }

    public mw2(Collection collection, boolean z, boolean z2, md4 md4Var, jh0 jh0Var, boolean z3, Set set) {
        this.b = collection;
        this.c = z;
        this.o = z2;
        this.X = md4Var;
        this.Y = jh0Var;
        this.Z = z3;
        this.w0 = set;
    }

    public mw2(zb9 zb9Var) {
        this(Collections.unmodifiableList(lp.U(zb9Var)), true, false, null, null, 124);
    }
}
