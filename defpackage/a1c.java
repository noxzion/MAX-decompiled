package defpackage;

import java.net.Proxy;
import java.net.URI;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class a1c extends b97 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a1c(Object obj, Object obj2, Object obj3, int i) {
        super(0);
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
    }

    public List a() {
        Proxy proxy = (Proxy) this.c;
        if (proxy != null) {
            return Collections.singletonList(proxy);
        }
        URI uriH = ((sm6) this.o).h();
        if (uriH.getHost() == null) {
            return nze.k(Proxy.NO_PROXY);
        }
        List<Proxy> listSelect = ((ca) ((ga0) this.b).e).k.select(uriH);
        return (listSelect == null || listSelect.isEmpty()) ? nze.k(Proxy.NO_PROXY) : nze.w(listSelect);
    }

    @Override // defpackage.s16
    public final Object invoke() {
        switch (this.a) {
            case 0:
                return ((iy1) this.b).b.k(((ca) this.o).a.e, ((be6) this.c).a());
            default:
                return a();
        }
    }
}
