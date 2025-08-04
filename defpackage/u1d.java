package defpackage;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import javax.net.ssl.SSLHandshakeException;
import ru.ok.tamtam.ExceptionHandler$HandledException;
import ru.ok.tamtam.api.SessionSendLimitException;

/* loaded from: classes2.dex */
public final class u1d {
    public static final AtomicInteger D = new AtomicInteger(0);
    public boolean A;
    public final i0a B;
    public final k3d C;
    public final String a;
    public final int j;
    public final zz2 m;
    public final ypc n;
    public final yz9 o;
    public Socket p;
    public DataOutputStream q;
    public DataInputStream r;
    public final kd3 s;
    public final wl9 t;
    public final List v;
    public final djb x;
    public final int z;
    public final AtomicInteger b = new AtomicInteger(0);
    public final AtomicInteger c = new AtomicInteger(0);
    public final AtomicLong d = new AtomicLong(0);
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicInteger f = new AtomicInteger(0);
    public final AtomicBoolean g = new AtomicBoolean(false);
    public final AtomicInteger h = new AtomicInteger(0);
    public final AtomicLong i = new AtomicLong(0);
    public final AtomicBoolean k = new AtomicBoolean(false);
    public final AtomicBoolean l = new AtomicBoolean(false);
    public final ConcurrentHashMap u = new ConcurrentHashMap();
    public final Object w = new Object();
    public final AtomicInteger y = new AtomicInteger();

