package defpackage;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class rb4 extends vb4 implements Comparable {
    public final int A0;
    public final boolean B0;
    public final int X;
    public final boolean Y;
    public final boolean Z;
    public final boolean w0;
    public final int x0;
    public final int y0;
    public final int z0;

    public rb4(int i, toe toeVar, int i2, mb4 mb4Var, int i3, String str) {
        int iC;
        super(i, toeVar, i2);
        int i4 = 0;
        this.Y = ac4.d(i3, false);
        int i5 = this.o.o & (~mb4Var.O0);
        this.Z = (i5 & 1) != 0;
        this.w0 = (i5 & 2) != 0;
        ws6 ws6Var = mb4Var.H0;
        ws6 ws6VarN = ws6Var.isEmpty() ? ws6.n("") : ws6Var;
        int i6 = 0;
        while (true) {
            if (i6 >= ws6VarN.size()) {
                i6 = Integer.MAX_VALUE;
                iC = 0;
                break;
            } else {
                iC = ac4.c(this.o, (String) ws6VarN.get(i6), mb4Var.J0);
                if (iC > 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        this.x0 = i6;
        this.y0 = iC;
        int iA = ac4.a(this.o.X, mb4Var.I0);
        this.z0 = iA;
        this.B0 = (this.o.X & 1088) != 0;
        int iC2 = ac4.c(this.o, str, ac4.f(str) == null);
        this.A0 = iC2;
        boolean z = iC > 0 || (ws6Var.isEmpty() && iA > 0) || this.Z || (this.w0 && iC2 > 0);
        if (ac4.d(i3, mb4Var.Y0) && z) {
            i4 = 1;
        }
        this.X = i4;
    }

    @Override // defpackage.vb4
    public final int a() {
        return this.X;
    }

    @Override // defpackage.vb4
    public final /* bridge */ /* synthetic */ boolean b(vb4 vb4Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(rb4 rb4Var) {
        g63 g63VarD = g63.a.d(this.Y, rb4Var.Y);
        Integer numValueOf = Integer.valueOf(this.x0);
        Integer numValueOf2 = Integer.valueOf(rb4Var.x0);
        Comparator comparator = og9.a;
        comparator.getClass();
        xcc xccVar = xcc.a;
        g63 g63VarC = g63VarD.c(numValueOf, numValueOf2, xccVar);
        int i = this.y0;
        g63 g63VarA = g63VarC.a(i, rb4Var.y0);
        int i2 = this.z0;
        g63 g63VarD2 = g63VarA.a(i2, rb4Var.z0).d(this.Z, rb4Var.Z);
        Boolean boolValueOf = Boolean.valueOf(this.w0);
        Boolean boolValueOf2 = Boolean.valueOf(rb4Var.w0);
        if (i != 0) {
            comparator = xccVar;
        }
        g63 g63VarA2 = g63VarD2.c(boolValueOf, boolValueOf2, comparator).a(this.A0, rb4Var.A0);
        if (i2 == 0) {
            g63VarA2 = g63VarA2.e(this.B0, rb4Var.B0);
        }
        return g63VarA2.f();
    }
}
