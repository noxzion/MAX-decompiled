package defpackage;

import java.util.Map;

/* loaded from: classes.dex */
public final class nj6 extends wjc {
    public final Map H;
    public xn4 I;

    public nj6(l34 l34Var, no4 no4Var, fo4 fo4Var, Map map) {
        super(l34Var, no4Var, fo4Var);
        this.H = map;
    }

    @Override // defpackage.wjc
    public final xu5 l(xu5 xu5Var) {
        xn4 xn4Var;
        xn4 xn4Var2 = this.I;
        if (xn4Var2 == null) {
            xn4Var2 = xu5Var.r;
        }
        if (xn4Var2 != null && (xn4Var = (xn4) this.H.get(xn4Var2.c)) != null) {
            xn4Var2 = xn4Var;
        }
        a39 a39Var = xu5Var.k;
        a39 a39Var2 = null;
        if (a39Var == null) {
            a39Var = a39Var2;
        } else {
            x29[] x29VarArr = a39Var.a;
            int length = x29VarArr.length;
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    i2 = -1;
                    break;
                }
                x29 x29Var = x29VarArr[i2];
                if ((x29Var instanceof z3b) && "com.apple.streaming.transportStreamTimestamp".equals(((z3b) x29Var).b)) {
                    break;
                }
                i2++;
            }
            if (i2 != -1) {
                if (length != 1) {
                    x29[] x29VarArr2 = new x29[length - 1];
                    while (i < length) {
                        if (i != i2) {
                            x29VarArr2[i < i2 ? i : i - 1] = x29VarArr[i];
                        }
                        i++;
                    }
                    a39Var2 = new a39(x29VarArr2);
                }
                a39Var = a39Var2;
            }
        }
        if (xn4Var2 != xu5Var.r || a39Var != xu5Var.k) {
            uu5 uu5VarA = xu5Var.a();
            uu5VarA.q = xn4Var2;
            uu5VarA.j = a39Var;
            xu5Var = uu5VarA.a();
        }
        return super.l(xu5Var);
    }
}
