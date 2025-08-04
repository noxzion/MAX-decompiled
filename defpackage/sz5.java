package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.os.CancellationSignal;
import android.text.TextUtils;
import java.io.Closeable;
import java.net.HttpURLConnection;

/* loaded from: classes.dex */
public final class sz5 implements Closeable {
    public static final String[] c = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] o = new String[0];
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ sz5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public void S() {
        ((SQLiteDatabase) this.b).endTransaction();
    }

    public void U(String str) {
        ((SQLiteDatabase) this.b).execSQL(str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        switch (this.a) {
            case 0:
                ((SQLiteDatabase) this.b).close();
                break;
            case 1:
                ((Cursor) this.b).close();
                break;
            default:
                ((HttpURLConnection) this.b).disconnect();
                break;
        }
    }

    public void e0(String str, Object[] objArr) throws SQLException {
        ((SQLiteDatabase) this.b).execSQL(str, objArr);
    }

    public boolean isOpen() {
        return ((SQLiteDatabase) this.b).isOpen();
    }

    public void m() {
        ((SQLiteDatabase) this.b).beginTransaction();
    }

    public boolean m0() {
        return ((SQLiteDatabase) this.b).inTransaction();
    }

    public void n() {
        ((SQLiteDatabase) this.b).beginTransactionNonExclusive();
    }

    public boolean n0() {
        return ((SQLiteDatabase) this.b).isWriteAheadLoggingEnabled();
    }

    public yz5 o(String str) {
        return new yz5(((SQLiteDatabase) this.b).compileStatement(str));
    }

    public Cursor o0(f4e f4eVar) {
        return ((SQLiteDatabase) this.b).rawQueryWithFactory(new qz5(1, new rz5(f4eVar)), f4eVar.n(), o, null);
    }

    public Cursor p0(f4e f4eVar, CancellationSignal cancellationSignal) {
        String strN = f4eVar.n();
        String[] strArr = o;
        return ((SQLiteDatabase) this.b).rawQueryWithFactory(new qz5(0, f4eVar), strN, strArr, null, cancellationSignal);
    }

    public Cursor q0(String str) {
        return o0(new ygd(str));
    }

    public void r0() {
        ((SQLiteDatabase) this.b).setTransactionSuccessful();
    }

    public int s0(ContentValues contentValues, Object[] objArr) {
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values".toString());
        }
        int size = contentValues.size();
        int length = objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb = new StringBuilder("UPDATE ");
        sb.append(c[3]);
        sb.append("WorkSpec SET ");
        int i = 0;
        for (String str : contentValues.keySet()) {
            sb.append(i > 0 ? "," : "");
            sb.append(str);
            objArr2[i] = contentValues.get(str);
            sb.append("=?");
            i++;
        }
        for (int i2 = size; i2 < length; i2++) {
            objArr2[i2] = objArr[i2 - size];
        }
        if (!TextUtils.isEmpty("last_enqueue_time = 0 AND interval_duration <> 0 ")) {
            sb.append(" WHERE last_enqueue_time = 0 AND interval_duration <> 0 ");
        }
        yz5 yz5VarO = o(sb.toString());
        iu7.d(yz5VarO, objArr2);
        return yz5VarO.b.executeUpdateDelete();
    }
}
