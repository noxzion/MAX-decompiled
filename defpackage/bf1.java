package defpackage;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class bf1 extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ cf1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf1(cf1 cf1Var, int i) {
        super(9, (Object) null);
        this.c = i;
        switch (i) {
            case 1:
                ze1 ze1Var = ze1.a;
                this.o = cf1Var;
                super(9, ze1Var);
                break;
            default:
                this.o = cf1Var;
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        rwa owaVar;
        switch (this.c) {
            case 0:
                pda pdaVar = (pda) obj2;
                if (hhd.f((pda) obj, pdaVar)) {
                    return;
                }
                this.o.getFakePipView().setCustomTheme(pdaVar);
                return;
            case 1:
                ze1 ze1Var = (ze1) obj2;
                if (((ze1) obj) != ze1Var) {
                    int iOrdinal = ze1Var.ordinal();
                    cf1 cf1Var = this.o;
                    if (iOrdinal == 0) {
                        owaVar = pwa.a;
                    } else if (iOrdinal == 1) {
                        owaVar = new owa(cf1Var, new mv4(5, cf1Var), cf1Var.getPipPositionMediator());
                    } else {
                        if (iOrdinal != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        owaVar = new awa(cf1Var, new ea6(5, cf1Var), cf1Var.getPipPositionMediator());
                    }
                    cf1Var.o = owaVar;
                    return;
                }
                return;
            default:
                if (hhd.f(obj, obj2)) {
                    return;
                }
                cf1 cf1Var2 = this.o;
                cf1Var2.c(cf1Var2.getLeft(), cf1Var2.getTop(), cf1Var2.getRight(), cf1Var2.getBottom());
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf1(ewa ewaVar, cf1 cf1Var) {
        super(9, ewaVar);
        this.c = 2;
        this.o = cf1Var;
    }
}
