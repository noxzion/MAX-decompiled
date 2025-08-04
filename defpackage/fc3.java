package defpackage;

import android.os.Build;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class fc3 extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ hc3 o;

    /* JADX WARN: Illegal instructions before constructor call */
    public fc3(hc3 hc3Var, int i) {
        this.c = i;
        switch (i) {
            case 1:
                this.o = hc3Var;
                super(9, (Object) 0);
                break;
            default:
                ec3 ec3Var = ec3.NORMAL;
                this.o = hc3Var;
                super(9, ec3Var);
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [okd] */
    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                ec3 ec3Var = (ec3) obj2;
                s59 s59Var = km4.y0;
                hc3 hc3Var = this.o;
                final int i = s59Var.r(hc3Var).i(ec3Var.a);
                int iOrdinal = ec3Var.ordinal();
                ru3 ru3Var = ru3.b;
                final vkd vkdVar = hc3Var.f2;
                if (iOrdinal == 0) {
                    hc3Var.setInputsEnabled(false);
                    ArrayList arrayListG0 = hc3.G0(hc3Var);
                    gc3 gc3Var = new gc3(hc3Var, ec3Var, 0);
                    vkdVar.getClass();
                    final int i2 = 0;
                    skd skdVar = new skd(arrayListG0, gc3Var, vkdVar, new u16() { // from class: okd
                        @Override // defpackage.u16
                        public final Object invoke(Object obj3) {
                            hx6 hx6Var = (hx6) obj3;
                            switch (i2) {
                                case 0:
                                    vkdVar.getClass();
                                    vkd.a(hx6Var, i);
                                    break;
                                default:
                                    vkdVar.getClass();
                                    vkd.a(hx6Var, i);
                                    break;
                            }
                            return jue.a;
                        }
                    }, null);
                    ou3 ou3Var = vkdVar.a;
                    qod qodVarE = xs7.E(ou3Var, null, ru3Var, skdVar, 1);
                    k77[] k77VarArr = vkd.e;
                    vkdVar.d.o1(vkdVar, k77VarArr[1], qodVarE);
                    vkdVar.c.o1(vkdVar, k77VarArr[0], xs7.E(ou3Var, null, ru3Var, new ukd(arrayListG0, vkdVar, new kbb(2, vkdVar, vkd.class, "animateShackingView", "animateShackingView(Lone/me/sdk/codeinput/InputController;)V", 4, 4), null), 1));
                    return;
                }
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    hc3Var.setInputsEnabled(true);
                    ArrayList arrayListG02 = hc3.G0(hc3Var);
                    gc3 gc3Var2 = new gc3(hc3Var, ec3Var, 2);
                    vkdVar.b();
                    vkdVar.d.o1(vkdVar, vkd.e[1], xs7.E(vkdVar.a, null, ru3Var, new qkd(arrayListG02, gc3Var2, new su6(vkdVar, i), 300L, null), 1));
                    return;
                }
                hc3Var.setInputsEnabled(!hc3Var.getDisableInputsForError());
                if (Build.VERSION.SDK_INT >= 30) {
                    lp.K(hc3Var, je6.REJECT);
                }
                ArrayList arrayListG03 = hc3.G0(hc3Var);
                gc3 gc3Var3 = new gc3(hc3Var, ec3Var, 1);
                vkdVar.b();
                fnd fndVar = new fnd(hc3Var, fnd.p);
                gnd gndVar = new gnd(0.0f);
                gndVar.b(1500.0f);
                gndVar.a(0.2f);
                fndVar.m = gndVar;
                fndVar.a = 3000.0f;
                fndVar.g();
                final int i3 = 1;
                vkdVar.d.o1(vkdVar, vkd.e[1], xs7.E(vkdVar.a, null, ru3Var, new qkd(arrayListG03, gc3Var3, new u16() { // from class: okd
                    @Override // defpackage.u16
                    public final Object invoke(Object obj3) {
                        hx6 hx6Var = (hx6) obj3;
                        switch (i3) {
                            case 0:
                                vkdVar.getClass();
                                vkd.a(hx6Var, i);
                                break;
                            default:
                                vkdVar.getClass();
                                vkd.a(hx6Var, i);
                                break;
                        }
                        return jue.a;
                    }
                }, 200L, null), 1));
                return;
            default:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                int iIntValue = ((Number) obj2).intValue();
                ((Number) obj).intValue();
                hc3 hc3Var2 = this.o;
                hc3Var2.setAdapter(new kkd(iIntValue, hc3Var2, new oh2(2, hc3Var2)));
                return;
        }
    }
}
