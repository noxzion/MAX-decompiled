package defpackage;

import android.database.sqlite.SQLiteDatabase;

/* loaded from: classes.dex */
public final class cz2 {
    public static final cz2 b = new cz2(0);
    public final /* synthetic */ int a;

    public /* synthetic */ cz2(int i) {
        this.a = i;
    }

    public final void a(sz5 sz5Var) {
        switch (this.a) {
            case 0:
                sz5Var.m();
                try {
                    sz5Var.U("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (last_enqueue_time + minimum_retention_duration) < " + (System.currentTimeMillis() - xsf.a) + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))");
                    sz5Var.r0();
                    return;
                } finally {
                    sz5Var.S();
                }
            default:
                if (((SQLiteDatabase) sz5Var.b).isWriteAheadLoggingEnabled()) {
                    sz5Var.U("PRAGMA synchronous = NORMAL");
                    return;
                }
                return;
        }
    }
}
