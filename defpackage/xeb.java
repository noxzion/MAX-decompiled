package defpackage;

import android.os.Bundle;
import java.util.List;

/* loaded from: classes2.dex */
public final class xeb extends cfb {
    public final mge a;
    public final mge b;
    public final List c;
    public final Bundle d;

    public xeb(mge mgeVar, mge mgeVar2, List list, Bundle bundle) {
        this.a = mgeVar;
        this.b = mgeVar2;
        this.c = list;
        this.d = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xeb)) {
            return false;
        }
        xeb xebVar = (xeb) obj;
        return hhd.f(this.a, xebVar.a) && hhd.f(this.b, xebVar.b) && hhd.f(this.c, xebVar.c) && hhd.f(this.d, xebVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mge mgeVar = this.b;
        int iF = c3d.f(this.c, (iHashCode + (mgeVar == null ? 0 : mgeVar.hashCode())) * 31, 31);
        Bundle bundle = this.d;
        return iF + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        return "ShowConfirmationBottomSheet(title=" + this.a + ", description=" + this.b + ", buttons=" + this.c + ", payload=" + this.d + ")";
    }
}
