package defpackage;

/* loaded from: classes.dex */
public final class dy7 extends cd4 implements wx7, zhd {
    public final /* synthetic */ int c;
    public xi4 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dy7(bw9 bw9Var, int i) {
        super(bw9Var);
        this.c = i;
    }

    @Override // defpackage.wx7
    public void b() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.a.b();
    }

    @Override // defpackage.wx7
    public final void d(xi4 xi4Var) {
        switch (this.c) {
            case 0:
                if (bj4.g(this.o, xi4Var)) {
                    this.o = xi4Var;
                    this.a.d(this);
                    break;
                }
                break;
            default:
                if (bj4.g(this.o, xi4Var)) {
                    this.o = xi4Var;
                    this.a.d(this);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.cd4, defpackage.xi4
    public final void f() {
        switch (this.c) {
            case 0:
                super.f();
                this.o.f();
                break;
            default:
                super.f();
                this.o.f();
                break;
        }
    }

    @Override // defpackage.wx7
    public final void onError(Throwable th) {
        switch (this.c) {
            case 0:
                if ((get() & 54) == 0) {
                    lazySet(2);
                    this.a.onError(th);
                    break;
                } else {
                    xs7.F(th);
                    break;
                }
            default:
                if ((get() & 54) == 0) {
                    lazySet(2);
                    this.a.onError(th);
                    break;
                } else {
                    xs7.F(th);
                    break;
                }
        }
    }
}
