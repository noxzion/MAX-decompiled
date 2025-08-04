package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class y91 {
    public final mc0 a;
    public final hy7 b;
    public final hy7 c;
    public final boolean d;
    public final mge e;
    public final List f;
    public final mge g;

    public y91(mc0 mc0Var, hy7 hy7Var, hy7 hy7Var2, boolean z, mge mgeVar, List list, mge mgeVar2) {
        this.a = mc0Var;
        this.b = hy7Var;
        this.c = hy7Var2;
        this.d = z;
        this.e = mgeVar;
        this.f = list;
        this.g = mgeVar2;
    }

    public static y91 a(y91 y91Var, mc0 mc0Var, hy7 hy7Var, hy7 hy7Var2, boolean z, mge mgeVar, ArrayList arrayList, mge mgeVar2, int i) {
        mc0 mc0Var2 = (i & 1) != 0 ? y91Var.a : mc0Var;
        hy7 hy7Var3 = (i & 2) != 0 ? y91Var.b : hy7Var;
        hy7 hy7Var4 = (i & 4) != 0 ? y91Var.c : hy7Var2;
        boolean z2 = (i & 8) != 0 ? y91Var.d : z;
        mge mgeVar3 = (i & 16) != 0 ? y91Var.e : mgeVar;
        List list = (i & 32) != 0 ? y91Var.f : arrayList;
        mge mgeVar4 = (i & 64) != 0 ? y91Var.g : mgeVar2;
        y91Var.getClass();
        return new y91(mc0Var2, hy7Var3, hy7Var4, z2, mgeVar3, list, mgeVar4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y91)) {
            return false;
        }
        y91 y91Var = (y91) obj;
        return hhd.f(this.a, y91Var.a) && this.b == y91Var.b && this.c == y91Var.c && this.d == y91Var.d && hhd.f(this.e, y91Var.e) && hhd.f(this.f, y91Var.f) && hhd.f(this.g, y91Var.g);
    }

    public final int hashCode() {
        mc0 mc0Var = this.a;
        int iE = c3d.e(th2.f((this.c.hashCode() + ((this.b.hashCode() + ((mc0Var == null ? 0 : mc0Var.hashCode()) * 31)) * 31)) * 31, 31, this.d), 31, this.e);
        List list = this.f;
        int iHashCode = (iE + (list == null ? 0 : list.hashCode())) * 31;
        mge mgeVar = this.g;
        return iHashCode + (mgeVar != null ? mgeVar.hashCode() : 0);
    }

    public final String toString() {
        return "UserPreviewState(avatar=" + this.a + ", microphoneState=" + this.b + ", videoState=" + this.c + ", isFrontCamera=" + this.d + ", title=" + this.e + ", avatarInfo=" + this.f + ", participantsTitle=" + this.g + ")";
    }
}
