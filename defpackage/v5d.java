package defpackage;

import android.os.Bundle;
import java.util.List;

/* loaded from: classes2.dex */
public final class v5d extends t81 {
    public static final v5d f;
    public static final v5d g;
    public static final v5d h;
    public static final v5d i;
    public static final v5d j;
    public static final v5d k;
    public final mge b;
    public final List c;
    public final mnc d;
    public final Bundle e;

    static {
        hge hgeVar = new hge(xaa.v);
        mnc mncVar = mnc.SETTINGS_PRIVACY_SAFE_MODE_ONLINE;
        int i2 = cic.O;
        f = new v5d(hgeVar, p23.B(new u5d(new hge(i2), vaa.l, false), new u5d(new hge(cic.E1), vaa.m, false)), mncVar, null, 8);
        g = new v5d(new hge(xaa.u), p23.B(new u5d(new hge(xaa.s), vaa.n, false), new u5d(new hge(xaa.t), vaa.o, false)), null, null, 12);
        hge hgeVar2 = new hge(xaa.o);
        mnc mncVar2 = mnc.SETTINGS_PRIVACY_SAFE_MODE_CALLS;
        int i3 = cic.b;
        h = new v5d(hgeVar2, p23.B(new u5d(new hge(i3), vaa.h, false), new u5d(new hge(i2), vaa.i, false)), mncVar2, null, 8);
        i = new v5d(new hge(xaa.w), p23.B(new u5d(new hge(i3), vaa.p, false), new u5d(new hge(i2), vaa.q, false)), mnc.SETTINGS_PRIVACY_SAFE_MODE_SEARCH_BY_PHONE, null, 8);
        j = new v5d(new hge(xaa.n), p23.B(new u5d(new hge(i3), vaa.f, false), new u5d(new hge(i2), vaa.g, false)), mnc.SETTINGS_PRIVACY_SAFE_MODE_INVITE, null, 8);
        k = new v5d(new hge(xaa.r), p23.B(new u5d(new hge(xaa.q), vaa.k, true), new u5d(new hge(xaa.p), vaa.j, false)), null, null, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5d(mge mgeVar, List list, mnc mncVar, Bundle bundle, int i2) {
        super(12);
        mncVar = (i2 & 4) != 0 ? null : mncVar;
        bundle = (i2 & 8) != 0 ? null : bundle;
        this.b = mgeVar;
        this.c = list;
        this.d = mncVar;
        this.e = bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v5d)) {
            return false;
        }
        v5d v5dVar = (v5d) obj;
        return hhd.f(this.b, v5dVar.b) && hhd.f(this.c, v5dVar.c) && this.d == v5dVar.d && hhd.f(this.e, v5dVar.e);
    }

    public final int hashCode() {
        int iF = c3d.f(this.c, this.b.hashCode() * 31, 31);
        mnc mncVar = this.d;
        int iHashCode = (iF + (mncVar == null ? 0 : mncVar.hashCode())) * 31;
        Bundle bundle = this.e;
        return iHashCode + (bundle != null ? bundle.hashCode() : 0);
    }

    public final String toString() {
        return "OpenConfirmationDialog(title=" + this.b + ", buttons=" + this.c + ", statScreen=" + this.d + ", payload=" + this.e + ")";
    }
}
