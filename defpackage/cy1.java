package defpackage;

import java.util.ArrayDeque;

/* loaded from: classes.dex */
public final class cy1 extends p1e {
    public final /* synthetic */ int Y;
    public Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cy1() {
        super(2);
        this.Y = 0;
    }

    @Override // defpackage.p1e
    public final void v() {
        switch (this.Y) {
            case 0:
                zx1 zx1Var = (zx1) this.Z;
                zx1Var.getClass();
                ey1 ey1Var = (ey1) zx1Var.b;
                ey1Var.getClass();
                this.b = 0;
                this.o = null;
                ey1Var.b.add(this);
                return;
            case 1:
                ArrayDeque arrayDeque = (ArrayDeque) ((ex) this.Z).Y;
                swb.h(arrayDeque.size() < 2);
                swb.e(!arrayDeque.contains(this));
                this.b = 0;
                this.o = null;
                arrayDeque.addFirst(this);
                return;
            default:
                ahd ahdVar = (ahd) this.Z;
                synchronized (ahdVar.b) {
                    this.b = 0;
                    this.o = null;
                    int i = ahdVar.w0;
                    ahdVar.w0 = i + 1;
                    ahdVar.Y[i] = this;
                    if (!ahdVar.c.isEmpty() && ahdVar.w0 > 0) {
                        ahdVar.b.notify();
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cy1(i1e i1eVar, int i) {
        super(2);
        this.Y = i;
        this.Z = i1eVar;
    }
}
