package defpackage;

import android.graphics.Rect;
import android.util.Pair;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class ix0 extends l6c {
    public final /* synthetic */ int a;
    public final int b;
    public final int c;
    public final int o;

    public ix0(int i) {
        this.a = i;
        switch (i) {
            case 2:
                this.b = a24.X(24 * dh4.c().getDisplayMetrics().density);
                this.c = a24.X(16 * dh4.c().getDisplayMetrics().density);
                this.o = a24.X(12 * dh4.c().getDisplayMetrics().density);
                break;
            case 3:
                this.b = a24.X(24 * dh4.c().getDisplayMetrics().density);
                this.c = a24.X(16 * dh4.c().getDisplayMetrics().density);
                this.o = a24.X(12 * dh4.c().getDisplayMetrics().density);
                break;
            case 4:
                this.b = a24.X(16 * dh4.c().getDisplayMetrics().density);
                this.c = a24.X(8 * dh4.c().getDisplayMetrics().density);
                this.o = a24.X(12 * dh4.c().getDisplayMetrics().density);
                break;
            case 5:
                this.b = a24.X(16 * dh4.c().getDisplayMetrics().density);
                this.c = a24.X(8 * dh4.c().getDisplayMetrics().density);
                this.o = a24.X(12 * dh4.c().getDisplayMetrics().density);
                break;
            case 6:
                this.b = a24.X(24 * dh4.c().getDisplayMetrics().density);
                this.c = a24.X(7 * dh4.c().getDisplayMetrics().density);
                this.o = a24.X(12 * dh4.c().getDisplayMetrics().density);
                break;
            default:
                float f = 8;
                this.b = a24.X(dh4.c().getDisplayMetrics().density * f);
                a24.X(f * dh4.c().getDisplayMetrics().density);
                float f2 = 16;
                this.c = a24.X(dh4.c().getDisplayMetrics().density * f2);
                this.o = a24.X(f2 * dh4.c().getDisplayMetrics().density);
                break;
        }
    }

    @Override // defpackage.l6c
    public final void f(Rect rect, View view, RecyclerView recyclerView, x6c x6cVar) {
        int iR;
        gc6 gc6Var;
        int iR2;
        gc6 gc6Var2;
        gc6 gc6Var3;
        switch (this.a) {
            case 0:
                recyclerView.getClass();
                int iR3 = RecyclerView.R(view);
                f6c adapter = recyclerView.getAdapter();
                fc1 fc1Var = adapter instanceof fc1 ? (fc1) adapter : null;
                if (fc1Var != null && iR3 >= 0 && iR3 < fc1Var.j()) {
                    pg7 pg7Var = (pg7) fc1Var.C(iR3);
                    jx0 jx0Var = pg7Var instanceof jx0 ? (jx0) pg7Var : null;
                    pg7 pg7VarG = fc1Var.G(iR3 + 1);
                    jx0 jx0Var2 = pg7VarG instanceof jx0 ? (jx0) pg7VarG : null;
                    int i = 0;
                    boolean z = iR3 == 0;
                    boolean z2 = iR3 == fc1Var.j() - 1;
                    int i2 = this.c;
                    rect.left = i2;
                    rect.right = i2;
                    int i3 = this.b;
                    rect.top = z ? 0 : i3;
                    if (z2) {
                        i = this.o;
                    } else {
                        if (!hhd.f(jx0Var != null ? Integer.valueOf(jx0Var.c) : null, jx0Var2 != null ? Integer.valueOf(jx0Var2.c) : null)) {
                            i = i3;
                        }
                    }
                    rect.bottom = i;
                    break;
                }
                break;
            case 1:
                f6c adapter2 = recyclerView.getAdapter();
                if (adapter2 != null && (iR = RecyclerView.R(view)) >= 0 && iR < adapter2.j()) {
                    int iX = a24.X(32 * dh4.c().getDisplayMetrics().density);
                    int i4 = this.b;
                    int iB = hwf.b(recyclerView, iX, i4);
                    GridLayoutManager gridLayoutManagerP = gp0.p(recyclerView);
                    if (gridLayoutManagerP != null && (gc6Var = gridLayoutManagerP.K) != null) {
                        int iB2 = gc6Var.b(iR, i4);
                        if (adapter2.l(iR) != x5a.q) {
                            int i5 = this.c / 2;
                            rect.bottom = i5;
                            rect.top = i5;
                            rect.left = (iB2 * iB) / i4;
                            rect.right = iB - (((iB2 + 1) * iB) / i4);
                            break;
                        } else {
                            rect.top = this.o;
                            break;
                        }
                    }
                }
                break;
            case 2:
                recyclerView.getClass();
                int iR4 = RecyclerView.R(view);
                f6c adapter3 = recyclerView.getAdapter();
                if (adapter3 != null && iR4 >= 0 && iR4 < adapter3.j()) {
                    int i6 = this.o;
                    rect.left = i6;
                    rect.right = i6;
                    if (iR4 != 0) {
                        rect.top = this.c;
                        break;
                    } else {
                        rect.top = this.b;
                        break;
                    }
                }
                break;
            case 3:
                recyclerView.getClass();
                int iR5 = RecyclerView.R(view);
                f6c adapter4 = recyclerView.getAdapter();
                g7d g7dVar = null;
                t93 t93Var = adapter4 instanceof t93 ? (t93) adapter4 : null;
                if (t93Var != null) {
                    Pair pairE = t93Var.E(iR5);
                    Integer num = pairE.first instanceof g7d ? (Integer) pairE.second : -1;
                    Object obj = pairE.first;
                    if ((obj instanceof g7d) && (obj instanceof g7d)) {
                        g7dVar = (g7d) obj;
                    }
                    if (g7dVar != null) {
                        int iJ = g7dVar.j();
                        int iIntValue = num.intValue();
                        if (iIntValue >= 0 && iIntValue < iJ) {
                            e7d e7dVar = (e7d) ((pg7) g7dVar.C(num.intValue()));
                            e7d e7dVar2 = (e7d) g7dVar.G(num.intValue() + 1);
                            boolean z3 = num.intValue() == 0 && iR5 == 0;
                            int i7 = this.o;
                            rect.left = i7;
                            rect.right = i7;
                            rect.top = z3 ? this.b : 0;
                            rect.bottom = (e7dVar2 == null || e7dVar.u() != e7dVar2.u()) ? this.c : 0;
                            break;
                        }
                    }
                }
                break;
            case 4:
                recyclerView.getClass();
                int iR6 = RecyclerView.R(view);
                f6c adapter5 = recyclerView.getAdapter();
                e8d e8dVar = adapter5 instanceof e8d ? (e8d) adapter5 : null;
                if (e8dVar != null && iR6 >= 0 && iR6 < e8dVar.j()) {
                    pg7 pg7Var2 = (pg7) e8dVar.C(iR6);
                    itc itcVar = pg7Var2 instanceof itc ? (itc) pg7Var2 : null;
                    pg7 pg7VarG2 = e8dVar.G(iR6 + 1);
                    itc itcVar2 = pg7VarG2 instanceof itc ? (itc) pg7VarG2 : null;
                    int i8 = 0;
                    boolean z4 = iR6 == 0;
                    int i9 = this.o;
                    rect.left = i9;
                    rect.right = i9;
                    int i10 = this.b;
                    rect.top = z4 ? i10 : 0;
                    if (!hhd.f(itcVar != null ? Integer.valueOf(itcVar.u()) : null, itcVar2 != null ? Integer.valueOf(itcVar2.u()) : null)) {
                        i8 = i10;
                    } else if (itcVar != null && !itcVar.i()) {
                        i8 = this.c;
                    }
                    rect.bottom = i8;
                    break;
                }
                break;
            case 5:
                recyclerView.getClass();
                int iR7 = RecyclerView.R(view);
                f6c adapter6 = recyclerView.getAdapter();
                v8d v8dVar = adapter6 instanceof v8d ? (v8d) adapter6 : null;
                if (v8dVar != null && iR7 >= 0 && iR7 < v8dVar.j()) {
                    pg7 pg7Var3 = (pg7) v8dVar.C(iR7);
                    etc etcVar = pg7Var3 instanceof etc ? (etc) pg7Var3 : null;
                    pg7 pg7VarG3 = v8dVar.G(iR7 + 1);
                    etc etcVar2 = pg7VarG3 instanceof etc ? (etc) pg7VarG3 : null;
                    int i11 = 0;
                    boolean z5 = iR7 == 0;
                    int i12 = this.o;
                    rect.left = i12;
                    rect.right = i12;
                    int i13 = this.b;
                    rect.top = z5 ? i13 : 0;
                    if (!hhd.f(etcVar != null ? Integer.valueOf(etcVar.u()) : null, etcVar2 != null ? Integer.valueOf(etcVar2.u()) : null)) {
                        i11 = i13;
                    } else if (etcVar != null && !etcVar.i()) {
                        i11 = this.c;
                    }
                    rect.bottom = i11;
                    break;
                }
                break;
            case 6:
                b7c b7cVarT = recyclerView.T(view);
                if (b7cVarT != null) {
                    int iR8 = RecyclerView.R(view);
                    f6c adapter7 = recyclerView.getAdapter();
                    int i14 = b7cVarT.Y;
                    if (i14 != 0 && adapter7 != null && iR8 >= 0 && iR8 < adapter7.j()) {
                        int i15 = this.o;
                        rect.left = i15;
                        rect.right = i15;
                        int i16 = this.b;
                        if (iR8 != 0) {
                            if (i14 == rca.s) {
                                rect.top = i16;
                                rect.bottom = this.c;
                                break;
                            }
                        } else {
                            rect.top = i16;
                            break;
                        }
                    }
                }
                break;
            default:
                f6c adapter8 = recyclerView.getAdapter();
                if (adapter8 != null && (iR2 = RecyclerView.R(view)) >= 0 && iR2 < adapter8.j()) {
                    int iX2 = a24.X(81 * dh4.c().getDisplayMetrics().density);
                    int i17 = this.b;
                    int iB3 = hwf.b(recyclerView, iX2, i17);
                    GridLayoutManager gridLayoutManagerP2 = gp0.p(recyclerView);
                    if (gridLayoutManagerP2 != null && (gc6Var2 = gridLayoutManagerP2.K) != null) {
                        int iB4 = gc6Var2.b(iR2, i17);
                        GridLayoutManager gridLayoutManagerP3 = gp0.p(recyclerView);
                        if (((gridLayoutManagerP3 == null || (gc6Var3 = gridLayoutManagerP3.K) == null) ? 1 : gc6Var3.c(iR2)) != i17) {
                            int i18 = this.c / 2;
                            rect.bottom = i18;
                            rect.top = i18;
                            rect.left = (iB4 * iB3) / i17;
                            rect.right = iB3 - (((iB4 + 1) * iB3) / i17);
                            break;
                        } else {
                            rect.top = this.o;
                            break;
                        }
                    }
                }
                break;
        }
    }

    public ix0(int i, int i2, int i3) {
        this.a = i3;
        switch (i3) {
            case 7:
                this.b = i;
                this.c = i2;
                this.o = a24.X(10 * dh4.c().getDisplayMetrics().density);
                break;
            default:
                this.b = i;
                this.c = i2;
                this.o = a24.X(10 * dh4.c().getDisplayMetrics().density);
                break;
        }
    }
}
