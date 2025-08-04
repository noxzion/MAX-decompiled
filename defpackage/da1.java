package defpackage;

import java.util.Comparator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class da1 implements pj5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ da1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
        this.X = obj4;
    }

    @Override // defpackage.pj5
    public final Object c(rj5 rj5Var, Continuation continuation) {
        switch (this.a) {
            case 0:
                pj5[] pj5VarArr = (pj5[]) this.b;
                Object objG = d8.g(rj5Var, new ba1(pj5VarArr, 0), new ca1(null, (ou3) this.c, (List) this.o, (ga1) this.X), continuation, pj5VarArr);
                if (objG != pu3.a) {
                    break;
                }
                break;
            case 1:
                Object objC = ((pj5) this.b).c(new t02(rj5Var, (Comparator) this.c, (fu2) this.o, (Long) this.X, 2), continuation);
                if (objC != pu3.a) {
                    break;
                }
                break;
            case 2:
                Object objC2 = ((pj5) this.b).c(new t02(rj5Var, (ly6) this.c, (t97) this.o, (t97) this.X, 3), continuation);
                if (objC2 != pu3.a) {
                    break;
                }
                break;
            case 3:
                Object objC3 = ((pj5) this.b).c(new t02(rj5Var, (r17) this.c, (t97) this.o, (t97) this.X, 4), continuation);
                if (objC3 != pu3.a) {
                    break;
                }
                break;
            default:
                Object objC4 = ((pj5) this.b).c(new t02(rj5Var, (Comparator) this.c, (ksa) this.o, (Long) this.X, 5), continuation);
                if (objC4 != pu3.a) {
                    break;
                }
                break;
        }
        return jue.a;
    }
}
