package defpackage;

/* loaded from: classes.dex */
public final class xac {
    public final fb0 a;
    public final z9e b;
    public final vn1 c;
    public final vn1 d;
    public sn1 e;
    public sn1 f;
    public boolean g = false;
    public boolean h = false;
    public ch7 i;

    public xac(fb0 fb0Var, z9e z9eVar) {
        this.a = fb0Var;
        this.b = z9eVar;
        final int i = 0;
        this.c = hwf.f(new tn1(this) { // from class: wac
            public final /* synthetic */ xac b;

            {
                this.b = this;
            }

            @Override // defpackage.tn1
            public final String z(sn1 sn1Var) {
                switch (i) {
                    case 0:
                        this.b.e = sn1Var;
                        return "CaptureCompleteFuture";
                    default:
                        this.b.f = sn1Var;
                        return "RequestCompleteFuture";
                }
            }
        });
        final int i2 = 1;
        this.d = hwf.f(new tn1(this) { // from class: wac
            public final /* synthetic */ xac b;

            {
                this.b = this;
            }

            @Override // defpackage.tn1
            public final String z(sn1 sn1Var) {
                switch (i2) {
                    case 0:
                        this.b.e = sn1Var;
                        return "CaptureCompleteFuture";
                    default:
                        this.b.f = sn1Var;
                        return "RequestCompleteFuture";
                }
            }
        });
    }

    public final void a() {
        e07.p("The callback can only complete once.", !this.d.b.isDone());
        this.f.b(null);
    }
}
