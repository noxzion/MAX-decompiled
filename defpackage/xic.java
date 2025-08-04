package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import javax.inject.Provider;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;

/* loaded from: classes.dex */
public final class xic implements a15, m7e, a03 {
    public static final cy4 Y = new cy4("proto");
    public final Provider X;
    public final fnc a;
    public final eye b;
    public final eye c;
    public final j90 o;

    public xic(eye eyeVar, eye eyeVar2, j90 j90Var, fnc fncVar, Provider provider) {
        this.a = fncVar;
        this.b = eyeVar;
        this.c = eyeVar2;
        this.o = j90Var;
        this.X = provider;
    }

    public static String m0(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((fa0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Long n(SQLiteDatabase sQLiteDatabase, hb0 hb0Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(hb0Var.a, String.valueOf(w3b.a(hb0Var.c))));
        byte[] bArr = hb0Var.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor cursorQuery = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !cursorQuery.moveToNext() ? null : Long.valueOf(cursorQuery.getLong(0));
        } finally {
            cursorQuery.close();
        }
    }

    public static Object n0(Cursor cursor, vic vicVar) {
        try {
            return vicVar.mo132apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final ArrayList S(SQLiteDatabase sQLiteDatabase, hb0 hb0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long lN = n(sQLiteDatabase, hb0Var);
        if (lN == null) {
            return arrayList;
        }
        n0(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", ApiProtocol.PARAM_PAYLOAD, "code", "inline"}, "context_id = ?", new String[]{lN.toString()}, null, null, null, String.valueOf(i)), new xz(this, arrayList, hb0Var, 26));
        return arrayList;
    }

    public final void U(long j, qn7 qn7Var, String str) {
        o(new b52(str, qn7Var, j, 10));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    public final Object e0(l7e l7eVar) {
        SQLiteDatabase sQLiteDatabaseM = m();
        eye eyeVar = this.c;
        long jA = eyeVar.a();
        while (true) {
            try {
                sQLiteDatabaseM.beginTransaction();
                try {
                    Object objA = l7eVar.a();
                    sQLiteDatabaseM.setTransactionSuccessful();
                    return objA;
                } finally {
                    sQLiteDatabaseM.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (eyeVar.a() >= this.o.c + jA) {
                    throw new SynchronizationException("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final SQLiteDatabase m() {
        fnc fncVar = this.a;
        Objects.requireNonNull(fncVar);
        eye eyeVar = this.c;
        long jA = eyeVar.a();
        while (true) {
            try {
                return fncVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (eyeVar.a() >= this.o.c + jA) {
                    throw new SynchronizationException("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final Object o(vic vicVar) {
        SQLiteDatabase sQLiteDatabaseM = m();
        sQLiteDatabaseM.beginTransaction();
        try {
            Object objMo132apply = vicVar.mo132apply(sQLiteDatabaseM);
            sQLiteDatabaseM.setTransactionSuccessful();
            return objMo132apply;
        } finally {
            sQLiteDatabaseM.endTransaction();
        }
    }
}
