package defpackage;

import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class zy extends ArrayList {
    public static final /* synthetic */ int a = 0;

    public static zy a(ws8 ws8Var) {
        zy zyVar = new zy();
        int iS0 = ws8Var.s0();
        for (int i = 0; i < iS0; i++) {
            zyVar.add(fy.b(ws8Var));
        }
        return zyVar;
    }

    public static zy b(ws8 ws8Var) {
        int iS0 = ws8Var.s0();
        zy zyVar = new zy(iS0);
        for (int i = 0; i < iS0; i++) {
            zyVar.add(j22.a(ws8Var));
        }
        return zyVar;
    }

    public static zy c(ws8 ws8Var) {
        int iD = jjd.D(ws8Var);
        zy zyVar = new zy(iD);
        for (int i = 0; i < iD; i++) {
            uj3 uj3VarE = uj3.e(ws8Var);
            sj3 sj3Var = sj3.E0;
            if (uj3VarE == null) {
                Objects.requireNonNull(sj3Var, "defaultObj");
                uj3VarE = sj3Var;
            }
            zyVar.add(uj3VarE);
        }
        return zyVar;
    }

    public static zy d(ws8 ws8Var) {
        int iD = jjd.D(ws8Var);
        zy zyVar = new zy(iD);
        for (int i = 0; i < iD; i++) {
            zyVar.add(Long.valueOf(jjd.J(ws8Var, 0L)));
        }
        return zyVar;
    }

    public static zy e(ws8 ws8Var) {
        zy zyVar = new zy();
        int iD = jjd.D(ws8Var);
        for (int i = 0; i < iD; i++) {
            zyVar.add(hhd.H(ws8Var));
        }
        return zyVar;
    }

    public static zy f(ws8 ws8Var) {
        int iD = jjd.D(ws8Var);
        zy zyVar = new zy(iD);
        for (int i = 0; i < iD; i++) {
            int iK = jjd.K(ws8Var);
            ym8 ym8VarH = null;
            String strZ0 = null;
            ArrayList arrayList = null;
            long jW0 = 0;
            for (int i2 = 0; i2 < iK; i2++) {
                String strZ02 = ws8Var.z0();
                strZ02.getClass();
                switch (strZ02) {
                    case "chatId":
                        jW0 = ws8Var.w0();
                        break;
                    case "feedback":
                        strZ0 = ws8Var.z0();
                        break;
                    case "highlights":
                        int iD2 = jjd.D(ws8Var);
                        ArrayList arrayList2 = new ArrayList(iD2);
                        for (int i3 = 0; i3 < iD2; i3++) {
                            arrayList2.add(ws8Var.z0());
                        }
                        arrayList = arrayList2;
                        break;
                    case "message":
                        ym8VarH = hhd.H(ws8Var);
                        break;
                    default:
                        ws8Var.z();
                        break;
                }
            }
            ds8 ds8Var = new ds8(strZ0, arrayList, jW0, ym8VarH);
            if (ym8VarH != null) {
                zyVar.add(ds8Var);
            }
        }
        return zyVar;
    }

    public static zy g(ws8 ws8Var) {
        int iD = jjd.D(ws8Var);
        zy zyVar = new zy(iD);
        for (int i = 0; i < iD; i++) {
            zyVar.add(jjd.M(ws8Var));
        }
        return zyVar;
    }
}
