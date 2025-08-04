package defpackage;

import android.util.Rational;
import android.util.Size;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class s79 implements i75 {
    public int a;
    public int b;
    public boolean c;
    public final Serializable o;

    public s79(fu1 fu1Var, Rational rational) {
        this.a = fu1Var.b();
        this.b = fu1Var.g();
        this.o = rational;
        boolean z = true;
        if (rational != null && rational.getNumerator() < rational.getDenominator()) {
            z = false;
        }
        this.c = z;
    }

    @Override // defpackage.i75
    /* renamed from: B */
    public bpe mo130B(int i, int i2) {
        if (i2 == 2) {
            this.a = i;
        } else if (i2 == 1) {
            this.b = i;
        }
        HashMap map = (HashMap) this.o;
        r79 r79Var = (r79) map.get(Integer.valueOf(i2));
        if (r79Var != null) {
            return r79Var;
        }
        r79 r79Var2 = new r79();
        map.put(Integer.valueOf(i2), r79Var2);
        return r79Var2;
    }

    @Override // defpackage.i75
    public void M(vtc vtcVar) {
        this.c = true;
    }

    public Size a(br6 br6Var) {
        int iB = br6Var.B(0);
        Size size = (Size) br6Var.d(br6.F, null);
        if (size == null) {
            return size;
        }
        int iX = z3d.x(z3d.O(iB), this.a, 1 == this.b);
        return (iX == 90 || iX == 270) ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    @Override // defpackage.i75
    public void w() {
    }

    public s79() {
        this.a = -1;
        this.b = -1;
        this.o = new HashMap();
    }
}
