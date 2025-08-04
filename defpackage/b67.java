package defpackage;

import com.fasterxml.jackson.core.JsonGenerationException;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public abstract class b67 implements Closeable, Flushable {
    static {
        oa2.D(rzd.values());
        rzd.CAN_WRITE_FORMATTED_NUMBERS.b();
        rzd.CAN_WRITE_BINARY_NATIVELY.b();
    }

    public static void d(String str) {
        throw new JsonGenerationException(str, null, null);
    }

    public abstract void S(double d);

    public abstract void U(float f);

    public final void a(i67 i67Var) throws IOException {
        int i = 1;
        while (true) {
            q67 q67VarU0 = i67Var.u0();
            if (q67VarU0 == null) {
                return;
            }
            boolean z = false;
            switch (q67VarU0.o) {
                case 1:
                    q0();
                    break;
                case 2:
                    n();
                    i--;
                    if (i == 0) {
                        return;
                    } else {
                        continue;
                    }
                case 3:
                    p0();
                    break;
                case 4:
                    m();
                    i--;
                    if (i == 0) {
                        return;
                    } else {
                        continue;
                    }
                case 5:
                    o(i67Var.S());
                    continue;
                case 6:
                    jja jjaVar = (jja) i67Var;
                    q67 q67Var = jjaVar.b;
                    if (q67Var == q67.VALUE_STRING) {
                        z = true;
                    } else if (q67Var == q67.FIELD_NAME) {
                        z = jjaVar.E0;
                    }
                    if (z) {
                        s0(i67Var.r0(), i67Var.t0(), i67Var.s0());
                    } else {
                        r0(i67Var.q0());
                        continue;
                    }
                case 7:
                    int iO0 = i67Var.o0();
                    if (iO0 == 1) {
                        e0(i67Var.m0());
                    } else if (iO0 == 3) {
                        o0(i67Var.n());
                    } else {
                        m0(i67Var.n0());
                        continue;
                    }
                case 8:
                    int iO02 = i67Var.o0();
                    if (iO02 == 6) {
                        n0(i67Var.U());
                    } else if (iO02 == 4) {
                        U((float) ((jja) i67Var).e0());
                    } else {
                        S(i67Var.e0());
                        continue;
                    }
                case 9:
                    g(true);
                    continue;
                case 10:
                    g(false);
                    continue;
                case 11:
                    evf evfVar = (evf) this;
                    evfVar.A0("write a null");
                    evfVar.B0();
                    continue;
                case Protos.Attaches.Attach.PRESENT /* 12 */:
                    evf evfVar2 = (evf) ((u66) this);
                    evfVar2.A0("write a null");
                    evfVar2.B0();
                    continue;
                default:
                    throw new IllegalStateException("Internal error: unknown current token, " + q67VarU0);
            }
            i++;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close();

    public abstract void e0(int i);

    public abstract void g(boolean z);

    public abstract void m();

    public abstract void m0(long j);

    public abstract void n();

    public abstract void n0(BigDecimal bigDecimal);

    public abstract void o(String str);

    public abstract void o0(BigInteger bigInteger);

    public abstract void p0();

    public abstract void q0();

    public abstract void r0(String str);

    public abstract void s0(char[] cArr, int i, int i2);
}
