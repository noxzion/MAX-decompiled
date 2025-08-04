package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class cv9 extends ArrayList implements yu9 {
    public volatile int a;

    @Override // defpackage.yu9
    public final void a() {
        add(ap9.a);
        this.a++;
    }

    @Override // defpackage.yu9
    public final void b(Object obj) {
        add(obj);
        this.a++;
    }

    @Override // defpackage.yu9
    public final void c(wu9 wu9Var) {
        if (wu9Var.getAndIncrement() != 0) {
            return;
        }
        bw9 bw9Var = wu9Var.b;
        int iAddAndGet = 1;
        while (!wu9Var.o) {
            int i = this.a;
            Integer num = (Integer) wu9Var.c;
            int iIntValue = num != null ? num.intValue() : 0;
            while (iIntValue < i) {
                if (ap9.a(bw9Var, get(iIntValue)) || wu9Var.o) {
                    return;
                } else {
                    iIntValue++;
                }
            }
            wu9Var.c = Integer.valueOf(iIntValue);
            iAddAndGet = wu9Var.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
    }

    @Override // defpackage.yu9
    public final void d(Throwable th) {
        add(new yo9(th));
        this.a++;
    }
}
