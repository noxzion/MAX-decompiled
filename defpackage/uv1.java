package defpackage;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import org.webrtc.PeerConnection;

/* loaded from: classes.dex */
public abstract class uv1 implements Runnable {
    public final /* synthetic */ int a;
    public final Object b;

    public uv1(zla zlaVar) {
        this.a = 1;
        this.b = zlaVar;
    }

    public static void b(itf itfVar, String str) {
        nuf nufVar;
        boolean z;
        WorkDatabase workDatabase = itfVar.c;
        buf bufVarY = workDatabase.y();
        qe4 qe4VarT = workDatabase.t();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            ctf ctfVarJ = bufVarY.j(str2);
            if (ctfVarJ != ctf.c && ctfVarJ != ctf.o) {
                bufVarY.q(ctf.Y, str2);
            }
            linkedList.addAll(qe4VarT.x(str2));
        }
        t4b t4bVar = itfVar.f;
        synchronized (t4bVar.A0) {
            try {
                a24.B().t(t4b.B0, "Processor cancelling " + str);
                t4bVar.y0.add(str);
                nufVar = (nuf) t4bVar.Y.remove(str);
                z = nufVar != null;
                if (nufVar == null) {
                    nufVar = (nuf) t4bVar.Z.remove(str);
                }
                if (nufVar != null) {
                    t4bVar.w0.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        t4b.c(str, nufVar);
        if (z) {
            t4bVar.i();
        }
        Iterator it = itfVar.e.iterator();
        while (it.hasNext()) {
            ((rmc) it.next()).d(str);
        }
    }

    public abstract void a(PeerConnection peerConnection);

    public abstract void c();

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                otf otfVar = (otf) this.b;
                try {
                    c();
                    otfVar.L(aga.Q);
                    break;
                } catch (Throwable th) {
                    otfVar.L(new xfa(th));
                    return;
                }
            default:
                PeerConnection peerConnectionG = ((zla) this.b).G();
                if (peerConnectionG != null) {
                    a(peerConnectionG);
                    break;
                }
                break;
        }
    }

    public uv1() {
        this.a = 0;
        this.b = new otf(25);
    }
}
