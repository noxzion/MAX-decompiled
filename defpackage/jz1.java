package defpackage;

import android.net.Uri;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class jz1 {
    public final t97 a = z7b.a.getAccessor().d(gg7.class);

    public static List b() {
        int i = f8a.z0;
        b7 b7Var = new b7(i, new o7d(i, 0, new hge(i8a.M1), null, null, Integer.valueOf(phc.s), null, null, null, 0, null, 2008), 536871936);
        int i2 = f8a.B0;
        b7 b7Var2 = new b7(i2, new o7d(i2, 0, new hge(i8a.O1), null, null, Integer.valueOf(phc.Z1), null, null, null, 0, null, 2008), 1073742848);
        int i3 = f8a.C0;
        return p23.B(b7Var, b7Var2, new b7(i3, new o7d(i3, 0, new hge(i8a.P1), null, null, Integer.valueOf(phc.W1), null, null, null, 0, null, 2008), -2147482624));
    }

    public final List a(dz1 dz1Var) {
        Uri uri;
        mge hgeVar;
        mge hgeVar2;
        boolean z = dz1Var instanceof o42;
        hw4 hw4Var = hw4.a;
        t97 t97Var = this.a;
        String lastPathSegment = null;
        if (!z) {
            if (!(dz1Var instanceof yh3)) {
                throw new NoWhenBranchMatchedException();
            }
            tz1 tz1Var = (tz1) ((yh3) dz1Var).i.getValue();
            if (tz1Var == null) {
                return hw4Var;
            }
            lg7 lg7VarC = hwf.c();
            lg7VarC.add(new kdd());
            String strG = hr1.g(((gg7) t97Var.getValue()).e, "/");
            String str = tz1Var.b;
            if (str != null && (uri = Uri.parse(str)) != null) {
                lastPathSegment = uri.getLastPathSegment();
            }
            String str2 = lastPathSegment;
            hge hgeVar3 = new hge(i8a.C0);
            Integer num = tz1Var.d;
            lg7VarC.add(new odd(new mdd(strG, str2, hgeVar3, false, true, tz1Var.c, Integer.valueOf(num != null ? num.intValue() : j9a.M))));
            return hwf.a(lg7VarC);
        }
        o42 o42Var = (o42) dz1Var;
        i22 i22VarO = o42Var.o();
        boolean z2 = i22VarO != null && i22VarO.G();
        grd grdVar = o42Var.i;
        if (z2) {
            sz1 sz1Var = (sz1) grdVar.getValue();
            if (sz1Var == null) {
                return hw4Var;
            }
            lg7 lg7VarC2 = hwf.c();
            lg7VarC2.add(new xsc(new hge(i8a.Y1), null, 0, 14));
            int i = f8a.i0;
            rz1 rz1Var = rz1.c;
            rz1 rz1Var2 = sz1Var.b;
            lg7VarC2.add(new cwc(i, rz1Var2 == rz1Var, new hge(i8a.n2), new hge(i8a.l2), 536879104));
            lg7VarC2.add(new cwc(f8a.j0, rz1Var2 == rz1.b, new hge(i8a.s2), new hge(i8a.p2), 1073750016));
            int iOrdinal = rz1Var2.ordinal();
            if (iOrdinal == 0) {
                String strG2 = hr1.g(((gg7) t97Var.getValue()).e, "/");
                hge hgeVar4 = new hge(i8a.q2);
                String str3 = sz1Var.c;
                mge mgeVar = sz1Var.d;
                if (mgeVar != null) {
                    hgeVar2 = mgeVar;
                } else {
                    hgeVar2 = (str3 == null || str3.length() == 0) ? new hge(i8a.V1) : new hge(i8a.W1);
                }
                Integer num2 = sz1Var.e;
                lg7VarC2.add(new odd(new mdd(strG2, str3, hgeVar4, false, false, hgeVar2, Integer.valueOf(num2 != null ? num2.intValue() : j9a.M))));
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                String str4 = sz1Var.c;
                if (str4 == null || str4.length() == 0) {
                    lg7VarC2.add(new hxa(new hge(i8a.T1)));
                } else {
                    lg7VarC2.add(new odd(new ndd(new lge(str4), new hge(i8a.U1), Integer.valueOf(j9a.M))));
                }
            }
            if (hhd.f(o42Var.q(), Boolean.FALSE)) {
                lg7VarC2.addAll(b());
            }
            return hwf.a(lg7VarC2);
        }
        sz1 sz1Var2 = (sz1) grdVar.getValue();
        if (sz1Var2 == null) {
            return hw4Var;
        }
        lg7 lg7VarC3 = hwf.c();
        lg7VarC3.add(new xsc(new hge(i8a.e2), null, 0, 14));
        int i2 = f8a.i0;
        rz1 rz1Var3 = rz1.c;
        rz1 rz1Var4 = sz1Var2.b;
        lg7VarC3.add(new cwc(i2, rz1Var4 == rz1Var3, new hge(i8a.n2), new hge(i8a.o2), 536879104));
        lg7VarC3.add(new cwc(f8a.j0, rz1Var4 == rz1.b, new hge(i8a.s2), new hge(i8a.t2), 1073750016));
        int iOrdinal2 = rz1Var4.ordinal();
        Integer num3 = sz1Var2.e;
        String str5 = sz1Var2.c;
        if (iOrdinal2 == 0) {
            String strG3 = hr1.g(((gg7) t97Var.getValue()).e, "/");
            hge hgeVar5 = new hge(i8a.q2);
            String str6 = sz1Var2.c;
            mge mgeVar2 = sz1Var2.d;
            if (mgeVar2 != null) {
                hgeVar = mgeVar2;
            } else {
                hgeVar = (str6 == null || str6.length() == 0) ? new hge(i8a.b2) : new hge(i8a.c2);
            }
            lg7VarC3.add(new odd(new mdd(strG3, str6, hgeVar5, true, false, hgeVar, Integer.valueOf(num3 != null ? num3.intValue() : j9a.M))));
        } else {
            if (iOrdinal2 != 1) {
                throw new NoWhenBranchMatchedException();
            }
            if (str5 == null || str5.length() == 0) {
                lg7VarC3.add(new odd(new ldd(new hge(i8a.Z1), new hge(i8a.a2), Integer.valueOf(num3 != null ? num3.intValue() : j9a.M))));
            } else {
                lg7VarC3.add(new odd(new ndd(new lge(str5), new hge(i8a.a2), Integer.valueOf(j9a.M))));
            }
        }
        if (hhd.f(o42Var.q(), Boolean.FALSE)) {
            if (!(str5 == null || str5.length() == 0)) {
                lg7VarC3.addAll(b());
            }
        }
        return hwf.a(lg7VarC3);
    }
}
