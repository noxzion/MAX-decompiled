package defpackage;

import android.os.Trace;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class p66 implements Runnable {
    public static final ThreadLocal X = new ThreadLocal();
    public static final zo4 Y = new zo4(26);
    public ArrayList a;
    public long b;
    public long c;
    public ArrayList o;

    public static b7c c(RecyclerView recyclerView, int i, long j) {
        int iD = recyclerView.x0.D();
        for (int i2 = 0; i2 < iD; i2++) {
            b7c b7cVarU = RecyclerView.U(recyclerView.x0.C(i2));
            if (b7cVarU.c == i && !b7cVarU.n()) {
                return null;
            }
        }
        t6c t6cVar = recyclerView.c;
        try {
            recyclerView.e0();
            b7c b7cVarJ = t6cVar.j(i, j);
            if (b7cVarJ != null) {
                if (!b7cVarJ.m() || b7cVarJ.n()) {
                    t6cVar.a(b7cVarJ, false);
                } else {
                    t6cVar.g(b7cVarJ.a);
                }
            }
            recyclerView.f0(false);
            return b7cVarJ;
        } catch (Throwable th) {
            recyclerView.f0(false);
            throw th;
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.K0) {
            if (RecyclerView.P1 && !this.a.contains(recyclerView)) {
                throw new IllegalStateException("attempting to post unregistered view!");
            }
            if (this.b == 0) {
                this.b = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        ry2 ry2Var = recyclerView.v1;
        ry2Var.a = i;
        ry2Var.b = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(long r16) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p66.b(long):void");
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Trace.beginSection("RV Prefetch");
            ArrayList arrayList = this.a;
            if (arrayList.isEmpty()) {
                return;
            }
            int size = arrayList.size();
            long jMax = 0;
            for (int i = 0; i < size; i++) {
                RecyclerView recyclerView = (RecyclerView) arrayList.get(i);
                if (recyclerView.getWindowVisibility() == 0) {
                    jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                }
            }
            if (jMax == 0) {
                return;
            }
            b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.c);
        } finally {
            this.b = 0L;
            Trace.endSection();
        }
    }
}
