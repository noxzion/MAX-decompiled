package defpackage;

import java.io.Serializable;

/* loaded from: classes.dex */
public final class q33 implements hu3, Serializable {
    public final hu3 a;
    public final fu3 b;

    public q33(hu3 hu3Var, fu3 fu3Var) {
        this.a = hu3Var;
        this.b = fu3Var;
    }

    public final boolean equals(Object obj) {
        boolean zF;
        if (this != obj) {
            if (!(obj instanceof q33)) {
                return false;
            }
            q33 q33Var = (q33) obj;
            q33Var.getClass();
            int i = 2;
            q33 q33Var2 = q33Var;
            int i2 = 2;
            while (true) {
                hu3 hu3Var = q33Var2.a;
                q33Var2 = hu3Var instanceof q33 ? (q33) hu3Var : null;
                if (q33Var2 == null) {
                    break;
                }
                i2++;
            }
            q33 q33Var3 = this;
            while (true) {
                hu3 hu3Var2 = q33Var3.a;
                q33Var3 = hu3Var2 instanceof q33 ? (q33) hu3Var2 : null;
                if (q33Var3 == null) {
                    break;
                }
                i++;
            }
            if (i2 != i) {
                return false;
            }
            while (true) {
                fu3 fu3Var = this.b;
                if (!hhd.f(q33Var.get(fu3Var.getKey()), fu3Var)) {
                    zF = false;
                    break;
                }
                hu3 hu3Var3 = this.a;
                if (!(hu3Var3 instanceof q33)) {
                    fu3 fu3Var2 = (fu3) hu3Var3;
                    zF = hhd.f(q33Var.get(fu3Var2.getKey()), fu3Var2);
                    break;
                }
                this = (q33) hu3Var3;
            }
            if (!zF) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.hu3
    public final Object fold(Object obj, i26 i26Var) {
        return i26Var.invoke(this.a.fold(obj, i26Var), this.b);
    }

    @Override // defpackage.hu3
    public final fu3 get(gu3 gu3Var) {
        while (true) {
            fu3 fu3Var = this.b.get(gu3Var);
            if (fu3Var != null) {
                return fu3Var;
            }
            hu3 hu3Var = this.a;
            if (!(hu3Var instanceof q33)) {
                return hu3Var.get(gu3Var);
            }
            this = (q33) hu3Var;
        }
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode();
    }

    @Override // defpackage.hu3
    public final hu3 minusKey(gu3 gu3Var) {
        fu3 fu3Var = this.b;
        fu3 fu3Var2 = fu3Var.get(gu3Var);
        hu3 hu3Var = this.a;
        if (fu3Var2 != null) {
            return hu3Var;
        }
        hu3 hu3VarMinusKey = hu3Var.minusKey(gu3Var);
        return hu3VarMinusKey == hu3Var ? this : hu3VarMinusKey == bw4.a ? fu3Var : new q33(hu3VarMinusKey, fu3Var);
    }

    @Override // defpackage.hu3
    public final hu3 plus(hu3 hu3Var) {
        return hhd.I(this, hu3Var);
    }

    public final String toString() {
        return me4.l(new StringBuilder("["), (String) fold("", p33.b), ']');
    }
}
