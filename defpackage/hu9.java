package defpackage;

/* loaded from: classes.dex */
public final class hu9 implements bw9, xi4 {
    public final /* synthetic */ int a;
    public xi4 b;
    public final Object c;

    public /* synthetic */ hu9(int i, Object obj) {
        this.a = i;
        this.c = obj;
    }

    private final void a(Object obj) {
    }

    private final void e(Object obj) {
    }

    @Override // defpackage.bw9
    public final void b() {
        switch (this.a) {
            case 0:
                ((bw9) this.c).b();
                break;
            default:
                ((g73) this.c).b();
                break;
        }
    }

    @Override // defpackage.bw9
    public final void c(Object obj) {
        int i = this.a;
    }

    @Override // defpackage.bw9
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                this.b = xi4Var;
                ((bw9) this.c).d(this);
                break;
            default:
                this.b = xi4Var;
                ((g73) this.c).d(this);
                break;
        }
    }

    @Override // defpackage.xi4
    public final void f() {
        switch (this.a) {
            case 0:
                this.b.f();
                break;
            default:
                this.b.f();
                break;
        }
    }

    @Override // defpackage.xi4
    public final boolean h() {
        switch (this.a) {
        }
        return this.b.h();
    }

    @Override // defpackage.bw9
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                ((bw9) this.c).onError(th);
                break;
            default:
                ((g73) this.c).onError(th);
                break;
        }
    }
}
