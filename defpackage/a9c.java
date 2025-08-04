package defpackage;

import java.util.Collections;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class a9c extends ol implements qce, tna {
    public final long o;

    public a9c(long j, long j2) {
        super(j);
        this.o = j2;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        b9c b9cVar = (b9c) lbeVar;
        ((j2b) r()).a.l("user.deviceAvatarPath", null);
        n().u(Collections.singletonList(b9cVar.c));
        l().c(new c9c(this.a, b9cVar.c));
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        if (!iu7.F(uaeVar.b)) {
            f();
        }
        l().c(new jh0(this.a, uaeVar));
    }

    @Override // defpackage.tna
    public final int e() {
        return 1;
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [java.io.Serializable, long[]] */
    @Override // defpackage.tna
    public final void f() {
        long jS = ((j2b) r()).a.s();
        if (jS > 0) {
            gy9 gy9Var = (gy9) j();
            gy9.v(gy9Var, new q92(((j2b) gy9Var.z()).a.n(), new long[]{jS}, 1));
        }
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.RemoveContactPhoto removeContactPhoto = new Tasks.RemoveContactPhoto();
        removeContactPhoto.requestId = this.a;
        removeContactPhoto.photoId = this.o;
        return gr8.toByteArray(removeContactPhoto);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.M0;
    }

    @Override // defpackage.ol
    public final ibe i() {
        return new bm9(this.o);
    }
}
