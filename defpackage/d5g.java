package defpackage;

import android.os.RemoteException;
import android.util.Log;

/* loaded from: classes.dex */
public final class d5g extends j5g {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int b = 1;
    public final /* synthetic */ vde c;
    public final /* synthetic */ Object o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5g(y5g y5gVar, vde vdeVar, String str, vde vdeVar2) {
        super(vdeVar);
        this.X = y5gVar;
        this.o = str;
        this.c = vdeVar2;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [android.os.IInterface, m3g] */
    @Override // defpackage.j5g
    public final void a() {
        switch (this.b) {
            case 0:
                vde vdeVar = this.c;
                y5g y5gVar = (y5g) this.X;
                String str = (String) this.o;
                try {
                    y5gVar.a.m.o(y5gVar.b, y5g.a(y5gVar, str), new t5g(y5gVar, vdeVar, str));
                    return;
                } catch (RemoteException e) {
                    o15 o15Var = y5g.e;
                    Object[] objArr = {str};
                    if (Log.isLoggable("PlayCore", 6)) {
                        o15.c(o15Var.a, "requestUpdateInfo(%s)", objArr);
                    } else {
                        o15Var.getClass();
                    }
                    vdeVar.c(new RuntimeException(e));
                    return;
                }
            default:
                synchronized (((r6g) this.X).f) {
                    try {
                        r6g r6gVar = (r6g) this.X;
                        vde vdeVar2 = this.c;
                        r6gVar.e.add(vdeVar2);
                        vdeVar2.a.i(new s5c(r6gVar, vdeVar2, false, 13));
                        if (((r6g) this.X).k.getAndIncrement() > 0) {
                            ((r6g) this.X).b.b("Already connected to the service.", new Object[0]);
                        }
                        r6g.b((r6g) this.X, (j5g) this.o);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5g(r6g r6gVar, vde vdeVar, vde vdeVar2, d5g d5gVar) {
        super(vdeVar);
        this.X = r6gVar;
        this.c = vdeVar2;
        this.o = d5gVar;
    }
}
