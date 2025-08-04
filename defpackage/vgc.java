package defpackage;

/* loaded from: classes.dex */
public final class vgc {
    public final rr3 a;
    public String b;
    public wr3 c;
    public wr3 d;
    public boolean e;
    public int f;

    public vgc(rr3 rr3Var, String str, wr3 wr3Var, wr3 wr3Var2, boolean z, int i) {
        this.a = rr3Var;
        this.b = str;
        this.c = wr3Var;
        this.d = wr3Var2;
        this.e = z;
        this.f = i;
    }

    public final void a(wr3 wr3Var) {
        if (this.e) {
            throw new RuntimeException(vgc.class.getSimpleName().concat("s can not be modified after being added to a Router."));
        }
        this.d = wr3Var;
    }

    public final wr3 b() {
        wr3 overriddenPushHandler = this.a.getOverriddenPushHandler();
        return overriddenPushHandler == null ? this.c : overriddenPushHandler;
    }

    public final void c(wr3 wr3Var) {
        if (this.e) {
            throw new RuntimeException(vgc.class.getSimpleName().concat("s can not be modified after being added to a Router."));
        }
        this.c = wr3Var;
    }

    public final void d(String str) {
        if (this.e) {
            throw new RuntimeException(vgc.class.getSimpleName().concat("s can not be modified after being added to a Router."));
        }
        this.b = str;
    }
}
