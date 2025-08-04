package defpackage;

import android.view.ViewParent;

/* loaded from: classes.dex */
public final class kq2 implements s16 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public kq2(qoc qocVar, zoc zocVar, toc tocVar) {
        this.b = qocVar;
        this.c = zocVar;
        this.o = tocVar;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return new ja5(((w4) this.o).d(tr2.class), (r7e) ((t97) this.b), (r7e) ((t97) this.c));
            default:
                qoc qocVar = (qoc) this.b;
                ViewParent parent = qocVar.getParent();
                zoc zocVar = (zoc) this.c;
                if (parent != null) {
                    zocVar.removeView(qocVar);
                }
                toc tocVar = toc.a;
                toc tocVar2 = (toc) this.o;
                if (tocVar2 == tocVar) {
                    zocVar.addView(qocVar, zocVar.getChildCount());
                } else {
                    zocVar.addView(qocVar, 0);
                }
                zoc.a(tocVar2, zocVar.y0, zocVar.z0, new to1(qocVar, zocVar, tocVar2, 13));
                return Boolean.TRUE;
        }
    }

    public kq2(r7e r7eVar, w4 w4Var, r7e r7eVar2) {
        this.b = r7eVar;
        this.o = w4Var;
        this.c = r7eVar2;
    }
}
