package defpackage;

/* loaded from: classes.dex */
public final class mo1 implements dd3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ed3 b;
    public final /* synthetic */ Object c;

    public /* synthetic */ mo1(ed3 ed3Var, Object obj, int i) {
        this.a = i;
        this.b = ed3Var;
        this.c = obj;
    }

    private final void c() {
    }

    @Override // defpackage.dd3
    public final void a() {
        switch (this.a) {
            case 0:
                break;
            default:
                ed3 ed3Var = this.b;
                if (ed3Var.f()) {
                    ed3Var.e(this);
                    ((yv1) this.c).resumeWith(jue.a);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.dd3
    public final void b() {
        switch (this.a) {
            case 0:
                ((a5b) ((d5b) this.c)).n(this.b.d() ? vye.a : vye.b);
                break;
            default:
                ed3 ed3Var = this.b;
                if (ed3Var.f()) {
                    ed3Var.e(this);
                    ((yv1) this.c).resumeWith(jue.a);
                    break;
                }
                break;
        }
    }
}
