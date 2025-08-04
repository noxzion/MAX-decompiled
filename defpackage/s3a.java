package defpackage;

import android.content.res.ColorStateList;

/* loaded from: classes.dex */
public final class s3a extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ t3a o;

    /* JADX WARN: Illegal instructions before constructor call */
    public s3a(t3a t3aVar, int i) {
        this.c = i;
        switch (i) {
            case 2:
                o3a o3aVar = o3a.a;
                this.o = t3aVar;
                super(9, o3aVar);
                break;
            case 3:
                Boolean bool = Boolean.FALSE;
                this.o = t3aVar;
                super(9, bool);
                break;
            case 4:
                Boolean bool2 = Boolean.TRUE;
                this.o = t3aVar;
                super(9, bool2);
                break;
            default:
                yq4 yq4Var = yq4.b;
                this.o = t3aVar;
                super(9, yq4Var);
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (!hhd.f(obj, obj2)) {
                    t3a t3aVar = this.o;
                    if (!t3aVar.G0) {
                        t3aVar.a(t3aVar.getTextFont());
                        break;
                    }
                }
                break;
            case 1:
                if (!hhd.f(obj, obj2)) {
                    t3a t3aVar2 = this.o;
                    if (!t3aVar2.G0) {
                        t3aVar2.a(t3aVar2.getTextFont());
                        break;
                    }
                }
                break;
            case 2:
                if (!hhd.f(obj, obj2)) {
                    s59 s59Var = km4.y0;
                    t3a t3aVar3 = this.o;
                    t3aVar3.f(s59Var.r(t3aVar3));
                    break;
                }
                break;
            case 3:
                if (!hhd.f(obj, obj2)) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    ((Boolean) obj).getClass();
                    t3a t3aVar4 = this.o;
                    if (!zBooleanValue) {
                        t3aVar4.F0.setStroke(a24.X(0 * dh4.c().getDisplayMetrics().density), (ColorStateList) null);
                        break;
                    } else {
                        t3aVar4.F0.setStroke(a24.W(dh4.c().getDisplayMetrics().density * 1.5d), km4.y0.r(t3aVar4).h().f);
                        break;
                    }
                }
                break;
            default:
                if (!hhd.f(obj, obj2)) {
                    boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                    ((Boolean) obj).getClass();
                    t3a t3aVar5 = this.o;
                    t3aVar5.setBackground(zBooleanValue2 ? t3aVar5.F0 : null);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3a(Object obj, t3a t3aVar) {
        super(9, obj);
        this.c = 1;
        this.o = t3aVar;
    }
}
