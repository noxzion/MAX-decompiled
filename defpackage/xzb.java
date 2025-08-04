package defpackage;

import android.os.CancellationSignal;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class xzb {
    public final aec a;
    public final sh b;
    public final yv8 c;

    public xzb(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new sh(oneMeRoomDatabase, 17);
        this.c = new yv8(oneMeRoomDatabase, 21);
    }

    public final Object a(Continuation continuation) {
        pec pecVarA = pec.a(1, "SELECT * FROM reactions_section WHERE id = ?");
        pecVarA.f(1, "POPULAR");
        return r1g.g(this.a, new CancellationSignal(), new uh(this, 19, pecVarA), continuation);
    }
}
