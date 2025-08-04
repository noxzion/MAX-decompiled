package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final /* synthetic */ class axf implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ jj7 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ int o;

    public /* synthetic */ axf(jj7 jj7Var, byte[] bArr, int i, int i2) {
        this.a = i2;
        this.b = jj7Var;
        this.c = bArr;
        this.o = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                int i = this.o;
                jj7 jj7Var = this.b;
                Iterator it = ((CopyOnWriteArrayList) jj7Var.b).iterator();
                while (it.hasNext()) {
                    ehc ehcVar = (ehc) it.next();
                    try {
                        ehcVar.getClass();
                        int i2 = pwf.a[hr1.t(i)];
                        byte[] bArr = this.c;
                        ehcVar.b.log(ehcVar.a, "<- ".concat(i2 != 1 ? i2 != 2 ? "<unknown>" : tf6.a(bArr) : new String(bArr)));
                    } catch (Throwable th) {
                        ((xwb) jj7Var.a).reportException("CallsListeners", "rtc.command.handle.listeners.ondatareceive", th);
                    }
                }
                break;
            default:
                int i3 = this.o;
                jj7 jj7Var2 = this.b;
                Iterator it2 = ((CopyOnWriteArrayList) jj7Var2.b).iterator();
                while (it2.hasNext()) {
                    ehc ehcVar2 = (ehc) it2.next();
                    try {
                        ehcVar2.getClass();
                        int i4 = pwf.a[hr1.t(i3)];
                        byte[] bArr2 = this.c;
                        ehcVar2.b.log(ehcVar2.a, "-> ".concat(i4 != 1 ? i4 != 2 ? "<unknown>" : tf6.a(bArr2) : new String(bArr2)));
                    } catch (Throwable th2) {
                        ((xwb) jj7Var2.a).reportException("CallsListeners", "rtc.command.handle.listeners.ondatasend", th2);
                    }
                }
                break;
        }
    }
}
