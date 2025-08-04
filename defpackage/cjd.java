package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class cjd extends AtomicInteger implements xi4 {
    public final zhd a;
    public final j26 b;
    public final djd[] c;
    public Object[] o;

    public cjd(int i, j26 j26Var, zhd zhdVar) {
        super(i);
        this.a = zhdVar;
        this.b = j26Var;
        djd[] djdVarArr = new djd[i];
        for (int i2 = 0; i2 < i; i2++) {
            djdVarArr[i2] = new djd(this, i2);
        }
        this.c = djdVarArr;
        this.o = new Object[i];
    }

    public final void a(Throwable th, int i) {
        if (getAndSet(0) <= 0) {
            xs7.F(th);
            return;
        }
        djd[] djdVarArr = this.c;
        int length = djdVarArr.length;
        for (int i2 = 0; i2 < i; i2++) {
            djd djdVar = djdVarArr[i2];
            djdVar.getClass();
            bj4.a(djdVar);
        }
        while (true) {
            i++;
            if (i >= length) {
                this.o = null;
                this.a.onError(th);
                return;
            } else {
                djd djdVar2 = djdVarArr[i];
                djdVar2.getClass();
                bj4.a(djdVar2);
            }
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        if (getAndSet(0) > 0) {
            for (djd djdVar : this.c) {
                djdVar.getClass();
                bj4.a(djdVar);
            }
            this.o = null;
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        return get() <= 0;
    }
}
