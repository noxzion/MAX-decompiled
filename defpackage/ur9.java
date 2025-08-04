package defpackage;

import android.os.CancellationSignal;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class ur9 implements pp7 {
    public final aec a;
    public final sh b;
    public final yv8 c;
    public final yv8 o;

    public ur9(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new sh(oneMeRoomDatabase, 14);
        this.c = new yv8(oneMeRoomDatabase, 16);
        this.o = new yv8(oneMeRoomDatabase, 17);
    }

    @Override // defpackage.pp7
    public final void a() throws Throwable {
        xs7.M(bw4.a, new sr9(this, null));
    }

    public final Object b(long j, long j2, fr9 fr9Var) {
        pec pecVarA = pec.a(2, "SELECT * FROM notifications_tracker_messages WHERE chat_id=? AND message_id=?");
        pecVarA.j(1, j);
        pecVarA.j(2, j2);
        return r1g.g(this.a, new CancellationSignal(), new uh(this, 17, pecVarA), fr9Var);
    }
}
