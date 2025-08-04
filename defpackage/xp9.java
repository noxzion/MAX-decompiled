package defpackage;

import android.os.CancellationSignal;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class xp9 implements pp7 {
    public final aec a;
    public final sh b;
    public final yv8 c;
    public final yv8 o;

    public xp9(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new sh(oneMeRoomDatabase, 12);
        new yv8(oneMeRoomDatabase, 11);
        new yv8(oneMeRoomDatabase, 12);
        this.c = new yv8(oneMeRoomDatabase, 13);
        this.o = new yv8(oneMeRoomDatabase, 14);
    }

    @Override // defpackage.pp7
    public final void a() throws Throwable {
        xs7.M(bw4.a, new wp9(this, null));
    }

    public final Object b(long j, Continuation continuation) {
        pec pecVarA = pec.a(1, "SELECT * FROM fcm_notifications where time > ? ORDER BY time ASC");
        pecVarA.j(1, j);
        return r1g.g(this.a, new CancellationSignal(), new uh(this, 14, pecVarA), continuation);
    }
}
