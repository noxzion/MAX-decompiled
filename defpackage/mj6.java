package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class mj6 extends vjc {
    public final Map H;
    public wn4 I;

    public mj6(l34 l34Var, mo4 mo4Var, eo4 eo4Var, Map map) {
        super(l34Var, mo4Var, eo4Var);
        this.H = map;
    }

    @Override // defpackage.vjc
    public final vu5 m(vu5 vu5Var) {
        wn4 wn4Var;
        wn4 wn4Var2 = this.I;
        if (wn4Var2 == null) {
            wn4Var2 = vu5Var.D0;
        }
        if (wn4Var2 != null && (wn4Var = (wn4) this.H.get(wn4Var2.c)) != null) {
            wn4Var2 = wn4Var;
        }
        y29 y29Var = vu5Var.y0;
        y29 y29Var2 = null;
        if (y29Var == null) {
            y29Var = y29Var2;
        } else {
            w29[] w29VarArr = y29Var.a;
            int length = w29VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                w29 w29Var = w29VarArr[i2];
                if ((w29Var instanceof y3b) && "com.apple.streaming.transportStreamTimestamp".equals(((y3b) w29Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    w29[] w29VarArr2 = new w29[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            w29VarArr2[i < i2 ? i : i - 1] = w29VarArr[i];
                        }
                        i++;
                    }
                    y29Var2 = new y29(w29VarArr2);
                }
                y29Var = y29Var2;
            }
        }
        if (wn4Var2 != vu5Var.D0 || y29Var != vu5Var.y0) {
            tu5 tu5VarA = vu5Var.a();
            tu5VarA.n = wn4Var2;
            tu5VarA.i = y29Var;
            vu5Var = tu5VarA.a();
        }
        return super.m(vu5Var);
    }
}
