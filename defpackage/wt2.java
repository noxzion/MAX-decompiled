package defpackage;

import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class wt2 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ fu2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wt2(fu2 fu2Var, Continuation continuation) {
        super(2, continuation);
        this.Y = fu2Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wt2 wt2Var = (wt2) n((hq2) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        wt2Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wt2 wt2Var = new wt2(this.Y, continuation);
        wt2Var.X = obj;
        return wt2Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        hq2 hq2Var = (hq2) this.X;
        if (fu2.q(this.Y, hq2Var)) {
            zb9 zb9VarA = tq7.a();
            rg5 rg5Var = new rg5(myc.M(new vqe(new es(2, hq2Var.a), new hd1(26)), x51.z0));
            while (rg5Var.hasNext()) {
                zb9VarA.a(((Number) rg5Var.next()).longValue());
            }
            zb9 zb9Var = this.Y.S0;
            long[] jArr = zb9Var.b;
            long[] jArr2 = zb9Var.a;
            int length = jArr2.length - 2;
            boolean z = false;
            if (length >= 0) {
                int i = 0;
                loop1: while (true) {
                    long j = jArr2[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i == length) {
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        int i3 = 0;
                        while (true) {
                            if (i3 >= i2) {
                                if (i2 != 8) {
                                    break;
                                }
                            } else {
                                if ((255 & j) < 128 && (!zb9VarA.d(jArr[(i << 3) + i3]))) {
                                    z = true;
                                    break loop1;
                                }
                                j >>= 8;
                                i3++;
                            }
                        }
                    }
                }
            }
            this.Y.S0 = zb9VarA;
            if (z) {
                this.Y.u();
                fu2 fu2Var = this.Y;
                fu2Var.M0.setValue(fu2Var.L0.getValue());
            } else {
                Iterable iterable = (Iterable) this.Y.N0.a.getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (zb9VarA.d(((y75) it.next()).a)) {
                            this.Y.u();
                            break;
                        }
                    }
                }
                fu2 fu2Var2 = this.Y;
                fu2Var2.M0.setValue(fu2Var2.L0.getValue());
            }
        } else {
            this.Y.S0 = tq7.a;
            this.Y.M0.m(null, hw4.a);
        }
        return jue.a;
    }
}
