package defpackage;

import android.os.Process;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes2.dex */
public final class def implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ eef b;

    public /* synthetic */ def(eef eefVar, int i) {
        this.a = i;
        this.b = eefVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        switch (this.a) {
            case 0:
                int threadPriority = Process.getThreadPriority(Process.myTid());
                try {
                    Process.setThreadPriority(10);
                    synchronized (this.b.b) {
                        eef eefVar = this.b;
                        lpf lpfVar = eefVar.c;
                        if (lpfVar != null) {
                            d4b d4bVar = eefVar.q;
                            lac lacVar = ((k1c) lpfVar).r;
                            d4bVar.getClass();
                            String string = lacVar.toString();
                            if (((ywb) d4bVar.c).shouldHideSensitiveInformation()) {
                                string = am7.k(string);
                            }
                            ((xwb) d4bVar.b).log("OKWSSignaling", "May be ERROR, socket is already with " + string);
                        }
                        eef eefVar2 = this.b;
                        d4b d4bVar2 = eefVar2.q;
                        String strK = eefVar2.h;
                        if (((ywb) d4bVar2.c).shouldHideSensitiveInformation()) {
                            strK = am7.k(strK);
                        }
                        ((xwb) d4bVar2.b).log("OKWSSignaling", "Connect to " + strK);
                        s86 s86Var = new s86();
                        s86Var.q(this.b.h);
                        lac lacVarJ = s86Var.j();
                        eef eefVar3 = this.b;
                        eefVar3.c = eefVar3.o.c(lacVarJ, new ple(this));
                    }
                    return;
                } finally {
                    Process.setThreadPriority(threadPriority);
                }
            default:
                synchronized (this.b.b) {
                    try {
                        this.b.q.n("transport.DISCONNECT");
                        lpf lpfVar2 = this.b.c;
                        if (lpfVar2 != null) {
                            ((k1c) lpfVar2).b(MultiFileUploader.MSG_TRY_UPLOAD_NEXT, "dispose");
                            this.b.c = null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
        }
    }
}
