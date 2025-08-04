package defpackage;

import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import androidx.media3.transformer.ExportException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes2.dex */
public final /* synthetic */ class fi4 implements Handler.Callback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fi4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                ((gi4) this.b).getClass();
                return true;
            case 1:
                ml4 ml4Var = (ml4) this.b;
                ml4Var.getClass();
                int i = message.what;
                CopyOnWriteArraySet copyOnWriteArraySet = ml4Var.e;
                if (i == 1) {
                    List list = (List) message.obj;
                    ml4Var.h = true;
                    ml4Var.l = Collections.unmodifiableList(list);
                    boolean zD = ml4Var.d();
                    Iterator it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        ((kl4) it.next()).a(ml4Var);
                    }
                    if (zD) {
                        ml4Var.a();
                    }
                } else if (i == 2) {
                    int i2 = message.arg1;
                    int i3 = message.arg2;
                    int i4 = ml4Var.f - i2;
                    ml4Var.f = i4;
                    ml4Var.g = i3;
                    if (i3 == 0 && i4 == 0) {
                        Iterator it2 = copyOnWriteArraySet.iterator();
                        while (it2.hasNext()) {
                            ((kl4) it2.next()).c();
                        }
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException();
                    }
                    il4 il4Var = (il4) message.obj;
                    ml4Var.l = Collections.unmodifiableList(il4Var.c);
                    boolean zD2 = ml4Var.d();
                    boolean z = il4Var.b;
                    zj4 zj4Var = il4Var.a;
                    if (z) {
                        Iterator it3 = copyOnWriteArraySet.iterator();
                        while (it3.hasNext()) {
                            ((kl4) it3.next()).f(ml4Var, zj4Var);
                        }
                    } else {
                        Iterator it4 = copyOnWriteArraySet.iterator();
                        while (it4.hasNext()) {
                            ((kl4) it4.next()).e(zj4Var, il4Var.d);
                        }
                    }
                    if (zD2) {
                        ml4Var.a();
                    }
                }
                return true;
            case 2:
                qh7 qh7Var = (qh7) this.b;
                Iterator it5 = qh7Var.d.iterator();
                while (it5.hasNext()) {
                    ph7 ph7Var = (ph7) it5.next();
                    if (!ph7Var.d && ph7Var.c) {
                        wi5 wi5VarE = ph7Var.b.e();
                        ph7Var.b = new ui5(1);
                        ph7Var.c = false;
                        qh7Var.c.d(ph7Var.a, wi5VarE);
                    }
                    if (qh7Var.b.a.hasMessages(1)) {
                        return true;
                    }
                }
                return true;
            case 3:
                oz2 oz2Var = (oz2) this.b;
                Iterator it6 = ((CopyOnWriteArraySet) oz2Var.d).iterator();
                while (it6.hasNext()) {
                    oh7 oh7Var = (oh7) it6.next();
                    if (oh7Var.c) {
                        vi5 vi5VarD = oh7Var.b.d();
                        oh7Var.b = new ui5(0);
                        oh7Var.c = false;
                        ((mh7) oz2Var.c).e(oh7Var.a, vi5VarD);
                    }
                    if (((g8e) oz2Var.a).a.hasMessages(0)) {
                        return true;
                    }
                }
                return true;
            case 4:
                b2b b2bVar = (b2b) this.b;
                b2bVar.getClass();
                if (message.what == 1) {
                    try {
                        o48 o48Var = (o48) b2bVar.c;
                        o48Var.w.m0(o48Var.c);
                    } catch (RemoteException unused) {
                        ez3.j0("Error in sending flushCommandQueue");
                    }
                }
                return true;
            case 5:
                s48 s48Var = (s48) this.b;
                s48Var.getClass();
                if (message.what == 1) {
                    u48 u48Var = s48Var.e;
                    u48Var.G(false, u48Var.l);
                }
                return true;
            case 6:
                oqe oqeVar = (oqe) this.b;
                if (oqeVar.z && message.what != 4) {
                    return true;
                }
                try {
                    int i5 = message.what;
                    int i6 = 0;
                    if (i5 != 1) {
                        if (i5 == 2) {
                            oqeVar.f((qjc) message.obj);
                            return true;
                        }
                        if (i5 == 3) {
                            oqeVar.c();
                            return true;
                        }
                        if (i5 != 4) {
                            return false;
                        }
                        oqeVar.d(message.arg1, (ExportException) message.obj);
                        return true;
                    }
                    while (true) {
                        ArrayList arrayList = oqeVar.k;
                        if (i6 >= arrayList.size()) {
                            return true;
                        }
                        ((fyc) arrayList.get(i6)).start();
                        i6++;
                    }
                } catch (ExportException e) {
                    oqeVar.d(2, e);
                    return true;
                } catch (RuntimeException e2) {
                    oqeVar.d(2, ExportException.e(e2));
                    return true;
                }
                break;
            default:
                eef eefVar = (eef) this.b;
                eefVar.getClass();
                int i7 = message.what;
                if (i7 == 1) {
                    eefVar.q.n("recconect requested");
                    eefVar.g.execute(new pfe(15, eefVar));
                } else {
                    if (i7 != 2) {
                        throw new RuntimeException("unhandled message " + message.what);
                    }
                    eefVar.q.n("handleServerPingTimeout, timeout=" + eefVar.r);
                    synchronized (eefVar.b) {
                        try {
                            if (eefVar.c != null) {
                                eefVar.n.onFailedByPings();
                                ((k1c) eefVar.c).b(4000, "dispose");
                                eefVar.c = null;
                            }
                        } finally {
                        }
                    }
                    eefVar.d();
                }
                return true;
        }
    }
}
