package defpackage;

import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class sm implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ dn b;

    public /* synthetic */ sm(dn dnVar, int i) {
        this.a = i;
        this.b = dnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        switch (this.a) {
            case 0:
                dn dnVar = this.b;
                if ((dnVar.o1 & 1) != 0) {
                    dnVar.u(0);
                }
                if ((dnVar.o1 & 4096) != 0) {
                    dnVar.u(108);
                }
                dnVar.n1 = false;
                dnVar.o1 = 0;
                break;
            default:
                dn dnVar2 = this.b;
                dnVar2.L0.showAtLocation(dnVar2.K0, 55, 0, 0);
                zbf zbfVar = dnVar2.N0;
                if (zbfVar != null) {
                    zbfVar.b();
                }
                if (!(dnVar2.O0 && (viewGroup = dnVar2.P0) != null && viewGroup.isLaidOut())) {
                    dnVar2.K0.setAlpha(1.0f);
                    dnVar2.K0.setVisibility(0);
                    break;
                } else {
                    dnVar2.K0.setAlpha(0.0f);
                    zbf zbfVarA = eaf.a(dnVar2.K0);
                    zbfVarA.a(1.0f);
                    dnVar2.N0 = zbfVarA;
                    zbfVarA.d(new tm(0, this));
                    break;
                }
                break;
        }
    }
}
