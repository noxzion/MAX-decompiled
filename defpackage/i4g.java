package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class i4g implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ o5g b;

    public /* synthetic */ i4g(o5g o5gVar, int i) {
        this.a = i;
        this.b = o5gVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws RemoteException {
        switch (this.a) {
            case 0:
                break;
            case 1:
                o5g o5gVar = this.b;
                synchronized (o5gVar) {
                    if (o5gVar.a == 1) {
                        o5gVar.a(1, "Timed out while binding");
                    }
                }
                return;
            default:
                this.b.a(2, "Service disconnected");
                return;
        }
        while (true) {
            o5g o5gVar2 = this.b;
            synchronized (o5gVar2) {
                try {
                    if (o5gVar2.a != 2) {
                        return;
                    }
                    if (o5gVar2.o.isEmpty()) {
                        o5gVar2.c();
                        return;
                    }
                    v5g v5gVar = (v5g) o5gVar2.o.poll();
                    o5gVar2.X.put(v5gVar.a, v5gVar);
                    ((ScheduledExecutorService) o5gVar2.Y.c).schedule(new c4g(o5gVar2, 2, v5gVar), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        "Sending ".concat(String.valueOf(v5gVar));
                    }
                    i6g i6gVar = o5gVar2.Y;
                    Messenger messenger = o5gVar2.b;
                    int i = v5gVar.c;
                    Context context = (Context) i6gVar.a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i;
                    messageObtain.arg1 = v5gVar.a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", v5gVar.b());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", v5gVar.d);
                    messageObtain.setData(bundle);
                    try {
                        f2b f2bVar = o5gVar2.c;
                        Messenger messenger2 = (Messenger) f2bVar.b;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            m2g m2gVar = (m2g) f2bVar.c;
                            if (m2gVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            Messenger messenger3 = m2gVar.a;
                            messenger3.getClass();
                            messenger3.send(messageObtain);
                        }
                    } catch (RemoteException e) {
                        o5gVar2.a(2, e.getMessage());
                    }
                } finally {
                }
            }
        }
    }
}
