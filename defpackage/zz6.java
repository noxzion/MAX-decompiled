package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import ru.ok.messages.video.fetcher.FetcherException;

/* loaded from: classes2.dex */
public final class zz6 extends kj0 {
    public final ad3 a;
    public final lce b;
    public final mbe c;
    public final tt0 d;
    public final pk e;
    public final long f;
    public final long g;
    public final long h;
    public final String i;
    public volatile long j;
    public final vw k = new vw();
    public final AtomicBoolean l = new AtomicBoolean(false);

    public zz6(ad3 ad3Var, lce lceVar, mbe mbeVar, tt0 tt0Var, pk pkVar, long j, long j2, long j3, String str) {
        this.a = ad3Var;
        this.b = lceVar;
        this.c = mbeVar;
        this.d = tt0Var;
        this.e = pkVar;
        this.f = j;
        this.g = j2;
        this.h = j3;
        this.i = str;
    }

    @Override // defpackage.kj0
    public final dhd a() {
        vw vwVar = this.k;
        Object obj = vwVar.a.get();
        Object obj2 = vw.X;
        if (obj == obj2 && vwVar.c != null) {
            vw vwVar2 = this.k;
            return dhd.g(vwVar2.a.get() == obj2 ? vwVar2.c : null);
        }
        vw vwVar3 = this.k;
        e3 e3Var = new e3(this);
        vwVar3.getClass();
        kt9 kt9Var = new kt9(vwVar3, new ea6(15, e3Var), new mv4(15, e3Var), new d36(e3Var));
        lce lceVar = this.b;
        lceVar.getClass();
        mv9 mv9Var = new mv9(0, new au9(kt9Var, new ice(lceVar, 1, 2), 6));
        if (this.l.get()) {
            return mv9Var;
        }
        if (!this.a.e()) {
            return dhd.f(new FetcherException(2, "No internet connection"));
        }
        this.d.d(this);
        this.l.compareAndSet(false, true);
        this.j = ((gy9) this.e).M(false, this.f, this.g, this.h, 0L, "", false, true, this.i);
        return mv9Var;
    }

    @a1e
    public final void onEvent(h7f h7fVar) {
        if (h7fVar.a != this.j) {
            return;
        }
        vw vwVar = this.k;
        if (vwVar.a.get() == vw.X && vwVar.b == null) {
            return;
        }
        ((nbe) this.c).a().b(new zo5(h7fVar, 8, this));
    }

    @a1e
    public final void onEvent(jh0 jh0Var) {
        if (jh0Var.a != this.j) {
            return;
        }
        vw vwVar = this.k;
        if (vwVar.a.get() == vw.X && vwVar.b == null) {
            return;
        }
        ((nbe) this.c).a().b(new zo5(jh0Var, 7, this));
    }
}
