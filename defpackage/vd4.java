package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final /* synthetic */ class vd4 implements be4, tn1, v1b, l7e {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object o;

    public /* synthetic */ vd4(vn1 vn1Var, ScheduledExecutorService scheduledExecutorService, long j) {
        this.a = 2;
        this.b = vn1Var;
        this.X = scheduledExecutorService;
        this.o = null;
        this.c = j;
    }

    @Override // defpackage.l7e
    public Object a() {
        vxe vxeVar = (vxe) this.b;
        xic xicVar = (xic) vxeVar.c;
        xicVar.getClass();
        Iterable iterable = (Iterable) this.X;
        if (iterable.iterator().hasNext()) {
            String str = "UPDATE events SET num_attempts = num_attempts + 1 WHERE _id in " + xic.m0(iterable);
            SQLiteDatabase sQLiteDatabaseM = xicVar.m();
            sQLiteDatabaseM.beginTransaction();
            try {
                sQLiteDatabaseM.compileStatement(str).execute();
                Cursor cursorRawQuery = sQLiteDatabaseM.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE num_attempts >= 16 GROUP BY transport_name", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        xicVar.U(cursorRawQuery.getInt(0), qn7.MAX_RETRIES_REACHED, cursorRawQuery.getString(1));
                    } catch (Throwable th) {
                        cursorRawQuery.close();
                        throw th;
                    }
                }
                cursorRawQuery.close();
                sQLiteDatabaseM.compileStatement("DELETE FROM events WHERE num_attempts >= 16").execute();
                sQLiteDatabaseM.setTransactionSuccessful();
            } finally {
                sQLiteDatabaseM.endTransaction();
            }
        }
        xicVar.o(new sq1(vxeVar.g.a() + this.c, (hb0) this.o, 8));
        return null;
    }

    @Override // defpackage.be4
    public ScheduledFuture b(c9 c9Var) {
        switch (this.a) {
            case 0:
                ae4 ae4Var = (ae4) this.b;
                ae4Var.getClass();
                return ae4Var.b.schedule(new yd4(ae4Var, (Runnable) this.X, c9Var, 1), this.c, (TimeUnit) this.o);
            default:
                ae4 ae4Var2 = (ae4) this.b;
                ae4Var2.getClass();
                return ae4Var2.b.schedule(new xs0(ae4Var2, (Callable) this.X, c9Var, 1), this.c, (TimeUnit) this.o);
        }
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        v1b v1bVar;
        AtomicLong atomicLong = (AtomicLong) this.b;
        long j = atomicLong.get();
        long jNanoTime = System.nanoTime();
        if (j != 0 && Math.abs(jNanoTime - j) <= ((TimeUnit) this.o).toNanos(this.c) && ((v1bVar = (v1b) this.X) == null || !v1bVar.test(obj))) {
            return false;
        }
        atomicLong.set(jNanoTime);
        return true;
    }

    @Override // defpackage.tn1
    public String z(sn1 sn1Var) {
        ch7 ch7Var = (ch7) this.b;
        ct0.C(ch7Var, sn1Var);
        if (!ch7Var.isDone()) {
            ch7Var.c(new m36(((ScheduledExecutorService) this.X).schedule(new se5(sn1Var, (vn1) ch7Var), this.c, TimeUnit.MILLISECONDS), 1), pa2.j());
        }
        return "TimeoutFuture[" + ch7Var + "]";
    }

    public /* synthetic */ vd4(ae4 ae4Var, Object obj, long j, TimeUnit timeUnit, int i) {
        this.a = i;
        this.b = ae4Var;
        this.X = obj;
        this.c = j;
        this.o = timeUnit;
    }

    public /* synthetic */ vd4(vxe vxeVar, Iterable iterable, hb0 hb0Var, long j) {
        this.a = 4;
        this.b = vxeVar;
        this.X = iterable;
        this.o = hb0Var;
        this.c = j;
    }

    public /* synthetic */ vd4(AtomicLong atomicLong, TimeUnit timeUnit, long j, v1b v1bVar) {
        this.a = 3;
        this.b = atomicLong;
        this.o = timeUnit;
        this.c = j;
        this.X = v1bVar;
    }
}
