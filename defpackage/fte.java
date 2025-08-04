package defpackage;

import android.view.WindowManager;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes.dex */
public final class fte implements q4f, of3, tx9, kx9, gx9 {
    public Object a;

    public /* synthetic */ fte(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.tx9
    public void a(Object obj) {
        ((CountDownLatch) this.a).countDown();
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        ((cia) this.a).f.invoke("error occurred: " + ((Throwable) obj));
    }

    @Override // defpackage.q4f
    public void b(xle xleVar) {
        xleVar.c(((WindowManager) this.a).getDefaultDisplay());
    }

    @Override // defpackage.q4f
    public void c() {
    }

    @Override // defpackage.gx9
    public void d() {
        ((CountDownLatch) this.a).countDown();
    }

    @Override // defpackage.kx9
    public void onFailure(Exception exc) {
        ((CountDownLatch) this.a).countDown();
    }

    public /* synthetic */ fte(vbe vbeVar) {
        t4g t4gVar = new t4g(vbeVar);
        this.a = a1g.a(new rbf(a1g.a(new ul7(a1g.a(new j1c(t4gVar, 16, a1g.a(new qqe(t4gVar)))), a1g.a(new c9(29, t4gVar)), t4gVar))));
    }

    public /* synthetic */ fte() {
        this.a = new CountDownLatch(1);
    }
}
