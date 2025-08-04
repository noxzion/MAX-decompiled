package defpackage;

import android.os.Bundle;
import java.util.List;

/* loaded from: classes2.dex */
public final class pcb implements scb {
    public final mge a;
    public final mge b;
    public final List c;
    public final Bundle d;

    public pcb(mge mgeVar, mge mgeVar2, List list, Bundle bundle) {
        this.a = mgeVar;
        this.b = mgeVar2;
        this.c = list;
        this.d = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pcb)) {
            return false;
        }
        pcb pcbVar = (pcb) obj;
        return hhd.f(this.a, pcbVar.a) && hhd.f(this.b, pcbVar.b) && hhd.f(this.c, pcbVar.c) && hhd.f(this.d, pcbVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mge mgeVar = this.b;
        return this.d.hashCode() + c3d.f(this.c, (iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31, 31);
    }

    public final String toString() {
        return "ShowConfirmationDialog(title=" + this.a + ", subtitle=" + this.b + ", buttons=" + this.c + ", payload=" + this.d + ")";
    }
}
