package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final /* synthetic */ class zwf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ jj7 b;
    public final /* synthetic */ ahc c;

    public /* synthetic */ zwf(jj7 jj7Var, ahc ahcVar, int i) {
        this.a = i;
        this.b = jj7Var;
        this.c = ahcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ahc ahcVar = this.c;
                jj7 jj7Var = this.b;
                Iterator it = ((CopyOnWriteArrayList) jj7Var.b).iterator();
                while (it.hasNext()) {
                    ehc ehcVar = (ehc) it.next();
                    try {
                        ehcVar.d.put(ahcVar, Long.valueOf(ehcVar.c.getAndIncrement()));
                    } catch (Throwable th) {
                        ((xwb) jj7Var.a).reportException("CallsListeners", "rtc.command.handle.listeners.oncommandsubmit", th);
                    }
                }
                break;
            case 1:
                ahc ahcVar2 = this.c;
                jj7 jj7Var2 = this.b;
                Iterator it2 = ((CopyOnWriteArrayList) jj7Var2.b).iterator();
                while (it2.hasNext()) {
                    try {
                        ((ehc) it2.next()).d.remove(ahcVar2);
                    } catch (Throwable th2) {
                        ((xwb) jj7Var2.a).reportException("CallsListeners", "rtc.command.handle.listeners.oncommandremove", th2);
                    }
                }
                break;
            default:
                ahc ahcVar3 = this.c;
                jj7 jj7Var3 = this.b;
                Iterator it3 = ((CopyOnWriteArrayList) jj7Var3.b).iterator();
                while (it3.hasNext()) {
                    ehc ehcVar2 = (ehc) it3.next();
                    try {
                        Long l = (Long) ehcVar2.d.get(ahcVar3);
                        if (l != null) {
                            ehcVar2.b.log(ehcVar2.a, "-> [" + l + "]: " + ahcVar3);
                        }
                    } catch (Throwable th3) {
                        ((xwb) jj7Var3.a).reportException("CallsListeners", "rtc.command.handle.listeners.oncommandsent", th3);
                    }
                }
                break;
        }
    }
}
