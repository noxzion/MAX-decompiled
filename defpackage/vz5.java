package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes.dex */
public final class vz5 extends SQLiteOpenHelper {
    public static final /* synthetic */ int w0 = 0;
    public boolean X;
    public final l4b Y;
    public boolean Z;
    public final Context a;
    public final c9 b;
    public final ope c;
    public final boolean o;

    public vz5(Context context, String str, final c9 c9Var, final ope opeVar, boolean z) {
        super(context, str, null, opeVar.b, new DatabaseErrorHandler() { // from class: tz5
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i = vz5.w0;
                c9 c9Var2 = c9Var;
                sz5 sz5Var = (sz5) c9Var2.b;
                if (sz5Var == null || !hhd.f((SQLiteDatabase) sz5Var.b, sQLiteDatabase)) {
                    sz5Var = new sz5(0, sQLiteDatabase);
                    c9Var2.b = sz5Var;
                }
                SQLiteDatabase sQLiteDatabase2 = (SQLiteDatabase) sz5Var.b;
                boolean zIsOpen = sQLiteDatabase2.isOpen();
                ope opeVar2 = opeVar;
                if (!zIsOpen) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        opeVar2.getClass();
                        ope.s(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                String str2 = (String) ((Pair) it.next()).second;
                                opeVar2.getClass();
                                ope.s(str2);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                opeVar2.getClass();
                                ope.s(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    sz5Var.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            }
        });
        this.a = context;
        this.b = c9Var;
        this.c = opeVar;
        this.o = z;
        this.Y = new l4b(str == null ? UUID.randomUUID().toString() : str, context.getCacheDir(), false);
    }

    public final sz5 a(boolean z) throws IOException {
        l4b l4bVar = this.Y;
        try {
            l4bVar.a((this.Z || getDatabaseName() == null) ? false : true);
            this.X = false;
            SQLiteDatabase sQLiteDatabaseG = g(z);
            if (!this.X) {
                sz5 sz5VarD = d(sQLiteDatabaseG);
                l4bVar.b();
                return sz5VarD;
            }
            close();
            sz5 sz5VarA = a(z);
            l4bVar.b();
            return sz5VarA;
        } catch (Throwable th) {
            l4bVar.b();
            throw th;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        l4b l4bVar = this.Y;
        try {
            l4bVar.a(l4bVar.a);
            super.close();
            this.b.b = null;
            this.Z = false;
        } finally {
            l4bVar.b();
        }
    }

    public final sz5 d(SQLiteDatabase sQLiteDatabase) {
        c9 c9Var = this.b;
        sz5 sz5Var = (sz5) c9Var.b;
        if (sz5Var != null && hhd.f((SQLiteDatabase) sz5Var.b, sQLiteDatabase)) {
            return sz5Var;
        }
        sz5 sz5Var2 = new sz5(0, sQLiteDatabase);
        c9Var.b = sz5Var2;
        return sz5Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.sqlite.SQLiteOpenHelper] */
    /* JADX WARN: Type inference failed for: r5v12, types: [android.database.sqlite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v9, types: [android.database.sqlite.SQLiteDatabase] */
    public final SQLiteDatabase g(boolean z) throws Throwable {
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.Z;
        Context context = this.a;
        if (databaseName != null && !z2 && (parentFile = context.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                parentFile.toString();
            }
        }
        try {
            this = z ? getWritableDatabase() : getReadableDatabase();
            return this;
        } catch (Throwable unused) {
            super.close();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                this = z ? this.getWritableDatabase() : this.getReadableDatabase();
                return this;
            } catch (Throwable th) {
                super.close();
                if (th instanceof uz5) {
                    uz5 uz5Var = th;
                    int iT = hr1.t(uz5Var.a);
                    Throwable th2 = uz5Var.b;
                    if (iT == 0 || iT == 1 || iT == 2 || iT == 3 || !(th2 instanceof SQLiteException)) {
                        throw th2;
                    }
                } else if (!(th instanceof SQLiteException) || databaseName == null || !this.o) {
                    throw th;
                }
                context.deleteDatabase(databaseName);
                try {
                    return z ? this.getWritableDatabase() : this.getReadableDatabase();
                } catch (uz5 e) {
                    throw e.b;
                }
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        boolean z = this.X;
        ope opeVar = this.c;
        if (!z && opeVar.b != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            d(sQLiteDatabase);
            opeVar.getClass();
        } catch (Throwable th) {
            throw new uz5(th, 1);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            this.c.J(d(sQLiteDatabase));
        } catch (Throwable th) {
            throw new uz5(th, 2);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.X = true;
        try {
            this.c.K(d(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new uz5(th, 4);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (!this.X) {
            try {
                this.c.L(d(sQLiteDatabase));
            } catch (Throwable th) {
                throw new uz5(th, 5);
            }
        }
        this.Z = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.X = true;
        try {
            this.c.M(d(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new uz5(th, 3);
        }
    }
}
