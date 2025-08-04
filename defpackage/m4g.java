package defpackage;

/* loaded from: classes.dex */
public abstract class m4g implements Runnable {
    public final vde a;

    public m4g() {
        this.a = null;
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        try {
            a();
        } catch (Exception e) {
            vde vdeVar = this.a;
            if (vdeVar != null) {
                vdeVar.c(e);
            }
        }
    }

    public m4g(vde vdeVar) {
        this.a = vdeVar;
    }
}
