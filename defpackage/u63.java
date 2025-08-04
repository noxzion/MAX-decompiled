package defpackage;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class u63 extends taf {
    public final l05 X;
    public final long b;
    public final t97 c;
    public final t0c o;

    public u63(long j) {
        kc3 kc3Var;
        Object kccVar;
        String[] strArr;
        p63 p63Var = p63.a;
        p76 p76Var = (p76) p63Var.getAccessor().c(p76.class);
        r7e r7eVarD = p63Var.getAccessor().d(pk.class);
        this.b = j;
        this.c = r7eVarD;
        grd grdVarA = hrd.a(hw4.a);
        this.o = new t0c(grdVarA);
        this.X = new l05(0);
        EnumSet<j63> enumSetNoneOf = EnumSet.noneOf(j63.class);
        vqc vqcVar = (vqc) ((xzc) p76Var.a.getValue());
        vqcVar.getClass();
        List listG = vqcVar.g(PmsKey.f6availablecomplaints.name(), null);
        for (String str : (listG == null || (strArr = (String[]) listG.toArray(new String[0])) == null) ? new String[0] : strArr) {
            try {
                kccVar = j63.a(str);
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            j63 j63Var = (j63) (kccVar instanceof kcc ? null : kccVar);
            if (j63Var != null) {
                enumSetNoneOf.add(j63Var);
            }
        }
        ArrayList arrayList = new ArrayList(q23.H(enumSetNoneOf, 10));
        for (j63 j63Var2 : enumSetNoneOf) {
            int iOrdinal = j63Var2.ordinal();
            int iOrdinal2 = j63Var2.ordinal();
            if (iOrdinal2 == 0) {
                kc3Var = new kc3(iOrdinal, new hge(d4a.i), 2, false);
            } else if (iOrdinal2 == 1) {
                kc3Var = new kc3(iOrdinal, new hge(d4a.h), 2, false);
            } else if (iOrdinal2 == 2) {
                kc3Var = new kc3(iOrdinal, new hge(d4a.e), 2, false);
            } else if (iOrdinal2 == 3) {
                kc3Var = new kc3(iOrdinal, new hge(d4a.f), 2, false);
            } else if (iOrdinal2 == 4) {
                kc3Var = new kc3(iOrdinal, new hge(d4a.j), 2, false);
            } else {
                if (iOrdinal2 != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                kc3Var = new kc3(iOrdinal, new hge(d4a.g), 2, false);
            }
            arrayList.add(kc3Var);
        }
        grdVarA.m(null, arrayList);
    }
}
