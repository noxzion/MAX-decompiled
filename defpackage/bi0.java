package defpackage;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final /* synthetic */ class bi0 implements rf3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ av7 b;

    public /* synthetic */ bi0(av7 av7Var, int i) {
        this.a = i;
        this.b = av7Var;
    }

    @Override // defpackage.rf3
    public final void accept(Object obj) {
        av7 av7Var;
        switch (this.a) {
            case 0:
                be9 be9Var = (be9) obj;
                be9Var.getClass();
                av7 av7Var2 = this.b;
                long j = av7Var2.c;
                long j2 = be9Var.G0.h;
                ConcurrentHashMap concurrentHashMap = be9Var.c;
                ge9 ge9Var = (ge9) be9Var.b;
                dm7 dm7Var = av7Var2.a;
                if (j == j2) {
                    be9Var.b2(new ai0(16));
                    av7 av7Var3 = (av7) concurrentHashMap.get(Long.valueOf(be9Var.G0.h));
                    if (av7Var3 != null) {
                        be9Var.L0.c(av7Var3);
                    }
                    ((af9) ge9Var).B(dm7Var.a, dm7Var.b, false);
                } else {
                    if (j2 != -1 && (av7Var = (av7) concurrentHashMap.get(Long.valueOf(j2))) != null) {
                        zu7 zu7VarA = av7Var.a();
                        zu7VarA.d = ev7.b;
                        concurrentHashMap.put(Long.valueOf(av7Var.c), new av7(zu7VarA));
                    }
                    long j3 = be9Var.G0.h;
                    long j4 = av7Var2.c;
                    if (j4 != j3) {
                        be9Var.b2(new bi0(av7Var2, 3));
                        av7 av7Var4 = (av7) concurrentHashMap.get(Long.valueOf(be9Var.G0.h));
                        if (av7Var4 != null) {
                            zu7 zu7VarA2 = av7Var4.a();
                            zu7VarA2.d = ev7.c;
                            concurrentHashMap.put(Long.valueOf(av7Var4.c), new av7(zu7VarA2));
                            be9Var.L0.c(av7Var4);
                        }
                        be9Var.g2(j4);
                        ((af9) ge9Var).B(dm7Var.a, dm7Var.b, false);
                    }
                }
                ((af9) ge9Var).A(-1L, av7Var2.k);
                be9Var.J0 = true;
                be9Var.h2(null);
                be9Var.e2();
                break;
            case 1:
                be9 be9Var2 = (be9) obj;
                be9Var2.getClass();
                av7 av7Var5 = this.b;
                long j5 = av7Var5.j;
                long j6 = be9Var2.G0.o;
                ge9 ge9Var2 = (ge9) be9Var2.b;
                dm7 dm7Var2 = av7Var5.a;
                if (j5 != j6) {
                    if (((List) be9Var2.o.get(Long.valueOf(av7Var5.c))) != null) {
                        be9Var2.b2(new bi0(av7Var5, 4));
                        be9Var2.h2(null);
                        af9 af9Var = (af9) ge9Var2;
                        af9Var.A(av7Var5.j, av7Var5.k);
                        av7 av7Var6 = (av7) be9Var2.c.get(Long.valueOf(be9Var2.G0.h));
                        if (av7Var6 != null) {
                            be9Var2.L0.c(av7Var6);
                        }
                        af9Var.B(dm7Var2.a, dm7Var2.b, false);
                        break;
                    }
                } else {
                    ((af9) ge9Var2).B(dm7Var2.a, dm7Var2.b, false);
                    break;
                }
                break;
            case 2:
                ((fm7) obj).h = this.b.c;
                break;
            case 3:
                fm7 fm7Var = (fm7) obj;
                fm7Var.h = this.b.c;
                fm7Var.o = -1L;
                break;
            default:
                ((fm7) obj).o = this.b.j;
                break;
        }
    }
}
