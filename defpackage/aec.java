package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public abstract class aec {
    public volatile sz5 a;
    public Executor b;
    public qm c;
    public d4e d;
    public boolean f;
    public List g;
    public final q07 e = e();
    public final LinkedHashMap h = new LinkedHashMap();
    public final ReentrantReadWriteLock i = new ReentrantReadWriteLock();
    public final ThreadLocal j = new ThreadLocal();
    public final Map k = Collections.synchronizedMap(new LinkedHashMap());
    public final LinkedHashMap l = new LinkedHashMap();

    public static Object s(Class cls, d4e d4eVar) {
        if (cls.isInstance(d4eVar)) {
            return d4eVar;
        }
        if (d4eVar instanceof ud4) {
            return s(cls, ((ud4) d4eVar).getDelegate());
        }
        return null;
    }

    public void a() {
        if (this.f) {
            return;
        }
        if (!(!(Looper.getMainLooper().getThread() == Thread.currentThread()))) {
            throw new IllegalStateException("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.".toString());
        }
    }

    public final void b() {
        if (!k() && this.j.get() != null) {
            throw new IllegalStateException("Cannot access database on a different coroutine context inherited from a suspending transaction.".toString());
        }
    }

    public final void c() {
        a();
        a();
        sz5 writableDatabase = h().getWritableDatabase();
        this.e.f(writableDatabase);
        if (writableDatabase.n0()) {
            writableDatabase.n();
        } else {
            writableDatabase.m();
        }
    }

    public final yz5 d(String str) {
        a();
        b();
        return h().getWritableDatabase().o(str);
    }

    public abstract q07 e();

    public abstract d4e f(b04 b04Var);

    public List g() {
        return hw4.a;
    }

    public final d4e h() {
        d4e d4eVar = this.d;
        if (d4eVar == null) {
            return null;
        }
        return d4eVar;
    }

    public Set i() {
        return qw4.a;
    }

    public Map j() {
        return iw4.a;
    }

    public final boolean k() {
        return h().getWritableDatabase().m0();
    }

    public final void l() {
        h().getWritableDatabase().S();
        if (k()) {
            return;
        }
        q07 q07Var = this.e;
        if (q07Var.f.compareAndSet(false, true)) {
            Executor executor = q07Var.a.b;
            if (executor == null) {
                executor = null;
            }
            executor.execute(q07Var.n);
        }
    }

    public final void m(sz5 sz5Var) {
        q07 q07Var = this.e;
        synchronized (q07Var.m) {
            if (q07Var.g) {
                return;
            }
            sz5Var.U("PRAGMA temp_store = MEMORY;");
            sz5Var.U("PRAGMA recursive_triggers='ON';");
            sz5Var.U("CREATE TEMP TABLE room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
            q07Var.f(sz5Var);
            q07Var.h = sz5Var.o("UPDATE room_table_modification_log SET invalidated = 0 WHERE invalidated = 1");
            q07Var.g = true;
        }
    }

    public final boolean n() {
        sz5 sz5Var = this.a;
        return sz5Var != null && sz5Var.isOpen();
    }

    public final Cursor o(f4e f4eVar, CancellationSignal cancellationSignal) {
        a();
        b();
        return cancellationSignal != null ? h().getWritableDatabase().p0(f4eVar, cancellationSignal) : h().getWritableDatabase().o0(f4eVar);
    }

    public final Object p(Callable callable) {
        c();
        try {
            Object objCall = callable.call();
            r();
            return objCall;
        } finally {
            l();
        }
    }

    public final void q(Runnable runnable) {
        c();
        try {
            runnable.run();
            r();
        } finally {
            l();
        }
    }

    public final void r() {
        h().getWritableDatabase().r0();
    }
}
