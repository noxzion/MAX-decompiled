package defpackage;

import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes2.dex */
public final class jjb {
    public static final /* synthetic */ k77[] e = {new khb(jjb.class, "connectionController", "getConnectionController()Lru/ok/tamtam/controllers/ConnectionController;", 0), wn6.e(m7c.a, jjb.class, "device", "getDevice()Lru/ok/tamtam/Device;", 0)};
    public static final String f = jjb.class.getName();
    public final xzc a;
    public final AtomicLong b = new AtomicLong();
    public final nj4 c;
    public final nj4 d;

    public jjb(xzc xzcVar, nj4 nj4Var, nj4 nj4Var2) {
        this.a = xzcVar;
        this.c = nj4Var;
        this.d = nj4Var2;
    }

    public final rf4 a() {
        k77 k77Var = e[1];
        return (rf4) this.d.get();
    }
}
