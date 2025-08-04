package defpackage;

import java.util.EnumSet;
import java.util.List;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class vy8 extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ zz8 Z;
    public final /* synthetic */ List w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy8(zz8 zz8Var, List list, Continuation continuation) {
        super(2, continuation);
        this.Z = zz8Var;
        this.w0 = list;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((vy8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        vy8 vy8Var = new vy8(this.Z, this.w0, continuation);
        vy8Var.Y = obj;
        return vy8Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String[] strArr;
        Object kccVar;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            EnumSet enumSetNoneOf = EnumSet.noneOf(j63.class);
            k77[] k77VarArr = zz8.I1;
            zz8 zz8Var = this.Z;
            vqc vqcVar = (vqc) ((xzc) zz8Var.I0.getValue());
            vqcVar.getClass();
            List listG = vqcVar.g(PmsKey.f6availablecomplaints.name(), null);
            if (listG == null || (strArr = (String[]) listG.toArray(new String[0])) == null) {
                strArr = new String[0];
            }
            for (String str : strArr) {
                try {
                    kccVar = j63.a(str);
                } catch (Throwable th) {
                    kccVar = new kcc(th);
                }
                if (kccVar instanceof kcc) {
                    kccVar = null;
                }
                j63 j63Var = (j63) kccVar;
                if (j63Var != null) {
                    enumSetNoneOf.add(j63Var);
                }
            }
            if (!enumSetNoneOf.isEmpty()) {
                kc3 kc3Var = an8.a;
                hge hgeVar = new hge(c7a.x);
                hge hgeVar2 = new hge(c7a.w);
                lg7 lg7VarC = hwf.c();
                if (enumSetNoneOf.contains(j63.SPAM)) {
                    lg7VarC.add(new kc3(a7a.k, new hge(c7a.C), 3, false));
                }
                if (enumSetNoneOf.contains(j63.PORNO)) {
                    lg7VarC.add(new kc3(a7a.j, new hge(c7a.B), 3, false));
                }
                if (enumSetNoneOf.contains(j63.FAKE)) {
                    lg7VarC.add(new kc3(a7a.h, new hge(c7a.z), 3, false));
                }
                if (enumSetNoneOf.contains(j63.EXTREMISM)) {
                    lg7VarC.add(new kc3(a7a.g, new hge(c7a.y), 3, false));
                }
                if (enumSetNoneOf.contains(j63.THREAT)) {
                    lg7VarC.add(new kc3(a7a.l, new hge(c7a.D), 3, false));
                }
                if (enumSetNoneOf.contains(j63.OTHER)) {
                    lg7VarC.add(new kc3(a7a.i, new hge(c7a.A), 3, false));
                }
                lg7VarC.add(an8.a);
                taf.o(zz8Var.y1, new ded(this.w0, hgeVar, hgeVar2, hwf.a(lg7VarC)));
            } else {
                zr7 zr7VarC = ((n3a) zz8Var.Y).c();
                uy8 uy8Var = new uy8(zz8Var, null);
                this.X = 1;
                if (xs7.U(zr7VarC, uy8Var, this) == pu3Var) {
                    return pu3Var;
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
