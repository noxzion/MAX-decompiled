package defpackage;

import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class e3f {
    public final aec a;
    public final sh b;
    public final tdc c;
    public final tdc d;

    public e3f(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new sh(oneMeRoomDatabase, 27);
        this.c = new tdc(oneMeRoomDatabase, 23);
        this.d = new tdc(oneMeRoomDatabase, 24);
    }
}
