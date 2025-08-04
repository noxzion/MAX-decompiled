package defpackage;

import android.view.View;

/* loaded from: classes2.dex */
public final class nzb extends ibe implements i0c {
    public u16 X;
    public syb Y;
    public boolean Z;
    public boolean o;

    public nzb() {
        super(new qq9(28));
        this.o = true;
    }

    @Override // defpackage.i0c
    public final void f(yr8 yr8Var, boolean z) {
        ((xyb) Q()).setOnChipClickListener(this.X);
        syb sybVar = this.Y;
        if (sybVar != null) {
            ((xyb) Q()).setChipObserver(sybVar);
        }
        ((xyb) Q()).setStackFromEnd(this.Z);
        ((xyb) Q()).setIncoming(this.o);
        ((xyb) Q()).f(yr8Var, z);
        u();
    }

    @Override // defpackage.i0c
    public final void k(dr0 dr0Var, boolean z) {
        t97 t97Var = (t97) this.c;
        if (t97Var.a()) {
            xyb xybVar = (xyb) Q();
            xybVar.getClass();
            int i = 0;
            while (i < xybVar.getChildCount()) {
                int i2 = i + 1;
                View childAt = xybVar.getChildAt(i);
                if (childAt == null) {
                    throw new IndexOutOfBoundsException();
                }
                vyb vybVar = (vyb) childAt;
                gr0 gr0Var = dr0Var.b;
                xq0 xq0Var = dr0Var.a;
                if (z) {
                    cr0 cr0Var = xq0Var.c;
                    vybVar.w0 = cr0Var.a;
                    vybVar.x0 = cr0Var.b;
                    hr0 hr0Var = gr0Var.a;
                    vybVar.y0 = hr0Var.a;
                    vybVar.z0 = hr0Var.b;
                } else {
                    cr0 cr0Var2 = xq0Var.c;
                    vybVar.w0 = cr0Var2.c;
                    vybVar.x0 = cr0Var2.d;
                    hr0 hr0Var2 = gr0Var.a;
                    vybVar.y0 = hr0Var2.c;
                    vybVar.z0 = hr0Var2.d;
                }
                vybVar.invalidate();
                i = i2;
            }
        }
    }

    @Override // defpackage.i0c
    public final void q(boolean z) {
        t97 t97Var = (t97) this.c;
        if (t97Var.a()) {
            ((xyb) Q()).f(null, z);
        }
    }

    @Override // defpackage.i0c
    public final void setChipObserver(syb sybVar) {
        if (((t97) this.c).a()) {
            ((xyb) Q()).setChipObserver(sybVar);
        } else {
            this.Y = sybVar;
        }
    }

    @Override // defpackage.i0c
    public final void setIsIncoming(boolean z) {
        this.o = z;
    }

    @Override // defpackage.i0c
    public final void setOnClickListener(u16 u16Var) {
        this.X = u16Var;
    }

    @Override // defpackage.i0c
    public final void setStackFromEnd(boolean z) {
        this.Z = z;
    }
}
