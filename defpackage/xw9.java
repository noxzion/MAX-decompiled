package defpackage;

import java.util.ListIterator;

/* loaded from: classes.dex */
public final class xw9 extends b97 implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ex9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xw9(ex9 ex9Var, int i) {
        super(1);
        this.a = i;
        this.b = ex9Var;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        Object objPrevious;
        Object objPrevious2;
        switch (this.a) {
            case 0:
                ex9 ex9Var = this.b;
                lr lrVar = ex9Var.b;
                ListIterator listIterator = lrVar.listIterator(lrVar.getSize());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        objPrevious = listIterator.previous();
                        if (((ww9) objPrevious).a) {
                        }
                    } else {
                        objPrevious = null;
                    }
                }
                ww9 ww9Var = (ww9) objPrevious;
                if (ex9Var.c != null) {
                    ex9Var.c();
                }
                ex9Var.c = ww9Var;
                if (ww9Var != null) {
                    ww9Var.d();
                }
                break;
            default:
                gd0 gd0Var = (gd0) obj;
                ex9 ex9Var2 = this.b;
                ww9 ww9Var2 = ex9Var2.c;
                if (ww9Var2 == null) {
                    lr lrVar2 = ex9Var2.b;
                    ListIterator listIterator2 = lrVar2.listIterator(lrVar2.size());
                    while (true) {
                        if (listIterator2.hasPrevious()) {
                            objPrevious2 = listIterator2.previous();
                            if (((ww9) objPrevious2).a) {
                            }
                        } else {
                            objPrevious2 = null;
                        }
                    }
                    ww9Var2 = (ww9) objPrevious2;
                }
                if (ww9Var2 != null) {
                    ww9Var2.c(gd0Var);
                }
                break;
        }
        return jue.a;
    }
}
