package defpackage;

import android.content.Context;
import java.io.Closeable;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public abstract class bec implements Closeable {
    public final Object[] X;
    public final Context a;
    public final x4a o;
    public final Class b = OneMeRoomDatabase.class;
    public final String c = "cache.db";
    public final r7e Y = new r7e(new u5b(9, this));

    public bec(Context context, x4a x4aVar, Object[] objArr) {
        this.a = context;
        this.o = x4aVar;
        this.X = objArr;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.Y.a()) {
            aec aecVar = (aec) this.Y.getValue();
            sz5 sz5Var = aecVar.a;
            if (hhd.f(sz5Var != null ? Boolean.valueOf(sz5Var.isOpen()) : null, Boolean.TRUE)) {
                ReentrantReadWriteLock.WriteLock writeLock = aecVar.i.writeLock();
                writeLock.lock();
                try {
                    q07 q07Var = aecVar.e;
                    q07Var.getClass();
                    q07Var.getClass();
                    aecVar.h().close();
                } finally {
                    writeLock.unlock();
                }
            }
        }
    }

    public final aec m() {
        return (aec) this.Y.getValue();
    }

    public final mv9 n() {
        return new mv9(2, new m5(13, this));
    }
}
