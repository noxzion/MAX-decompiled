package defpackage;

/* loaded from: classes.dex */
public final class kic implements g73, zhd, wx7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ yv1 b;

    public /* synthetic */ kic(zv1 zv1Var, int i) {
        this.a = i;
        this.b = zv1Var;
    }

    @Override // defpackage.zhd
    public void a(Object obj) {
        switch (this.a) {
            case 1:
                this.b.resumeWith(obj);
                break;
            default:
                this.b.resumeWith(obj);
                break;
        }
    }

    @Override // defpackage.g73, defpackage.bw9
    public void b() {
        switch (this.a) {
            case 0:
                this.b.resumeWith(jue.a);
                break;
            default:
                this.b.resumeWith(null);
                break;
        }
    }

    @Override // defpackage.g73, defpackage.zhd
    public final void d(xi4 xi4Var) {
        switch (this.a) {
            case 0:
                ((zv1) this.b).d(new e98(29, xi4Var));
                break;
            case 1:
                ((zv1) this.b).d(new e98(29, xi4Var));
                break;
            default:
                ((zv1) this.b).d(new e98(29, xi4Var));
                break;
        }
    }

    @Override // defpackage.g73, defpackage.zhd
    public final void onError(Throwable th) {
        switch (this.a) {
            case 0:
                this.b.resumeWith(new kcc(th));
                break;
            case 1:
                this.b.resumeWith(new kcc(th));
                break;
            default:
                this.b.resumeWith(new kcc(th));
                break;
        }
    }
}
