package defpackage;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class a1a extends u2 {
    public final /* synthetic */ int c;
    public final /* synthetic */ b1a o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1a(b1a b1aVar, int i) {
        super(9, (Object) null);
        this.c = i;
        switch (i) {
            case 1:
                y0a y0aVar = y0a.a;
                this.o = b1aVar;
                super(9, y0aVar);
                break;
            case 2:
                x0a x0aVar = x0a.a;
                this.o = b1aVar;
                super(9, x0aVar);
                break;
            default:
                this.o = b1aVar;
                break;
        }
    }

    @Override // defpackage.u2
    public final void L1(Object obj, Object obj2) {
        switch (this.c) {
            case 0:
                pda pdaVarR = (pda) obj2;
                if (hhd.f((pda) obj, pdaVarR)) {
                    return;
                }
                b1a b1aVar = this.o;
                if (pdaVarR == null) {
                    pdaVarR = km4.y0.r(b1aVar);
                }
                b1aVar.onThemeChanged(pdaVarR);
                return;
            case 1:
                y0a y0aVar = (y0a) obj2;
                if (((y0a) obj) != y0aVar) {
                    int i = z0a.$EnumSwitchMapping$0[y0aVar.ordinal()];
                    b1a b1aVar2 = this.o;
                    if (i == 1) {
                        if (b1aVar2.getTextView().getParent() != null) {
                            b1aVar2.removeView(b1aVar2.getTextView());
                            return;
                        }
                        return;
                    } else {
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (b1aVar2.getTextView().getParent() == null) {
                            b1aVar2.addView(b1aVar2.getTextView());
                            return;
                        }
                        return;
                    }
                }
                return;
            default:
                x0a x0aVar = (x0a) obj2;
                if (((x0a) obj) != x0aVar) {
                    b1a b1aVar3 = this.o;
                    b1aVar3.c(b1aVar3, x0aVar);
                    return;
                }
                return;
        }
    }
}
