package defpackage;

import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes2.dex */
public final /* synthetic */ class cef implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ eef b;
    public final /* synthetic */ String c;

    public /* synthetic */ cef(eef eefVar, String str, int i) {
        this.a = i;
        this.b = eefVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                eef eefVar = this.b;
                String str = this.c;
                synchronized (eefVar.b) {
                    try {
                        lpf lpfVar = eefVar.c;
                        if (lpfVar == null) {
                            eefVar.q.n("Socket is absent, waiting?");
                        } else {
                            ((k1c) lpfVar).g(str);
                            d4b d4bVar = eefVar.q;
                            if (((ywb) d4bVar.c).shouldHideSensitiveInformation()) {
                                ((xwb) d4bVar.b).log("OKWSSignaling", " -> " + am7.l(str));
                            } else {
                                ((xwb) d4bVar.b).log("OKWSSignaling", " -> ".concat(str));
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                eef eefVar2 = this.b;
                String strE = eef.e(eef.e(eefVar2.h, ApiProtocol.KEY_TOKEN, this.c), "tgt", "retry");
                if (eefVar2.k) {
                    long j = eefVar2.l;
                    if (j > 0) {
                        strE = eef.e(strE, "recoverTs", String.valueOf(j));
                    }
                }
                eefVar2.q.n("transport.restart");
                synchronized (eefVar2.b) {
                    eefVar2.h = strE;
                }
                synchronized (eefVar2.e) {
                    eefVar2.f = false;
                    eefVar2.a("restart");
                }
                return;
        }
    }
}
