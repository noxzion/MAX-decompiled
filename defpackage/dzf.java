package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes.dex */
public final class dzf implements oa6, pa6 {
    public final ok d;
    public final zk e;
    public final d4b f;
    public final int i;
    public final rzf j;
    public boolean k;
    public final /* synthetic */ qa6 o;
    public final LinkedList c = new LinkedList();
    public final HashSet g = new HashSet();
    public final HashMap h = new HashMap();
    public final ArrayList l = new ArrayList();
    public nd3 m = null;
    public int n = 0;

    public dzf(qa6 qa6Var, la6 la6Var) {
        this.o = qa6Var;
        Looper looper = qa6Var.B0.getLooper();
        b0d b0dVarA = la6Var.a();
        h2d h2dVar = new h2d((Account) b0dVarA.c, (bs) b0dVarA.o, (String) b0dVarA.b, (String) b0dVarA.X);
        n06 n06Var = (n06) la6Var.c.b;
        a24.o(n06Var);
        ok okVarH = n06Var.h(la6Var.a, looper, h2dVar, la6Var.o, this, this);
        String str = la6Var.b;
        if (str != null && (okVarH instanceof a)) {
            ((a) okVarH).G0 = str;
        }
        if (str != null && (okVarH instanceof al9)) {
            hr1.r(okVarH);
            throw null;
        }
        this.d = okVarH;
        this.e = la6Var.X;
        this.f = new d4b();
        this.i = la6Var.Z;
        if (!okVarH.j()) {
            this.j = null;
            return;
        }
        Context context = qa6Var.X;
        z59 z59Var = qa6Var.B0;
        b0d b0dVarA2 = la6Var.a();
        this.j = new rzf(context, z59Var, new h2d((Account) b0dVarA2.c, (bs) b0dVarA2.o, (String) b0dVarA2.b, (String) b0dVarA2.X));
    }

    @Override // defpackage.oa6
    public final void R(int i) {
        Looper looperMyLooper = Looper.myLooper();
        qa6 qa6Var = this.o;
        if (looperMyLooper == qa6Var.B0.getLooper()) {
            f(i);
        } else {
            qa6Var.B0.post(new ui0(i, 5, this));
        }
    }

    public final void a(nd3 nd3Var) {
        HashSet hashSet = this.g;
        Iterator it = hashSet.iterator();
        if (!it.hasNext()) {
            hashSet.clear();
            return;
        }
        hr1.r(it.next());
        if (x87.F(nd3Var, nd3.X)) {
            this.d.d();
        }
        throw null;
    }

    public final void b(Status status) {
        a24.j(this.o.B0);
        c(status, null, false);
    }

    public final void c(Status status, RuntimeException runtimeException, boolean z) {
        a24.j(this.o.B0);
        if ((status == null) == (runtimeException == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            j0g j0gVar = (j0g) it.next();
            if (!z || j0gVar.a == 2) {
                if (status != null) {
                    j0gVar.a(status);
                } else {
                    j0gVar.b(runtimeException);
                }
                it.remove();
            }
        }
    }

    public final void d() {
        LinkedList linkedList = this.c;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            j0g j0gVar = (j0g) arrayList.get(i);
            if (!this.d.isConnected()) {
                return;
            }
            if (h(j0gVar)) {
                linkedList.remove(j0gVar);
            }
        }
    }

