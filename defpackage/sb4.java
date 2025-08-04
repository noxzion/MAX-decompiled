package defpackage;

import java.util.Comparator;

/* loaded from: classes.dex */
public final class sb4 extends wb4 implements Comparable {
    public final int A0;
    public final boolean B0;
    public final int X;
    public final boolean Y;
    public final boolean Z;
    public final boolean w0;
    public final int x0;
    public final int y0;
    public final int z0;

    public sb4(int i, uoe uoeVar, int i2, nb4 nb4Var, int i3, String str) {
        int iE;
        super(i, uoeVar, i2);
        int i4 = 0;
        this.Y = qi0.o(i3, false);
        int i5 = this.o.e & (~nb4Var.v);
        this.Z = (i5 & 1) != 0;
        this.w0 = (i5 & 2) != 0;
        ws6 ws6Var = nb4Var.t;
        ws6 ws6VarN = ws6Var.isEmpty() ? ws6.n("") : ws6Var;
        int i6 = 0;
        while (true) {
            if (i6 >= ws6VarN.size()) {
                i6 = Integer.MAX_VALUE;
                iE = 0;
                break;
            } else {
                iE = bc4.e(this.o, (String) ws6VarN.get(i6), nb4Var.w);
                if (iE > 0) {
                    break;
                } else {
                    i6++;
                }
            }
        }
        this.x0 = i6;
        this.y0 = iE;
        int iC = bc4.c(this.o.f, nb4Var.u);
        this.z0 = iC;
        this.B0 = (this.o.f & 1088) != 0;
        int iE2 = bc4.e(this.o, str, bc4.h(str) == null);
        this.A0 = iE2;
        boolean z = iE > 0 || (ws6Var.isEmpty() && iC > 0) || this.Z || (this.w0 && iE2 > 0);
        if (qi0.o(i3, nb4Var.t0) && z) {
            i4 = 1;
        }
        this.X = i4;
    }

    @Override // defpackage.wb4
    public final int a() {
        return this.X;
    }

    @Override // defpackage.wb4
    public final /* bridge */ /* synthetic */ boolean b(wb4 wb4Var) {
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final int compareTo(sb4 sb4Var) {
        g63 g63VarD = g63.a.d(this.Y, sb4Var.Y);
        Integer numValueOf = Integer.valueOf(this.x0);
        Integer numValueOf2 = Integer.valueOf(sb4Var.x0);
        Comparator comparator = og9.a;
        comparator.getClass();
        xcc xccVar = xcc.a;
        g63 g63VarC = g63VarD.c(numValueOf, numValueOf2, xccVar);
        int i = this.y0;
        g63 g63VarA = g63VarC.a(i, sb4Var.y0);
        int i2 = this.z0;
        g63 g63VarD2 = g63VarA.a(i2, sb4Var.z0).d(this.Z, sb4Var.Z);
        Boolean boolValueOf = Boolean.valueOf(this.w0);
        Boolean boolValueOf2 = Boolean.valueOf(sb4Var.w0);
        if (i != 0) {
            comparator = xccVar;
        }
        g63 g63VarA2 = g63VarD2.c(boolValueOf, boolValueOf2, comparator).a(this.A0, sb4Var.A0);
        if (i2 == 0) {
            g63VarA2 = g63VarA2.e(this.B0, sb4Var.B0);
        }
        return g63VarA2.f();
    }
}
