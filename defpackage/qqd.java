package defpackage;

import android.os.SystemClock;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class qqd implements xrd {
    public final pf8 a;
    public final xwb b;
    public final boolean c;
    public et4 d;
    public double e;
    public final yq7 f = new yq7();
    public BigInteger g;
    public BigInteger h;
    public final ygd i;
    public final CopyOnWriteArrayList j;

    public qqd(pf8 pf8Var, xwb xwbVar, boolean z) {
        this.a = pf8Var;
        this.b = xwbVar;
        this.c = z;
        BigInteger bigInteger = BigInteger.ZERO;
        this.g = bigInteger;
        this.h = bigInteger;
        this.i = new ygd();
        this.j = new CopyOnWriteArrayList();
        pf8Var.c(this, 5L, TimeUnit.SECONDS);
    }

    @Override // defpackage.xrd
    public final void a(zwb zwbVar) {
        BigInteger bigInteger;
        String str;
        Double dF;
        double d = 0.0d;
        if (this.i.g(zwbVar.c)) {
            this.d = null;
            this.e = 0.0d;
            BigInteger bigInteger2 = BigInteger.ZERO;
            this.g = bigInteger2;
            this.h = bigInteger2;
            yq7 yq7Var = this.f;
            yq7Var.a = 0L;
            yq7Var.b = 0L;
        }
        iw1 iw1VarC = zwbVar.c();
        if (iw1VarC != null && (str = iw1VarC.h) != null && (dF = n0e.F(str)) != null) {
            double dDoubleValue = dF.doubleValue();
            et4 et4Var = this.d;
            if (et4Var != null) {
                et4Var.a(dDoubleValue);
            } else {
                this.d = new et4(dDoubleValue);
            }
        }
        List<eod> list = zwbVar.c;
        ArrayList arrayList = new ArrayList(list.size() / 2);
        for (eod eodVar : list) {
            if (eodVar.b == 2 && eodVar.a == 2) {
                arrayList.add((dod) eodVar);
            }
        }
        dod dodVar = (dod) o23.X(arrayList);
        if (dodVar != null) {
            BigInteger bigInteger3 = dodVar.h;
            xwb xwbVar = this.b;
            if (bigInteger3 == null || (bigInteger = dodVar.i) == null) {
                this.e = 0.0d;
                xwbVar.log("MediaAdaptation", "No packets were sent yet. Reset lost to 0");
            } else {
                if (this.c) {
                    long jLongValue = bigInteger.longValue();
                    long jLongValue2 = bigInteger3.longValue();
                    yq7 yq7Var2 = this.f;
                    this.e = yq7Var2.a(jLongValue, jLongValue2);
                    long j = yq7Var2.d;
                    long j2 = yq7Var2.c;
                    StringBuilder sb = new StringBuilder("Sent stats: sent=");
                    sb.append(j);
                    sb.append(" (total=");
                    sb.append(bigInteger3);
                    hr1.s(sb, "), lost=", j2, " (total=");
                    sb.append(bigInteger);
                    sb.append(")");
                    xwbVar.log("MediaAdaptation", sb.toString());
                    xwbVar.log("MediaAdaptation", "Lost packets fraction updated to " + this.e);
                } else {
                    if (bigInteger3.compareTo(this.g) < 0) {
                        this.g = bigInteger3;
                    }
                    if (bigInteger.compareTo(this.h) < 0) {
                        this.h = bigInteger;
                    }
                    BigInteger bigIntegerSubtract = bigInteger.subtract(this.h);
                    BigInteger bigIntegerSubtract2 = bigInteger3.subtract(this.g);
                    xwbVar.log("MediaAdaptation", "Sent stats: sent=" + bigIntegerSubtract2 + " (total=" + bigInteger3 + "), lost=" + bigIntegerSubtract + " (total=" + bigInteger + ")");
                    BigInteger bigInteger4 = BigInteger.ZERO;
                    double dDoubleValue2 = (bigIntegerSubtract2.compareTo(bigInteger4) <= 0 || bigIntegerSubtract.compareTo(bigInteger4) <= 0) ? 0.0d : bigIntegerSubtract.doubleValue() / bigIntegerSubtract2.doubleValue();
                    this.e = dDoubleValue2;
                    xwbVar.log("MediaAdaptation", "Lost packets fraction updated to " + dDoubleValue2);
                    this.g = bigInteger3;
                    this.h = bigInteger;
                }
                d = 0.0d;
            }
        }
        if (this.j.isEmpty()) {
            this.b.log("MediaAdaptation", "Ignore network state update because there are no listeners");
            return;
        }
        et4 et4Var2 = this.d;
        if (et4Var2 != null) {
            d = et4Var2.b;
        }
        ny7 ny7Var = new ny7(d, this.e);
        Iterator it = this.j.iterator();
        while (it.hasNext()) {
            py7 py7Var = (py7) it.next();
            my7 my7Var = py7Var.i;
            ky7 ky7Var = my7Var.a;
            double d2 = ky7Var.a;
            double d3 = ny7Var.a;
            eje ejeVar = py7Var.c;
            xwb xwbVar2 = py7Var.d;
            double d4 = ny7Var.b;
            if ((d3 > d2 || d4 < ky7Var.b) && ((d3 <= d2 || d4 < ky7Var.c) && d3 < ky7Var.d)) {
                ly7 ly7Var = my7Var.b;
                if ((d3 >= ly7Var.a || d4 > ly7Var.b) && (d3 >= ly7Var.c || d4 > ly7Var.d)) {
                    xwbVar2.log("MediaAdaptation", "Ignore inbound state update " + ny7Var);
                } else {
                    xwbVar2.log("MediaAdaptation", "Good network detected. Current condition is " + wn6.s(py7Var.k) + ", state is " + ny7Var);
                    ((fje) ejeVar).getClass();
                    if (SystemClock.elapsedRealtime() - py7Var.f > my7Var.b.e && py7Var.k != 1) {
                        py7Var.c(1, ny7Var);
                    }
                }
            } else {
                xwbVar2.log("MediaAdaptation", "Bad network detected. Current condition is " + wn6.s(py7Var.k) + ", state is " + ny7Var);
                ky7 ky7Var2 = my7Var.a;
                int i = 3;
                if (d3 < ky7Var2.d) {
                    int i2 = py7Var.k;
                    i = (i2 != 3 || d3 < ky7Var2.e) ? 2 : i2;
                }
                ((fje) ejeVar).getClass();
                py7Var.f = SystemClock.elapsedRealtime();
                if (py7Var.k != i) {
                    py7Var.c(i, ny7Var);
                }
            }
        }
    }
}