    public final void e() {
        ok okVar = this.d;
        qa6 qa6Var = this.o;
        a24.j(qa6Var.B0);
        this.m = null;
        a(nd3.X);
        if (this.k) {
            z59 z59Var = qa6Var.B0;
            zk zkVar = this.e;
            z59Var.removeMessages(11, zkVar);
            qa6Var.B0.removeMessages(9, zkVar);
            this.k = false;
        }
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            pzf pzfVar = (pzf) it.next();
            pzfVar.a.getClass();
            try {
                v4b v4bVar = pzfVar.a;
                ((n8c) ((i6g) v4bVar.c).a).accept(okVar, new vde());
            } catch (DeadObjectException unused) {
                R(3);
                okVar.b("DeadObjectException thrown while calling register listener method.");
            } catch (RemoteException unused2) {
                it.remove();
            }
        }
        d();
        g();
    }

    public final void f(int i) {
        qa6 qa6Var = this.o;
        a24.j(qa6Var.B0);
        this.m = null;
        this.k = true;
        String strI = this.d.i();
        d4b d4bVar = this.f;
        d4bVar.getClass();
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (strI != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(strI);
        }
        d4bVar.p(true, new Status(20, sb.toString(), null, null));
        z59 z59Var = qa6Var.B0;
        zk zkVar = this.e;
        z59Var.sendMessageDelayed(Message.obtain(z59Var, 9, zkVar), MultiFileUploader.UPLOAD_NEXT_INTERVAL);
        z59 z59Var2 = qa6Var.B0;
        z59Var2.sendMessageDelayed(Message.obtain(z59Var2, 11, zkVar), 120000L);
        ((SparseIntArray) qa6Var.Z.b).clear();
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((pzf) it.next()).c.run();
        }
    }

    public final void g() {
        qa6 qa6Var = this.o;
        z59 z59Var = qa6Var.B0;
        zk zkVar = this.e;
        z59Var.removeMessages(12, zkVar);
        z59 z59Var2 = qa6Var.B0;
        z59Var2.sendMessageDelayed(z59Var2.obtainMessage(12, zkVar), qa6Var.a);
    }

    public final boolean h(j0g j0gVar) {
        ib5 ib5Var;
        if (!(j0gVar instanceof hzf)) {
            ok okVar = this.d;
            j0gVar.d(this.f, okVar.j());
            try {
                j0gVar.c(this);
            } catch (DeadObjectException unused) {
                R(1);
                okVar.b("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        hzf hzfVar = (hzf) j0gVar;
        ib5[] ib5VarArrG = hzfVar.g(this);
        if (ib5VarArrG == null || ib5VarArrG.length == 0) {
            ib5Var = null;
        } else {
            ib5[] ib5VarArrH = this.d.h();
            if (ib5VarArrH == null) {
                ib5VarArrH = new ib5[0];
            }
            yr yrVar = new yr(ib5VarArrH.length);
            for (ib5 ib5Var2 : ib5VarArrH) {
                yrVar.put(ib5Var2.a, Long.valueOf(ib5Var2.b()));
            }
            int length = ib5VarArrG.length;
            for (int i = 0; i < length; i++) {
                ib5Var = ib5VarArrG[i];
                Long l = (Long) yrVar.get(ib5Var.a);
                if (l == null || l.longValue() < ib5Var.b()) {
                    break;
                }
            }
            ib5Var = null;
        }
        if (ib5Var == null) {
            ok okVar2 = this.d;
            j0gVar.d(this.f, okVar2.j());
            try {
                j0gVar.c(this);
            } catch (DeadObjectException unused2) {
                R(1);
                okVar2.b("DeadObjectException thrown while running ApiCallRunner.");
            }
            return true;
        }
        this.d.getClass();
        if (!this.o.C0 || !hzfVar.f(this)) {
            hzfVar.b(new UnsupportedApiCallException(ib5Var));
            return true;
        }
        ezf ezfVar = new ezf(this.e, ib5Var);
        int iIndexOf = this.l.indexOf(ezfVar);
        if (iIndexOf >= 0) {
            ezf ezfVar2 = (ezf) this.l.get(iIndexOf);
            this.o.B0.removeMessages(15, ezfVar2);
            z59 z59Var = this.o.B0;
            z59Var.sendMessageDelayed(Message.obtain(z59Var, 15, ezfVar2), MultiFileUploader.UPLOAD_NEXT_INTERVAL);
        } else {
            this.l.add(ezfVar);
            z59 z59Var2 = this.o.B0;
            z59Var2.sendMessageDelayed(Message.obtain(z59Var2, 15, ezfVar), MultiFileUploader.UPLOAD_NEXT_INTERVAL);
            z59 z59Var3 = this.o.B0;
            z59Var3.sendMessageDelayed(Message.obtain(z59Var3, 16, ezfVar), 120000L);
            nd3 nd3Var = new nd3(2, null);
            if (!i(nd3Var)) {
                this.o.b(nd3Var, this.i);
            }
        }
        return false;
    }

    public final boolean i(nd3 nd3Var) {
        synchronized (qa6.F0) {
            this.o.getClass();
        }
        return false;
    }

    public final void j() {
        qa6 qa6Var = this.o;
        a24.j(qa6Var.B0);
        ok okVar = this.d;
        if (okVar.isConnected() || okVar.c()) {
            return;
        }
        try {
            s5c s5cVar = qa6Var.Z;
            Context context = qa6Var.X;
            s5cVar.getClass();
            a24.o(context);
            int iG = okVar.g();
            SparseIntArray sparseIntArray = (SparseIntArray) s5cVar.b;
            int iB = sparseIntArray.get(iG, -1);
            if (iB == -1) {
                iB = 0;
                int i = 0;
                while (true) {
                    if (i >= sparseIntArray.size()) {
                        iB = -1;
                        break;
                    }
                    int iKeyAt = sparseIntArray.keyAt(i);
                    if (iKeyAt > iG && sparseIntArray.get(iKeyAt) == 0) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (iB == -1) {
                    iB = ((na6) s5cVar.c).b(context, iG);
                }
                sparseIntArray.put(iG, iB);
            }
            if (iB != 0) {
                nd3 nd3Var = new nd3(iB, null);
                nd3Var.toString();
                m(nd3Var, null);
                return;
            }
            zk zkVar = this.e;
            pd pdVar = new pd();
            pdVar.Y = qa6Var;
            pdVar.o = null;
            pdVar.X = null;
            pdVar.a = false;
            pdVar.b = okVar;
            pdVar.c = zkVar;
            if (okVar.j()) {
                rzf rzfVar = this.j;
                a24.o(rzfVar);
                dfd dfdVar = rzfVar.i;
                if (dfdVar != null) {
                    dfdVar.disconnect();
                }
                Integer numValueOf = Integer.valueOf(System.identityHashCode(rzfVar));
                h2d h2dVar = rzfVar.h;
                h2dVar.Z = numValueOf;
                Handler handler = rzfVar.e;
                rzfVar.i = (dfd) rzfVar.f.h(rzfVar.d, handler.getLooper(), h2dVar, (efd) h2dVar.Y, rzfVar, rzfVar);
                rzfVar.j = pdVar;
                Set set = rzfVar.g;
                if (set == null || set.isEmpty()) {
                    handler.post(new lde(14, rzfVar));
                } else {
                    rzfVar.i.w();
                }
            }
            try {
                okVar.e(pdVar);
            } catch (SecurityException e) {
                m(new nd3(10), e);
            }
        } catch (IllegalStateException e2) {
            m(new nd3(10), e2);
        }
    }

    @Override // defpackage.pa6
    public final void k(nd3 nd3Var) {
        m(nd3Var, null);
    }

    public final void l(j0g j0gVar) {
        a24.j(this.o.B0);
        boolean zIsConnected = this.d.isConnected();
        LinkedList linkedList = this.c;
        if (zIsConnected) {
            if (h(j0gVar)) {
                g();
                return;
            } else {
                linkedList.add(j0gVar);
                return;
            }
        }
        linkedList.add(j0gVar);
        nd3 nd3Var = this.m;
        if (nd3Var == null || nd3Var.b == 0 || nd3Var.c == null) {
            j();
        } else {
            m(nd3Var, null);
        }
    }

    public final void m(nd3 nd3Var, RuntimeException runtimeException) {
        dfd dfdVar;
        a24.j(this.o.B0);
        rzf rzfVar = this.j;
        if (rzfVar != null && (dfdVar = rzfVar.i) != null) {
            dfdVar.disconnect();
        }
        a24.j(this.o.B0);
        this.m = null;
        ((SparseIntArray) this.o.Z.b).clear();
        a(nd3Var);
        if ((this.d instanceof m0g) && nd3Var.b != 24) {
            qa6 qa6Var = this.o;
            qa6Var.b = true;
            z59 z59Var = qa6Var.B0;
            z59Var.sendMessageDelayed(z59Var.obtainMessage(19), 300000L);
        }
        if (nd3Var.b == 4) {
            b(qa6.E0);
            return;
        }
        if (this.c.isEmpty()) {
            this.m = nd3Var;
            return;
        }
        if (runtimeException != null) {
            a24.j(this.o.B0);
            c(null, runtimeException, false);
            return;
        }
        if (!this.o.C0) {
            b(qa6.c(this.e, nd3Var));
            return;
        }
        c(qa6.c(this.e, nd3Var), null, true);
        if (this.c.isEmpty() || i(nd3Var) || this.o.b(nd3Var, this.i)) {
            return;
        }
        if (nd3Var.b == 18) {
            this.k = true;
        }
        if (!this.k) {
            b(qa6.c(this.e, nd3Var));
            return;
        }
        qa6 qa6Var2 = this.o;
        zk zkVar = this.e;
        z59 z59Var2 = qa6Var2.B0;
        z59Var2.sendMessageDelayed(Message.obtain(z59Var2, 9, zkVar), MultiFileUploader.UPLOAD_NEXT_INTERVAL);
    }

    public final void n(nd3 nd3Var) {
        a24.j(this.o.B0);
        ok okVar = this.d;
        okVar.b("onSignInFailed for " + okVar.getClass().getName() + " with " + String.valueOf(nd3Var));
        m(nd3Var, null);
    }

    public final void o() {
        a24.j(this.o.B0);
        Status status = qa6.D0;
        b(status);
        this.f.p(false, status);
        for (ih7 ih7Var : (ih7[]) this.h.keySet().toArray(new ih7[0])) {
            l(new c0g(ih7Var, new vde()));
        }
        a(new nd3(4));
        ok okVar = this.d;
        if (okVar.isConnected()) {
            okVar.f(new vbe(this));
        }
    }

    @Override // defpackage.oa6
    public final void onConnected() {
        Looper looperMyLooper = Looper.myLooper();
        qa6 qa6Var = this.o;
        if (looperMyLooper == qa6Var.B0.getLooper()) {
            e();
        } else {
            qa6Var.B0.post(new lde(12, this));
        }
    }
}
