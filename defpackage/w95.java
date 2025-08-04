package defpackage;

import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes2.dex */
public final class w95 {
    public static final /* synthetic */ int h = 0;
    public final pk a;
    public final lce b;
    public final qmc c;
    public final qmc d;
    public final jee e;
    public final ConcurrentHashMap f = new ConcurrentHashMap();
    public final n83 g = new n83();

    public w95(pk pkVar, lce lceVar, qmc qmcVar, qmc qmcVar2, tt0 tt0Var, jee jeeVar) {
        this.a = pkVar;
        this.b = lceVar;
        this.c = qmcVar;
        this.d = qmcVar2;
        this.e = jeeVar;
        tt0Var.d(this);
    }

    public final sid a(Callable callable) {
        sid sidVar = new sid();
        this.f.put((Long) callable.call(), sidVar);
        return sidVar;
    }

    @a1e
    public void onEvent(ft ftVar) {
        sid sidVar = (sid) this.f.get(Long.valueOf(ftVar.a));
        if (sidVar != null) {
            sidVar.a(ftVar);
        }
    }

    @a1e
    public void onEvent(tt ttVar) {
        sid sidVar = (sid) this.f.get(Long.valueOf(ttVar.a));
        if (sidVar != null) {
            sidVar.a(ttVar);
        }
    }

    @a1e
    public void onEvent(nt ntVar) {
        sid sidVar = (sid) this.f.get(Long.valueOf(ntVar.a));
        if (sidVar != null) {
            sidVar.a(ntVar);
        }
    }

    @a1e
    public void onEvent(qt qtVar) {
        sid sidVar = (sid) this.f.get(Long.valueOf(qtVar.a));
        if (sidVar != null) {
            sidVar.a(qtVar);
        }
    }

    @a1e
    public void onEvent(jh0 jh0Var) {
        sid sidVar = (sid) this.f.get(Long.valueOf(jh0Var.a));
        if (sidVar != null) {
            sidVar.onError(new TamErrorException(jh0Var.b));
        }
    }
}
