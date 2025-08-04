package defpackage;

import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final /* synthetic */ class x65 implements i4f {
    public final /* synthetic */ int a;
    public final /* synthetic */ y65 b;
    public final /* synthetic */ CountDownLatch c;

    public /* synthetic */ x65(y65 y65Var, CountDownLatch countDownLatch, int i) {
        this.a = i;
        this.b = y65Var;
        this.c = countDownLatch;
    }

    @Override // defpackage.i4f
    public final void run() {
        switch (this.a) {
            case 0:
                this.b.C(this.c);
                break;
            default:
                this.b.C(this.c);
                break;
        }
    }
}
