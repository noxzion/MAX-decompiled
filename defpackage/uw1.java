package defpackage;

/* loaded from: classes.dex */
public final /* synthetic */ class uw1 implements tn1 {
    public final /* synthetic */ ww1 a;

    public void a() {
        ww1 ww1Var = this.a;
        synchronized (ww1Var.a) {
            try {
                if (ww1Var.i == 5) {
                    ww1Var.k(ww1Var.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        String str;
        ww1 ww1Var = this.a;
        synchronized (ww1Var.a) {
            e07.p("Release completer expected to be null", ww1Var.k == null);
            ww1Var.k = sn1Var;
            str = "Release[session=" + ww1Var + "]";
        }
        return str;
    }
}