    public u1d(sf8 sf8Var) {
        this.n = (ypc) sf8Var.d;
        this.o = (yz9) sf8Var.g;
        int iIncrementAndGet = D.incrementAndGet();
        this.j = iIncrementAndGet;
        String strH = wn6.h(iIncrementAndGet, "TTSession#");
        this.a = strH;
        this.m = (zz2) sf8Var.b;
        this.s = (kd3) sf8Var.f;
        this.t = (wl9) sf8Var.e;
        this.B = (i0a) sf8Var.h;
        int iMax = Math.max(0, sf8Var.a);
        this.z = iMax;
        udd.p(strH, "init, sendLimitIfNoSession=%d", Integer.valueOf(iMax));
        this.x = new djb();
        k3d k3dVar = (k3d) sf8Var.c;
        this.C = k3dVar;
        u1d u1dVar = (u1d) sf8Var.i;
        if (u1dVar != null) {
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, strH, "init, has parent_session=" + u1dVar + ", take its sender_tasks ...", null);
            }
            synchronized (u1dVar.w) {
                this.v = u1dVar.v;
                u1dVar.v = new ArrayList();
            }
            fn6 fn6Var2 = udd.e;
            if (fn6Var2 != null && fn6Var2.c()) {
                fn6Var2.d(tn7.X, strH, "init, parent_session=" + u1dVar + " tasks was imported to " + this, null);
            }
        } else {
            this.v = new ArrayList();
        }
        k3dVar.a("session-conn-handler", new r1d(this)).start();
    }

    public static boolean a(u1d u1dVar, nia niaVar, Class cls) {
        u1dVar.getClass();
        mia miaVar = niaVar.b;
        if (miaVar == null || !cls.isInstance(miaVar.a)) {
            throw new IllegalStateException("wrong usage of method 'containsInPacketReader'");
        }
        Iterator it = u1dVar.u.entrySet().iterator();
        while (it.hasNext()) {
            mia miaVar2 = ((lia) ((Map.Entry) it.next()).getValue()).b.b;
            if (miaVar2 != null && cls.isInstance(miaVar2.a)) {
                return true;
            }
        }
        return false;
    }

    public static void b(u1d u1dVar, kia kiaVar) {
        synchronized (u1dVar.w) {
            List list = u1dVar.v;
            int i = m77.a;
            int i2 = zp4.o;
            list.add(new nia(2, null, mt0.Q(System.currentTimeMillis(), eq4.MILLISECONDS), kiaVar));
        }
    }

    public final void c(long j) {
        udd.p(this.a, "cancel: %d", Long.valueOf(j));
        synchronized (this.w) {
            try {
                Iterator it = this.v.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    nia niaVar = (nia) it.next();
                    mia miaVar = niaVar.b;
                    if (miaVar != null && miaVar.c.f() == j) {
                        this.v.remove(niaVar);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (Map.Entry entry : this.u.entrySet()) {
            if (((lia) entry.getValue()).a.f() == j) {
                this.u.remove(entry.getKey());
                return;
            }
        }
    }

    public final void d(boolean z) {
        n(false);
        this.f.set(1);
        this.x.a();
        if (e()) {
            f(true, z);
        }
        this.m.close();
        udd.q(this.a, "close, " + this + " closed");
    }

    public final boolean e() throws IOException {
        Socket socket = this.p;
        if (socket == null || socket.isClosed()) {
            return false;
        }
        String str = this.a;
        udd.q(str, "closeSocket");
        try {
            this.p.close();
        } catch (Exception e) {
            udd.s(str, "failed to close socket", e);
            l(e);
        }
        try {
            this.m.c(this.p);
        } catch (Exception e2) {
            udd.s(str, "failed to remove traffic stat from closed socket", e2);
        }
        DataInputStream dataInputStream = this.r;
        if (dataInputStream != null) {
            try {
                dataInputStream.close();
            } catch (SocketException unused) {
            } catch (Throwable th) {
                udd.S(str, "fail to close " + dataInputStream, th);
            }
        }
        DataOutputStream dataOutputStream = this.q;
        if (dataOutputStream == null) {
            return true;
        }
        try {
            dataOutputStream.close();
            return true;
        } catch (SocketException unused2) {
            return true;
        } catch (Throwable th2) {
            udd.S(str, "fail to close " + dataOutputStream, th2);
            return true;
        }
    }

    public final void f(boolean z, boolean z2) {
        udd.p(this.a, "disconnect: clearSenderTasks %b", Boolean.valueOf(z));
        m(0);
        this.g.set(false);
        if (!this.l.get()) {
            k();
        }
        lae laeVar = new lae();
        Iterator it = this.u.entrySet().iterator();
        while (it.hasNext()) {
            ((lia) ((Map.Entry) it.next()).getValue()).a.d(laeVar);
        }
        this.u.clear();
        if (z) {
            synchronized (this.w) {
                try {
                    Iterator it2 = this.v.iterator();
                    while (it2.hasNext()) {
                        mia miaVar = ((nia) it2.next()).b;
                        if (miaVar != null && !z2) {
                            miaVar.c.d(new lae());
                        }
                    }
                    this.v.clear();
                } finally {
                }
            }
        }
    }

    public final void g(ibe ibeVar, boolean z, long j, iae iaeVar) {
        ibe ibeVar2;
        j(cn7.Y, iaeVar.f(), (short) 0, ibeVar.N(), true, ete.S((HashMap) ibeVar.b));
        if (ibeVar instanceof kp7) {
            this.u.clear();
            synchronized (this.w) {
                this.v.clear();
            }
        }
        if (ibeVar.w()) {
            synchronized (this.w) {
                try {
                    ArrayList arrayList = null;
                    for (nia niaVar : this.v) {
                        mia miaVar = niaVar.b;
                        if (miaVar != null && (ibeVar2 = miaVar.a) != null && ibeVar2.N() == ibeVar.N() && niaVar.b.a.O() == ibeVar.O()) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            arrayList.add(Long.valueOf(niaVar.b.c.f()));
                            udd.p(this.a, "cancel duplicated task: %s", dfa.b(niaVar.b.a.N()));
                        }
                    }
                    if (arrayList != null) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            c(((Long) it.next()).longValue());
                        }
                    }
                } finally {
                }
            }
        }
        synchronized (this.w) {
            List list = this.v;
            mia miaVar2 = new mia(ibeVar, z, iaeVar);
            int i = zp4.o;
            list.add(new nia(1, miaVar2, mt0.Q(j, eq4.MILLISECONDS), null));
        }
    }

    public final boolean h() {
        return this.c.get() == 0;
    }

    public final boolean i() {
        return this.f.get() == 0 && !this.l.get();
    }

    public final void j(cn7 cn7Var, long j, short s, short s2, boolean z, String str) {
        dfa.c.getClass();
        String strL = jk9.l(s2);
        String str2 = dfa.b(s2) + "(" + strL + ")";
        StringBuilder sb = new StringBuilder();
        sb.append(z ? "->" : "<-");
        sb.append(' ');
        sb.append(cn7Var.b);
        sb.append(" [");
        sb.append(j);
        sb.append(',');
        sb.append((int) s);
        sb.append("] ");
        sb.append(str2);
        sb.append(' ');
        if (str == null) {
            str = "";
        }
        sb.append(str);
        String string = sb.toString();
        udd.K(cn7Var.a, this.a, string, new Object[0]);
        if (cn7Var == cn7.Z) {
            l(new IllegalStateException(me4.i(str2, ": ", string)));
        }
    }

    public final void k() {
        if (i()) {
            h3d h3dVar = (h3d) this.s;
            h3dVar.i = 0;
            h3dVar.b();
        }
    }

    public final void l(Exception exc) {
        String message;
        if (i()) {
            h3d h3dVar = (h3d) this.s;
            h3dVar.getClass();
            boolean z = exc instanceof SessionSendLimitException;
            g15 g15Var = h3dVar.b;
            if (z) {
                g15Var.a(new ExceptionHandler$HandledException(null, ((SessionSendLimitException) exc).c, exc));
                return;
            }
            boolean z2 = exc instanceof IOException;
            t97 t97Var = h3dVar.c;
            if (!z2 && !(exc instanceof SecurityException)) {
                ((r4a) g15Var).c(exc, true);
                ((rf4) t97Var.getValue()).getClass();
            }
            if ((exc instanceof SSLHandshakeException) && ((rf4) t97Var.getValue()).d() && (message = exc.getMessage()) != null) {
                if ((message.contains("current time") && message.contains("validation time")) || message.contains("not valid until")) {
                    ((rf4) t97Var.getValue()).getClass();
                }
            }
        }
    }

    public final void m(int i) {
        String str = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "setConnectionsStatus ".concat(i != 0 ? i != 1 ? i != 2 ? "" : "CONNECTION_STATUS_LOGGED_IN" : "CONNECTION_STATUS_CONNECTED" : "CONNECTION_STATUS_DISCONNECTED"), null);
        }
        this.c.set(i);
        this.x.a();
    }

    public final void n(boolean z) {
        Object[] objArr = {Boolean.valueOf(z)};
        String str = this.a;
        udd.p(str, "setTryToConnect, tryToConnect=%b", objArr);
        AtomicBoolean atomicBoolean = this.e;
        if (atomicBoolean.compareAndSet(!z, z) && z) {
            this.y.set(0);
            udd.q(str, "setTryToConnect, reset counter of failed attempts to connect");
        }
        atomicBoolean.set(z);
        this.m.g(z);
        this.x.a();
    }

    public final void o(Exception exc) {
        long jH;
        String str = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.X;
            Locale locale = Locale.US;
            fn6Var.d(tn7Var, str, "updateConnTimeoutAfterFail, curr_conn_errors=" + this.h.get() + ", curr_next_conn_epoch=" + this.i.get() + "ms", null);
        }
        AtomicInteger atomicInteger = this.y;
        atomicInteger.incrementAndGet();
        AtomicBoolean atomicBoolean = this.e;
        boolean z = atomicBoolean.get();
        AtomicInteger atomicInteger2 = this.h;
        if (!z || atomicInteger.get() >= 10) {
            atomicInteger2.incrementAndGet();
            jH = this.m.h(atomicInteger2.get());
        } else {
            jH = 1000;
        }
        AtomicLong atomicLong = this.i;
        atomicLong.set(TimeUnit.MILLISECONDS.convert(System.nanoTime(), TimeUnit.NANOSECONDS) + jH);
        udd.u(str, exc, "updateConnTimeoutAfterFail, try_to_connect=%b, fa=%d, conn_errors=%d, next_conn_epoch=%d, delay=%dms", Boolean.valueOf(atomicBoolean.get()), Integer.valueOf(atomicInteger.get()), Integer.valueOf(atomicInteger2.get()), Long.valueOf(atomicLong.get()), Long.valueOf(jH));
    }

    public final String toString() {
        int size = this.v.size();
        StringBuilder sb = new StringBuilder(96);
        sb.append("Session@");
        sb.append(Integer.toHexString(hashCode()));
        sb.append("(");
        int i = this.f.get();
        String str = "<UNKNOWN>";
        sb.append(i != 0 ? i != 1 ? "<UNKNOWN>" : "CLOSED" : "OPEN");
        sb.append('|');
        int i2 = this.c.get();
        if (i2 == 0) {
            str = "DISCONNECTED";
        } else if (i2 == 1) {
            str = "CONNECTED";
        } else if (i2 == 2) {
            str = "LOGGED_IN";
        }
        sb.append(str);
        sb.append("|conn=");
        sb.append(this.k.get());
        sb.append("|des=");
        sb.append(this.l.get());
        sb.append("|st=");
        sb.append(size);
        sb.append(')');
        return sb.toString();
    }
}
