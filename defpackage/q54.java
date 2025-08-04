package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ConnectException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.net.SocketFactory;

/* loaded from: classes2.dex */
public final class q54 extends yg0 {
    public volatile List j;
    public int k;
    public final AtomicBoolean l;

    public q54(it4 it4Var, String str, String str2, und undVar, yd3 yd3Var, qmc qmcVar) {
        super(it4Var, new cd3(str, str2, true), undVar, yd3Var);
        this.j = new ArrayList();
        this.k = 0;
        this.l = new AtomicBoolean();
        s();
    }

    @Override // defpackage.zz2
    public final void close() {
    }

    @Override // defpackage.yg0, defpackage.zz2
    public final Socket connect() throws Exception {
        try {
            Socket socketConnect = super.connect();
            this.k = 0;
            return socketConnect;
        } catch (Exception e) {
            synchronized (this) {
                this.k = (this.k + 1) % this.j.size();
                throw e;
            }
        }
    }

    @Override // defpackage.zz2
    public final int d() {
        return ((Number) r().d.getValue()).intValue();
    }

    @Override // defpackage.zz2
    public final void g(boolean z) {
        this.l.set(z);
    }

    @Override // defpackage.zz2
    public final String i() {
        return r().a;
    }

    @Override // defpackage.zz2
    public final int j() {
        return 15000;
    }

    @Override // defpackage.yg0
    public final Socket m(SocketFactory socketFactory, String str, int i) throws IOException {
        udd.q("q54", "createConnection");
        int i2 = 3000;
        while (this.l.get()) {
            Socket socketN = yg0.n(socketFactory);
            udd.p("q54", "try to connect socket, timeout=%dms, max=%dms ...", Integer.valueOf(i2), 15000);
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                l(socketN, str, i, i2);
                return socketN;
            } catch (ConnectException | SocketTimeoutException e) {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                yg0.q(socketN);
                if (i2 >= 15000) {
                    throw e;
                }
                udd.R("q54", e, "socket failed to connect, after=%dms (timeout=%dms), try again ...", Long.valueOf(jCurrentTimeMillis2), Integer.valueOf(i2));
                i2 += 1000;
            } catch (IOException e2) {
                yg0.q(socketN);
                throw e2;
            } catch (Throwable th) {
                yg0.q(socketN);
                throw new IOException("Failed to create connection", th);
            }
        }
        throw new InterruptedIOException("Socket connection canceled");
    }

    public final synchronized cd3 r() {
        return (cd3) this.j.get(this.k);
    }

    public final synchronized void s() {
        List listUnmodifiableList;
        try {
            this.j.clear();
            cd3 cd3VarR = hhd.r(this.a);
            if (cd3VarR != null) {
                udd.p("q54", "default host = %s", cd3VarR.toString());
                this.j.add(cd3VarR);
            }
            ((rf4) this.a.a).e();
            this.j.addAll(hhd.v(this.a));
            this.j.add(this.f);
            List list = this.j;
            if (list.size() <= 1) {
                listUnmodifiableList = Collections.unmodifiableList(list);
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (!arrayList.contains(obj)) {
                        arrayList.add(obj);
                    }
                }
                listUnmodifiableList = arrayList;
            }
            this.j = listUnmodifiableList;
            this.k = 0;
        } catch (Throwable th) {
            throw th;
        }
    }
}
