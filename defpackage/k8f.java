package defpackage;

import java.util.Map;
import ru.ok.messages.video.fetcher.FetcherException;

/* loaded from: classes2.dex */
public final /* synthetic */ class k8f implements yx7, of3 {
    public final /* synthetic */ l8f a;
    public final /* synthetic */ o10 b;
    public final /* synthetic */ n10 c;

    public /* synthetic */ k8f(l8f l8fVar, n10 n10Var, o10 o10Var) {
        this.a = l8fVar;
        this.c = n10Var;
        this.b = o10Var;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        l8f l8fVar = this.a;
        l8fVar.getClass();
        String str = this.b.q;
        l8fVar.a.getClass();
        x3f.a.put(str, new w3f((xb5) obj, System.currentTimeMillis()));
        bd bdVar = (bd) l8fVar.c.get();
        if (bdVar != null) {
            n10 n10Var = this.c;
            if (r1g.p(n10Var.i)) {
                bdVar.f("ACTION_VIDEO_FETCH_OK");
            } else {
                bdVar.g("ACTION_VIDEO_FETCH_OK", n10Var.i);
            }
        }
    }

    @Override // defpackage.yx7
    public void c(ex7 ex7Var) {
        l8f l8fVar = this.a;
        l8fVar.getClass();
        n10 n10Var = this.c;
        String str = n10Var.h;
        if (!r1g.p(str) && !pvf.b(str) && r1g.p(xcf.b(str)) && r1g.p(vy6.b(str))) {
            if (ex7Var.h()) {
                return;
            }
            ex7Var.onError(new FetcherException(5, "Video hosting in black list"));
            return;
        }
        if (n10Var.g) {
            if (n10Var.k > l8fVar.g.a.m()) {
                if (ex7Var.h()) {
                    return;
                }
                ex7Var.onError(new FetcherException(7, "live stream not started"));
                return;
            }
        }
        o10 o10Var = this.b;
        String strB = l8fVar.b(o10Var);
        if (!r1g.p(strB)) {
            udd.p("VideoRipper", "getVideoContent: local path = %s", strB);
            if (ex7Var.h()) {
                return;
            }
            ex7Var.b();
            return;
        }
        l8fVar.a.getClass();
        Map map = x3f.a;
        String str2 = o10Var.q;
        w3f w3fVar = (w3f) map.get(str2);
        xb5 xb5Var = null;
        if (w3fVar != null) {
            if (w3fVar.b + 3600000 > System.currentTimeMillis()) {
                xb5Var = w3fVar.a;
            } else {
                map.remove(str2);
            }
        }
        if (xb5Var == null) {
            if (ex7Var.h()) {
                return;
            }
            ex7Var.b();
        } else {
            if (ex7Var.h()) {
                return;
            }
            ex7Var.a(xb5Var);
        }
    }

    public /* synthetic */ k8f(l8f l8fVar, o10 o10Var, n10 n10Var) {
        this.a = l8fVar;
        this.b = o10Var;
        this.c = n10Var;
    }
}
