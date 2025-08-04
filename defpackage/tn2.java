package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class tn2 {
    public final List a;
    public final long b;
    public final Long c;

    public tn2(kg5 kg5Var) {
        this.a = (List) kg5Var.b;
        this.b = kg5Var.a;
        this.c = (Long) kg5Var.c;
    }

    public static tn2 a(ws8 ws8Var) {
        int iK = jjd.K(ws8Var);
        if (iK == 0) {
            return null;
        }
        kg5 kg5Var = new kg5();
        ArrayList arrayList = new ArrayList(mj2.X);
        for (int i = 0; i < iK; i++) {
            String strZ0 = ws8Var.z0();
            strZ0.getClass();
            switch (strZ0) {
                case "dontDisturbUntil":
                    kg5Var.a = ws8Var.w0();
                    break;
                case "led":
                    if (ws8Var.u0()) {
                        arrayList.add(mj2.LED);
                        break;
                    } else {
                        break;
                    }
                case "vibr":
                    if (ws8Var.u0()) {
                        arrayList.add(mj2.VIBRATION);
                        break;
                    } else {
                        break;
                    }
                case "sound":
                    if (ws8Var.u0()) {
                        arrayList.add(mj2.SOUND);
                        break;
                    } else {
                        break;
                    }
                case "favIndex":
                    kg5Var.c = Long.valueOf(jjd.J(ws8Var, 0L));
                    break;
                default:
                    ws8Var.z();
                    break;
            }
        }
        kg5Var.b = arrayList;
        return new tn2(kg5Var);
    }

    public final String toString() {
        Long l = this.c;
        return "ChatSettings{options=" + this.a + ", dontDisturbUntil=" + this.b + ", favoriteIndex = " + (l != null ? l.toString() : "null") + "}";
    }
}
