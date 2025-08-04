package defpackage;

import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.google.android.gms.cloudmessaging.zzt;

/* loaded from: classes.dex */
public final class ald implements Handler.Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ald(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                if (message.what != 0) {
                    return false;
                }
                e3 e3Var = (e3) this.b;
                hr1.r(message.obj);
                synchronized (e3Var.a) {
                    throw null;
                }
            case 1:
                int i = message.arg1;
                o5g o5gVar = (o5g) this.b;
                synchronized (o5gVar) {
                    try {
                        v5g v5gVar = (v5g) o5gVar.X.get(i);
                        if (v5gVar == null) {
                            return true;
                        }
                        o5gVar.X.remove(i);
                        o5gVar.c();
                        Bundle data = message.getData();
                        if (data.getBoolean("unsupported", false)) {
                            v5gVar.c(new zzt("Not supported by GmsCore", null));
                            return true;
                        }
                        v5gVar.a(data);
                        return true;
                    } finally {
                    }
                }
            default:
                int i2 = message.what;
                if (i2 == 0) {
                    synchronized (((c6g) this.b).a) {
                        try {
                            k5g k5gVar = (k5g) message.obj;
                            l5g l5gVar = (l5g) ((c6g) this.b).a.get(k5gVar);
                            if (l5gVar != null && l5gVar.a.isEmpty()) {
                                if (l5gVar.c) {
                                    l5gVar.Z.c.removeMessages(1, l5gVar.X);
                                    c6g c6gVar = l5gVar.Z;
                                    c6gVar.d.r(c6gVar.b, l5gVar);
                                    l5gVar.c = false;
                                    l5gVar.b = 2;
                                }
                                ((c6g) this.b).a.remove(k5gVar);
                            }
                        } finally {
                        }
                    }
                } else {
                    if (i2 != 1) {
                        return false;
                    }
                    synchronized (((c6g) this.b).a) {
                        try {
                            k5g k5gVar2 = (k5g) message.obj;
                            l5g l5gVar2 = (l5g) ((c6g) this.b).a.get(k5gVar2);
                            if (l5gVar2 != null && l5gVar2.b == 3) {
                                String.valueOf(k5gVar2);
                                new Exception();
                                ComponentName componentName = l5gVar2.Y;
                                if (componentName == null) {
                                    k5gVar2.getClass();
                                    componentName = null;
                                }
                                if (componentName == null) {
                                    String str = k5gVar2.b;
                                    a24.o(str);
                                    componentName = new ComponentName(str, "unknown");
                                }
                                l5gVar2.onServiceDisconnected(componentName);
                            }
                        } finally {
                        }
                    }
                }
                return true;
        }
    }
}
