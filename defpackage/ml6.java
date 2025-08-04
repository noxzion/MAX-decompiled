package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class ml6 extends ax {
    public final /* synthetic */ int k;
    public final Object l;

    public /* synthetic */ ml6(int i, Object obj) {
        this.k = i;
        this.l = obj;
    }

    @Override // defpackage.ax
    public IOException k(IOException iOException) {
        switch (this.k) {
            case 0:
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            case 1:
            default:
                return super.k(iOException);
            case 2:
                SocketTimeoutException socketTimeoutException2 = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException2.initCause(iOException);
                }
                return socketTimeoutException2;
        }
    }

    @Override // defpackage.ax
    public final void l() throws IOException {
        switch (this.k) {
            case 0:
                ((nl6) this.l).e(9);
                gl6 gl6Var = ((nl6) this.l).n;
                synchronized (gl6Var) {
                    long j = gl6Var.E0;
                    long j2 = gl6Var.D0;
                    if (j < j2) {
                        return;
                    }
                    gl6Var.D0 = j2 + 1;
                    gl6Var.F0 = System.nanoTime() + 1000000000;
                    gl6Var.x0.c(new el6(wn6.l(new StringBuilder(), gl6Var.o, " ping"), gl6Var), 0L);
                    return;
                }
            case 1:
                ((y0c) this.l).d();
                return;
            default:
                Socket socket = (Socket) this.l;
                try {
                    socket.close();
                    return;
                } catch (AssertionError e) {
                    Logger logger = tw9.a;
                    boolean z = false;
                    if (e.getCause() != null) {
                        String message = e.getMessage();
                        if (message != null ? h0e.R(message, "getsockname failed", false) : false) {
                            z = true;
                        }
                    }
                    if (!z) {
                        throw e;
                    }
                    tw9.a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e);
                    return;
                } catch (Exception e2) {
                    tw9.a.log(Level.WARNING, "Failed to close timed out socket " + socket, (Throwable) e2);
                    return;
                }
        }
    }

    public void m() {
        if (j()) {
            throw k(null);
        }
    }
}
